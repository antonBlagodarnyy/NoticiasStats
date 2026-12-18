package com.SinAnimoDeLucro.NoticiasApi.Services;

import com.SinAnimoDeLucro.NoticiasApi.Dto.*;
import com.SinAnimoDeLucro.NoticiasApi.Entities.Article;
import com.SinAnimoDeLucro.NoticiasApi.Entities.ArticleCountry;
import com.SinAnimoDeLucro.NoticiasApi.Repositories.ArticleCountryRepository;
import com.SinAnimoDeLucro.NoticiasApi.Repositories.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

@Service
public class ArticleServiceImpl implements IArticleService {
    @Autowired
    private ArticleRepository articleRepository;

    @Autowired
    private ArticleCountryRepository articleCountryRepository;

    public PaginatedArticles getArticlesInRange(
            LocalDate start,
            LocalDate end,
            int page,
            int size,
            Integer newspaperId,
            String keyword
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("publishedAt").descending());

        Page<ArticleDTO> pageResult = keyword != null ?
                articleRepository.findByPublishedAtBetweenAndNewspaper_IdAndHeadlineContainingIgnoreCase(
                        start,
                        end,
                        newspaperId,
                        keyword,
                        pageable
                ).map(this::mapToDTO)
                :
                articleRepository.findByPublishedAtBetweenAndNewspaper_Id(
                                start,
                                end,
                                newspaperId,
                                pageable)
                        .map(this::mapToDTO);

        return new PaginatedArticles(
                pageResult.getContent(),
                pageResult.getNumber(),
                pageResult.getSize(),
                pageResult.getTotalElements(),
                pageResult.getTotalPages()
        );
    }

    private ArticleDTO mapToDTO(Article a) {
        return new ArticleDTO(
                a.getHeadline(),
                new NewspaperDTO(a.getNewspaper().getId(), a.getNewspaper().getName()),
                a.getUrl(),
                a.getCategory(),
                a.getPublishedAt()
        );
    }


    public ArticleCountDTO countArticles(LocalDate startDate, LocalDate endDate) {
        return new ArticleCountDTO(
                articleRepository.countByPublishedAtBetween(startDate, endDate)

        );
    }

    public List<ArticleCountryDTO> countCountryOccurrences(LocalDate startDate, LocalDate endDate) {
        return articleCountryRepository
                .findByArticle_PublishedAtBetween(startDate, endDate)
                .stream()
                .collect(Collectors.groupingBy(
                        ac -> ac.getCountry().getName(), // adjust getter if your Country field is named differently
                        Collectors.summingInt(ac -> ac.getMentions() != null ? ac.getMentions() : 0)
                ))
                .entrySet()
                .stream()
                .map(e -> new ArticleCountryDTO(
                        e.getKey(),
                        e.getValue())
                )
                .toList();

    }

    public List<ArticleCountByNewspaperDTO> countArticlesByNewspaper(LocalDate start, LocalDate end) {
        return articleRepository.countArticlesByNewspaper(start, end)
                .stream().map(o -> new ArticleCountByNewspaperDTO(
                        o[0].toString(), ((Number) o[1]).intValue()))
                .toList();
    }
}
