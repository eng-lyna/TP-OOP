import java.util.ArrayList;
import java.util.List;

public class Register {//registers only those offences caught by the enforcement units
    private List<Offence> validOffences=new ArrayList<>();
   
   
    

    public  void addValidOffences(Offence o){
       
        
            if(!(o.getVehicle() instanceof EmergencyV )) validOffences.add(o);
        
      
    }

    //totlComOff: total number of commited offences calculated in the main (or simulation)
    public double calcDetectionRate(int totalComOff) throws ArithmeticException{
     if (totalComOff <= 0) {
        throw new IllegalArgumentException("impossible division on 0");}
        else return (double)validOffences.size()/totalComOff;//it must be double to avoid integer division
}
   public void displayRepport(){
    for(Offence o: validOffences)
        System.out.println(o); 
   }
}
