import java.util.ArrayList;
import java.util.List;

// enter data by input console

//guessis Lyna


public abstract class  Vehicle {






   private String regNb;
   private double maxSpeed;  
   //private boolean validItenerary=false;//true when the itenerary is correct (coherent)
   private List <Road> itinerary=new ArrayList();
   private int indexItinerary=0;
   private double legalSpeed;
   private Road currentRoad=null;
   private double actualSpeed;  //distance traversed in a second
   private double usualSpeed;
   private boolean runRed;//true if it runs the red light
    //private boolean allowedRoad;
    //private OffenceType committed;
    private double position;
    private double prevPosition=0;
    

    public  boolean getRunsRedLight(){return runRed;}
    
    public void oneMove(){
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

  

public double getLegalSpeed(){return legalSpeed;}



public double getMaxSpeed(){return maxSpeed;}
  


   public Road getcurrentRoad(){return currentRoad;}
   public void setLegalSpeed(double a){
    legalSpeed=a;
   }

  

 public boolean isAllowed(Road r){
   if(r instanceof Motorway)
       return (legalSpeed<((Motorway) r).getMinSpeed() || maxSpeed<((Motorway) r).getMinSpeed() );
            
   return true;
     }
   public abstract void calcLegalSpeed();

   public boolean endItenirary(){
      return (currentRoad==itinerary.getLast() && position==itinerary.getLast().getlength());
   }
}