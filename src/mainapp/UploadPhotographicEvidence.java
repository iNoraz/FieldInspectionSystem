
package mainapp;

public class UploadPhotographicEvidence {

    public static void main(String[] args) {
        PhotoLayer appLayer = new PhotoLayer();
        PhotoInspectorApp inspector = new PhotoInspectorApp(appLayer);
        inspector.selectPhoto();
    }
}