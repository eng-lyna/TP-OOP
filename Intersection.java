// sana berberi
import java.util.List;
import java.util.ArrayList;
import java.util.ArrayList;
public abstract  class Intersection {
    private String code;
    private List <Road>incomingRoads=new ArrayList<>();
    public Intersection(String code){
        this.code=code;
    }
   public abstract void manageVehiclePassage(Vehicle vehicle,Road nextRoad); 
   public void addIncomingRoad(Road road) {
    incomingRoads.add(road);
    } 
    public List<Road> getIncomingRoads() {
    return incomingRoads;
}
    public String getCode() {
        return code;
    }
}
