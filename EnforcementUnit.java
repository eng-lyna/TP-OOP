import java.util.List;

public interface EnforcementUnit {


    public String toString(Road r);
    public List<OffenceType> repport(Vehicle v);//retruns a list of the offences types detected by the enforcement unit
    
}