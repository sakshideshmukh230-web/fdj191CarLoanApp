package in.nexa.carenquiry.app.servicei;

import java.util.List;

import in.nexa.carenquiry.app.model.Enquiry;

public interface EnquiryServiceI { 

	public Enquiry saveAll(Enquiry enquiry);


	public List<Enquiry> getAllEnquiry();

	public void deleteAllCustomers();   



	public List pendingEnquiry();



}
