package com.example.service_vente.service;

import com.example.service_vente.Dto.Produits;
import com.example.service_vente.Repository.CommandesRepository;
import com.example.service_vente.commerce.CommerceResponse;
import com.example.service_vente.commerce.commerce_client;
import com.example.service_vente.models.Commandes;
import com.example.service_vente.models.Utilisateurs;
import com.example.service_vente.stock.stockResponse;
import com.example.service_vente.stock.stock_client;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.fop.apps.*;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import javax.xml.transform.*;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.stream.StreamSource;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
@Slf4j
public class venteService {

    private final stock_client stock;
    private final commerce_client commerce;
    private final CommandesRepository cmdRepo;

    // Getter for repository access in controller
    public CommandesRepository getCmdRepo() {
        return cmdRepo;
    }

    public List<Produits> returnall() {
        List<stockResponse> stockList = stock.findAll();
        List<CommerceResponse> commercelist = commerce.returnall();
        List<Produits> produitsList = new ArrayList<>();
        return stockList.stream().map(stockItem -> {
            CommerceResponse rr = commercelist.stream()
                    .filter(commerceItem -> commerceItem.codePdt().equals(stockItem.codePdt()))
                    .findFirst()
                    .orElse(null);
            if (rr != null) {
                return assembler(stockItem, rr);
            }
            return null;
        }).filter(Objects::nonNull).collect(Collectors.toList());
    }

    public Produits assembler(stockResponse stockRespons, CommerceResponse commerceResponse) {
        Produits pp = new Produits();
        pp.setCodePdt(stockRespons.codePdt());
        pp.setNomPdt(commerceResponse.nomPdt());
        pp.setPrix(commerceResponse.prixPdt());
        pp.setQtePdt(stockRespons.qtePdt());
        return pp;
    }

    public Commandes create(Long codePdt, Integer qteCmd, Utilisateurs clt, LocalDate dateCmd)
            throws IOException, FOPException {
        CommerceResponse commerceItem = commerce.findById(codePdt);
        if (commerceItem == null) {
            throw new RuntimeException("Produit introuvable: " + codePdt);
        }

        Commandes cmd = new Commandes();
        cmd.setDateCmd(dateCmd);
        cmd.setQteCmd(qteCmd);
        cmd.setCodePdt(codePdt);
        cmd.setClient(clt.getEmail());
        cmd = cmdRepo.save(cmd);

        try {
            stock.soustraire(qteCmd, codePdt);
            commerce.create(cmd.getCodeCmd(), clt.getEmail(), codePdt, qteCmd, dateCmd);
            return cmd;
        } catch (Exception e) {
            cmdRepo.delete(cmd);
            throw new RuntimeException("Stock insuffisant pour le produit " + codePdt);
        }
    }

    public CommerceResponse getProduitByCode(Long codePdt) {
        return commerce.findById(codePdt);
    }

    // NEW METHOD: Returns PDF as byte array for download
    public byte[] createPdfBytes(Commandes cmd, CommerceResponse produit)
            throws IOException, FOPException {
        ClassPathResource xsltFile = new ClassPathResource("templates/stylesheet.xsl");

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            FopFactory fopFactory = FopFactory.newInstance(new File(".").toURI());
            FOUserAgent foUserAgent = fopFactory.newFOUserAgent();

            Fop fop = fopFactory.newFop(MimeConstants.MIME_PDF, foUserAgent, out);
            TransformerFactory factory = TransformerFactory.newInstance();
            Transformer transformer = factory.newTransformer(
                    new StreamSource(xsltFile.getInputStream())
            );

            String xmlContent = """
                    <produit>
                        <codePdt>%d</codePdt>
                        <nomPdt>%s</nomPdt>
                        <prixPdt>%.2f</prixPdt>
                        <qteCmd>%d</qteCmd>
                        <dateCmd>%s</dateCmd>
                    </produit>
                    """.formatted(
                    cmd.getCodePdt(),
                    produit.nomPdt(),
                    produit.prixPdt(),
                    cmd.getQteCmd(),
                    cmd.getDateCmd()
            );

            Source src = new StreamSource(new StringReader(xmlContent));
            Result res = new SAXResult(fop.getDefaultHandler());
            transformer.transform(src, res);

            return out.toByteArray();
        } catch (TransformerException e) {
            throw new RuntimeException("Erreur lors de la génération du PDF", e);
        }
    }

    // OPTIONAL: Keep old method for backward compatibility (saves to file)
    public void createPdf(Commandes cmd, CommerceResponse produit)
            throws IOException, FOPException {
        ClassPathResource xsltFile = new ClassPathResource("templates/stylesheet.xsl");

        File pdfFile = new File("output.pdf");
        FopFactory fopFactory = FopFactory.newInstance(new File(".").toURI());
        FOUserAgent foUserAgent = fopFactory.newFOUserAgent();

        try (OutputStream out = new FileOutputStream(pdfFile)) {
            Fop fop = fopFactory.newFop(MimeConstants.MIME_PDF, foUserAgent, out);
            TransformerFactory factory = TransformerFactory.newInstance();
            Transformer transformer = factory.newTransformer(
                    new StreamSource(xsltFile.getInputStream())
            );

            String xmlContent = """
                    <produit>
                        <codePdt>%d</codePdt>
                        <nomPdt>%s</nomPdt>
                        <prixPdt>%.2f</prixPdt>
                        <qteCmd>%d</qteCmd>
                        <dateCmd>%s</dateCmd>
                    </produit>
                    """.formatted(
                    cmd.getCodePdt(),
                    produit.nomPdt(),
                    produit.prixPdt(),
                    cmd.getQteCmd(),
                    cmd.getDateCmd()
            );

            Source src = new StreamSource(new StringReader(xmlContent));
            Result res = new SAXResult(fop.getDefaultHandler());
            transformer.transform(src, res);
        } catch (TransformerException e) {
            throw new RuntimeException(e);
        }
    }
}