package com.braggairy9999.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggairy9999.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggairy9999.domain.Owner;
import com.braggairy9999.dto.OwnerDTO;
import com.braggairy9999.dto.OwnerSearchDTO;
import com.braggairy9999.dto.OwnerPageDTO;
import com.braggairy9999.service.OwnerService;
import com.braggairy9999.dto.common.RequestDTO;
import com.braggairy9999.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/owner")
@RestController
public class OwnerController {

	private final static Logger logger = LoggerFactory.getLogger(OwnerController.class);

	@Autowired
	OwnerService ownerService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Owner> getAll() {

		List<Owner> owners = ownerService.findAll();
		
		return owners;	
	}

	@GetMapping(value = "/{ownerId}")
	@ResponseBody
	public OwnerDTO getOwner(@PathVariable Integer ownerId) {
		
		return (ownerService.getOwnerDTOById(ownerId));
	}

 	@RequestMapping(value = "/addOwner", method = RequestMethod.POST)
	public ResponseEntity<?> addOwner(@RequestBody OwnerDTO ownerDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = ownerService.addOwner(ownerDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/owners")
	public ResponseEntity<OwnerPageDTO> getOwners(OwnerSearchDTO ownerSearchDTO) {
 
		return ownerService.getOwners(ownerSearchDTO);
	}	

	@RequestMapping(value = "/updateOwner", method = RequestMethod.POST)
	public ResponseEntity<?> updateOwner(@RequestBody OwnerDTO ownerDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = ownerService.updateOwner(ownerDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
