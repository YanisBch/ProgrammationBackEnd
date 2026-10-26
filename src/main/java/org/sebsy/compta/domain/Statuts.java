package org.sebsy.compta.domain;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class Statuts {
    enum Statut {
        VALIDE, BROUILLON, LIVRE, ANNULE
    }

    @Enumerated(EnumType.STRING)
    @Column(length = 10, nullable = false)
    private Statut statut;
}
