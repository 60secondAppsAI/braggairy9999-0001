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

import com.braggairy9999.domain.Resolution;
import com.braggairy9999.dto.ResolutionDTO;
import com.braggairy9999.dto.ResolutionSearchDTO;
import com.braggairy9999.dto.ResolutionPageDTO;
import com.braggairy9999.service.ResolutionService;
import com.braggairy9999.dto.common.RequestDTO;
import com.braggairy9999.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/resolution")
@RestController
public class ResolutionController {

	private final static Logger logger = LoggerFactory.getLogger(ResolutionController.class);

	@Autowired
	ResolutionService resolutionService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Resolution> getAll() {

		List<Resolution> resolutions = resolutionService.findAll();
		
		return resolutions;	
	}

	@GetMapping(value = "/{resolutionId}")
	@ResponseBody
	public ResolutionDTO getResolution(@PathVariable Integer resolutionId) {
		
		return (resolutionService.getResolutionDTOById(resolutionId));
	}

 	@RequestMapping(value = "/addResolution", method = RequestMethod.POST)
	public ResponseEntity<?> addResolution(@RequestBody ResolutionDTO resolutionDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = resolutionService.addResolution(resolutionDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/resolutions")
	public ResponseEntity<ResolutionPageDTO> getResolutions(ResolutionSearchDTO resolutionSearchDTO) {
 
		return resolutionService.getResolutions(resolutionSearchDTO);
	}	

	@RequestMapping(value = "/updateResolution", method = RequestMethod.POST)
	public ResponseEntity<?> updateResolution(@RequestBody ResolutionDTO resolutionDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = resolutionService.updateResolution(resolutionDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
