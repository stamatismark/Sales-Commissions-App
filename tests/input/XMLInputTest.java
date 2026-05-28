package input;

import org.junit.Before;
import org.junit.Test;
import java.io.File;
import static org.junit.Assert.*;

public class XMLInputTest {

    private XMLInput xmlInput;
    private File testFile;

    @Before
    public void setUp() {
        String filePath = "C:\\Users\\user\\Downloads\\Anaptixi 2\\soft-devII-2024-project-material\\test_input_files\\test-case-2-XML.xml"; 
        testFile = new File(filePath);
        xmlInput = new XMLInput(testFile);
    }

    @Test
    public void testReadFile() {
        xmlInput.readFile();

        assertEquals("Vassileios Zarras", xmlInput.getAgent().getName());
        assertEquals("130456097", xmlInput.getAgent().getAfm());
        assertEquals(13, xmlInput.getAgent().getReceipts().size());

        // Ensure the first receipt's details are correctly parsed
        assertEquals(1, xmlInput.getAgent().getReceipts().get(0).getReceiptID());
        assertEquals("25/2/2014", xmlInput.getAgent().getReceipts().get(0).getDate());
        assertEquals("Coats", xmlInput.getAgent().getReceipts().get(0).getKind());
        assertEquals(2000.0, xmlInput.getAgent().getReceipts().get(0).getSales(), 0.001);
        assertEquals(10, xmlInput.getAgent().getReceipts().get(0).getItems());
        assertEquals("Hand Made Clothes", xmlInput.getAgent().getReceipts().get(0).getCompany().getName());
        assertEquals("Greece", xmlInput.getAgent().getReceipts().get(0).getCompany().getCompanyAddress().getCountry());
        assertEquals("Ioannina", xmlInput.getAgent().getReceipts().get(0).getCompany().getCompanyAddress().getCity());
        assertEquals("Kaloudi", xmlInput.getAgent().getReceipts().get(0).getCompany().getCompanyAddress().getStreet());
        assertEquals(10, xmlInput.getAgent().getReceipts().get(0).getCompany().getCompanyAddress().getStreetNumber());

        // Ensure the last receipt's details are correctly parsed
        int lastIndex = xmlInput.getAgent().getReceipts().size() - 1;
       
        assertEquals(14, xmlInput.getAgent().getReceipts().get(lastIndex).getReceiptID());
        assertEquals("25/2/2014", xmlInput.getAgent().getReceipts().get(lastIndex).getDate());
        assertEquals("Trousers", xmlInput.getAgent().getReceipts().get(lastIndex).getKind());
        assertEquals(7000.0, xmlInput.getAgent().getReceipts().get(lastIndex).getSales(), 0.001);
        assertEquals(10, xmlInput.getAgent().getReceipts().get(lastIndex).getItems());
        assertEquals("Hand Made Clothes", xmlInput.getAgent().getReceipts().get(lastIndex).getCompany().getName());
        assertEquals("Greece", xmlInput.getAgent().getReceipts().get(lastIndex).getCompany().getCompanyAddress().getCountry());
        assertEquals("Ioannina", xmlInput.getAgent().getReceipts().get(lastIndex).getCompany().getCompanyAddress().getCity());
        assertEquals("Kaloudi", xmlInput.getAgent().getReceipts().get(lastIndex).getCompany().getCompanyAddress().getStreet());
        assertEquals(10, xmlInput.getAgent().getReceipts().get(lastIndex).getCompany().getCompanyAddress().getStreetNumber());
      
    }
}
