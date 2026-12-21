public class EmergencyV extends Vehicle {

    public EmergencyV  (String regNb,double maxSpeed,double usualSpeed){
        super(regNb,maxSpeed,usualSpeed,true);
    }
     public  void calcLegalSpeed(){
       double a;
       a=(130*getcurrentRoad().getLimitSpeed())/100;
       setLegalSpeed(a);
     }
      public void isAllowed(Road r){
        setAllowedRoad(true);
      }
}
