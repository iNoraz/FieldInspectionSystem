
package mainapp;


public class ReportInspectorApp {
    private final ReportLayer appLayer;

    public ReportInspectorApp(ReportLayer appLayer) {
        this.appLayer = appLayer;
    }

    

    public void submitInspection(int inspectionId) {
        System.out.println("Inspector: submitting inspection " + inspectionId);
        appLayer.requestReportGeneration(inspectionId);
    }
    
}