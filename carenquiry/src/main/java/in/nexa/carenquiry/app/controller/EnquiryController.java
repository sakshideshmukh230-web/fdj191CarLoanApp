package in.nexa.carenquiry.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.nexa.carenquiry.app.model.Enquiry;
import in.nexa.carenquiry.app.servicei.EnquiryServiceI;

@RestController
public class EnquiryController {
	
	
	@Autowired
	EnquiryServiceI esi;

	int a= 10;
	
	int b =80;
	
	int c= 101;
	
	int d = 102;
	
	int e =50;
	@PostMapping("/save")
<<<<<<< HEAD

	public ResponseEntity<Enquiry> saveEnquiry(@RequestBody Enquiry enquiry) {
	Enquiry save=	esi.saveAll(enquiry);
		return new ResponseEntity<Enquiry>(save, HttpStatus.CREATED);

=======
	public Enquiry saveEnquiry(@RequestBody Enquiry enquiry) 
	{
	    Enquiry save=	esi.saveAll(enquiry);
		return save;
>>>>>>> branch 'main' of https://github.com/sakshideshmukh230-web/fdj191CarLoanApp.git
	}
	
	@DeleteMapping("/deleteAll")
	public ResponseEntity<String> deleteAllCustomers() {
	    esi.deleteAllCustomers();
		return new ResponseEntity<String>("All Customeres Deleted Successfully",HttpStatus.OK);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Enquiry>> getAllEnquiry()
	{
		List<Enquiry> enquiry= esi.getAllEnquiry();
		return new ResponseEntity<List<Enquiry>>(enquiry,HttpStatus.OK);
	}
	

	@DeleteMapping("/deletecustomerId/{customerId}")
	public void deletecustomerId(@PathVariable("customerId") int customerId) {
	    System.out.println(customerId);
	    esi.deletecustomerId(customerId);
	}

	  @GetMapping("/getsinglecustomer/{customerId}")
	  public ResponseEntity<Enquiry> getSingleCustomer(@PathVariable("customerId")int customerId)
	  {
		  Enquiry enquiry = esi.getSingleCustomer(customerId);
		  
		  return new ResponseEntity<Enquiry>(enquiry,HttpStatus.OK);
	  }
	 
	@GetMapping("/getpendingenquiry")
	public ResponseEntity<List> pendingEnquiry()
 
	{
		List eq = esi.pendingEnquiry();
		
		return new ResponseEntity<List>(eq, HttpStatus.OK);
	}
}

