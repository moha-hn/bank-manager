//bouanani
public abstract class compte  {


//attr
  private  static int compteur=1; 
  public final int numero=compteur++; //compteur pour que le num soit unique
  protected double solde;
  protected client titulaire;

  //const
  
 
public compte(double solde,client titulaire) throws exc_solde 
   {
	this.titulaire=titulaire;
	  if(solde>=0) //solde ne peut etre negatif
	  {
		  
	   this.solde=solde;
	   
	  }
	  else throw new exc_solde(); //solde<0
	 
   }
 
    public compte()
  {
	  solde=0;
      titulaire=null;  
  }
  
//meth
  
  public double getsolde()
  {
	  return solde;
  }
  public void setsolde(double s)
  {
	 solde=s;
  }
  
  public void depot(double montant) throws exc_montant
  {
	 if(montant>0)
	 {
		 solde+=montant;
		 System.out.println("depot effectué");//modifier montant
		 actualiser();
	 }
	 else throw new exc_montant();
  }
  
  public abstract void actualiser(); //actualiaser

 //tostring
  public String tostring()
  {
  	return titulaire+ ":" +solde +"("+numero+")";
  }
}

