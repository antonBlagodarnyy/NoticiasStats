package com.SinAnimoDeLucro.NoticiasScraper.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class ArticleCountryId implements Serializable {

    @Column(name = "article_id")
    private Integer articleId;

    @Column(name = "country_id")
    private Integer countryId;
}