import java.util.Iterator;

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
/*  hadi normlement darnaha fi senario
    public void initiateSimulation(){//n3amrou list ta3 vehicles fi road mta3hom
        for(Vehicle v: senario.getVehicles() )
            v.getItinerary().get(0).addVehicle(v);

    }
*/
  public void oneStep() {
    time++;

    for (Road r : district.getRoads().values()) {
    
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
        }
    }
} 
        
    
    
}

