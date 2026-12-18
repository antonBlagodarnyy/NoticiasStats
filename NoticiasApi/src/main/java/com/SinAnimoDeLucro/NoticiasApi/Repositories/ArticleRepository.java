package com.SinAnimoDeLucro.NoticiasApi.Repositories;


import com.SinAnimoDeLucro.NoticiasApi.Entities.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;


public interface ArticleRepository extends JpaRepository<Article, Integer> {

    Page<Article> findByPublishedAtBetweenAndNewspaper_Id(
            LocalDate start,
            LocalDate end,
            Integer newspaperId,
            Pageable pageable
    );
    Page<Article> findByPublishedAtBetweenAndNewspaper_IdAndHeadlineContainingIgnoreCase(
            LocalDate start,
            LocalDate end,
            Integer newspaperId,
            String keyword,
            Pageable pageable
    );


    long countByPublishedAtBetween(LocalDate start, LocalDate end);

    @Query("""
    SELECT a.newspaper.name, COUNT(a)
    FROM Article a
    WHERE a.publishedAt BETWEEN :start AND :end
    GROUP BY a.newspaper.id, a.newspaper.name
    ORDER BY COUNT(a) DESC
""")
    List<Object[]> countArticlesByNewspaper(
            @Param("start") LocalDate start,
            @Param("end") LocalDate end
    );

}
