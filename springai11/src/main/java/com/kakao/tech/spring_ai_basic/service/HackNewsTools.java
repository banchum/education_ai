package com.kakao.tech.spring_ai_basic.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
// 전 세계의 개발자, 창업가, 기술 애호가들이 모여 컴퓨터 과학, 스타트업, 그리고 다양한 지적 주제에 대해 토론을 나누는 커뮤니티
public class HackNewsTools {
    private final RestTemplate restTemplate = new RestTemplate();

    @Tool
    public Response apply(Request request) {
        String query = request.query();

        List<String> articles = fetchNewsArticles(query);
        String summary = summarizeArticles(articles);

        return new Response(summary);
    }

    private List<String> fetchNewsArticles(String query) {
        System.out.println("Fetching news articles for query: " + query);
        String url = "https://hn.algolia.com/api/v1/search?query={query}&tags=story";
        Map<String, Object> response = restTemplate.getForObject(url, Map.class, query);

        List<String> articles = new ArrayList<>();

        List<Map<String, Object>> hits = (List<Map<String, Object>>) response.get("hits");

        if (hits != null) {
            for (Map<String, Object> hit : hits) {
                String title = (String) hit.get("title");
                String articleUrl = (String) hit.get("url");
                articles.add(title + "\n" + (articleUrl != null ? articleUrl : ""));
            }
        }

        return articles;
    }

    private String summarizeArticles(List<String> articles) {
        if (articles.isEmpty()) {
            return "해당 주제에 대한 기사를 찾을 수 없습니다.";
        }

        StringBuilder content = new StringBuilder("다음은 요청하신 주제에 대한 최신 뉴스입니다:\n");
        for (String article : articles) {
            content.append("- ").append(article).append("\n");
        }
        return content.toString();
    }

    public record Request(String query, Integer limit) {}
    public record Response(String summary) {}
}
