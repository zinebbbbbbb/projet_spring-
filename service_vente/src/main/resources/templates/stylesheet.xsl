<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.1"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
                xmlns:fo="http://www.w3.org/1999/XSL/Format"
                exclude-result-prefixes="fo">

    <xsl:output method="xml" version="1.0" omit-xml-declaration="no" indent="yes"/>

    <xsl:template match="produit">
        <fo:root xmlns:fo="http://www.w3.org/1999/XSL/Format">

            <!-- Page layout -->
            <fo:layout-master-set>
                <fo:simple-page-master master-name="A4"
                                       page-height="29.7cm"
                                       page-width="21cm"
                                       margin-top="2cm"
                                       margin-bottom="2cm"
                                       margin-left="2cm"
                                       margin-right="2cm">
                    <fo:region-body/>
                </fo:simple-page-master>
            </fo:layout-master-set>

            <!-- Page content -->
            <fo:page-sequence master-reference="A4">
                <fo:flow flow-name="xsl-region-body">

                    <!-- Title -->
                    <fo:block text-align="center"
                              font-size="24pt"
                              font-weight="bold"
                              color="#2C3E50"
                              margin-bottom="20pt"
                              border-bottom="3pt solid #3498DB"
                              padding-bottom="10pt">
                        FACTURE
                    </fo:block>

                    <!-- Date -->
                    <fo:block text-align="right"
                              font-size="11pt"
                              color="#7F8C8D"
                              margin-bottom="30pt">
                        Date: <xsl:value-of select="dateCmd"/>
                    </fo:block>



                    <!-- Section title -->
                    <fo:block font-size="14pt"
                              font-weight="bold"
                              color="#2C3E50"
                              margin-bottom="15pt"
                              border-bottom="2pt solid #3498DB"
                              padding-bottom="5pt">
                        Details de la Commande
                    </fo:block>

                    <!-- Product table -->
                    <fo:table width="100%"
                              border="1pt solid #BDC3C7"
                              margin-bottom="20pt">

                        <fo:table-column column-width="15%"/>
                        <fo:table-column column-width="35%"/>
                        <fo:table-column column-width="15%"/>
                        <fo:table-column column-width="17.5%"/>
                        <fo:table-column column-width="17.5%"/>

                        <!-- Header -->
                        <fo:table-header>
                            <fo:table-row background-color="#3498DB">
                                <fo:table-cell padding="10pt" border="1pt solid #2980B9">
                                    <fo:block font-weight="bold" color="white" font-size="11pt">
                                        Code
                                    </fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="10pt" border="1pt solid #2980B9">
                                    <fo:block font-weight="bold" color="white" font-size="11pt">
                                        Produit
                                    </fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="10pt" border="1pt solid #2980B9">
                                    <fo:block font-weight="bold" color="white" font-size="11pt" text-align="center">
                                        Qte
                                    </fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="10pt" border="1pt solid #2980B9">
                                    <fo:block font-weight="bold" color="white" font-size="11pt" text-align="right">
                                        Prix Unit.
                                    </fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="10pt" border="1pt solid #2980B9">
                                    <fo:block font-weight="bold" color="white" font-size="11pt" text-align="right">
                                        Total
                                    </fo:block>
                                </fo:table-cell>
                            </fo:table-row>
                        </fo:table-header>

                        <!-- Body -->
                        <fo:table-body>
                            <fo:table-row>
                                <fo:table-cell padding="10pt" border="1pt solid #BDC3C7" background-color="#FAFAFA">
                                    <fo:block font-size="10pt" color="#2C3E50">
                                        <xsl:value-of select="codePdt"/>
                                    </fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="10pt" border="1pt solid #BDC3C7" background-color="#FAFAFA">
                                    <fo:block font-size="10pt" color="#2C3E50" font-weight="bold">
                                        <xsl:value-of select="nomPdt"/>
                                    </fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="10pt" border="1pt solid #BDC3C7" background-color="#FAFAFA">
                                    <fo:block font-size="10pt" color="#2C3E50" text-align="center">
                                        <xsl:value-of select="qteCmd"/>
                                    </fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="10pt" border="1pt solid #BDC3C7" background-color="#FAFAFA">
                                    <fo:block font-size="10pt" color="#2C3E50" text-align="right">
                                        <xsl:value-of select="format-number(prixPdt, '0.00')"/> EUR
                                    </fo:block>
                                </fo:table-cell>
                                <fo:table-cell padding="10pt" border="1pt solid #BDC3C7" background-color="#FAFAFA">
                                    <fo:block font-size="10pt" color="#2C3E50" text-align="right" font-weight="bold">
                                        <xsl:value-of select="format-number(prixPdt * qteCmd, '0.00')"/> EUR
                                    </fo:block>
                                </fo:table-cell>
                            </fo:table-row>
                        </fo:table-body>
                    </fo:table>

                    <!-- Totals -->
                    <fo:block-container width="100%" margin-top="10pt">
                        <fo:block text-align="right">
                            <fo:table width="50%">
                                <fo:table-column column-width="60%"/>
                                <fo:table-column column-width="40%"/>

                                <fo:table-body>
                                    <!-- Total -->
                                    <fo:table-row>
                                        <fo:table-cell padding="12pt" border="2pt solid #2ECC71" background-color="#2ECC71">
                                            <fo:block font-size="13pt" color="white" font-weight="bold">
                                                TOTAL:
                                            </fo:block>
                                        </fo:table-cell>
                                        <fo:table-cell padding="12pt" border="2pt solid #2ECC71" background-color="#2ECC71">
                                            <fo:block font-size="13pt" color="white" font-weight="bold" text-align="right">
                                                <xsl:value-of select="format-number(prixPdt * qteCmd, '0.00')"/> EUR
                                            </fo:block>
                                        </fo:table-cell>
                                    </fo:table-row>
                                </fo:table-body>
                            </fo:table>
                        </fo:block>
                    </fo:block-container>

                    <!-- Payment info -->
                    <fo:block margin-top="30pt"
                              padding="15pt"
                              background-color="#FEF5E7"
                              border="1pt solid #F39C12">
                        <fo:block font-size="11pt"
                                  font-weight="bold"
                                  color="#D68910"
                                  margin-bottom="8pt">
                            Informations de Paiement
                        </fo:block>
                        <fo:block font-size="9pt" color="#7F8C8D" margin-bottom="3pt">
                            Paiement sous 30 jours a reception de facture
                        </fo:block>
                        <fo:block font-size="9pt" color="#7F8C8D" margin-bottom="3pt">
                            Virement bancaire: IBAN FR76 1234 5678 9012 3456 7890 123
                        </fo:block>
                        <fo:block font-size="9pt" color="#7F8C8D">
                            Reference: <xsl:value-of select="codePdt"/>
                        </fo:block>
                    </fo:block>

                    <!-- Thank you -->
                    <fo:block margin-top="30pt"
                              text-align="center"
                              font-size="12pt"
                              color="#27AE60"
                              font-weight="bold">
                        Merci pour votre commande !
                    </fo:block>

                    <!-- Footer -->
                    <fo:block margin-top="40pt"
                              text-align="center"
                              font-size="9pt"
                              color="#95A5A6"
                              border-top="1pt solid #BDC3C7"
                              padding-top="10pt">
                        Service Vente - Gestion des Commandes
                    </fo:block>

                </fo:flow>
            </fo:page-sequence>
        </fo:root>
    </xsl:template>
</xsl:stylesheet>