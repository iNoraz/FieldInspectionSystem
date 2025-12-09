
package mainapp;


public class LocationService {

    public String checkLocation(double inspectorLat, double inspectorLon, 
                                double officialLat, double officialLon){

        double differenceLat = Math.abs(inspectorLat - officialLat);
        double differenceLon = Math.abs(inspectorLon - officialLon);

        if (differenceLat < 0.01 && differenceLon < 0.01){
            return "Location Verified";
        } 
        else{
            return "Location Mismatch";
        }
    }
}
