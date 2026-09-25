package org.sebsy.compta.domain;

import java.util.Objects;

public class Fournisseur {
    Long id;
    String nom;
    Adresse adresse;

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Fournisseur that)) return false;
        return Objects.equals(nom, that.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nom);
    }
}



