
package mainapp;


public class ReportLayer {
        private final ReportDatabase db;
        private final ReportGeneratorLayer reportGenerator;
        private Checklist checklist;
        
        public ReportLayer(ReportDatabase db, ReportGeneratorLayer generator, Checklist checklist) {
            this.db = db;
            this.reportGenerator = generator;
            this.checklist = checklist;
        }

        public void requestReportGeneration(int inspectionId) {
            System.out.println("AppLayer: RequestReportGeneration");

            // Step 1: fetch inspection data
            db.fetchInspectionData(inspectionId);

            // Step 2: generate PDF
            reportGenerator.generatePDF(inspectionId, checklist);


            // Step 3: Save report
            db.saveReportRecord(inspectionId);

            // Step 4: respond back
            System.out.println("AppLayer: ReportSubmittedSuccessfully");
        }
}
