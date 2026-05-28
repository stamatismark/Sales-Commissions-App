package input;


import org.junit.Before;
import org.junit.Test;
import java.io.File;
import static org.junit.Assert.*;

public class TXTInputTest {

    private TXTInput txtInput;
    private File testFile;

    @Before
    public void setUp() {
        String filePath = "C:\\Users\\user\\Downloads\\Anaptixi 2\\soft-devII-2024-project-material\\test_input_files\\test-case-1-TXT.txt"; 
        testFile = new File(filePath);
        txtInput = new TXTInput(testFile);
    }

    @Test
    public void testReadFile() {
        txtInput.readFile();

        assertEquals("Apostolos Zarras", txtInput.getAgent().getName());
        assertEquals("130456093", txtInput.getAgent().getAfm());
        assertEquals(6, txtInput.getAgent().getReceipts().size());

        // Ensure the first receipt's details are correctly parsed
        assertEquals(1, txtInput.getAgent().getReceipts().get(0).getReceiptID());
        assertEquals("25/2/2014", txtInput.getAgent().getReceipts().get(0).getDate());
        assertEquals("Coats", txtInput.getAgent().getReceipts().get(0).getKind());
        assertEquals(2000.0, txtInput.getAgent().getReceipts().get(0).getSales(), 0.001);
        assertEquals(10, txtInput.getAgent().getReceipts().get(0).getItems());
        assertEquals("Hand Made Clothes", txtInput.getAgent().getReceipts().get(0).getCompany().getName());
        assertEquals("Greece", txtInput.getAgent().getReceipts().get(0).getCompany().getCompanyAddress().getCountry());
        assertEquals("Ioannina", txtInput.getAgent().getReceipts().get(0).getCompany().getCompanyAddress().getCity());
        assertEquals("Kaloudi", txtInput.getAgent().getReceipts().get(0).getCompany().getCompanyAddress().getStreet());
        assertEquals(10, txtInput.getAgent().getReceipts().get(0).getCompany().getCompanyAddress().getStreetNumber());

        // Ensure the last receipt's details are correctly parsed
        int lastIndex = txtInput.getAgent().getReceipts().size() - 1;
       
        assertEquals(6, txtInput.getAgent().getReceipts().get(lastIndex).getReceiptID());
        assertEquals("25/2/2014", txtInput.getAgent().getReceipts().get(lastIndex).getDate());
        assertEquals("Trousers", txtInput.getAgent().getReceipts().get(lastIndex).getKind());
        assertEquals(5000.0, txtInput.getAgent().getReceipts().get(lastIndex).getSales(), 0.001);
        assertEquals(10, txtInput.getAgent().getReceipts().get(lastIndex).getItems());
        assertEquals("Hand Made Clothes", txtInput.getAgent().getReceipts().get(lastIndex).getCompany().getName());
        assertEquals("Greece", txtInput.getAgent().getReceipts().get(lastIndex).getCompany().getCompanyAddress().getCountry());
        assertEquals("Ioannina", txtInput.getAgent().getReceipts().get(lastIndex).getCompany().getCompanyAddress().getCity());
        assertEquals("Kaloudi", txtInput.getAgent().getReceipts().get(lastIndex).getCompany().getCompanyAddress().getStreet());
        assertEquals(10, txtInput.getAgent().getReceipts().get(lastIndex).getCompany().getCompanyAddress().getStreetNumber());
       
    }
}

