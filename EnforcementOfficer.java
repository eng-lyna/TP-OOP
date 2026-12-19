public class EnforcementOfficer extends Police implements EnforcementUnit{
    private String officerName;
    public EnforcementOfficer(String name,String code,String officerName){
        super(name,code);
        this.officerName=officerName;
    }
    public String getOfficerName(){return officerName;}
    @Override
   public void enforce(){};
}