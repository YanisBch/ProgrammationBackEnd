package org.sebsy.compta.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "article")
public class Article {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;
    @Column(nullable = false, length = 13, unique = true, updatable = false)
    String ref;

    @Column(nullable = false)
    BigDecimal prix;

    String designation;
    boolean actif;

    @Transient
    BigDecimal prixTtc;

    public Article(String ref, BigDecimal prix, String designation, boolean actif, BigDecimal prixTtc) {
        this.ref = ref;
        this.prix = prix;
        this.designation = designation;
        this.actif = actif;
        this.prixTtc = prixTtc;
    }

    public Article() {
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Article article)) return false;
        return designation == article.designation && actif == article.actif && Objects.equals(id, article.id) && Objects.equals(ref, article.ref) && Objects.equals(prix, article.prix);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, ref, prix, designation, actif);
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public BigDecimal getPrix() {
        return this.prix;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    public String isDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public BigDecimal getPrixTtc() {
        this.prixTtc = new BigDecimal("1.20").multiply(this.prix);
        return prixTtc;
    }
}
