//sana berberi

import java.util.Set;

public class PriorityINTS extends Intersection {
    
    private int priorityLevel;
    private Road MainRoad;
    public PriorityINTS(String name,String code,Road MainRoad){
        super(name,code);
        this.MainRoad=MainRoad;
    }
  public void manageVehiclePassage(Vehicle v,Road r){
        if(v==null){
            return;
        }
       if(r!=MainRoad && ! MainRoad.isVehicleQueueEmpty()){
               Vehicle v2= MainRoad.getHeadQueue();
               MainRoad.VhicleLeft(v2);
       }
       else{
             r.VhicleLeft( v);
       }}
}