package com.SinAnimoDeLucro.NoticiasApi.Repositories;

import com.SinAnimoDeLucro.NoticiasApi.Entities.ArticleCountry;
import com.SinAnimoDeLucro.NoticiasApi.Entities.ArticleCountryId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ArticleCountryRepository extends JpaRepository<ArticleCountry, ArticleCountryId> {

    List<ArticleCountry> findByArticle_PublishedAtBetween(LocalDate start, LocalDate end);

}
