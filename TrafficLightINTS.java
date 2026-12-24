public class TrafficLightINTS extends Intersection {
    private int LightTimer=-1;
    private TrafficLight TL1;
    private TrafficLight TL2;

    public TrafficLightINTS(String name,String code,TrafficLight TL1,TrafficLight TL2){
        super(name,code);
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
  
    public TrafficLight getTrafficLight(Road road){
        if(TL1.containsRoad(road))
            return TL1;
        
        if(TL2.containsRoad(road))
            return TL2;
        else
            return null;
    }

    
        
   
    public TrafficLight getTL1(){return TL1;}
    public TrafficLight getTL2(){return TL2;}

    public void manageVehiclePassage(Vehicle v,Road r){// this method passes the vehicle if it satisfies the conditions
         if(r.getHeadQueue()!=v){
            return;
         }
         TrafficLight light=getTrafficLight(r);
         if((light.getColor()==LightColor.GREEN )|| v.getRunsRedLight() ){
              //hna bla ma tmarki l offence psq rahom kamal yatssadjlou , sinon haka nakatbou wahd zoudj marat
         
               r.removeVehicle(v);//removes formt the start list of the old road
               v.nextRoad();//entres ne wroad
               r.removeVehicleFromQueue();//remove from the queue of the end of the road
              if (!v.endItenirary() && v.getcurrentRoad() != null) v.getcurrentRoad().getVehicles().add(v);//add it to the start of the new road

         }
    }
   
    
}