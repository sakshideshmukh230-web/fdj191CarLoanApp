package in.nexa.carenquiry.app.servicei;

import java.util.List;

import in.nexa.carenquiry.app.model.Enquiry;

public interface EnquiryServiceI { 

	public Enquiry saveAll(Enquiry enquiry);

	public void deleteAllCustomers();   

	public List<Enquiry> getAllEnquiry(); 

	public void deletecustomerId(int customerId);

	public Enquiry getSingleCustomer(int customerId);

	public List pendingEnquiry();
 
}