package org.sebsy.compta.app;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.sebsy.compta.domain.Adresse;
import org.sebsy.compta.domain.Fournisseur;
import org.sebsy.compta.infra.Jpa;

public class DemarrageJpa {

    static void main() {
        EntityManagerFactory emf = Jpa.factory();
        System.out.println(emf.getClass());
        Fournisseur f = emf.callInTransaction(
                em -> em.find(Fournisseur.class, 4L));
        System.out.println(f);
        System.out.println("esComplete = " + f.estComplete());
        Jpa.close();

    }
}
