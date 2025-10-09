package in.nexa.carenquiry.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import in.nexa.carenquiry.app.servicei.EnquiryServiceI;

@RestController
public class EnquiryController {
	
	
	@Autowired
	EnquiryServiceI esi;
	
	

}
