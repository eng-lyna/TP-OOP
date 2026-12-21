public class PrivateV extends Vehicle {
     public  void calcLegalSpeed(){
       
       int a=getcurrentRoad().getLimitSpeed();
       setLegalSpeed(a);
     }
}
