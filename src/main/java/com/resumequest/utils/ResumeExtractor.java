package com.resumequest.utils;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.ParagraphPdfDocumentReader;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;

import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

public class ResumeExtractor {

    public static String extractText(MultipartFile file) {
        try (InputStream is = file.getInputStream()) {
            String filename = file.getOriginalFilename().toLowerCase();

            if (filename.endsWith(".pdf")) {
                Resource resource = new InputStreamResource(is);
                ParagraphPdfDocumentReader reader = new ParagraphPdfDocumentReader(resource);
                List<Document> docs = reader.get();

                // Convert each Document to String via getText() or toString()
                return docs.stream()
                           .map(doc -> {
                               try {
                                   return doc.getText();      // if getText() exists
                               } catch (NoSuchMethodError e) {
                                   return doc.toString();     // fallback
                               }
                           })
                           .collect(Collectors.joining("\n\n"));

            } else if (filename.endsWith(".docx")) {
                XWPFDocument docx = new XWPFDocument(is);
                StringBuilder sb = new StringBuilder();
                for (XWPFParagraph p : docx.getParagraphs()) {
                    sb.append(p.getText()).append("\n");
                }
                docx.close();
                return sb.toString();
            } else {
                throw new IllegalArgumentException("Unsupported file type: " + filename);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to extract text: " + e.getMessage(), e);
        }
    }
}
