//Bouanani
import java.util.Date;
public class client {
//attr
	private String nom,prenom,adresse;
	public Date date_naiss;
//cons
    public client(String nom,String prenom,String adresse,Date date_naiss)
    {
    	this.nom=nom;
    	this.prenom=prenom;
    	this.adresse=adresse;
    	this.date_naiss=date_naiss;
    	
    }
    public client()
    {
    	nom="";
    	prenom="";
    	adresse=""; 	
    }
//get
    public String getnom()
    {
    	return nom;
    }
    public String getadresse()
    {
    	return adresse;
    }
 
//methodes
    public String tostring()
    {
    	return nom+prenom+"("+date_naiss+")";
    }
	
	
}
