package com.cricketverse.news.controller;

import com.cricketverse.common.dto.ApiResponse;
import com.cricketverse.news.dto.*;
import com.cricketverse.news.service.NewsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @GetMapping("/public")
    public ResponseEntity<ApiResponse<?>> getArticles(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getPublishedArticles(PageRequest.of(page, size))));
    }

    @GetMapping("/public/{slug}")
    public ResponseEntity<ApiResponse<ArticleDto>> getArticle(@PathVariable String slug) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getArticleBySlug(slug)));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<?>> getByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getArticlesByCategory(category, PageRequest.of(page, size))));
    }

    @GetMapping("/featured")
    public ResponseEntity<ApiResponse<List<ArticleDto>>> getFeatured() {
        return ResponseEntity.ok(ApiResponse.success(newsService.getFeaturedArticles()));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<?>> search(
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(newsService.searchArticles(q, PageRequest.of(page, size))));
    }

    @GetMapping("/team/{teamId}")
    public ResponseEntity<ApiResponse<?>> getByTeam(
            @PathVariable String teamId,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getArticlesByTeam(teamId, PageRequest.of(page, size))));
    }

    @GetMapping("/player/{playerId}")
    public ResponseEntity<ApiResponse<?>> getByPlayer(
            @PathVariable String playerId,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getArticlesByPlayer(playerId, PageRequest.of(page, size))));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ArticleDto>> createArticle(
            @RequestHeader("X-User-Id") String userId,
            @Valid @RequestBody CreateArticleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Article created", newsService.createArticle(userId, "Author", request)));
    }

    @PostMapping("/{articleId}/comments")
    public ResponseEntity<ApiResponse<CommentDto>> addComment(
            @PathVariable String articleId,
            @RequestHeader("X-User-Id") String userId,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(newsService.addComment(articleId, userId, body.get("userName"), body.get("content"))));
    }

    @GetMapping("/{articleId}/comments")
    public ResponseEntity<ApiResponse<?>> getComments(
            @PathVariable String articleId,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getComments(articleId, PageRequest.of(page, size))));
    }
}
