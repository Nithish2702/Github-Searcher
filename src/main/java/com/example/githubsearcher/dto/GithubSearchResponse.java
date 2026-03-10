package com.example.githubsearcher.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

public class GithubSearchResponse {
    private List<GithubItem> items;

    public GithubSearchResponse() {
    }

    public GithubSearchResponse(List<GithubItem> items) {
        this.items = items;
    }

    public List<GithubItem> getItems() {
        return items;
    }

    public void setItems(List<GithubItem> items) {
        this.items = items;
    }

    public static class GithubItem {
        private Long id;
        private String name;
        private String description;
        private Owner owner;
        private String language;
        @JsonProperty("stargazers_count")
        private Integer stars;
        @JsonProperty("forks_count")
        private Integer forks;
        @JsonProperty("updated_at")
        private LocalDateTime lastUpdated;

        public GithubItem() {
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public Owner getOwner() {
            return owner;
        }

        public void setOwner(Owner owner) {
            this.owner = owner;
        }

        public String getLanguage() {
            return language;
        }

        public void setLanguage(String language) {
            this.language = language;
        }

        public Integer getStars() {
            return stars;
        }

        public void setStars(Integer stars) {
            this.stars = stars;
        }

        public Integer getForks() {
            return forks;
        }

        public void setForks(Integer forks) {
            this.forks = forks;
        }

        public LocalDateTime getLastUpdated() {
            return lastUpdated;
        }

        public void setLastUpdated(LocalDateTime lastUpdated) {
            this.lastUpdated = lastUpdated;
        }
    }

    public static class Owner {
        private String login;

        public Owner() {
        }

        public Owner(String login) {
            this.login = login;
        }

        public String getLogin() {
            return login;
        }

        public void setLogin(String login) {
            this.login = login;
        }
    }
}
