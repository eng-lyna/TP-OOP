
//Guessis Lyna

import java.util.ArrayList;
import java.util.List;

public class Radar  implements EnforcementUnit {
    private double tolerance;
      private double position;
      public Radar(double tolerance,double position){
this.tolerance=tolerance;
this.position=position;
      }
  
    public List<OffenceType> repport(Vehicle v){
        List<OffenceType> detect=new ArrayList<>();
        if (v.getPrevPosition()<=position && v.getPosition()>=position && (v.getLegalSpeed()+tolerance<v.getActualSpeed()*3.6))
              detect.add(OffenceType.SPEEDING);
            return detect;

    }
    
}
