// sana berberi
public class TrafficOfficerINTS  extends Intersection {
    private TrafficOfficer officer;
    public TrafficOfficerINTS(String code,TrafficOfficer officer){
        super(code);
        this.officer=officer;
    }
    
     public void manageVehiclePassage(Vehicle v,Road r){
      if(v==null){
            return;
     }
      int min=Integer.MAX_VALUE;
      for(Road road:getIncomingRoads()){
          if(!road.isVehicleQueueEmpty()){
              if(road.getHeadQueue().getArrivalTime()<min){
                  min=road.getHeadQueue().getArrivalTime();
              }
          }
      }
      if(v.getArrivalTime()==min){
          //r.removeVehicle(v);
          v.nextRoad();
          r.removeVehicleFromQueue();}
      else{
          return;
      }
     } 
    
    
}
