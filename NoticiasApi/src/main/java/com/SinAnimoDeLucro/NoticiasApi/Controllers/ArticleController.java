package com.SinAnimoDeLucro.NoticiasApi.Controllers;

import com.SinAnimoDeLucro.NoticiasApi.Dto.ArticleCountByNewspaperDTO;
import com.SinAnimoDeLucro.NoticiasApi.Dto.ArticleCountDTO;
import com.SinAnimoDeLucro.NoticiasApi.Dto.ArticleCountryDTO;
import com.SinAnimoDeLucro.NoticiasApi.Dto.PaginatedArticles;
import com.SinAnimoDeLucro.NoticiasApi.Services.ArticleServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.List;

@Controller
@RequestMapping(path = "/api/articles")
@RestController
public class ArticleController {
    @Autowired
    private ArticleServiceImpl articleService;


    @GetMapping("/filter")
    public PaginatedArticles getArticlesByDateRange(
            @RequestParam String start,
            @RequestParam String end,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam Integer newspaperId,
            @RequestParam(required = false) String keyword
    ) {
        return articleService.getArticlesInRange(
                LocalDate.parse(start),
                LocalDate.parse(end),
                page,
                size,
                newspaperId, keyword
        );
    }


    @GetMapping("/count")
    public ResponseEntity<ArticleCountDTO> getCountArticles(
            @RequestParam String start,
            @RequestParam String end) {
        return ResponseEntity.ok(articleService.countArticles(
                LocalDate.parse(start),
                LocalDate.parse(end)));
    }

    @GetMapping("/countries-frequency")
    public ResponseEntity<List<ArticleCountryDTO>> getCountriesFrequency(
            @RequestParam String start,
            @RequestParam String end) {
        return ResponseEntity.ok(articleService.countCountryOccurrences(
                LocalDate.parse(start),
                LocalDate.parse(end)));
    }

    @GetMapping("/countByNewspaper")
    public ResponseEntity<List<ArticleCountByNewspaperDTO>> getCountArticlesByNewspaper(
            @RequestParam String start,
            @RequestParam String end) {
        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);

        return ResponseEntity.ok(
                articleService.countArticlesByNewspaper(startDate, endDate)
        );
    }
}
