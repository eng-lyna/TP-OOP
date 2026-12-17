public class PrivateV extends Vehical {
     public  void calcLegalSpeed(){
       
       int a=getcurrentRoad().getLimitSpeed();
       setLegalSpeed(a);
     }
}
