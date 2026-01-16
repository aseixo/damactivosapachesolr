package edu.dam.dual.coredam.util;

import org.apache.tika.Tika;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.exception.TikaException;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.sax.BodyContentHandler;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;


import java.io.*;
import java.util.Arrays;

public class TikaApp {

    public static void main(String[] args) {

        File file = new File("galegousc.docx");
        InputStream stream = null;
        try {
            stream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        //Tika tika = new Tika();
        AutoDetectParser parser = new AutoDetectParser();
        Metadata metaData = new Metadata();
        ContentHandler handler = new BodyContentHandler(-1);
        try {
            parser.parse(stream, handler, metaData, new ParseContext());
            String texto = handler.toString();
            String [] metadatos = metaData.names();
            for (String metadato: metadatos){
                String valor = metaData.get(metadato);
                System.out.println(metadato + " : " + valor);
            }
            System.out.println(texto);

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SAXException e) {
            throw new RuntimeException(e);
        } catch (TikaException e) {
            throw new RuntimeException(e);
        }
    }
}
