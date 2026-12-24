// sana berberi

import java.util.ArrayList;
import java.util.List;

public abstract  class Intersection {
    private String name;
    private String code;
     private List <Road>incomingRoads=new ArrayList<>();
    public Intersection(String name,String code){
        this.name=name;
        this.code=code;
    }
    public abstract void manageVehiclePassage(Vehicle v, Road r);
    
}
