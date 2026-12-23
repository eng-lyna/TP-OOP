
import java.util.Iterator;
import java.util.List;
public class Senario {
    List<Vehicle> vehicles;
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

    public void moveAll(){
        for(Vehicle v:vehicles){
            if (v.getcurrentRoad() != null && !v.endItenirary()) {//if it is on the road (not waiting) and it did reach the ned of its itenerary
            v.oneMove();
        }
        }
    }

     
}
