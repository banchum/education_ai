package com.example.springai13;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.springai13.service.EmbeddingService;
import org.junit.jupiter.api.Test;
import org.springframework.ai.embedding.EmbeddingResponseMetadata;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.ai.embedding.EmbeddingResponse;

import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

@SpringBootTest
public class EmbeddingServiceTest1 {

    @Autowired
    private EmbeddingService embeddingService;

    @Test
    public void testEmbedText() {
        String testText = "I like apple.";
        EmbeddingResponse response = embeddingService.embedText(testText);
        EmbeddingResponseMetadata md = response.getMetadata();
        System.out.println("사용된 Embedding 모델 : " + md.getModel());
        float[] result = response.getResult().getOutput();
        System.out.println("Embedding Vector 차원수: "+result.length);
        DoubleStream doubleStream = IntStream.range(0, result.length).mapToDouble(i -> result[i]);
        doubleStream.forEach(System.out :: println);
    }
}
