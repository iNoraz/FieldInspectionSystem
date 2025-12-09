
package mainapp;


public class ChecklistLayer {
    private final ChecklistDatabase db;

    public ChecklistLayer(ChecklistDatabase db) {
        this.db = db;
    }

    public void requestChecklistItems() {
        System.out.println("Application Layer requesting checklist items...");
        db.fetchChecklistTemplate();
    }

    public void displayChecklist() {
        System.out.println("Checklist is displayed to inspector.");
    }

    public void saveChecklistItem(String answer) {
        System.out.println("Saving checklist item...");
        db.updateChecklistRecord(answer);
    }
}

