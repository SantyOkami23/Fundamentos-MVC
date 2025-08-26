package org.ciaf.ejemplodos.controlador;
import org.ciaf.ejemplodos.vista.VistaCertificado;
import org.ciaf.ejemplodos.modelo.Certificado;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.IOException;

public class ControladorCertificado {
    private Certificado modelo;
    private VistaCertificado vista;

    public ControladorCertificado(Certificado modelo, VistaCertificado vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void generarCertificado() {
        String linea1 = "Se certifica que " + modelo.getNombre();
        String linea2 = "identificado con cédula No. " + modelo.getCedula();
        String linea3 = "ha completado satisfactoriamente el programa de capacitación.";

        try (PDDocument documento = new PDDocument()) {
            PDPage pagina = new PDPage();
            documento.addPage(pagina);

            PDPageContentStream contenido = new PDPageContentStream(documento, pagina);

            // Título
            contenido.beginText();
            contenido.setFont(PDType1Font.HELVETICA_BOLD, 26);
            contenido.newLineAtOffset(150, 700);
            contenido.showText("CERTIFICADO DE FINALIZACIÓN");
            contenido.endText();

            // Texto en tres líneas
            contenido.beginText();
            contenido.setFont(PDType1Font.TIMES_ROMAN, 16);
            contenido.newLineAtOffset(100, 600);
            contenido.showText(linea1);
            contenido.newLineAtOffset(0, -30);
            contenido.showText(linea2);
            contenido.newLineAtOffset(0, -30);
            contenido.showText(linea3);
            contenido.endText();

            // Firma
            contenido.beginText();
            contenido.setFont(PDType1Font.HELVETICA_OBLIQUE, 14);
            contenido.newLineAtOffset(100, 500);
            contenido.showText("______________________________");
            contenido.endText();

            contenido.beginText();
            contenido.setFont(PDType1Font.HELVETICA_OBLIQUE, 14);
            contenido.newLineAtOffset(100, 480);
            contenido.showText("Director Académico");
            contenido.endText();

            contenido.close();


            String ruta = "certificados/" + modelo.getNombre().replace(" ", "_") +
                    "_" + modelo.getCedula() + ".pdf";

            documento.save(ruta);

            vista.mostrarMensaje("Certificado generado correctamente en: " + ruta);

        } catch (IOException e) {
            vista.mostrarMensaje(" Error al generar el certificado: " + e.getMessage());
        }
    }
}
