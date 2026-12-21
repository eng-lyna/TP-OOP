public class PrivateV extends Vehicle {

     public PrivateV(String regNb,int maxSpeed,int usualSpeed,boolean runRed){
        super(regNb, maxSpeed, usualSpeed,runRed);
     }

     public  void calcLegalSpeed(){
       
       double a=getcurrentRoad().getLimitSpeed();
       setLegalSpeed(a);
     }
}
