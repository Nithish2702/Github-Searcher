package com.example.githubsearcher.client;

import com.example.githubsearcher.dto.GithubSearchResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class GithubClient {

    private final RestTemplate restTemplate;

    @Value("${github.api.url}")
    private String apiUrl;

    public GithubClient() {
        this.restTemplate = new RestTemplate();
    }

    public GithubSearchResponse searchRepositories(String query, String language, String sort) {
        String q = query;
        if (language != null && !language.isEmpty()) {
            q += "+language:" + language;
        }

        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(apiUrl)
                .queryParam("q", q)
                .queryParam("sort", sort);

        return restTemplate.getForObject(builder.toUriString(), GithubSearchResponse.class);
    }
}
