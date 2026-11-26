package DAO;

import Config.Connexion;
import Model.Proprietaire;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class proprietaireDAO {
    public ArrayList<Proprietaire> getproprietaires() {
        ArrayList<Proprietaire> proprietaires = new ArrayList<>();
        String sql = "select id, nom, prenom,adresse from proprietaire";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String adresse = rs.getString("adresse");
                Proprietaire p = new Proprietaire(id, nom, prenom, adresse);
                proprietaires.add(p);

            }

        } catch (SQLException ex) {
            System.out.println("Ereur :" + ex.getMessage());
        }
        return proprietaires;
    }

    public Proprietaire rechercherproprietaires(int id) {
        String sql = "select id, nom, prenom,adresse from proprietaire WHERE id =?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String adresse = rs.getString("adresse");
                Proprietaire p = new Proprietaire(id, nom, prenom, adresse);
                return p;

            }

        } catch (SQLException ex) {
            System.out.println("Erreur :" + ex.getMessage());
        }

        return null;
    }

    public void ajouterproprietaire(Proprietaire p){
        String sql = "INSERT INTO Proprietaire(nom,prenom,adresse)VALUES(?,?,?)";
        try(Connection cn =Connexion.ouvrir();
        PreparedStatement ps = cn.prepareStatement(sql);) {
        ps.setString(1,p.getNom());
        ps.setString(2,p.getPrenom());
        ps.setString(3,p.getAdresse());
        ps.executeUpdate();
        }catch (SQLException ex){
            System.out.println("Erreur:" +ex.getMessage());
        }

        }

    public void mofifuerproprietaire(Proprietaire p){
        String sql = "UPDATE Proprietaire SET nom=?,prenom = ?,adresse=? WHERE id =?";
        try(Connection cn =Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setString(1,p.getNom());
            ps.setString(2,p.getPrenom());
            ps.setString(3,p.getAdresse());
            ps.setInt(4,p.getId());
            ps.executeUpdate();
        }catch (SQLException ex){
            System.out.println("Erreur:" +ex.getMessage());
        }

    }

    public void supurerproprietaire(Proprietaire p){
        String sql = "DELETE FROM Proprietaire  WHERE id =?";
        try(Connection cn =Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setInt(1,p.getId());
            ps.executeUpdate();
        }catch (SQLException ex){
            System.out.println("Erreur:" +ex.getMessage());
        }

    }
    }



