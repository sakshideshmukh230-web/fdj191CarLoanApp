package in.nexa.carenquiry.app.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nexa.carenquiry.app.model.Enquiry;
import in.nexa.carenquiry.app.repository.EnquiryRepository;
import in.nexa.carenquiry.app.servicei.EnquiryServiceI;

@Service
public class EnquiryServiceImpl implements EnquiryServiceI {
 
	
	@Autowired
	EnquiryRepository er;

	@Override
	public Enquiry saveAll(Enquiry enquiry) {
		Enquiry save= er.save(enquiry);
		return save;
	} 
 
	@Override
	public void deleteAllCustomers(){
		er.deleteAll();  
	}
	
	@Override
	public List<Enquiry> getAllEnquiry() {
		return er.findAll();
	}

	@Override

	public Enquiry deletecustomerId(int customerId) {
		return er.findById(customerId).get();
		
	}

  @Override
    public Enquiry getSingleCustomer(int customerId) 
	{
		return er.findById(customerId).get();
	}

  @Override
	public List pendingEnquiry() {

	
		return 	er.findByEnquiryStatus("Pending");
	}
	
	

	}
