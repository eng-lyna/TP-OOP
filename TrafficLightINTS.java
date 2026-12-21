// sana berberi
public class TrafficLightINTS extends Intersection {
    private int time;
    private TrafficLight TL1;
    private TrafficLight TL2;
    public TrafficLightINTS(String name,String code,int time,TrafficLight TL1,TrafficLight TL2){
        super(name,code);
        this.time=time;
        this.TL1=TL1;
        this.TL2=TL2;
    }
    public int getTime(){return time;}
    public void changeColor(){
        
    }
    public void changeColor(TrafficLight TL,LightColor color){
        TL.setColor(color);
    }
}