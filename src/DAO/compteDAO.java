package DAO;

import Config.Connexion;
import Model.Compte;
import Model.Proprietaire;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class compteDAO {
    public ArrayList<Compte> getCompte() {
        ArrayList<Compte> Comptes = new ArrayList<>();
        String sql = "select numero, solde,proprietaire_id from compte";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String numero = rs.getString("numero");
                double solde = rs.getDouble("solde");
                int proprietaire_id = rs.getInt("proprietaire_id");
                Compte c = new Compte(numero, solde, proprietaire_id);
                Comptes.add(c);

            }

        } catch (SQLException ex) {
            System.out.println("Ereur :" + ex.getMessage());
        }
        return Comptes;
    }

    public Compte recherchercompte(String numero) {
        String sql = "select numero, solde, proprietaire_id from compte WHERE numero =?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setString(1, numero);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                double solde = rs.getDouble("solde");
                int proprietaire_id = rs.getInt("proprietaire_id");

                Compte c = new Compte(numero, solde, proprietaire_id);
                return c;
            }
        } catch (SQLException ex) {
            System.out.println("Erreur :" + ex.getMessage());

        }
        return null;
    }

    public void ajoutercompte(Compte c) {
        String sql = "INSERT INTO compte(numero,solde,proprietaire_id)VALUES(?,?,?)";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setString(1, c.getNumero());
            ps.setDouble(2, c.getSolde());
            ps.setInt(3, c.getId_proprietaire());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }

    }

    public void modifuercompte(Compte c) {
        String sql = "UPDATE  compte SET solde=?,proprietaire_id=? WHERE numero =?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setDouble(1, c.getSolde());
            ps.setInt(2, c.getId_proprietaire());
            ps.setString(3, c.getNumero());
            ps.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }

    }

    public void supurmercompte(Compte c) {
        String sql = "DELETE from   compte WHERE numero =?";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setString(1, c.getNumero());
            ps.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }
    }

    public List<Compte> listerParProprietaire(int proprietaire_id) {
        List<Compte> comptes = new ArrayList<>();
        String sql = "select numero, solde,proprietaire_id from compte WHERE proprietaire_id = ?";
        try (Connection cn = Connexion.ouvrir();
        PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setInt(1,proprietaire_id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                String numero = rs.getString("numero");
                double solde = rs.getDouble("solde");
                  rs.getInt("proprietaire_id");
                Compte cp = new Compte(numero, solde, proprietaire_id);
                comptes.add(cp);
            }

        }catch (SQLException ex){
            System.out.println("Ereure :" +ex.getMessage());
        }
        return comptes;
        }

    }







