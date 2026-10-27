package org.sebsy.compta.app;

import jakarta.persistence.EntityManagerFactory;
import org.sebsy.compta.domain.Article;
import org.sebsy.compta.domain.Bon;
import org.sebsy.compta.domain.Statut;
import org.sebsy.compta.infra.Jpa;
import tools.jackson.databind.BeanProperty;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class EssaiMapping {

    static void main(String[] args) {

        EntityManagerFactory emf = Jpa.factory();

        Jpa.getStatistics().setStatisticsEnabled(true);
        Jpa.getStatistics().clear();

        Article listArticle = emf.callInTransaction(em -> {
            return em.find(Article.class, 1L);
        });

        long count = Jpa.getStatistics().getPrepareStatementCount();
        Jpa.getStatistics().clear();
        System.out.println("Nombre pour Query: " + count);
    }
}
