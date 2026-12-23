
//Guessis Lyna

import java.util.ArrayList;
import java.util.List;

public class RedLightCamera  implements EnforcementUnit{
     

     private TrafficLight light;
     public RedLightCamera(TrafficLight t){light=t;}//the red light this camera is posed on


  
    public List<OffenceType> repport(Vehicle v)
{
     List<OffenceType> detect=new ArrayList<>();
    if (light.getColor() !=LightColor.GREEN && v.getRunsRedLight() &&v.getPosition()==v.getcurrentRoad().getlength())
          detect.add(OffenceType.RUNNINGREDLIGHT);
            return detect;
}

public String toString(Road r){
    return "camera at the end of "+r.getName() ;
}
}
