//Hanou
public abstract class cpt_nonbloque extends compte {
//const
	public cpt_nonbloque() throws exc_solde
	{
		super(0,null);
	}
    public cpt_nonbloque(double solde,client c) throws exc_solde
    {
    	super(solde,c);
    	
    }

    
 //methodes
    public abstract void retrait(double montant) throws exc_montant, exc_decouvert;
    
    public void virement(cpt_nonbloque destinataire,double montant) throws exc_montant, exc_decouvert 
    {
    	destinataire.depot(montant);//deposer le montant sur le compte du destinataire
    	retrait(montant);// le soutirer a notre compte
    	actualiser(); 
    }
  //tostring
    public String tostring()
    {
    	return super.tostring();
    }
  
}
