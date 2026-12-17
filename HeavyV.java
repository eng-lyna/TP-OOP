public class HeavyV extends Vehical  {


     public  void calcLegalSpeed(){
       int a;
       a=(80*getcurrentRoad().getLimitSpeed())/100;
       setLegalSpeed(a);
     }

  
    public void isAllowed(Urban r){
       setAllowedRoad(r.getClosedToHeavy()); 
    }
     
}
