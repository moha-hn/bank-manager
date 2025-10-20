//Hanou
import java.util.ArrayList;
public class banque {

//attributs
public ArrayList<client> lclient=new ArrayList<client>();//liste client 
public ArrayList<compte> lcompte=new ArrayList<compte>(); //liste compte



//constructeur
public banque()
{
	
	}
//tostring
	
	
	public void tostring_compte()//afficher la liste des comptes 
	{
	 for(int i=0;i<lcompte.size();i++)
	 {
		 System.out.println(lcompte.get(i).numero+"-solde:"+lcompte.get(i).solde+",titualaire:"+lcompte.get(i).titulaire.getnom());
	 }
    }
	public void tostring_client() //afficher la liste des clients
	{
		for(int i=0;i<lclient.size();i++)
		 {
			 System.out.println(lclient.get(i).getnom()+","+lclient.get(i).getadresse());
		 }
    }
	
//methodes
	public void ajouterclient(client c)
	{
		lclient.add(c);
	}
//ouvrir un compte dans une banque
	public void ouvrircompte(compte cm) 
	{
		lcompte.add(cm);
		
	}

	//crediter
	public void crediter(int numer,double m) throws exc_montant,exc_existe
	{
		
		int i=1;boolean f=true;
		while( i<=lcompte.size())//chercher le compte correspandant au num donner
		{
		 if (((lcompte.get(i).numero)==numer) &f)
          {
        	  lcompte.get(i).depot(m);
        	  f=false;
          }
		 else if (i==lcompte.size()) throw new exc_existe();//le compte n'existe pas
	     i++;
		}

	}
	
	//debiter
	public void debiter(int numer,double m) throws exc_montant, exc_decouvert,exc_retrait,exc_existe
	{
		int i=1; boolean f=true;
		while( i< lcompte.size())//chercher le compte correspandant au num donner
		{
		 if( ((lcompte.get(i).numero)==numer )&( lcompte.get(i) instanceof cpt_nonbloque) & f)//verifier si le compte accepte un retrait
          {
        	  ((cpt_nonbloque) lcompte.get(i)).retrait(m);//retrait
        	  f=false;
          }
		 else if (lcompte.get(i) instanceof cpt_pel) //le compte est un pel
		      {
			   throw new exc_retrait();
		      } else if (i==lcompte.size())throw new exc_existe();//le compte n'existe pas
	     i++;
		}

	}
	
	//afficher 
	public void afficher(int numer) throws exc_existe
	{
		int i=1;boolean f=true;
		while( i< lcompte.size())//chercher le compte correspandant au num donner
		{
		 if (((lcompte.get(i).numero)==numer) &f)
          {
        	  System.out.println("titulaire:"+(lcompte.get(i).titulaire)+"("+(lcompte.get(i).solde)+")" );
        	  f=false;
          }
		 else  if (i==lcompte.size()) throw new exc_existe();//le compte n'existe pas
	     i++;
		}
	}
	
	//recherche existance
	public compte recherche(int numer) 
	{
		int i=0;
		while(i<lcompte.size())
		{
		 if ((lcompte.get(i).numero)==numer) return lcompte.get(i);//verifier si il existe
		i++;	
		}
		return null;//pas trouvé
		

	}
	
	//decouvert
	public void afficher_decouvert()
	{
		for(int i=0;i<lcompte.size();i++)
		{
			if(lcompte.get(i).solde<0)
			{
				System.out.println(lcompte.get(i).numero);//afficher les comptes a decouvert
			}
		}
	}
	
	
}