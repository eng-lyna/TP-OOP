public class Simulation {
    private District district;
    private Senario senario;
    private int time;
    private Register register;

    public Simulation(District district, Senario senario, Register register) {
        this.district = district;
        this.senario = senario;
        this.register = register;
        this.time = 0;
    }


    public void initiateSimulation(){//n3amrou list ta3 vehicles fi road mta3hom
        for(Vehicle v: senario.getVehicles() )
            v.getItinerary().get(0).addVehicle(v);

    }

    public void oneStep(){
        time++;
        for(Road r:district.getRoads()){//this loop adds the new vehicles to there road from the start list 
           Vehicle v=r.departNextVehicle();
           v.setCurrentRoad(r);
      
       
        } 
         senario.moveAll();//moves all the vehicles that are on roads
    }
}

