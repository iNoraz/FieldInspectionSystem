
package mainapp;


import java.util.Scanner;

public class VerifyLocationInspectorApp {

    private VerifyLocationLayer app;

    public VerifyLocationInspectorApp(VerifyLocationLayer app) {
        this.app = app;
    }

    public void verifyLocation() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter inspector latitude: ");
        double lat = input.nextDouble();

        System.out.print("Enter inspector longitude: ");
        double lon = input.nextDouble();

        String result = app.verify(lat, lon);

        System.out.println("Result: " + result);
    }
}