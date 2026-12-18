package com.SinAnimoDeLucro.NoticiasScraper.Repositories;

import com.SinAnimoDeLucro.NoticiasScraper.Entities.ArticleCountry;
import com.SinAnimoDeLucro.NoticiasScraper.Entities.ArticleCountryId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleCountryRepository extends JpaRepository<ArticleCountry, ArticleCountryId> {
}
