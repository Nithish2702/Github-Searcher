package com.example.githubsearcher.service;

import com.example.githubsearcher.client.GithubClient;
import com.example.githubsearcher.dto.GithubSearchResponse;
import com.example.githubsearcher.model.GithubRepository;
import com.example.githubsearcher.repository.GithubRepositoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class GithubServiceTest {

    @Mock
    private GithubClient githubClient;

    @Mock
    private GithubRepositoryRepository repository;

    @InjectMocks
    private GithubService githubService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void searchAndSaveRepositories_success() {
        GithubSearchResponse response = new GithubSearchResponse();
        List<GithubSearchResponse.GithubItem> items = new ArrayList<>();
        GithubSearchResponse.GithubItem item = new GithubSearchResponse.GithubItem();
        item.setId(123L);
        item.setName("test-repo");
        items.add(item);
        response.setItems(items);

        when(githubClient.searchRepositories(any(), any(), any())).thenReturn(response);
        when(repository.saveAll(any())).thenReturn(List.of(new GithubRepository()));

        List<GithubRepository> result = githubService.searchAndSaveRepositories("test", "Java", "stars");

        assertNotNull(result);
        verify(githubClient).searchRepositories("test", "Java", "stars");
        verify(repository).saveAll(any());
    }

    @Test
    void getStoredRepositories_success() {
        when(repository.findWithFilters(any(), any())).thenReturn(new ArrayList<>());

        List<GithubRepository> result = githubService.getStoredRepositories("Java", 100, "stars");

        assertNotNull(result);
        verify(repository).findWithFilters("Java", 100);
    }
}
