import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Iterator;
public  abstract  class Road {//method abstract returns true if v reached the end of the road and is allowed to cross the intersection (priority wla traffic light wla officer)
    private int limitSpeed;
    private  String code;
    private String name;
    private Intersection  startpoint ;
    private Intersection  endpoint ;
    private double length;
    private int DepartIndex = 0; // Index to track the next vehicle to Depart
    private List<EnforcementUnit> enforcementUnits = new ArrayList<>();
    private List<Vehicle> Depart=new ArrayList<>();
    private Queue<Vehicle> EndQueue = new LinkedList<>();
     

    public Road(String name,String code,int limitSpeed,Intersection startpoint,Intersection endpoint,double length){
        this.name=name;
        this.code=code;
        this.limitSpeed=limitSpeed;
        this.startpoint=startpoint;
        this.endpoint=endpoint;
        this.length=length;
        this.Depart= new ArrayList<>();
        this.EndQueue= new LinkedList<>();

    }

    public List<EnforcementUnit> getEnforcementUnits() {
        return enforcementUnits;
    }
    public  void addVehicle(Vehicle v){
        Depart.add(v);
    }
    public void removeVehicle(Vehicle v){
        DepartIndex--;
        Depart.remove(v);
    }
    public List<Vehicle> getVehicles(){
        return Depart;
    }   
    public boolean containsVehicle(Vehicle v) {
        return Depart.contains(v);
    }
    public void addVehicleToQueue(Vehicle v) {
        EndQueue.add(v);
    }
    public Vehicle removeVehicleFromQueue() {// it void because my method gets the vehicle that reaches the end of the road and checkes whether it is at the head of the queue
        return  EndQueue.poll();
    }
    public boolean isVehicleQueueEmpty() {
        return EndQueue.isEmpty();
    }
    public  Vehicle getHeadQueue(){
        Iterator<Vehicle> it = EndQueue.iterator();
        if(!EndQueue.isEmpty()){
         return it.next();
        }
        return null;
    }
    public boolean containsInQueue(Vehicle v){
        return EndQueue.contains(v);
    }
    public void VhicleLeft(Vehicle v){// the vehicle left the road and goes to the next road 
        if (getHeadQueue() != v)
        return;
        removeVehicleFromQueue();
        v.nextRoad();

        //v.getcurrentRoad().getVehicles().add(v);
    }
    
    
    
    public Intersection getStartpoint(){return startpoint;}
    public Intersection getEndpoint(){return endpoint;} 
    public double getlength(){return length;}
    public boolean isEmpty(){return Depart.isEmpty();}
    public int getLimitSpeed(){return limitSpeed;}
    public String getCode(){return code;}
    public String getName(){return name;}
    public int getDepartIndex() { return DepartIndex;}
    public Queue<Vehicle> getEndQueue(){return EndQueue;}
    @Override
    public int hashCode() { return Objects.hash(code); }
    public boolean equals(Object o){
    if (!(o instanceof  Road)) return false;
        if(o==this)return true;
           Road p=(Road) o;
       return this.code.equals(p.code); //equals of Strings
    }

    public Vehicle departNextVehicle() {
    if (DepartIndex >= Depart.size()) return null;
    Vehicle v = Depart.get(DepartIndex);
    DepartIndex++;
    return v;
    }
    public void addEnforcementUnit(EnforcementUnit unit) {
        enforcementUnits.add(unit);
     }
     public void setDepartIndex(int i){
        DepartIndex=i;
     }

    
}