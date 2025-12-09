
package mainapp;


public class VerifyLocationLayer {

    private LocationService locator = new LocationService();

    public String verify(double inspectorLat, double inspectorLon){
        
        double officialLat = 21.5435;
        double officialLon = 39.1720;
        
        return locator.checkLocation(inspectorLat, inspectorLon, officialLat, officialLon);
    }
}