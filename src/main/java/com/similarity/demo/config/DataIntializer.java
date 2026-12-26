package com.similarity.demo.config;
import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class DataIntializer {

    @Autowired
    private VectorStore vectorStore;

    // @PostConstruct
    // public void initData() {
    //     TextReader reader = new TextReader(new ClassPathResource("product_details.txt"));

    //     TokenTextSplitter splitter = new TokenTextSplitter();
    //     List<Document> documents = splitter.split(reader.get());
    //     vectorStore.add(documents);
    //     System.out.println("Stored documents: " + documents.size());
    // }

    @PostConstruct
public void initData() throws Exception {
    // 1. Products txt madhun
    String text = new String(
        new ClassPathResource("product_details.txt")
            .getInputStream().readAllBytes()
    );

    List<Document> productDocs = java.util.Arrays.stream(text.split("(\\R){2,}"))
            .map(String::trim)
            .filter(s -> !s.isEmpty())
            .map(Document::new)
            .toList();

    //vectorStore.add(productDocs);
    System.out.println("Products stored: " + productDocs.size());

    // 2. Resume PDF madhun
    PagePdfDocumentReader reader = new PagePdfDocumentReader("classpath:resume.pdf");
    TokenTextSplitter splitter = new TokenTextSplitter();
    List<Document> pdfDocs = splitter.split(reader.get());

    //vectorStore.add(pdfDocs);
    System.out.println("Resume stored: " + pdfDocs.size());
}
}
