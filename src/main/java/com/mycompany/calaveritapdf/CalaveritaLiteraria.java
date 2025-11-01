package com.mycompany.calaveritapdf;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class CalaveritaLiteraria {
    
    private static final String[] CALAVERITAS = {
        """
        La Catrina llegó muy lista
        buscando a la programadoraista,
        "Fernanda ven, es tu final",
        mientras ella debugeaba un código fatal.
        "Espérate flaquita huesuda,
        tengo un bug que me sacude,
        si me llevas sin compilar,
        ¿quién este software va a arreglar?"
        La muerte vio su pantalla brillar
        y con ella se puso a programar.
        """,
    };
    
    public static void main(String[] args) {
        try {
            Random random = new Random();
            int indice = random.nextInt(CALAVERITAS.length);
            String calaverita = CALAVERITAS[indice];
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String nombreArchivo = "Calaverita_" + timestamp + ".pdf";
            
            Document documento = new Document(PageSize.LETTER);
            PdfWriter writer = PdfWriter.getInstance(documento, new FileOutputStream(nombreArchivo));
            
            documento.open();
            
            PdfContentByte canvas = writer.getDirectContentUnder();
            
            // Fondo con flores de cempasúchil
            crearFondoCempasuchil(canvas, documento);
            
            // Papel picado en la parte superior
            dibujarPapelPicado(canvas, documento);
            
            // Marco decorativo mexicano
            crearMarcoMexicano(canvas, documento);
            
            // Calaveras decorativas en las esquinas
            dibujarCalaveritasEsquinas(canvas, documento);
            
            // Configurar fuentes
            Font tituloFont = new Font(Font.FontFamily.HELVETICA, 34, Font.BOLD, new BaseColor(139, 0, 139)); // Morado mexicano
            Font subtituloFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD | Font.ITALIC, new BaseColor(255, 140, 0)); // Naranja cempasúchil
            Font textoFont = new Font(Font.FontFamily.HELVETICA, 15, Font.NORMAL, new BaseColor(0, 0, 0));
            Font decorFont = new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD, new BaseColor(255, 140, 0));
            Font pieFont = new Font(Font.FontFamily.HELVETICA, 11, Font.ITALIC, new BaseColor(80, 80, 80));
            
            // Espacio superior para el papel picado
            documento.add(new Paragraph(" "));
            documento.add(new Paragraph(" "));
            documento.add(new Paragraph(" "));
            
            // Flores de cempasúchil superiores
            Paragraph flores = new Paragraph("✿ ❁ ✿ ❁ ✿ ❁ ✿ ❁ ✿ ❁ ✿", decorFont);
            flores.setAlignment(Element.ALIGN_CENTER);
            flores.setSpacingAfter(12);
            documento.add(flores);
            
            // Título principal con calaveras
            Paragraph titulo = new Paragraph("☠ Calaverita Literaria ☠", tituloFont);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(8);
            documento.add(titulo);
            
            // Dedicatoria
            Font dedicatoriaFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD | Font.ITALIC, new BaseColor(255, 0, 127));
            Paragraph dedicatoria = new Paragraph("Para: Fernanda 💻", dedicatoriaFont);
            dedicatoria.setAlignment(Element.ALIGN_CENTER);
            dedicatoria.setSpacingAfter(5);
            documento.add(dedicatoria);
            
            // Subtítulo
            Paragraph subtitulo = new Paragraph("Ingeniera en Software • Día de Muertos 2025", subtituloFont);
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            subtitulo.setSpacingAfter(18);
            documento.add(subtitulo);
            
            // Línea de velas y calaveritas con tema tech
            Font velasFont = new Font(Font.FontFamily.HELVETICA, 20, Font.NORMAL, new BaseColor(255, 140, 0));
            Paragraph velas = new Paragraph("💻 ☠ 🖥️ ☠ 💻 ☠ 🖥️ ☠ 💻", velasFont);
            velas.setAlignment(Element.ALIGN_CENTER);
            velas.setSpacingAfter(20);
            documento.add(velas);
            
            // Cuadro decorativo con patrón de altar
            PdfPTable tabla = new PdfPTable(1);
            tabla.setWidthPercentage(82);
            tabla.setSpacingBefore(10);
            tabla.setSpacingAfter(10);
            
            PdfPCell celda = new PdfPCell();
            celda.setPadding(25);
            celda.setBackgroundColor(new BaseColor(254, 250, 224)); // Papel amate
            celda.setBorderColor(new BaseColor(139, 0, 139)); // Morado
            celda.setBorderWidth(4);
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            
            // Decoración superior de la celda
            Font decorCeldaFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD, new BaseColor(255, 69, 0));
            Paragraph decorCelda = new Paragraph("☠ ❁ ☠ ❁ ☠", decorCeldaFont);
            decorCelda.setAlignment(Element.ALIGN_CENTER);
            decorCelda.setSpacingAfter(15);
            celda.addElement(decorCelda);
            
            // Contenido de la calaverita
            Paragraph contenido = new Paragraph(calaverita, textoFont);
            contenido.setAlignment(Element.ALIGN_CENTER);
            contenido.setLeading(22);
            celda.addElement(contenido);
            
            // Decoración inferior de la celda
            Paragraph decorCelda2 = new Paragraph("☠ ❁ ☠ ❁ ☠", decorCeldaFont);
            decorCelda2.setAlignment(Element.ALIGN_CENTER);
            decorCelda2.setSpacingBefore(15);
            celda.addElement(decorCelda2);
            
            tabla.addCell(celda);
            documento.add(tabla);
            
            // Ofrenda de flores
            Paragraph ofrenda = new Paragraph("✿ ❁ ✿ ❁ ✿ ❁ ✿ ❁ ✿ ❁ ✿", decorFont);
            ofrenda.setAlignment(Element.ALIGN_CENTER);
            ofrenda.setSpacingBefore(18);
            ofrenda.setSpacingAfter(15);
            documento.add(ofrenda);
            
            // Pie de página
            String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd 'de' MMMM 'de' yyyy"));
            Paragraph pie = new Paragraph("Creado el " + fecha, pieFont);
            pie.setAlignment(Element.ALIGN_CENTER);
            pie.setSpacingAfter(8);
            documento.add(pie);
            
            // Mensaje final mexicano
            Font mensajeFont = new Font(Font.FontFamily.HELVETICA, 13, Font.BOLD, new BaseColor(139, 0, 139));
            Paragraph mensaje = new Paragraph("\"Ni la muerte puede detener el código de una gran ingeniera\"\n💻 ☠ 💻", mensajeFont);
            mensaje.setAlignment(Element.ALIGN_CENTER);
            documento.add(mensaje);
            
            documento.close();
            
            System.out.println("╔════════════════════════════════════════════╗");
            System.out.println("║   CALAVERITA LITERARIA GENERADA           ║");
            System.out.println("║        Con decoración mexicana            ║");
            System.out.println("╚════════════════════════════════════════════╝\n");
            System.out.println("✅ PDF generado exitosamente:");
            System.out.println("   📄 " + nombreArchivo);
            System.out.println("\n🌺 ¡Que vivan los muertos! ☠💀🌺");
            
        } catch (Exception e) {
            System.err.println("❌ Error al generar el PDF: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void crearFondoCempasuchil(PdfContentByte canvas, Document documento) {
        Rectangle pageSize = documento.getPageSize();
        canvas.saveState();
        
        // Fondo color papel amate
        canvas.setColorFill(new BaseColor(255, 248, 220));
        canvas.rectangle(0, 0, pageSize.getWidth(), pageSize.getHeight());
        canvas.fill();
        
        // Flores de cempasúchil decorativas (pétalos naranjas)
        Random rand = new Random(54321);
        canvas.setColorFill(new BaseColor(255, 165, 0, 50)); // Naranja transparente
        
        for (int i = 0; i < 30; i++) {
            float x = rand.nextFloat() * pageSize.getWidth();
            float y = rand.nextFloat() * pageSize.getHeight();
            float radio = 15 + rand.nextFloat() * 25;
            
            // Dibujar pétalos (círculos formando flor)
            for (int j = 0; j < 8; j++) {
                double angulo = (2 * Math.PI / 8) * j;
                float px = x + (float)(Math.cos(angulo) * radio);
                float py = y + (float)(Math.sin(angulo) * radio);
                canvas.circle(px, py, radio * 0.6f);
                canvas.fill();
            }
            
            // Centro de la flor
            canvas.setColorFill(new BaseColor(255, 215, 0, 60));
            canvas.circle(x, y, radio * 0.5f);
            canvas.fill();
            canvas.setColorFill(new BaseColor(255, 165, 0, 50));
        }
        
        canvas.restoreState();
    }
    
    private static void dibujarPapelPicado(PdfContentByte canvas, Document documento) {
        Rectangle pageSize = documento.getPageSize();
        canvas.saveState();
        
        float y = pageSize.getHeight() - 40;
        float anchoTriangulo = 30;
        float altoTriangulo = 40;
        
        // Colores del papel picado
        BaseColor[] colores = {
            new BaseColor(255, 0, 127),    // Rosa mexicano
            new BaseColor(255, 193, 7),    // Amarillo
            new BaseColor(0, 188, 212),    // Azul
            new BaseColor(255, 152, 0),    // Naranja
            new BaseColor(156, 39, 176),   // Morado
            new BaseColor(76, 175, 80)     // Verde
        };
        
        int colorIndex = 0;
        for (float x = 0; x < pageSize.getWidth(); x += anchoTriangulo) {
            canvas.setColorFill(colores[colorIndex % colores.length]);
            
            // Triángulo hacia abajo
            canvas.moveTo(x, y);
            canvas.lineTo(x + anchoTriangulo, y);
            canvas.lineTo(x + anchoTriangulo / 2, y - altoTriangulo);
            canvas.closePathFillStroke();
            
            // Círculos decorativos en el papel picado
            canvas.setColorFill(colores[(colorIndex + 1) % colores.length]);
            canvas.circle(x + anchoTriangulo / 2, y - 10, 3);
            canvas.fill();
            canvas.circle(x + anchoTriangulo / 2, y - 20, 3);
            canvas.fill();
            
            colorIndex++;
        }
        
        canvas.restoreState();
    }
    
    private static void crearMarcoMexicano(PdfContentByte canvas, Document documento) {
        Rectangle pageSize = documento.getPageSize();
        canvas.saveState();
        
        // Marco exterior grueso (morado mexicano)
        canvas.setColorStroke(new BaseColor(139, 0, 139));
        canvas.setLineWidth(10);
        canvas.rectangle(15, 15, pageSize.getWidth() - 30, pageSize.getHeight() - 30);
        canvas.stroke();
        
        // Marco medio (naranja cempasúchil)
        canvas.setColorStroke(new BaseColor(255, 140, 0));
        canvas.setLineWidth(6);
        canvas.rectangle(22, 22, pageSize.getWidth() - 44, pageSize.getHeight() - 44);
        canvas.stroke();
        
        // Marco interior (rosa mexicano)
        canvas.setColorStroke(new BaseColor(255, 0, 127));
        canvas.setLineWidth(3);
        canvas.rectangle(28, 28, pageSize.getWidth() - 56, pageSize.getHeight() - 56);
        canvas.stroke();
        
        canvas.restoreState();
    }
    
    private static void dibujarCalaveritasEsquinas(PdfContentByte canvas, Document documento) {
        Rectangle pageSize = documento.getPageSize();
        canvas.saveState();
        
        float margen = 40;
        float tamañoCabeza = 25;
        
        // Posiciones de las esquinas
        float[][] esquinas = {
            {margen, pageSize.getHeight() - margen},           // Superior izquierda
            {pageSize.getWidth() - margen, pageSize.getHeight() - margen}, // Superior derecha
            {margen, margen},                                   // Inferior izquierda
            {pageSize.getWidth() - margen, margen}             // Inferior derecha
        };
        
        for (float[] pos : esquinas) {
            // Cabeza (círculo blanco)
            canvas.setColorFill(BaseColor.WHITE);
            canvas.setColorStroke(BaseColor.BLACK);
            canvas.setLineWidth(2);
            canvas.circle(pos[0], pos[1], tamañoCabeza);
            canvas.fillStroke();
            
            // Ojos (triángulos negros)
            canvas.setColorFill(BaseColor.BLACK);
            // Ojo izquierdo
            canvas.moveTo(pos[0] - 10, pos[1] + 8);
            canvas.lineTo(pos[0] - 4, pos[1] + 8);
            canvas.lineTo(pos[0] - 7, pos[1] + 2);
            canvas.closePathFillStroke();
            
            // Ojo derecho
            canvas.moveTo(pos[0] + 4, pos[1] + 8);
            canvas.lineTo(pos[0] + 10, pos[1] + 8);
            canvas.lineTo(pos[0] + 7, pos[1] + 2);
            canvas.closePathFillStroke();
            
            // Nariz (triángulo invertido)
            canvas.moveTo(pos[0] - 3, pos[1]);
            canvas.lineTo(pos[0] + 3, pos[1]);
            canvas.lineTo(pos[0], pos[1] - 5);
            canvas.closePathFillStroke();
            
            // Sonrisa (línea curva)
            canvas.setLineWidth(2);
            canvas.arc(pos[0] - 12, pos[1] - 18, pos[0] + 12, pos[1] - 8, 0, -180);
            canvas.stroke();
            
            // Dientes
            for (int i = 0; i < 5; i++) {
                float dx = pos[0] - 10 + (i * 5);
                canvas.moveTo(dx, pos[1] - 8);
                canvas.lineTo(dx, pos[1] - 12);
                canvas.stroke();
            }
            
            // Decoración floral en la cabeza (círculo naranja)
            canvas.setColorFill(new BaseColor(255, 140, 0));
            canvas.circle(pos[0] + 15, pos[1] + 15, 8);
            canvas.fill();
            canvas.setColorFill(new BaseColor(255, 215, 0));
            canvas.circle(pos[0] + 15, pos[1] + 15, 4);
            canvas.fill();
        }
        
        canvas.restoreState();
    }
}