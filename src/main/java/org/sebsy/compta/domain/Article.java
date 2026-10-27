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

    @ManyToOne(fetch = FetchType.LAZY,  optional = false)
    @JoinColumn(name = "id_fou", nullable = false)
    private Fournisseur fournisseur;

    public Fournisseur getFournisseur() {
        return fournisseur;
    }

    public void setFournisseur(Fournisseur fournisseur) {
        this.fournisseur = fournisseur;
    }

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
        return Objects.equals(getRef(), article.getRef());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getRef());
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
