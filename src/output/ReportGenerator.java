package output;

import data.SalesAgent;

public abstract class ReportGenerator {

	protected SalesAgent agent;
	protected String filePath;

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
	
    public void saveFile() {
    	generateReportFile();    
    }

	protected abstract void generateReportFile();
}
