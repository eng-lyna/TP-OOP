public class Offence {
    private Vehicle vehivle;//the repported vehicle
    private Road road;//where was the repport done
    private int second;//time of the repport
    private OffenceType type;
    private EnforcementUnit reporter;
    private double measuredSpeed;//case of speeding

    public Offence(Vehicle vehivle,Road road,int second,OffenceType type,EnforcementUnit reporter,double measuredSpeed){
        this.vehivle=vehivle;
        this.road=road;
        this.second=second;
        this.type=type;
        this.reporter = reporter;
        if (type == OffenceType.SPEEDING) {
    this.measuredSpeed = measuredSpeed;
} else {
    this.measuredSpeed = 0;
}
    }
    @Override
    public String toString(){
        String base=second+" | "+vehivle.getName()+" | "+road.getName()+" | "+type+" | "+reporter.toString(road);
        if (type == OffenceType.SPEEDING) {
        return base + " | " + measuredSpeed + " km/h";
    }
        return base;
    }

    public  Vehicle getVehicle(){return vehivle;}
   
}
