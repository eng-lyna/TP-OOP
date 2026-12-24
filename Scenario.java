
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
public class Scenario {
    List<Vehicle> vehicles=new ArrayList<>();
    public void addVehicle(Vehicle v){
        vehicles.add(v);
    }
    public boolean endSenario(){
       boolean ended=true;
       Iterator <Vehicle> it=vehicles.iterator();
       while(ended && it.hasNext()){
        ended=it.next().endItenirary();

        }
        return ended;
    }
    public List<Vehicle> getVehicles(){return vehicles;}

    public void moveAll(){
        for(Vehicle v:vehicles){
            if (v.getcurrentRoad() != null && !v.endItenirary()) {//if it is on the road (not waiting) and it didnt reach the ned of its itenerary
            v.Move();
        }
        }
    }
    public void InitializeRoads(){
        for (Vehicle v:vehicles){
            v.getItinerary().get(0).addVehicle(v);
        }
    }

     
}
