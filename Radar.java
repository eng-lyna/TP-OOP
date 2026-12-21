
//Guessis Lyna
public class Radar  implements EnforcementUnit {
    private double tolerance;
      private double position;
      public Radar(double tolerance,double position){
this.tolerance=tolerance;
this.position=position;
      }
  
    public boolean repport(Vehicle v){
        return (v.getPrevPosition()<=position && v.getPosition()>=position && (v.getLegalSpeed()+tolerance<v.getActualSpeed()*3.6));

    }
    
}
