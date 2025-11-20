package com.example.springai13;

import com.example.springai13.service.EmbeddingService;
import org.junit.jupiter.api.Test;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.ai.embedding.EmbeddingResponseMetadata;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

@SpringBootTest
public class EmbeddingServiceTest2 {

    @Autowired
    private EmbeddingService embeddingService;

    @Test
    public void testEmbedText() {
        float[] result1 = embeddingService.embedText("apple").getResult().getOutput();
        float[] result2 = embeddingService.embedText("peach").getResult().getOutput();
        float[] result3 = embeddingService.embedText("car").getResult().getOutput();
        SimilarityTest1.cosineSimilarity(result1, result2);
        SimilarityTest1.cosineSimilarity(result2, result3);
        SimilarityTest1.cosineSimilarity(result1, result1);
    }
}
