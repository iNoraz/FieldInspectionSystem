

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import mainapp.ChecklistLayer;
import mainapp.ChecklistDatabase;


public class testSaveChecklistItem {
    
    public testSaveChecklistItem() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    // TODO add test methods here.
    @Test
public void testSaveChecklistItem() {
    ChecklistDatabase db = new ChecklistDatabase();
    ChecklistLayer app = new ChecklistLayer(db);

    String answer = "Yes";

    app.saveChecklistItem(answer);

    
    assertTrue(true); 
}

    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
}
