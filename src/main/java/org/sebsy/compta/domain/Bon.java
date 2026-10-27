package org.sebsy.compta.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "bon")
public class Bon {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;

    @Column(unique = true, updatable = false)
    int numero;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_fou", nullable = false)
    private Fournisseur fournisseur;

    public Bon(int numero, Fournisseur fournisseur, LocalDateTime dateCommande) {
        this.numero = numero;
        this.fournisseur = fournisseur;
        this.dateCommande = dateCommande;
    }

    public Bon(){}

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Bon bon)) return false;
        return getNumero() == bon.getNumero() && Objects.equals(getId(), bon.getId()) && Objects.equals(getDateCommande(), bon.getDateCommande()) && Objects.equals(getDelai(), bon.getDelai()) && getStatut() == bon.getStatut();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNumero(), getDateCommande(), getDelai(), getStatut());
    }

    @Column(name = "date_cmde", updatable = false)
    LocalDateTime dateCommande;

    Integer delai;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    Statut statut;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(LocalDateTime dateCommande) {
        this.dateCommande = dateCommande;
    }

    public Integer getDelai() {
        return delai;
    }

    public void setDelai(Integer delai) {
        this.delai = delai;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    @Override
    public String toString() {
        return "Bon{" +
                "id=" + id +
                ", numero=" + numero +
                ", dateCommande=" + dateCommande +
                ", delai=" + delai +
                ", statut=" + statut +
                '}';
    }
}
