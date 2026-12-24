//sana berberi
public class Main{

  public static void main(String[] args) {
    District d=new District();
    Intersection i1=new TrafficLight("A","001");
    Intersection i2=new StopSign("B","002");
    d.addIntersection(i1);
    d.addIntersection(i2);
    Road r1=new Road("R1",50,i1,i2);
    d.addRoad(r1);
    EmergencyV ev=new EmergencyV();
    ev.setcurrentRoad(r1);
    ev.calcLegalSpeed();
    System.out.println("Legal Speed of Emergency Vehicle: "+ev.getLegalSpeed());
  }



    
}