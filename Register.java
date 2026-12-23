import java.util.ArrayList;
import java.util.List;

public class Register {//registers only those offences caught by the enforcement units
    private List<Offence> offences;
    public Register() {
        this.offences = new ArrayList<>();
    }
    public void addOffence(Offence o) {
        offences.add(o);
    }

    public List<Offence> validOffences(){
        List<Offence> valid = new ArrayList<>();
        for(Offence o:offences){
            if(!(o.getVehicle() instanceof EmergencyV )) valid.add(o);
        }
        return valid;
    }

    //totlComOff: total number of commited offences calculated in the main (or simulation)
    public double calcDetectionRate(int totalComOff) throws ArithmeticException{
     if (totalComOff <= 0) {
        throw new IllegalArgumentException("impossible division on 0");}
        else return validOffences().size()/totalComOff;
}
   public void displayRepport(){
    for(Offence o: validOffences())
        System.out.println(o); 
   }
}
