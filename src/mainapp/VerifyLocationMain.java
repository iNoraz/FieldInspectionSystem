
package mainapp;


public class VerifyLocationMain {
    public static void main(String[] args) {
        VerifyLocationLayer app = new VerifyLocationLayer();
        VerifyLocationInspectorApp inspector = new VerifyLocationInspectorApp(app);
        inspector.verifyLocation();
    }
}
