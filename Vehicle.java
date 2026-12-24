import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
// enter data by input console
import java.util.HashSet;

//guessis Lyna


public abstract class  Vehicle {





   private String name;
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
    private int arrivalTime;
    private double position;
    private double prevPosition=0;
    private Map<Road ,Set<OffenceType> > commited=new HashMap();//no duplicates of offencetype in the same road 
    private int totalCommittedOffences=0;
  public Vehicle (String regNb,double maxSpeed,double usualSpeed,boolean runRed){

      this.regNb=regNb;
      this.maxSpeed=maxSpeed;
      this.usualSpeed=usualSpeed;
      position=0;
      this.runRed=runRed;
   }
   public int getTotalCommittedOffences(){return totalCommittedOffences;}
public int getArrivalTime(){return arrivalTime;}
   public void setArrivalTime(int time){arrivalTime=time;}
public List<Road> getItinerary(){return itinerary;}
 public  boolean getRunsRedLight(){return runRed;}
    public String getName(){return name;}
     public double getPrevPosition(){return prevPosition;}
   public double getPosition(){return position;}
   public double getActualSpeed(){return actualSpeed;}
public double getLegalSpeed(){return legalSpeed;}
public double getMaxSpeed(){return maxSpeed;}
   public Road getcurrentRoad(){return currentRoad;}
   public void setLegalSpeed(double a){
    legalSpeed=a;
   }
   public void setCurrentRoad(Road r){ currentRoad=r; calcLegalSpeed();}

   

public void isCommited(Road r){

   if(runRed && r.getEndpoint() instanceof TrafficLightINTS && !(this instanceof EmergencyV)&& position==r.getlength() ){
     if( ((TrafficLightINTS) r.getEndpoint()).getTL1().containsRoad(r) && ((TrafficLightINTS) r.getEndpoint()).getTL1().getColor()==LightColor.RED)
        addOffence(r, OffenceType.RUNNINGREDLIGHT);
      else if( ((TrafficLightINTS) r.getEndpoint()).getTL2().containsRoad(r) && ((TrafficLightINTS) r.getEndpoint()).getTL2().getColor()==LightColor.RED)
       addOffence(r, OffenceType.RUNNINGREDLIGHT);
    
   }
   if(isSpeeding() && !(this instanceof EmergencyV)) 
     addOffence(r, OffenceType.SPEEDING);
   if(!isAllowed(r) &&!(this instanceof EmergencyV))
      addOffence(r, OffenceType.PROHIBITEDROAD);
}


    public void addOffence(Road r,OffenceType o){
     if(!commited.containsKey(r)) commited.put(r,new HashSet<>());
     commited.get(r).add(o);
     totalCommittedOffences++;
    }


   
    
    public void oneMove(){
       double distance=(usualSpeed*1000)/3600; //distance traversed in a second
         prevPosition =position;
        position=Math.min(distance+position,currentRoad.getlength()); //new position at the end of that second
        actualSpeed=position-prevPosition;  //in m/s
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
  

  

 public boolean isAllowed(Road r){
   if(r instanceof Motorway)
       return (legalSpeed>=((Motorway) r).getMinSpeed() || maxSpeed>=((Motorway) r).getMinSpeed() );
            
   return true;
     }
   public abstract void calcLegalSpeed();

   public boolean endItenirary(){
      return (currentRoad==itinerary.getLast() && position==itinerary.getLast().getlength());
   }

}