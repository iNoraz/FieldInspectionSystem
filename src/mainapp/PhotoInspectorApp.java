
package mainapp;

import java.util.Scanner;

public class PhotoInspectorApp {

    private PhotoLayer app;

    public PhotoInspectorApp(PhotoLayer app) {
        this.app = app;
    }

    public void selectPhoto() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter image name: ");
        String image = input.nextLine();

        boolean ok = app.uploadPhoto(image);

        if (ok) {
            System.out.println("Upload Success!");
        } else {
            System.out.println("Upload Failed");
        }
    }
}