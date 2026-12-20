public class TrafficOfficer  extends Police {
    private String officerName;
    public TrafficOfficer(String name,String code,String officerName){
        super(name,code);
        this.officerName=officerName;
    }
    public String getOfficerName(){return officerName;}
    
}
