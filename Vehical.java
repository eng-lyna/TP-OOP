import java.util.ArrayList;
import java.util.List;

public abstract class  Vehical {





   private String regNb;
   private double maxSpeed;  
   private boolean validItenerary=false;//true when the itenerary is correct (coherent)
   private List <Road> itinerary=new ArrayList();
   private double legalSpeed;
   private Road currentRoad;
   private double actualSpeed;  //distance traversed in a second
   private double usualSpeed;
   private boolean runRed;//true if it runs the red light
    private boolean allowedRoad;
    private OffenceType committed;
    private double position;
    
    
    public void calcActualSpeed(){
       double distance=(usualSpeed*1000)/3600; //distance traversed in a second
        double a =position;
        position=Math.min(distance+position,currentRoad.getlength()); //new position at the end of that second
        actualSpeed=position-a;  
    }

   /* 
   public Vehical (String regNb,int maxSpeed,int usualSpeed){

      this.regNb=regNb;
      this.maxSpeed=maxSpeed;
      this.usualSpeed=usualSpeed;
      position=0;
   }*/


    
    public void isSpeeding(){//indecates that the vehical committed a speeding offence
        if(usualSpeed>legalSpeed)
           committed=OffenceType.SPEEDING;
        
    }
  

  public void isAllowed(Motorway r){
        if(legalSpeed<r.getMinSpeed() || maxSpeed<r.getMinSpeed() )
             allowedRoad=false;
        else   allowedRoad=true;
     }


public double  getLegalSpeed(){return legalSpeed;}



public double getMaxSpeed(){return maxSpeed;}
  


   public Road getcurrentRoad(){return currentRoad;}
   public void setLegalSpeed(int a){
    legalSpeed=a;
   }

   public void setAllowedRoad(boolean a){
    allowedRoad=a;
   }


   public abstract void calcLegalSpeed();
}