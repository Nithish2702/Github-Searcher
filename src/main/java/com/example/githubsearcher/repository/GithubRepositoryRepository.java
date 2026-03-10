package com.example.githubsearcher.repository;

import com.example.githubsearcher.model.GithubRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GithubRepositoryRepository extends JpaRepository<GithubRepository, Long> {

    @Query("SELECT r FROM GithubRepository r WHERE " +
           "(:language IS NULL OR r.language = :language) AND " +
           "(:minStars IS NULL OR r.stars >= :minStars)")
    List<GithubRepository> findWithFilters(
            @Param("language") String language,
            @Param("minStars") Integer minStars);
}
