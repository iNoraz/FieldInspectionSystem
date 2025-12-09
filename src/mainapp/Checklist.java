
package mainapp;

import java.util.ArrayList;
import java.util.Scanner;

public class Checklist {
    
    private ArrayList<ChecklistItem> items = new ArrayList<>();

    public void addItem(String question){
        items.add(new ChecklistItem(question));
    }

    public void showItems(){
        System.out.println("\nChecklist Items:");
        for (ChecklistItem item : items) {
            System.out.println("- " + item.question);
        }
    }
    public void fillAnswers() {
        Scanner input = new Scanner(System.in);

        for (ChecklistItem item : items) {
            System.out.print(item.question + " (Yes/No or notes): ");
            item.answer = input.nextLine();
        }
    }
    
    public ArrayList<ChecklistItem> getItems() {
    return items;
    }
    
}
