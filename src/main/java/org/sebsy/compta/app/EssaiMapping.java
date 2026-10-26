package org.sebsy.compta.app;

import jakarta.persistence.EntityManagerFactory;
import org.sebsy.compta.domain.Article;
import org.sebsy.compta.domain.Bon;
import org.sebsy.compta.domain.Statut;
import org.sebsy.compta.infra.Jpa;
import tools.jackson.databind.BeanProperty;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class EssaiMapping {

    static void main(String[] args) {

        EntityManagerFactory emf = Jpa.factory();

        List<Bon> listBon = emf.callInTransaction(em -> {
            return em.createQuery(
                            "from Bon b order by b.numero", Bon.class)
                    .getResultList();
        });
        for (int i = 0; i < listBon.size(); i++){
            System.out.println(listBon.get(i).toString());
        }

        System.out.println(Statut.LIVRE.ordinal());

    }
}
