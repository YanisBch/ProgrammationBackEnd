package org.sebsy.compta.dao.jdbc;

import org.mariadb.jdbc.Statement;
import org.sebsy.compta.dao.FournisseurDao;
import org.sebsy.compta.dao.PersistenceFailure;
import org.sebsy.compta.domain.Adresse;
import org.sebsy.compta.domain.Fournisseur;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FournisseurDaoJdbc implements FournisseurDao {


    @Override
    public Optional<Fournisseur> parId(Long id) {
        return Tx.with("recherche du fournisseur " + id, conn -> {
            String sql = "SELECT id, nom, rue, code_postal, ville from fournisseur WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setLong(1, id);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        String nom = rs.getString("nom");
                        String rue = rs.getString("rue");
                        String ville = rs.getString("ville");
                        String code_postal = rs.getString("code_postal");

                        Adresse adresse = new Adresse(rue, code_postal, ville);
                        Fournisseur f = new Fournisseur(id, nom, adresse);
                        return Optional.of(f);
                    }
                }
                return Optional.empty();
            }
        });
    }

    @Override
    public Optional<Fournisseur> parNom(String nom) {
        return Tx.with("recherche par nom " + nom, conn -> {
            String sql = "SELECT id, nom, rue, code_postal, ville from fournisseur WHERE nom = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, nom);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        Long id = rs.getLong("id");
                        String rue = rs.getString("rue");
                        String ville = rs.getString("ville");
                        String code_postal = rs.getString("code_postal");

                        Adresse adresse = new Adresse(rue, code_postal, ville);
                        Fournisseur f = new Fournisseur(id, nom, adresse);
                        return Optional.of(f);
                    }
                }
                return Optional.empty();
            }
        });
    }

    @Override
    public List<Fournisseur> parVille(String ville) {
        return Tx.with("recherche par ville " + ville, conn -> {
            String sql = "SELECT id, nom, rue, code_postal, ville from fournisseur WHERE ville = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, ville);
                try (ResultSet rs = stmt.executeQuery()) {
                    List<Fournisseur> fournisseurs = new ArrayList<>();
                    while (rs.next()) {
                        Long id = rs.getLong("id");
                        String rue = rs.getString("rue");
                        String nom = rs.getString("nom");
                        String code_postal = rs.getString("code_postal");

                        Adresse adresse = new Adresse(rue, code_postal, ville);
                        Fournisseur f = new Fournisseur(id, nom, adresse);
                        fournisseurs.add(f);
                    }
                    return fournisseurs;
                }
            }
        });
    }

    @Override
    public List<Fournisseur> toutes() {
        return Tx.with("récuperation de tout les fournisseurs", conn -> {
            String sql = "SELECT id, nom, rue, code_postal, ville from fournisseur";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                try (ResultSet rs = stmt.executeQuery()) {
                    List<Fournisseur> fournisseurs = new ArrayList<>();
                    while (rs.next()) {
                        Long id = rs.getLong("id");
                        String ville = rs.getString("ville");
                        String rue = rs.getString("rue");
                        String nom = rs.getString("nom");
                        String code_postal = rs.getString("code_postal");

                        Adresse adresse = new Adresse(rue, code_postal, ville);
                        Fournisseur f = new Fournisseur(id, nom, adresse);
                        fournisseurs.add(f);
                    }
                    return fournisseurs;
                }
            }
        });
    }

    @Override
    public Fournisseur creer(Fournisseur fournisseur) {
        return Tx.with("Création d'un fournisseur", conn -> {
            String sql = "INSERT INTO fournisseur (nom, ville, rue, code_postal) VALUES (?, ?, ?, ?)";

            try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, fournisseur.getNom());
                stmt.setString(2, fournisseur.getAdresse().ville());
                stmt.setString(3, fournisseur.getAdresse().rue());
                stmt.setString(4, fournisseur.getAdresse().codePostal());
                int n = stmt.executeUpdate();
                try (ResultSet cles = stmt.getGeneratedKeys()) {
                    if (cles.next()) {
                        long id = cles.getLong(1);
                        return new Fournisseur(id, fournisseur.getNom(), fournisseur.getAdresse());
                    }
                    throw new PersistenceFailure("Aucun identifiant généré n'a été retourné", null);
                }

            }


        });
    }

    @Override
    public boolean renommer(long id, String nouveauNom) {
        return Tx.with("Création d'un fournisseur", conn -> {
            String sql = "UPDATE fournisseur SET nom = ? WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, nouveauNom);
                stmt.setLong(2, id);
                int n = stmt.executeUpdate();
                return n > 0;

            } catch (SQLException e) {
                throw new PersistenceFailure("Aucun identifiant généré n'a été retourné", null);
            }

        });
    }

    @Override
    public boolean supprimer(long id) {
        return Tx.with("Création d'un fournisseur", conn -> {
            String sql = "DELETE FROM fournisseur WHERE id = ?;";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setLong(1, id);
                int n = stmt.executeUpdate();
                return n > 0;

            } catch (SQLException e) {
                throw new PersistenceFailure("Aucun identifiant généré n'a été retourné", null);
            }

        });
    }
}
