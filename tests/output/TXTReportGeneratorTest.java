package output;

import data.SalesAgent;
import data.Receipt;
import org.junit.Test;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class TXTReportGeneratorTest {
	
	
	@Test
	public void testSaveFile() {
	    // Creating a mock Agent
	    SalesAgent agent = new SalesAgent();
	    agent.setName("George Bill");
	    agent.setAfm("123456789");

	    // Creating mock Receipts
	    List<Receipt> receipts = new ArrayList<>();

	    Receipt receipt1 = new Receipt("Shirts");
	    receipt1.setReceiptID(1);
	    receipt1.setDate("5/2/2014");
	    receipt1.setSales(2000.0); 
	    receipt1.setItems(10);
	    receipts.add(receipt1);

	    Receipt receipt2 = new Receipt("Trousers");
	    receipt2.setReceiptID(2);
	    receipt2.setDate("9/3/2014");
	    receipt2.setSales(1500.0); 
	    receipt2.setItems(10);
	    receipts.add(receipt2);
	    
	    Receipt receipt3 = new Receipt("Coats");
	    receipt3.setReceiptID(3);
	    receipt3.setDate("7/9/2014");
	    receipt3.setSales(3000.0); 
	    receipt3.setItems(20);
	    receipts.add(receipt3);

	    Receipt receipt4 = new Receipt("Skirts");
	    receipt4.setReceiptID(4);
	    receipt4.setDate("11/9/2014");
	    receipt4.setSales(2000.0); 
	    receipt4.setItems(40);
	    receipts.add(receipt4);
	    
	    agent.getReceipts().addAll(receipts);

        // Creating TXTReport with the mock Agent
        TXTReportGenerator txtReport = new TXTReportGenerator(agent);
        txtReport.setFilePath("C:\\Users\\user\\Downloads\\Anaptixi 2\\soft-devII-2024-project-material\\" + "TestResult.txt");


	    // Testing saveFile() method
	    txtReport.saveFile();

	    // Verify if the file was created
	    String fullPathName = "C:\\Users\\user\\Downloads\\Anaptixi 2\\soft-devII-2024-project-material\\" + "TestResult.txt";
	    File file = new File(fullPathName);
	    assertTrue(file.exists());

	    // Verify the file content
	    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
	        assertEquals("Name: George Bill", br.readLine().trim());
	        assertEquals("AFM: 123456789", br.readLine().trim());
	        br.readLine(); // Empty line
	        br.readLine(); // Empty line
	        assertEquals("Total Sales: 8500.0", br.readLine().trim()); 
	        assertEquals("Trousers Sales: 10.0", br.readLine().trim());
	        assertEquals("Skirts Sales: 40.0", br.readLine().trim());
	        assertEquals("Shirts Sales: 10.0", br.readLine().trim());
	        assertEquals("Coats Sales: 20.0", br.readLine().trim());
	    } catch (IOException e) {
	        fail("Error reading the file");
	    }
	}
}

