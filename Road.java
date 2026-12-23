import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
public  abstract  class Road {//method abstract returns true if v reached the end of the road and is allowed to cross the intersection (priority wla traffic light wla officer)
    private int limitSpeed;
    private  String code;
    private String name;
    private Intersection  startpoint ;
    private Intersection  endpoint ;
    private double length;
    private int departIndex = 0; // Index to track the next vehicle to depart
     private List<EnforcementUnit> enforcementUnits = new ArrayList<>();
     
     public void addEnforcementUnit(EnforcementUnit unit) {
        enforcementUnits.add(unit);
     }

    private Queue<Vehicle> endqueue;
 private List<Vehicle> depart; 
    public Road(String name,String code,int limitSpeed,Intersection startpoint,Intersection endpoint,double length){
        this.name=name;
        this.code=code;
        this.limitSpeed=limitSpeed;
        this.startpoint=startpoint;
        this.endpoint=endpoint;
        this.length=length;
        this.depart= new ArrayList<>();
        this.endqueue= new LinkedList<>();

    }
    public  void addVehicle(Vehicle v){
        depart.add(v);
    }
    public void removeVehicle(Vehicle v){
        depart.remove(v);
    }
    public List<Vehicle> getVehicles(){
        return depart;
    }   
    public boolean containsVehicle(Vehicle v) {
        return depart.contains(v);
    }
    public void addVehicleToQueue(Vehicle v) {
        endqueue.add(v);
    }
    public Vehicle removeVehicleFromQueue() {
        return endqueue.poll();
    }
    public boolean isVehicleQueueEmpty() {
        return endqueue.isEmpty();
    }
    
    public Intersection getStartpoint(){return startpoint;}
    public Intersection getEndpoint(){return endpoint;} 
    public double getlength(){return length;}
    public boolean isEmpty(){return depart.isEmpty();}
    public int getLimitSpeed(){return limitSpeed;}
    public String getCode(){return code;}
    public String getName(){return name;}
    public int getDepartIndex() {
        return departIndex;
    }
    @Override
public int hashCode() { return Objects.hash(code); }
    public boolean equals(Object o){
if (!(o instanceof  Road)) return false;
if(o==this)return true;
Road p=(Road) o;
return this.code.equals(p.code); //equals of Strings


    }

    public Vehicle departNextVehicle() {
    if (departIndex >= depart.size()) return null;
    Vehicle v = depart.get(departIndex);
    departIndex++;
    return v;
}
}