//package com.Self.StartUp.Controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.Self.StartUp.Entity.Shops;
//import com.Self.StartUp.Service.ShopsService;
//
//@RestController
//@RequestMapping("api/admin")
//public class RenewSubscriptionController {
//	
//	@Autowired
//	public ShopsService shopsService;
//	
//	@PostMapping("/RenewSub/{id}")
//	public String Subcription(@PathVariable Long id) {
//		Shops check=shopsService.renewMonthlySubscription(id);
//		if(check==null) {
//			return "Subcription is failed";
//		}
//		return "Subcription is successfull";
//	}
//	
//}
