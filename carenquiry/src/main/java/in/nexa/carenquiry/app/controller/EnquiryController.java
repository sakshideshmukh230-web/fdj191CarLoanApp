package in.nexa.carenquiry.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.nexa.carenquiry.app.model.Enquiry;
import in.nexa.carenquiry.app.servicei.EnquiryServiceI;

@RestController
public class EnquiryController {
	
	
	@Autowired
	EnquiryServiceI esi;
	
	@PostMapping("/save")
	public Enquiry saveEnquiry(@RequestBody Enquiry enquiry) 
	{
	    Enquiry save=	esi.saveAll(enquiry);
		return save;
	}
	
	

}
