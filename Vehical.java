import java.util.ArrayList;
import java.util.List;

public abstract class  Vehical {
   private String regNb;
   private int maxSpeed;
   private boolean validItenerary=false;//true when the itenerary is correct (coherent)
   private List <Road> itinerary=new ArrayList();
   private int legalSpeed;
   private Road currentRoad;
   private int actualSpeed;
   private boolean allowedRoad;

  public void isAllowed(Motorway r){
        if(legalSpeed<r.getMinSpeed() || maxSpeed<r.getMinSpeed() )
             allowedRoad=false;
        else   allowedRoad=true;
     }
public int getLegalSpeed(){return legalSpeed;}



public int getMaxSpeed(){return maxSpeed;}
   public boolean isSpeeding(){
    return actualSpeed > legalSpeed;
   }


   public Road getcurrentRoad(){return currentRoad;}
   public void setLegalSpeed(int a){
    legalSpeed=a;
   }

   public void setAllowedRoad(boolean a){
    allowedRoad=a;
   }

   
   public abstract void calcLegalSpeed();
}