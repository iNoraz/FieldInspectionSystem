
package mainapp;


public class ChecklistInspectorApp {
     private final ChecklistLayer appLayer;

    public ChecklistInspectorApp(ChecklistLayer appLayer) {
        this.appLayer = appLayer;
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void openChecklist() {
        System.out.println("Inspector opened checklist.");
        appLayer.requestChecklistItems();
    }

    public void fillAnswer(String answer) {
        System.out.println("Inspector filled answer: " + answer);
        appLayer.saveChecklistItem(answer);
    }
}
