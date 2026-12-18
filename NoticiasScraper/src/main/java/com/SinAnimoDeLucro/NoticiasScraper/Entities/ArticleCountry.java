package com.SinAnimoDeLucro.NoticiasScraper.Entities;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "article_country",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"article_id", "country_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArticleCountry {

    @EmbeddedId
    private ArticleCountryId id = new ArticleCountryId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("articleId")
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("countryId")
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    @Column(nullable = false)
    private Integer mentions;
}