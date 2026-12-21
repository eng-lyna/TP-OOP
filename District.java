import java.util.List;
import java.util.ArrayList;
public class District {
     private List<Intersection> intersections;
     private List<Road> roads;
     private boolean iscomplete=false;
     public District(){
       intersections=new ArrayList<>();
       roads=new ArrayList<>();   
     } 
     public void addIntersection(Intersection i){
         intersections.add(i);
     }  
     public void addRoad(Road r){
         roads.add(r);
     }  
     public void isComplete(){
        iscomplete=true;    
     }

      

}
