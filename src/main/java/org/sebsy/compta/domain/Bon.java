package org.sebsy.compta.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "bon")
public class Bon {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;

    @Column(unique = true, updatable = false)
    int numero;
    @Column(name = "date_cmde", updatable = false)
    LocalDateTime dateCommande;

    Integer delai;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    Statuts.Statut statut;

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

    public Statuts.Statut getStatut() {
        return statut;
    }

    public void setStatut(Statuts.Statut statut) {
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
