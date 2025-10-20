//bouanani
import java.util.Date;
public class principal {
 public static void main( String[] args) throws exc_solde, exc_montant
 {
	
//initialisation client
	  Date d1=new Date(2001,8,26);
	 client c1=new client("Hanou","mohamed","lapointe",d1); 
	 Date d2=new Date(2000,12,23);
	 client c2=new client("Bouanani","Ahmed","Bejaia",d2);
	
//ajout banque
	 banque b=new banque();
	 b.ajouterclient(c1);
	 b.ajouterclient(c2);
	
//compte courant
	 cpt_courant cm1=new cpt_courant(0,c2,-500);
	 b.ouvrircompte(cm1);
	 cm1.depot(1000);
	 cm1.retrait(100);
	 cm1.retrait(2000);
	
//compte pel
	 cpt_pel cm2=new cpt_pel(c2,0,3);
	 b.ouvrircompte(cm2);
	 cm2.depot(200);
	 
//compte courant
	 cpt_courant cm3=new cpt_courant(0,c2,0);
	 b.ouvrircompte(cm3);
	 cm3.depot(800);
//affichage
	b.tostring_client();
	 b.tostring_compte();
	
 }


}
