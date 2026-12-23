//sana berberi

import java.util.Set;

public class PriorityINTS extends Intersection {
    
    private int priorityLevel;
    private Set<Road> MainRoads;
    public PriorityINTS(String name,String code,int priorityLevel){
        super(name,code);
        this.priorityLevel=priorityLevel;
    }
    public int getPriorityLevel(){
        return priorityLevel;
    }
}