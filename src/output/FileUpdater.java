package output;

import java.io.File;

import data.Receipt;

public abstract class FileUpdater {

	protected File fileToAppend;
	protected Receipt receipt;

    public void setFileToAppend(File fileToAppend) {
        this.fileToAppend = fileToAppend;
    }

    public void setReceipt(Receipt receipt) {
        this.receipt = receipt;
    }
		
	public void appendFile(){
		try {
            performFileUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
	}

    protected abstract void performFileUpdate() throws Exception;
}

