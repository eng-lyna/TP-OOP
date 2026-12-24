import java.util.Iterator;
import java.util.List;

public class Simulation {
    private District district;
    private Scenario senario;
    private int time;
    private Register register;

    public Simulation(District district, Scenario senario, Register register) {
        this.district = district;
        this.senario = senario;
        this.register = register;
        this.time = 0;
    }
  
    public void initiateSimulation(){//n3amrou list ta3 vehicles fi road mta3hom
        for(Vehicle v: senario.getVehicles() )
            v.getItinerary().get(0).addVehicle(v);

    }

  public void oneStep() {
    time++;

  /*  for (Road r : district.getRoads().values()) {
    
        r.getEndpoint().manageVehiclePassage(r.getHeadQueue(), r);//moves the vehicls in roads according to the end intersection rules
        // douk win fa9t bli manich hadra 3la emergency so lazam ndir some modifications 
        r.setDepartIndex(Math.min(r.getVehicles().size(), r.getDepartIndex() + 1));// new vehicle in this road starts moving
          
        for (int i = 0; i < r.getDepartIndex(); i++) {
            Vehicle v = r.getVehicles().get(i);

            if (v.getPosition() < r.getlength()) {
                v.Move();// move vehicle in road by changing it position+ its actual speed
            }
            if (v.getPosition() == r.getlength() ) {
                r.removeVehicle(v);
                r.setDepartIndex( r.getDepartIndex() -1);
                v.setArrivalTime(time);
                r.addVehicleToQueue(v);
            }
        }*/ 

            district.updateTrafficLights();//change the color of traffic lights if needed
    senario.moveAll(time);//tmachi kamal tonobilat li rahom f tri9
    senario.commitOffence();//t3amar map ta3 commits ta3 kol tonobil

    for(Vehicle v: senario.getVehicles()){
       Road r=v.getcurrentRoad();
   
    for (EnforcementUnit enforce : r.getEnforcementUnits()){ //nchoufou ida hadik l vehicle darat offence
    List<OffenceType> offences=enforce.repport(v);
    for(OffenceType o: offences){//nzidouhom ida valid
    register.addValidOffences(new Offence(v,r,o,time,enforce,v.getActualSpeed()));
     

    } }

    

}

            for  (Road r : district.getRoads().values()){
                r.getEndpoint().manageVehiclePassage(r.getHeadQueue(), r);
                Vehicle v = r.departNextVehicle();//nkharadj tonobil mn list of start 
                if (v != null) {//mazalou
            v.setCurrentRoad(r);//update currect road ta3ha

        }


    }
    


}   
    
    
}

