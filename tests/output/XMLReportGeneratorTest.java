package output;

import data.SalesAgent;
import data.Receipt;
import org.junit.Test;
import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class XMLReportGeneratorTest {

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

        // Creating XMLReport with the mock Agent
        XMLReportGenerator xmlReport = new XMLReportGenerator(agent);
        xmlReport.setFilePath("C:\\Users\\user\\Downloads\\Anaptixi 2\\soft-devII-2024-project-material\\" + "TestResult.xml");
        
        // Testing saveFile() method
        xmlReport.saveFile();

        // Verify if the file was created
        String fullPathName = "C:\\Users\\user\\Downloads\\Anaptixi 2\\soft-devII-2024-project-material\\" + "TestResult.xml";
        File file = new File(fullPathName);
        assertTrue(file.exists());

        // Verify the file content
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);

            assertEquals("George Bill", doc.getElementsByTagName("Name").item(0).getTextContent());
            assertEquals("123456789", doc.getElementsByTagName("AFM").item(0).getTextContent());
            assertEquals("8500.0", doc.getElementsByTagName("TotalSales").item(0).getTextContent());
            assertEquals("10.0", doc.getElementsByTagName("TrouserSales").item(0).getTextContent());
            assertEquals("40.0", doc.getElementsByTagName("SkirtsSales").item(0).getTextContent());
            assertEquals("10.0", doc.getElementsByTagName("ShirtsSales").item(0).getTextContent());
            assertEquals("20.0", doc.getElementsByTagName("CoatsSales").item(0).getTextContent());

        } catch (Exception e) {
            fail("Error reading or validating the XML file");
        }
    }
}
