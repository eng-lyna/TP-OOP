public class TrafficOfficer  extends Police {
    private String officerName;
    private int badge;
    public TrafficOfficer(String name,String code,String officerName,int badge){
        super(name,code);
        this.officerName=officerName;
        this.badge=badge;
    }
    public String getOfficerName(){return officerName;}
    public int getBadge(){return badge;}
    
}
