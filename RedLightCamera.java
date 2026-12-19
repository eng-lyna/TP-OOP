public class RedLightCamera implements EnforcementUnit {
    private String cameraId;
    private String location;
    
    public RedLightCamera(String cameraId, String location) {
        this.cameraId = cameraId;
        this.location = location;
    }
    
    @Override
    public void enforce() {
        System.out.println("Enforcing red light violation at " + location + " using camera ID: " + cameraId);
    }
}