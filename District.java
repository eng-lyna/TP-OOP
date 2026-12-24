import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
public class District {
     private List<Intersection> intersections;
     private Map<String,Road> roads;
     private boolean iscomplete=false;
     public District(Map<String,Road> roads,List<Intersection> intersections){
         this.roads=roads;
         this.intersections=intersections; 
     } 
     public Map<String,Road> getRoads(){
         return roads;
     }
     public List<Intersection> getIntersections(){
         return intersections;
     }
    public Road getRoadByCode(String code){
        return roads.get(code);
    }
     public void ChangeColorLightINS(){
         for(Intersection v:intersections)
            if(v instanceof TrafficLightINTS){
            ((TrafficLightINTS)v).changeColor();
            }
    }
    public void initializeIncomingRoads() {
    for (Intersection intersection : intersections) {
        for (Road road : roads.values()) {
            if (road.getEndpoint().equals(intersection.getCode())) {
                intersection.addIncomingRoad(road);
            }
        }
    }
}

   
      
    

      

}
