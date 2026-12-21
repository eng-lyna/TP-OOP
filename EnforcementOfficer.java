public class EnforcementOfficer extends Police implements EnforcementUnit{
private double position;
    public EnforcementOfficer(String nb, String name,double position){
        super(nb,name);
        this.position=position;
    }
    
   
    public boolean repport(Vehicle v){
         return (v.getPrevPosition()<=position && v.getPosition()>=position && (v.getLegalSpeed()<v.getActualSpeed()*3.6));

       
        
    }
}
