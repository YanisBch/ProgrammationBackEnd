package org.sebsy.compta.app;

import jakarta.persistence.EntityManagerFactory;
import org.sebsy.compta.domain.Article;
import org.sebsy.compta.infra.Jpa;
import tools.jackson.databind.BeanProperty;

import java.math.BigDecimal;

public class EssaiMapping {

    static void main(String[] args) {

        EntityManagerFactory emf = Jpa.factory();

        Article articleNouveau = new Article("abdbdb", new BigDecimal("120.0"), "true", true, new BigDecimal(0));

        Article article = emf.callInTransaction(em -> {Article a1 = em.find(Article.class, 1L);
            System.out.println("Prix TTC de l'article 1: " + a1.getPrixTtc());
            em.persist(articleNouveau);
            return a1;
        });

    }
}
