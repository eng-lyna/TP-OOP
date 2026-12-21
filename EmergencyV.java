public class EmergencyV extends Vehical {

    public EmergencyV  (String regNb,int maxSpeed,int usualSpeed){
        super(regNb,maxSpeed,usualSpeed);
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
