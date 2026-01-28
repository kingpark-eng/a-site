package kr.site.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import kr.site.service.BServerClientService;

@Controller
@RequestMapping("/api")
public class AController {

	@Autowired
	private BServerClientService service;

	@RequestMapping(value = "/use-b", method = RequestMethod.GET)
	@ResponseBody
	public String useB() {
		return service.callBResource();
	}
}
