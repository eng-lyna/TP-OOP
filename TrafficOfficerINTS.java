// sana berberi
public class TrafficOfficerINTS  extends Intersection {
    private String officerName;
    public TrafficOfficerINTS(String name,String code,String officerName){
        super(name,code);
        this.officerName=officerName;
    }
    public String getOfficerName(){return officerName;}
    
}
