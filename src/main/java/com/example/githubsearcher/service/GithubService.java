package com.example.githubsearcher.service;

import com.example.githubsearcher.client.GithubClient;
import com.example.githubsearcher.dto.GithubSearchResponse;
import com.example.githubsearcher.model.GithubRepository;
import com.example.githubsearcher.repository.GithubRepositoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GithubService {

    private final GithubClient githubClient;
    private final GithubRepositoryRepository repository;

    @Autowired
    public GithubService(GithubClient githubClient, GithubRepositoryRepository repository) {
        this.githubClient = githubClient;
        this.repository = repository;
    }

    @Transactional
    public List<GithubRepository> searchAndSaveRepositories(String query, String language, String sort) {
        GithubSearchResponse response = githubClient.searchRepositories(query, language, sort);
        
        if (response == null || response.getItems() == null) {
            return List.of();
        }

        List<GithubRepository> githubRepositories = response.getItems().stream()
                .map(item -> GithubRepository.builder()
                        .id(item.getId())
                        .name(item.getName())
                        .description(item.getDescription())
                        .owner(item.getOwner() != null ? item.getOwner().getLogin() : null)
                        .language(item.getLanguage())
                        .stars(item.getStars())
                        .forks(item.getForks())
                        .lastUpdated(item.getLastUpdated())
                        .build())
                .collect(Collectors.toList());

        return repository.saveAll(githubRepositories);
    }

    public List<GithubRepository> getStoredRepositories(String language, Integer minStars, String sort) {
        List<GithubRepository> result = repository.findWithFilters(language, minStars);

        // Sorting logic
        if (sort != null) {
            switch (sort.toLowerCase()) {
                case "forks":
                    result.sort(Comparator.comparing(GithubRepository::getForks).reversed());
                    break;
                case "updated":
                    result.sort(Comparator.comparing(GithubRepository::getLastUpdated).reversed());
                    break;
                case "stars":
                default:
                    result.sort(Comparator.comparing(GithubRepository::getStars).reversed());
                    break;
            }
        } else {
            // Default sort by stars
            result.sort(Comparator.comparing(GithubRepository::getStars).reversed());
        }

        return result;
    }
}
