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

    @Column(nullable = false, precision = 7, scale = 2)
    BigDecimal prix;

    boolean designation;
    boolean actif;

    @Column(insertable = false, updatable = false)
    BigDecimal prixTtc = new BigDecimal("1.20").multiply(prix).setScale(2, RoundingMode.HALF_UP);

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
        return prix;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    public boolean isDesignation() {
        return designation;
    }

    public void setDesignation(boolean designation) {
        this.designation = designation;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }
}
