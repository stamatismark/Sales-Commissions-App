package output;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JOptionPane;

import data.SalesAgent;


public class TXTReportGenerator extends ReportGenerator{

	public TXTReportGenerator(SalesAgent a){
		agent = a;
	}
	
	
	protected void generateReportFile() {
        BufferedWriter bufferedWriter = null;
        String fullPathName = filePath;
        try{
        	bufferedWriter = new BufferedWriter(new FileWriter(new File(fullPathName)));
            
        	bufferedWriter.write("Name: " + agent.getName()); 
            bufferedWriter.newLine();

            bufferedWriter.write("AFM: " + agent.getAfm());
            bufferedWriter.newLine();
            bufferedWriter.newLine();
            bufferedWriter.newLine();

            
            bufferedWriter.write("Total Sales: " + agent.calculateTotalSales());
            bufferedWriter.newLine();
 
            bufferedWriter.write("Trousers Sales: " + agent.calculateSalesByKind("Trousers"));
            bufferedWriter.newLine();

            bufferedWriter.write("Skirts Sales: " + agent.calculateSalesByKind("Skirts"));
            bufferedWriter.newLine();

            bufferedWriter.write("Shirts Sales: " + agent.calculateSalesByKind("Shirts"));
            bufferedWriter.newLine();
            
            bufferedWriter.write("Coats Sales: " + agent.calculateSalesByKind("Coats"));
            bufferedWriter.newLine();

            bufferedWriter.write("Commission: " + agent.calculateCommission());
            
        	bufferedWriter.close();


        }catch (IOException ex){
			JOptionPane.showMessageDialog(null,"Υπήρξε κάποιο πρόβλημα κατά την αποθήκευση του αρχείου");

        }
		
	}

}
