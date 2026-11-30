package com.irctc.pnr;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PNRController {
	
	@GetMapping("pnrStatus/{pnr}")
	@ResponseBody
	public String checkPnrStatus(@PathVariable("pnr") String pnrNumber) {
		System.out.println(" check pnr  : " + pnrNumber);
		return "B1-23";
	}

}
