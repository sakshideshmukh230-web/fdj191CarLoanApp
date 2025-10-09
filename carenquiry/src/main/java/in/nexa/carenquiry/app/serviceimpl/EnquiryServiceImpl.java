package in.nexa.carenquiry.app.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nexa.carenquiry.app.repository.EnquiryRepository;
import in.nexa.carenquiry.app.servicei.EnquiryServiceI;

@Service
public class EnquiryServiceImpl implements EnquiryServiceI {

	
	@Autowired
	EnquiryRepository er;
	
	
	
}
