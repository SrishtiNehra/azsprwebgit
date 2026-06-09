package com.wip.azsprdemo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("empl")
public class EmployeeController {
	
	@GetMapping
     public String sayHello() {
    	 return "Hello !!! Hor Are You?";
     }
}
