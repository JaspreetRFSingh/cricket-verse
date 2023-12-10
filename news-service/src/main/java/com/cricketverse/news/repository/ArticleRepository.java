package com.cricketverse.news.repository;

import com.cricketverse.news.model.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArticleRepository extends JpaRepository<Article, String> {
    Optional<Article> findBySlug(String slug);
    Page<Article> findByStatusOrderByPublishedAtDesc(Article.ArticleStatus status, Pageable pageable);
    Page<Article> findByCategoryAndStatusOrderByPublishedAtDesc(
            Article.ArticleCategory category, Article.ArticleStatus status, Pageable pageable);
    List<Article> findByFeaturedTrueAndStatusOrderByPublishedAtDesc(Article.ArticleStatus status);

    @Query("SELECT a FROM Article a WHERE a.status = 'PUBLISHED' AND " +
           "(LOWER(a.title) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(a.summary) LIKE LOWER(CONCAT('%', :q, '%')))")
    Page<Article> searchArticles(String q, Pageable pageable);

    @Query("SELECT a FROM Article a JOIN a.relatedTeamIds t WHERE t = :teamId AND a.status = 'PUBLISHED' ORDER BY a.publishedAt DESC")
    Page<Article> findByTeamId(String teamId, Pageable pageable);

    @Query("SELECT a FROM Article a JOIN a.relatedPlayerIds p WHERE p = :playerId AND a.status = 'PUBLISHED' ORDER BY a.publishedAt DESC")
    Page<Article> findByPlayerId(String playerId, Pageable pageable);
}
