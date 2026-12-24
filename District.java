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
   
      
    

      

}
