public class TrafficLightINTS extends Intersection {
    private int LightTimer=-1;
    private TrafficLight TL1;
    private TrafficLight TL2;

    public TrafficLightINTS(String code,TrafficLight TL1,TrafficLight TL2){
        super(code);
        this.TL1=TL1;
        this.TL2=TL2;}
    public int getTime(){return LightTimer;}
   

    
    public void changeColor(){
        if(LightTimer==69) LightTimer=-1;
        LightTimer++;
        if(LightTimer<30){
            TL1.setColor(LightColor.GREEN);
            TL2.setColor(LightColor.RED);
        }
        else if(LightTimer<35){
            TL1.setColor(LightColor.ORANGE);
            TL2.setColor(LightColor.RED);
        }
        else if(LightTimer<65){
            TL1.setColor(LightColor.RED);
            TL2.setColor(LightColor.GREEN);
        }
        else if(LightTimer<70){
            TL1.setColor(LightColor.RED);
            TL2.setColor(LightColor.ORANGE);
        }   
    }
    /* 
    public LightColor getTrafficLightColor(Road road){
        if(TL1.containsRoad(road)){
            return TL1.getColor() ;
        }
            return TL2.getColor();}

    */
        
   
    public TrafficLight getTL1(){return TL1;}
    public TrafficLight getTL2(){return TL2;}
    public void manageVehiclePassage(Vehicle v,Road r){// this method passes te vehicle if it satisfies the conditions
         if(r.getHeadQueue()!=v ||v==null){
            return;
         }
         if(((TL1.containsRoad(r)&&TL1.getColor()==LightColor.RED )||(TL2.containsRoad(r)&&TL2.getColor()==LightColor.RED )) && v.getRunsRedLight()){
               v.addOffence(r,OffenceType.RUNNINGREDLIGHT);//if the vehicle runs the red light  ndiro hana had el commit machi 5ir?
         }
             //  r.removeVehicle(v);
               v.nextRoad();
               r.removeVehicleFromQueue();
               v.getcurrentRoad().getVehicles().add(v);


    }
}