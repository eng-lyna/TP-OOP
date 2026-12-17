public class EmergencyV extends Vehical {
     public  void calcLegalSpeed(){
       int a;
       a=(130*getcurrentRoad().getLimitSpeed())/100;
       setLegalSpeed(a);
     }
      public void isAllowed(Road r){
        setAllowedRoad(true);
      }
}
