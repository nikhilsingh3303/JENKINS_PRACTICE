package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.Entity.Tourist;
import com.nt.service.ITouristMgmtService;

@RestController
@RequestMapping("/Tourist01")
public class TouristOperationsController {


	@Autowired
	public ITouristMgmtService service;


	@PostMapping("/user01")
	public ResponseEntity<String> enrollTourist(@RequestBody Tourist tourist){
		try {
			String resultMsg = service.registerTourist(tourist);

			return new ResponseEntity<String>(resultMsg,HttpStatus.CREATED);
		} catch(Exception e) {
			return new ResponseEntity<String>("Problem::",HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
