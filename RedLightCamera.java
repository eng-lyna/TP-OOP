
//Guessis Lyna
public class RedLightCamera  implements EnforcementUnit{
     

     private TrafficLight light;
     public RedLightCamera(TrafficLight t){light=t;}//the red light this camera is posed on


  
    public boolean repport(Vehicle v)
{
    return (light.getColor() !=LightColor.GREEN && v.getRunsRedLight());
}
}
