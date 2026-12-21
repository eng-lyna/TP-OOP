import java.util.ArrayList;
import java.util.List;



//guessis Lyna


public abstract class  Vehicle {






   private String regNb;
   private double maxSpeed;  
   private boolean validItenerary=false;//true when the itenerary is correct (coherent)
   private List <Road> itinerary=new ArrayList();
   private int indexItinerary=0;
   private double legalSpeed;
   private Road currentRoad;
   private double actualSpeed;  //distance traversed in a second
   private double usualSpeed;
   private boolean runRed;//true if it runs the red light
    private boolean allowedRoad;
    //private OffenceType committed;
    private double position;
    private double prevPosition=0;
    

    public  boolean getRunsRedLight(){return runRed;}
    
    public void calcActualSpeed(){
       double distance=(usualSpeed*1000)/3600; //distance traversed in a second
         prevPosition =position;
        position=Math.min(distance+position,currentRoad.getlength()); //new position at the end of that second
        actualSpeed=position-prevPosition;  //in m/s
    }
   public double getPrevPosition(){return prevPosition;}
   public double getPosition(){return position;}
   
   public Vehicle (String regNb,double maxSpeed,double usualSpeed,boolean runRed){

      this.regNb=regNb;
      this.maxSpeed=maxSpeed;
      this.usualSpeed=usualSpeed;
      position=0;
      this.runRed=runRed;
   }

   public void nextRoad(){
    position=0;
    indexItinerary++;
    currentRoad=itinerary.get(indexItinerary);
    calcLegalSpeed();


   }
    
    public boolean isSpeeding(){//indecates that the vehical committed a speeding offence
       
        if(usualSpeed>legalSpeed && !(this instanceof EmergencyV)) //not an emergency vehical
          return true;
        else return false;
        
    }
  
public double getActualSpeed(){return actualSpeed;}
  public void isAllowed(Motorway r){
        if(legalSpeed<r.getMinSpeed() || maxSpeed<r.getMinSpeed() )
             allowedRoad=false;
        else   allowedRoad=true;
     }


public double getLegalSpeed(){return legalSpeed;}



public double getMaxSpeed(){return maxSpeed;}
  


   public Road getcurrentRoad(){return currentRoad;}
   public void setLegalSpeed(double a){
    legalSpeed=a;
   }

   public void setAllowedRoad(boolean a){
    allowedRoad=a;
   }


   public abstract void calcLegalSpeed();
}