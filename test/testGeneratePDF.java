

import mainapp.Checklist;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import mainapp.ReportGeneratorLayer;


public class testGeneratePDF {
    
    public testGeneratePDF() {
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
    public void testGeneratePDF() {
        ReportGeneratorLayer gen = new ReportGeneratorLayer();
        
        Checklist checklist = new Checklist();
        checklist.addItem("Test Question 1");
        checklist.getItems().get(0).answer = "Yes";
        
        String file = gen.generatePDF(10, checklist);

        assertNotNull(file);
    }

    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
}
