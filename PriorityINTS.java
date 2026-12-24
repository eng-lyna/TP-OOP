//sana berberi

import java.util.Set;

public class PriorityINTS extends Intersection {
    
    private Road MainRoad;
    public PriorityINTS(String code,Road MainRoad){// here the priority between secondry  roads is definded by the order of te roads li darnahoum fi list nta3 incomming roads li rahi fi district 
        super(code);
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
       }
    }
}