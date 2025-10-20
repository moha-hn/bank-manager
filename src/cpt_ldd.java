//Hanou
public class cpt_ldd extends cpt_nonbloque{

//attribus 
	private static int pourcentage_interet=2;
	public static double seuil;

//constructeur
	public cpt_ldd() throws exc_solde
	{
		super(0,null);
	}
    public cpt_ldd(double solde,client c) throws exc_solde 
    { 
      super(solde,c);
    
    }
 //methodes
    public static double getseuil()
    {
    	return seuil;
    }
    
    public static void setseuil(double s)
    {
    	seuil=s;
    }
  
   
    
    public void retrait(double montant) throws exc_montant, exc_decouvert
    {
    if(montant<=0)
     {
     	throw new exc_montant();//montant>0
     }
    
    else if(super.solde<=montant)
    {
    	throw new exc_decouvert();//decouvert	
    }
   	              
    else {
  	     super.solde-=montant;
  	     System.out.println("retrait effectué");
         }
    
    actualiser();
  
    }
      
    public void actualiser()
    {
    	super.solde+=(solde*pourcentage_interet/100);
    }
   @Override
    public void depot(double montant) throws exc_montant
    {
    	if((this.solde+montant) > seuil)
    	{
    		System.out.println("operation impossible afin de ne pas depasser seuil");
    	}
    	else 
    	{
    		super.depot(montant);
    	}
    }

 //tostring
   public String tostring()
   {
   	return super.tostring()+",seuil:"+seuil;
   }
  
}
