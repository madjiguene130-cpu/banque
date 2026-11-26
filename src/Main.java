import java.util.List;
import DAO.compteDAO;
import DAO.proprietaireDAO;
import Model.Compte;
import Model.Proprietaire;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//    proprietaireDAO pDAO = new proprietaireDAO();
//    ArrayList<Proprietaire> proprietaires = pDAO.getproprietaires();
//    for (Proprietaire p :proprietaires){
//        System.out.println(p);
//    }
//    proprietaireDAO pDAO = new proprietaireDAO();
//    Proprietaire p = pDAO.rechercherproprietaires(3);
//    if (p!= null){
//        System.out.println(p);
//    }

//    proprietaireDAO pDAO = new proprietaireDAO();
//    Proprietaire p = new Proprietaire("faye","fatou","ngaye");
//    pDAO.ajouterproprietaire(p);
//
//}
//    proprietaireDAO pDAO = new proprietaireDAO();
//    Proprietaire p = pDAO.rechercherproprietaires(3);
//    p.setAdresse("thies");
//    pDAO.mofifuerproprietaire(p);

//    proprietaireDAO pDAO = new proprietaireDAO();
//    Proprietaire p = pDAO.rechercherproprietaires(3);
//    pDAO.supurerproprietaire(p);


//    compteDAO CDAO = new compteDAO();
//        ArrayList<Compte> Comptes = CDAO.getCompte();
//        for (Compte c :Comptes){
//            System.out.println(c);
//        }
//    compteDAO CDAO = new compteDAO();
//    Compte c = CDAO.recherchercompte("10");
//    if (c!= null){
//        System.out.println(c);
//    }
//
//    compteDAO CDAO = new compteDAO();
//    Compte c = new Compte("12",120000,7);
//    CDAO.ajoutercompte(c);

//    compteDAO CDAO = new compteDAO();
//    Compte c = CDAO.recherchercompte("11");
//    c.setSolde(300000);
//    CDAO.modifuercompte(c);

    compteDAO CDAO = new compteDAO();
    Compte c = CDAO.recherchercompte("12");
    CDAO.supurmercompte(c);

//    compteDAO CDAO = new compteDAO();
//    System.out.println("------compte du proprietaire------");
//    List<Compte> liste= CDAO.listerParProprietaire(1);
//    for (Compte c :liste){
//        System.out.println("numero :"+ c.getNumero());
//        System.out.println("solde : " +c.getSolde());
//    }

}

