//bouanani
public class cpt_pel extends compte {
 //attributs
	public static int pourcentage_interet;
//constructeurs
	public cpt_pel() throws exc_solde
	{
		super(0,null);
	}
	public cpt_pel(client client,double solde,int pourcentage_interet) throws exc_solde
	{
		super(solde,client);
	}
//methodes 
	public static int getpourcentage_interet()
	{
		return pourcentage_interet;
	}
	
	public static void setpourcentage_interet(int s)
	{
		pourcentage_interet=s;
	}
	public void actualiser()
	{
		super.solde+=(solde*pourcentage_interet/100);//solde*2%
	}
	//tostring
    public String tostring()
    {
    	return super.tostring();
    }
}
