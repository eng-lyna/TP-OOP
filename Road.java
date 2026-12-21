import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
public  abstract  class Road {
    private int limitSpeed;
    private  String code;
    private String name;
    private Intersection  startpoint ;
    private Intersection  endpoint ;
    private double length;
     
   
    private Queue<Vehicle> vehicleQueue;
 private List<Vehicle> vehicles; 
    public Road(String name,String code,int limitSpeed,Intersection startpoint,Intersection endpoint,double length){
        this.name=name;
        this.code=code;
        this.limitSpeed=limitSpeed;
        this.startpoint=startpoint;
        this.endpoint=endpoint;
        this.length=length;
        this.vehicles= new ArrayList<>();
        this.vehicleQueue= new LinkedList<>();
    }
    public  void addVehicle(Vehicle v){
        vehicles.add(v);
    }
    public void removeVehicle(Vehicle v){
        vehicles.remove(v);
    }
    public List<Vehicle> getVehicles(){
        return vehicles;
    }   
    public boolean containsVehicle(Vehicle v) {
        return vehicles.contains(v);
    }
    public void addVehicleToQueue(Vehicle v) {
        vehicleQueue.add(v);
    }
    public Vehicle removeVehicleFromQueue() {
        return vehicleQueue.poll();
    }
    public boolean isVehicleQueueEmpty() {
        return vehicleQueue.isEmpty();
    }
    
    public Intersection getStartpoint(){return startpoint;}
    public Intersection getEndpoint(){return endpoint;} 
    public double getlength(){return length;}
    public boolean isEmpty(){return vehicles.isEmpty();}
    public int getLimitSpeed(){return limitSpeed;}
    public String getCode(){return code;}
    public String getName(){return name;}
}