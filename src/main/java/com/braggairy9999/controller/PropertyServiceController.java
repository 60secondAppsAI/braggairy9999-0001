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

import com.braggairy9999.domain.PropertyService;
import com.braggairy9999.dto.PropertyServiceDTO;
import com.braggairy9999.dto.PropertyServiceSearchDTO;
import com.braggairy9999.dto.PropertyServicePageDTO;
import com.braggairy9999.service.PropertyServiceService;
import com.braggairy9999.dto.common.RequestDTO;
import com.braggairy9999.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/propertyService")
@RestController
public class PropertyServiceController {

	private final static Logger logger = LoggerFactory.getLogger(PropertyServiceController.class);

	@Autowired
	PropertyServiceService propertyServiceService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PropertyService> getAll() {

		List<PropertyService> propertyServices = propertyServiceService.findAll();
		
		return propertyServices;	
	}

	@GetMapping(value = "/{propertyServiceId}")
	@ResponseBody
	public PropertyServiceDTO getPropertyService(@PathVariable Integer propertyServiceId) {
		
		return (propertyServiceService.getPropertyServiceDTOById(propertyServiceId));
	}

 	@RequestMapping(value = "/addPropertyService", method = RequestMethod.POST)
	public ResponseEntity<?> addPropertyService(@RequestBody PropertyServiceDTO propertyServiceDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyServiceService.addPropertyService(propertyServiceDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/propertyServices")
	public ResponseEntity<PropertyServicePageDTO> getPropertyServices(PropertyServiceSearchDTO propertyServiceSearchDTO) {
 
		return propertyServiceService.getPropertyServices(propertyServiceSearchDTO);
	}	

	@RequestMapping(value = "/updatePropertyService", method = RequestMethod.POST)
	public ResponseEntity<?> updatePropertyService(@RequestBody PropertyServiceDTO propertyServiceDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyServiceService.updatePropertyService(propertyServiceDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
