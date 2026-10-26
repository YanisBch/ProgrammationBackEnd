package org.sebsy.compta.infra;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.jpa.HibernatePersistenceConfiguration;
import org.hibernate.stat.Statistics;
import org.hibernate.tool.schema.Action;
import org.sebsy.compta.domain.Article;
import org.sebsy.compta.domain.Fournisseur;

public class Jpa {

    private static EntityManagerFactory emf;

    public static EntityManagerFactory factory() {
        if (emf == null) {
            emf = new HibernatePersistenceConfiguration("compta")
                    .managedClasses(Fournisseur.class, Article.class)
                    .jdbcUrl(Env.required("DB_URL"))
                    .jdbcCredentials(Env.required("DB_USER"), Env.required("DB_PASSWORD"))
                    .jdbcPoolSize(10)
                    .schemaToolingAction(Action.VALIDATE)
                    .property("hibernate.generate_statistics", true)
                    .createEntityManagerFactory();
        }
        return emf;
    }

    public static Statistics getStatistics() {
        return factory().unwrap(SessionFactory.class).getStatistics();
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
