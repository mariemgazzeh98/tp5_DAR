package corbaServer;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import service.BanqueImpl;
public class BanqueServer {
    public static void main(String[] args) {
        try {
            // ==========================================================
            // a. Initialiser l'ORB (Object Request Broker)
            // ==========================================================
            // L'ORB est le cœur de CORBA, il gère la communication.
            ORB orb = ORB.init(args, null);
            // ==========================================================
            // b. Initialiser l'adaptateur d'objets (POA)
            // ==========================================================
            // On récupère une référence sur le RootPOA, l'adaptateur d'objet racine.
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            // On active le POAManager pour qu'il commence à traiter les requêtes.
            rootpoa.the_POAManager().activate();
            // ==========================================================
            // d. Créer le servant (l'objet qui implémente la logique métier)
            // ==========================================================
            BanqueImpl banqueImpl = new BanqueImpl();
            // ==========================================================
            // e. Enregistrer sa référence pour la rendre disponible dans l'ORB
            // ==========================================================
            // On obtient une référence CORBA à partir de notre objet Java (le servant).
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueImpl);
            // ==========================================================
            // c. Configurer l'annuaire (Service de Noms JNDI/CosNaming)
            // ==========================================================
            // On récupère le service de noms pour pouvoir y publier notre objet.
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            // On définit un nom pour notre service ("Banque" dans cet exemple).
            String name = "Banque";
            NameComponent path[] = ncRef.to_name(name);
            // On publie la référence de notre objet sous ce nom.
            // Le client pourra retrouver l'objet en utilisant ce même nom.
            ncRef.rebind(path, ref);
            System.out.println("Le serveur de la banque est prêt et en attente de requêtes...");
            // ==========================================================
            // f. Mettre l'ORB en attente de requêtes des clients
            // ==========================================================
            // Le serveur entre dans une boucle infinie pour écouter les appels entrants.
            // Le programme restera bloqué sur cette ligne.
            orb.run();
        } catch (Exception e) {
            System.err.println("ERREUR : " + e.getMessage());
            e.printStackTrace(System.out);}
        System.out.println("Le serveur de la banque s'arrête.");
    }}