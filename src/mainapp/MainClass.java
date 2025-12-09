
package mainapp;


import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println(" Municipal Inspection System ");

        //VERIFY LOCATION 

        System.out.println("\n Verify Inspector Location");

        LocationService locationChecker = new LocationService();

        System.out.print("Enter inspector latitude: ");
        double inspectorLat = input.nextDouble();

        System.out.print("Enter inspector longitude: ");
        double inspectorLon = input.nextDouble();

        double officialLat = 21.5435;
        double officialLon = 39.1720;

        String locResult = locationChecker.checkLocation(inspectorLat, inspectorLon, officialLat, officialLon);
        System.out.println("Location Result: " + locResult);

        if (!locResult.equals("Location Verified")) {
            System.out.println("System: Location mismatch → cannot proceed.");
            return;
        }


        //FILL CHECKLIST

        System.out.println("\n Fill Checklist");

        Checklist checklist = new Checklist();
        checklist.addItem("Food cleanliness");
        checklist.addItem("Store license");
        checklist.addItem("Fire safety");
        
        checklist.addItem("Any violations?");

        System.out.println("Checklist Items:");
        checklist.showItems();
        checklist.fillAnswers();
        
        
        //UPLOAD PHOTO

        System.out.println("\n Upload Photographic Evidence");

        input.nextLine(); //clear buffer
        System.out.print("Enter photo file name: ");
        String photoName = input.nextLine();

        PhotoLayer photoApp = new mainapp.PhotoLayer();
        boolean uploaded = photoApp.uploadPhoto(photoName);

        if (uploaded) {
            System.out.println("Photo Upload: Success");
        } else {
            System.out.println("Photo Upload: Failed");
        }



        //GENERATE INSPECTION REPORT

        System.out.println("\n Generate Inspection Report");

        ReportDatabase db = new ReportDatabase();
        ReportGeneratorLayer generator = new ReportGeneratorLayer();
        ReportLayer app = new ReportLayer(db, generator, checklist);
        ReportInspectorApp inspector = new ReportInspectorApp(app);

        inspector.submitInspection(101);

        System.out.println("\n INSPECTION PROCESS COMPLETED SUCCESSFULLY");
    }
}