
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
public class Scenario {
    List<Vehicle> vehicles=new ArrayList<>();
    public void addVehicle(Vehicle v){
        vehicles.add(v);
    }
    public boolean endScenario(){
       boolean ended=true;
       Iterator <Vehicle> it=vehicles.iterator();
       while(ended && it.hasNext()){
        ended=it.next().endItenirary();

        }
        return ended;
    }
    public List<Vehicle> getVehicles(){return vehicles;}

    public void moveAll(int time){
        for(Vehicle v:vehicles){
            if (v.getcurrentRoad() != null && !v.endItenirary()&&v.getPosition()<v.getcurrentRoad().getlength()) {//if it is on the road (not waiting) and it didnt reach the ned of its itenerary
            v.oneMove();
            if (v.getPosition() == v.getcurrentRoad().getlength()){
            v.setArrivalTime(time);
        v.getcurrentRoad().addVehicleToQueue(v);     
            }
        }
        }
    }

    public void commitOffence() {
    for (Vehicle v : vehicles) {
     Road r = v.getcurrentRoad();
 if (r != null)    v.isCommited(r);
    }
}
     public int getTotalCommittedOffences() {//use in main 
    int total = 0;
    for (Vehicle v : vehicles) {
        total += v.getTotalCommittedOffences();
    }
    return total;
}
}
