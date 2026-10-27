package org.sebsy.compta.domain;

import jakarta.persistence.*;
import org.hibernate.metamodel.model.domain.IdentifiableDomainType;

import java.util.List;
import java.util.Objects;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "fournisseur")
public class Fournisseur {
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


    @OneToMany(mappedBy = "fournisseur", fetch = FetchType.LAZY)
    List<Article> articles;

    public List<Article> getArticles() {
        return List.copyOf(articles);
    }

    public void ajouterArticle(Article e) {
        articles.add(e);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Fournisseur that)) return false;
        return Objects.equals(nom, that.nom);
    }

    public Fournisseur() {
    }

    public Fournisseur(Long id, String nom, Adresse adresse) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nom);
    }

    public Long getId() {
        return this.id;
    }

    public String getNom() {
        return this.nom;
    }

    public Adresse getAdresse() {
        return this.adresse;
    }

    @Override
    public String toString() {
        return "Fournisseur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", adresse=" + adresse +
                '}';
    }

    public boolean estComplete() {
        if (this.adresse.rue() == null || this.adresse.rue().isEmpty()) {
            return false;
        } else if (this.adresse.codePostal() == null || this.adresse.codePostal().isEmpty()) {
            return false;
        } else if (this.adresse.ville() == null || this.adresse.ville().isEmpty()) {
            return false;
        } else {
            return true;
        }
    }
}



