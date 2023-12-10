package com.cricketverse.news.service;

import com.cricketverse.common.exception.ResourceNotFoundException;
import com.cricketverse.news.dto.*;
import com.cricketverse.news.model.Article;
import com.cricketverse.news.model.Comment;
import com.cricketverse.news.repository.ArticleRepository;
import com.cricketverse.news.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final ArticleRepository articleRepository;
    private final CommentRepository commentRepository;

    public Page<ArticleDto> getPublishedArticles(Pageable pageable) {
        return articleRepository.findByStatusOrderByPublishedAtDesc(Article.ArticleStatus.PUBLISHED, pageable)
                .map(this::mapToDto);
    }

    public ArticleDto getArticleBySlug(String slug) {
        Article article = articleRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Article", "slug", slug));
        article.setViewCount(article.getViewCount() + 1);
        articleRepository.save(article);
        return mapToDto(article);
    }

    public Page<ArticleDto> getArticlesByCategory(String category, Pageable pageable) {
        Article.ArticleCategory cat = Article.ArticleCategory.valueOf(category.toUpperCase());
        return articleRepository.findByCategoryAndStatusOrderByPublishedAtDesc(cat, Article.ArticleStatus.PUBLISHED, pageable)
                .map(this::mapToDto);
    }

    public List<ArticleDto> getFeaturedArticles() {
        return articleRepository.findByFeaturedTrueAndStatusOrderByPublishedAtDesc(Article.ArticleStatus.PUBLISHED)
                .stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public Page<ArticleDto> searchArticles(String query, Pageable pageable) {
        return articleRepository.searchArticles(query, pageable).map(this::mapToDto);
    }

    public Page<ArticleDto> getArticlesByTeam(String teamId, Pageable pageable) {
        return articleRepository.findByTeamId(teamId, pageable).map(this::mapToDto);
    }

    public Page<ArticleDto> getArticlesByPlayer(String playerId, Pageable pageable) {
        return articleRepository.findByPlayerId(playerId, pageable).map(this::mapToDto);
    }

    @Transactional
    public ArticleDto createArticle(String authorId, String authorName, CreateArticleRequest request) {
        String slug = request.getTitle().toLowerCase().replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
        Article article = Article.builder()
                .title(request.getTitle()).slug(slug + "-" + System.currentTimeMillis())
                .content(request.getContent()).summary(request.getSummary())
                .coverImageUrl(request.getCoverImageUrl())
                .authorId(authorId).authorName(authorName)
                .category(Article.ArticleCategory.valueOf(request.getCategory().toUpperCase()))
                .status(request.isPublishImmediately() ? Article.ArticleStatus.PUBLISHED : Article.ArticleStatus.DRAFT)
                .tags(request.getTags())
                .relatedTeamIds(request.getRelatedTeamIds())
                .relatedPlayerIds(request.getRelatedPlayerIds())
                .featured(request.isFeatured())
                .publishedAt(request.isPublishImmediately() ? LocalDateTime.now() : null)
                .build();
        return mapToDto(articleRepository.save(article));
    }

    @Transactional
    public CommentDto addComment(String articleId, String userId, String userName, String content) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new ResourceNotFoundException("Article", "id", articleId));
        Comment comment = Comment.builder()
                .article(article).userId(userId).userName(userName).content(content).build();
        article.setCommentCount(article.getCommentCount() + 1);
        articleRepository.save(article);
        return mapCommentToDto(commentRepository.save(comment));
    }

    public Page<CommentDto> getComments(String articleId, Pageable pageable) {
        return commentRepository.findByArticleIdOrderByCreatedAtDesc(articleId, pageable)
                .map(this::mapCommentToDto);
    }

    private ArticleDto mapToDto(Article a) {
        return ArticleDto.builder()
                .id(a.getId()).title(a.getTitle()).slug(a.getSlug()).content(a.getContent())
                .summary(a.getSummary()).coverImageUrl(a.getCoverImageUrl())
                .authorId(a.getAuthorId()).authorName(a.getAuthorName())
                .category(a.getCategory().name()).status(a.getStatus().name())
                .tags(a.getTags()).relatedTeamIds(a.getRelatedTeamIds())
                .relatedPlayerIds(a.getRelatedPlayerIds())
                .viewCount(a.getViewCount()).likeCount(a.getLikeCount())
                .commentCount(a.getCommentCount()).featured(a.isFeatured())
                .publishedAt(a.getPublishedAt()).build();
    }

    private CommentDto mapCommentToDto(Comment c) {
        return CommentDto.builder()
                .id(c.getId()).articleId(c.getArticle().getId())
                .userId(c.getUserId()).userName(c.getUserName())
                .content(c.getContent()).likeCount(c.getLikeCount())
                .parentCommentId(c.getParentCommentId()).createdAt(c.getCreatedAt()).build();
    }
}
