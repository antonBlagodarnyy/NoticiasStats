package com.SinAnimoDeLucro.NoticiasScraper.Steps.ScrapeArticlesStep;

import com.SinAnimoDeLucro.NoticiasScraper.Entities.Article;
import com.SinAnimoDeLucro.NoticiasScraper.Entities.ArticleCountry;
import com.SinAnimoDeLucro.NoticiasScraper.Model.ArticleProcessingResult;
import com.SinAnimoDeLucro.NoticiasScraper.Repositories.ArticleCountryRepository;
import com.SinAnimoDeLucro.NoticiasScraper.Services.Implementacion.ArticleServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Component
@StepScope
@Slf4j
public class ArticleWriter implements ItemWriter<List<ArticleProcessingResult>> {
    @Autowired
    private ArticleServiceImpl articleService;

    @Autowired
    private ArticleCountryRepository articleCountryRepository;

    @Override
    public void write(Chunk<? extends List<ArticleProcessingResult>> chunk) throws Exception {
        log.info(" -----> [ArticleWriter] -> Guardando las noticias en la base de datos.. <-----");
        for (List<ArticleProcessingResult> res : chunk) {
            articleService.saveAll(res.stream().map(ArticleProcessingResult::getArticle).toList());


            List<ArticleCountry> mentions = res.stream()
                    .flatMap(r -> r.getCountryMentions().entrySet().stream()
                            .map(entry -> {
                                log.info(entry.getKey().getName());
                                        ArticleCountry articleCountry = new ArticleCountry();
                                        articleCountry.setArticle(r.getArticle());
                                        articleCountry.setCountry(entry.getKey());
                                        articleCountry.setMentions(entry.getValue());
                                        return articleCountry;
                                    }
                            )
                    )
                    .toList();

            if (!mentions.isEmpty())
                articleCountryRepository.saveAll(mentions);
        }
        log.info(" -----> [ArticleWriter] -> Proceso Batch finalizado correctamente. <-----");
    }
}
