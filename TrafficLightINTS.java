public class TrafficLightINTS extends Intersection {
    private int time;
    private TrafficLight TL1;
    private TrafficLight TL2;

    public TrafficLightINTS(String name,String code,int time,TrafficLight TL1,TrafficLight TL2){
        super(name,code);
        this.time=time;
        this.TL1=TL1;
        this.TL2=TL2;
        this.TL1.setColor(LightColor.GREEN);
        this.TL2.setColor(LightColor.RED);
    }
    public int getTime(){return time;}
   

    
    public void changeColor(){
        if(time==69) time=-1;
        time++;
        if(time<30){
            TL1.setColor(LightColor.GREEN);
            TL2.setColor(LightColor.RED);
        }
        else if(time<35){
            TL1.setColor(LightColor.ORANGE);
            TL2.setColor(LightColor.RED);
        }
        else if(time<65){
            TL1.setColor(LightColor.RED);
            TL2.setColor(LightColor.GREEN);
        }
        else if(time<70){
            TL1.setColor(LightColor.RED);
            TL2.setColor(LightColor.ORANGE);
        }   


        
    }
    public TrafficLight getTL1(){return TL1;}
    public TrafficLight getTL2(){return TL2;}
}