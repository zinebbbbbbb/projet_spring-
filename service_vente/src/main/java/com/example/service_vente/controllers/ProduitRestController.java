package com.example.service_vente.controllers;

import com.example.service_vente.Repository.UtilisateursRepository;
import com.example.service_vente.commerce.CommerceResponse;
import com.example.service_vente.models.Commandes;
import com.example.service_vente.models.Utilisateurs;
import com.example.service_vente.service.JwtService;
import com.example.service_vente.service.venteService;
import lombok.RequiredArgsConstructor;
import org.apache.fop.apps.FOPException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/VenteRest")
public class ProduitRestController {
    private final venteService venteService;
    private final UtilisateursRepository userRepo;
    private final JwtService jwtService;

    @PostMapping("/create")
    public ResponseEntity<Map<String, Object>> createProduit(
            @RequestParam Long codePdt,
            @RequestParam Integer qteCmd,
            @RequestHeader("Authorization") String authHeader) {

        Map<String, Object> map = new HashMap<>();
        try {
            String token = authHeader.substring(7);
            String userEmail = jwtService.extractUsername(token);
            LocalDate date = LocalDate.now();
            Utilisateurs user = userRepo.findByEmail(userEmail);

            if (user == null) {
                map.put("message", "L'utilisateur n'existe pas");
                map.put("status", "error");
                return ResponseEntity.badRequest().body(map);
            }

            Commandes cmd = venteService.create(codePdt, qteCmd, user, date);

            if (cmd == null) {
                map.put("message", "Erreur lors de la création de la commande");
                map.put("status", "error");
                return ResponseEntity.badRequest().body(map);
            }

            map.put("status", "success");
            map.put("message", "Commande créée avec succès");
            map.put("codeCmd", cmd.getCodeCmd());

            return ResponseEntity.ok().body(map);

        } catch (Exception e) {
            e.printStackTrace();
            map.put("status", "error");
            map.put("message", e.getMessage());
            return ResponseEntity.status(500).body(map);
        }
    }

    // NEW ENDPOINT: Download PDF receipt
    @GetMapping("/download-pdf/{codeCmd}")
    public ResponseEntity<byte[]> downloadPdf(
            @PathVariable Long codeCmd,
            @RequestHeader("Authorization") String authHeader) {

        try {
            String token = authHeader.substring(7);
            String userEmail = jwtService.extractUsername(token);

            // Retrieve the command from database
            Commandes cmd = venteService.getCmdRepo().findById(codeCmd)
                    .orElseThrow(() -> new RuntimeException("Commande introuvable"));

            // Verify the user owns this command
            if (!cmd.getClient().equals(userEmail)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }

            CommerceResponse produit = venteService.getProduitByCode(cmd.getCodePdt());

            if (produit == null) {
                return ResponseEntity.notFound().build();
            }

            // Generate PDF as byte array
            byte[] pdfBytes = venteService.createPdfBytes(cmd, produit);

            // Set headers for file download
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData(
                    "attachment",
                    "facture_" + codeCmd + ".pdf"
            );
            headers.setContentLength(pdfBytes.length);

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfBytes);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/pdf")
    public ResponseEntity<String> createPdf(@RequestBody Commandes cmd)
            throws FOPException, IOException {
        try {
            CommerceResponse produit = venteService.getProduitByCode(cmd.getCodePdt());
            venteService.createPdf(cmd, produit);
            return ResponseEntity.ok("PDF generated Successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Erreur génération PDF: " + e.getMessage());
        }
    }
}