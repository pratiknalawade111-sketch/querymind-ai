package com.similarity.demo.controller;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class SimilarityController {

    private final VectorStore vectorStore;
    private final ChatClient chatClient;

    public SimilarityController(VectorStore vectorStore,ChatClient.Builder builder) {
        this.vectorStore = vectorStore;
        this.chatClient=builder.build();
    }

    // private final EmbeddingModel embeddingModel;

    // public SimilarityController(EmbeddingModel embeddingModel) {
    //     this.embeddingModel = embeddingModel;
    // }

    // public record SimilarityRequest(String text1, String text2) {}

    // @PostMapping("/similarity")
    // public double getSimilarity(@RequestBody SimilarityRequest request) {
    //     float[] embedding1 = embeddingModel.embed(request.text1());
    //     float[] embedding2 = embeddingModel.embed(request.text2());

    //     double dotProduct = 0;
    //     double norm1 = 0;
    //     double norm2 = 0;

    //     for (int i = 0; i < embedding1.length; i++) {
    //         dotProduct += embedding1[i] * embedding2[i];
    //         norm1 += Math.pow(embedding1[i], 2);
    //         norm2 += Math.pow(embedding2[i], 2);
    //     }

    //     return dotProduct * 100 / (Math.sqrt(norm1) * Math.sqrt(norm2));
    // }

   

    // @GetMapping("/getsimilarity")
    // public String similarity(@RequestParam String text1,
    //                          @RequestParam String text2) {

    //     float[] v1 = embeddingModel.embed(text1);
    //     float[] v2 = embeddingModel.embed(text2);

    //     double score = cosineSimilarity(v1, v2);

    //     return "Similarity Score: " + score;
    // }

    // private double cosineSimilarity(float[] v1, float[] v2) {
    //     double dot = 0, norm1 = 0, norm2 = 0;

    //     for (int i = 0; i < v1.length; i++) {
    //         dot += v1[i] * v2[i];
    //         norm1 += v1[i] * v1[i];
    //         norm2 += v2[i] * v2[i];
    //     }
    //     return dot / (Math.sqrt(norm1) * Math.sqrt(norm2));
    // }

    @GetMapping("/search")
    public List<String> search(@RequestParam String query) {

        List<Document> results = vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(query)
                        .topK(3)
                        .build()
        );

        return results.stream()
                .map(Document::getText)
                .toList();
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String question){

        List<Document>docs=vectorStore.similaritySearch(SearchRequest.builder()
        .query(question)
        .topK(2)
        .build());


        String context=docs.stream()
            .map(Document::getText)
            .collect(java.util.stream.Collectors.joining("\n\n"));

            return chatClient.prompt()
                .user("""
                    Answer using only product data:
                    %s

                    Question: %s
                    """.formatted(context, question))
                    .call()
                    .content();

    }

}