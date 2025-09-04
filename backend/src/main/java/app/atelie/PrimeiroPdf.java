package app.atelie;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.openpdf.text.Document;
import org.openpdf.text.DocumentException;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfWriter;

public class PrimeiroPdf {
    
    public PrimeiroPdf( String fraseAImprimir) //"Método Construtor"
    {
        Document documentPDF = new Document(); //Criando documento

        try {
            PdfWriter.getInstance(documentPDF, new FileOutputStream("Relatoriol.pdf")); //*

            documentPDF.open(); //Abrindo o pdf

            Paragraph paragrafoTeste = new Paragraph(fraseAImprimir); //Criando o parágrafo

            documentPDF.add(paragrafoTeste);

        } catch (DocumentException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        documentPDF.close();
        
    }
}
