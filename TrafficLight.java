
// sana berberi
import java.util.Set;
public class TrafficLight {
    
     private  LightColor color;
     private Set<Road> roads;
   
public TrafficLight(LightColor color, Set<Road> roads){
        this.color=color;
        this.roads=roads;
    }
    public LightColor getColor(){
        return color;
    }
    public void setColor(LightColor color){
        this.color=color;
    }
    public boolean containsRoad(Road r){
        return roads.contains(r);
    }

}