public class HeavyV extends Vehicle  {

     public HeavyV (String regNb,int maxSpeed,int usualSpeed,boolean runRed){
        super(regNb, maxSpeed, usualSpeed,runRed);
     }
     public  void calcLegalSpeed(){
       double a;
       a=(80*getcurrentRoad().getLimitSpeed())/100;
       setLegalSpeed(a);
     }

  
    public void isAllowed(Urban r){
       setAllowedRoad(r.getClosedToHeavy()); 
    }
     
}
