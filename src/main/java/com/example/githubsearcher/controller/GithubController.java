package com.example.githubsearcher.controller;

import com.example.githubsearcher.dto.SearchRequest;
import com.example.githubsearcher.model.GithubRepository;
import com.example.githubsearcher.service.GithubService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/github")
public class GithubController {

    private final GithubService githubService;

    @Autowired
    public GithubController(GithubService githubService) {
        this.githubService = githubService;
    }

    @PostMapping("/search")
    public ResponseEntity<Map<String, Object>> searchRepositories(@RequestBody SearchRequest request) {
        List<GithubRepository> repos = githubService.searchAndSaveRepositories(
                request.getQuery(), request.getLanguage(), request.getSort());
        
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Repositories fetched and saved successfully");
        response.put("repositories", repos);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/repositories")
    public ResponseEntity<Map<String, Object>> getStoredRepositories(
            @RequestParam(required = false) String language,
            @RequestParam(required = false) Integer minStars,
            @RequestParam(required = false, defaultValue = "stars") String sort) {
        
        List<GithubRepository> repos = githubService.getStoredRepositories(language, minStars, sort);
        
        Map<String, Object> response = new HashMap<>();
        response.put("repositories", repos);
        
        return ResponseEntity.ok(response);
    }
}
