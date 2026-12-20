
public  abstract  class Road {
    private int limitSpeed;
    private  String code;
    private String name;
    private Intersection  startpoint ;
    private Intersection  endpoint ;
    private double length;
     
    public int getLimitSpeed(){return limitSpeed;}
    public String getCode(){return code;}
    public String getName(){return name;}
}
