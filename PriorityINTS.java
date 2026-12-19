//sana berberi
public class PriorityINTS extends Intersection {
    private int priorityLevel;
    public PriorityINTS(String name,String code,int priorityLevel){
        super(name,code);
        this.priorityLevel=priorityLevel;
    }
    public int getPriorityLevel(){return priorityLevel;}
}