package input;


import java.io.File;

import data.SalesAgent;
import data.Receipt;


public abstract class Input {
	
	protected SalesAgent agent;
	protected File inputFile;
	protected String inputFilePath;
	protected String name;
	protected String afm;
	protected int receiptID;
	protected String date;
	protected String kind;
	protected double sales;
	protected int items;
	protected String companyName;
	protected String companyCountry;
	protected String companyCity;
	protected String companyStreet;
	protected int companyStreetNumber;

	public void readFile() {
		performFileReading();
	}

	protected abstract void performFileReading();
	
	public Input() {
		agent = new SalesAgent();
		kind  = new String("");
	}
	
	public void addAgent() {
		agent.setName(name);
		agent.setAfm(afm);
	}
	
	public SalesAgent getAgent() {
		return agent;
	}
	
	
	public void addReceipt( ){
		Receipt receipt = new Receipt(kind);			
		
		receipt.setReceiptID(receiptID);			
		receipt.setDate(date);
		receipt.setSales(sales);
		receipt.setItems(items);
		receipt.getCompany().setName(companyName);
		receipt.getCompany().getCompanyAddress().setCountry(companyCountry);
		receipt.getCompany().getCompanyAddress().setCity(companyCity);
		receipt.getCompany().getCompanyAddress().setStreet(companyStreet);
		receipt.getCompany().getCompanyAddress().setStreetNumber(companyStreetNumber);
		agent.getReceipts().add(receipt);
	}
	
}
