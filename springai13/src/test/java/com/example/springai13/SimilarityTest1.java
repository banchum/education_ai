package com.example.springai13;

import java.util.Arrays;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class SimilarityTest1 {
    public static void main(String[] args) {
        cosineSimilarity(new float[]{1,2,3}, new float[]{1,2,3});
        cosineSimilarity(new float[]{1,2,3}, new float[]{2,3,4});
        cosineSimilarity(new float[]{1,2,3}, new float[]{3,2,1});
        cosineSimilarity(new float[]{1,2,3}, new float[]{40,60,10});
    }
    public static void cosineSimilarity(float[] a, float b[]) {
        float dot = 0.0f, normA = 0.0f, normB = 0.0f;
        for (int i = 0; i < a.length; i++) {
            dot += a[i] * b[i];
            normA += a[i] * a[i];
            normB += b[i] * b[i];
        }
        float cosineSimilarity = (float)(dot / (Math.sqrt(normA) * Math.sqrt(normB)));
        float cosineDistance = 1 - cosineSimilarity;
        System.out.print("값1 : ");
        DoubleStream doubleStream = IntStream.range(0, a.length).mapToDouble(i -> a[i]);
        doubleStream.forEach(e -> System.out.print(e + " "));
        System.out.print("\n값2 :");
        doubleStream = IntStream.range(0, b.length).mapToDouble(i -> b[i]);
        doubleStream.forEach(e -> System.out.print(e + " "));
        System.out.println("\nCosine 유사도: " + cosineSimilarity);
        System.out.println("Cosine 거리: " + cosineDistance);
    }
}
