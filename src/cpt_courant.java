//Hanou
public class cpt_courant extends cpt_nonbloque{

//attributs
	private static int pourcentage_agios=5;
	private double seuil_decouvert;
	
//constructeurs
	public cpt_courant(double seuil_decouvert) throws exc_solde
	{
		super(0,null);
		this.seuil_decouvert=seuil_decouvert;
		
	}
	public cpt_courant() throws exc_solde
	{
		super(0,null);
		seuil_decouvert=0;
	}
	 public cpt_courant(double solde,client c,double seuil_decouvert) throws exc_solde 
	 { 
	      super(solde,c);
	      this.seuil_decouvert=seuil_decouvert;
	 }

//methodes
	 public void setpourcentage_agios(int p)
	 {
		 pourcentage_agios=p;
	 }
	 
	 public int getpourcentage_agios()
	 {
		 return pourcentage_agios;
	 }
	 
	 public void retrait(double montant) throws exc_montant
	 {
		 if(montant<=0)
	     {
			 throw new exc_montant() ;//montant>0
	     }
	    
	    else if((this.solde-montant)<seuil_decouvert)
	    {
	    	System.out.println("seuil de decouvert atteint:impossible de faire un retrait sur le compte "+ super.numero);//seuil decouvert	
	    }
	   	              
	    else {
	  	     this.solde-=montant;
	  	     System.out.println("retrait effectué");
	  	     if(solde<0)
	  	     {
	  	    	actualiser();
	  	    	System.out.println("vous allez payer des agios de decouvert");
	  	     }
	         }
	    
	  
	  }
	 public void actualiser()
	    {
	    	super.solde-=(solde*pourcentage_agios/100);
	    	
	    }
//tostring
	//tostring
	  public String tostring()
	  {
	  	return super.tostring() + "," +seuil_decouvert;
	  }
	
}

