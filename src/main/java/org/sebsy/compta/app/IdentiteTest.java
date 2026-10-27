package org.sebsy.compta.app;

import jakarta.persistence.*;
import org.hibernate.jpa.HibernatePersistenceConfiguration;
import org.hibernate.tool.schema.Action;
import org.sebsy.compta.domain.Adresse;
import org.sebsy.compta.domain.Article;
import org.sebsy.compta.domain.Fournisseur;
import org.sebsy.compta.infra.Env;

import java.util.HashSet;
import java.util.Objects;

import static jakarta.persistence.GenerationType.IDENTITY;


public class IdentiteTest {

    private static EntityManagerFactory emf;

    public static EntityManagerFactory factory() {
        if (emf == null) {
            emf = new HibernatePersistenceConfiguration("identite-test")
                    .managedClasses(FournisseurParId.class, Article.class)
                    .jdbcUrl(Env.required("DB_URL"))
                    .jdbcCredentials(Env.required("DB_USER"), Env.required("DB_PASSWORD"))
                    .jdbcPoolSize(10)
                    .schemaToolingAction(Action.VALIDATE)
                    .property("hibernate.generate_statistics", true)
                    .createEntityManagerFactory();
        }
        return emf;
    }

    @Entity
    @Table(name = "fournisseur")
    public static class FournisseurParId {
        @Id
        @GeneratedValue(strategy = IDENTITY)
        Long id;
        @Column(nullable = false, length = 60, unique = true)
        String nom;
        @Embedded
        @AttributeOverrides({
                @AttributeOverride(name = "codePostal", column = @Column(name = "code_postal"))
        })
        Adresse adresse;

        public void setNom(String nom) {
            this.nom = nom;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof FournisseurParId that)) return false;
            return Objects.equals(nom, that.nom);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(nom);
        }

        public void setAdresse(Adresse adresse) {
            this.adresse = adresse;
        }

        public static void main(String[] args) {
            // Test A
            EntityManagerFactory emf = factory();

            FournisseurParId f = new FournisseurParId();
            f.setNom("COIDN");
            f.setAdresse(new Adresse("dedede", "49000", "fffefe"));

            HashSet<FournisseurParId> hashset = new HashSet<>();
            hashset.add(f);

            emf.runInTransaction(
                    em -> em.persist(f));

            System.out.println("hashset.size() = " + hashset.size() + ", hashset.contains(f)= " + hashset.contains(f));





        }
    }
}
