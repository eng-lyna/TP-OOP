// sana berberi
public class Urban extends Road {
    public Urban(String name,String code,int limitSpeed,Intersection startpoint,Intersection endpoint,double length,boolean closedToHeavy){
        super(name,code,limitSpeed,startpoint,endpoint,length);
        this.closedToHeavy=closedToHeavy;
    }
    private boolean closedToHeavy;
    public boolean getClosedToHeavy(){return closedToHeavy;}
}
