public class HeavyV extends Vehicle  {

     public HeavyV (String regNb,int maxSpeed,int usualSpeed,boolean runRed){
        super(regNb, maxSpeed, usualSpeed,runRed);
     }
     public  void calcLegalSpeed(){
       double a;
       a=(80*getcurrentRoad().getLimitSpeed())/100;
       setLegalSpeed(a);
     }

  
    public boolean isAllowed(Road r){
       return !(r instanceof Urban)&& super.isAllowed(r); //if the road is urban , then directly return not allowed , if it is a motorway it checks if it is allowed
    }
     
}
