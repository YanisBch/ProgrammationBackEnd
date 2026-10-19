package org.sebsy.compta.app;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.sebsy.compta.domain.Fournisseur;
import org.sebsy.compta.infra.Jpa;

public class EssaiPortees {

    static void main() {

        Jpa.getStatistics().setStatisticsEnabled(true);
        Jpa.getStatistics().clear();

        EntityManagerFactory emf = Jpa.factory();

        Fournisseur fournisseurs = emf.callInTransaction(em -> {Fournisseur f1 = em.find(Fournisseur.class, 1L);
                                                                            Fournisseur f2 = em.find(Fournisseur.class, 1L);
            long count = Jpa.getStatistics().getPrepareStatementCount();
            System.out.println(f1 == f2);
            System.out.println("Nombre de requêtes exécutées : " + count);
            return f1;
        });
        Jpa.getStatistics().clear();

        Fournisseur premierCall = emf.callInTransaction(em -> em.find(Fournisseur.class, 1L));
        Fournisseur deuxiemeCall = emf.callInTransaction(em -> em.find(Fournisseur.class, 1L));

        System.out.println(premierCall == deuxiemeCall);
        System.out.println(premierCall.equals(deuxiemeCall));

        long count = Jpa.getStatistics().getPrepareStatementCount();
        System.out.println("Nombre de requêtes exécutées : " + count);
    }
}

