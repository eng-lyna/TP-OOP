public class Motorway extends Road {
   private int minSpeed;
   public Motorway(String name,String code,int limitSpeed,Intersection startpoint,Intersection endpoint,double length){
      super( name, code, limitSpeed, startpoint, endpoint, length);
   }
   public int getMinSpeed(){return minSpeed;}
}
