public class EmergencyV extends Vehicle {
     public  void calcLegalSpeed(){
       int a;
       a=(130*getcurrentRoad().getLimitSpeed())/100;
       setLegalSpeed(a);
     }
      public void isAllowed(Road r){
        setAllowedRoad(true);
      }
}
