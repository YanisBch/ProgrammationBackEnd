package org.sebsy.compta.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record Adresse(
        String rue,
        String codePostal,
        @Column(nullable = false)
        String ville) {

        public Adresse{
            if (ville == null)  {
                ville = "Nantes";
            }
        }
}

