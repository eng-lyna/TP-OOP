import java.util.ArrayList;
import java.util.List;

public class EnforcementOfficer extends Police implements EnforcementUnit{
private double position;

    public EnforcementOfficer(String nb, String name,double position){
        super(nb,name);
        this.position=position;
    }
    
   
    public List<OffenceType> repport(Vehicle v){//add prohibited road
        List<OffenceType> detect=new ArrayList<>();
         if (v.getPrevPosition()<=position && v.getPosition()>=position){
            if(  (v.getLegalSpeed()<v.getActualSpeed()*3.6))
                detect.add(OffenceType.SPEEDING);
            if(v.isAllowed(v.getcurrentRoad())==false)
                detect.add(OffenceType.PROHIBITEDROAD);

         }

       return detect;
        
    }
   
   public String toString(Road r){
    return "officer "+getName()+" at position "+position+" m";
   }
}
