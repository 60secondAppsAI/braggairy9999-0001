package com.braggairy9999.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy9999.domain.PropertyService;
import com.braggairy9999.dto.PropertyServiceDTO;
import com.braggairy9999.dto.PropertyServiceSearchDTO;
import com.braggairy9999.dto.PropertyServicePageDTO;
import com.braggairy9999.dto.PropertyServiceConvertCriteriaDTO;
import com.braggairy9999.service.GenericService;
import com.braggairy9999.dto.common.RequestDTO;
import com.braggairy9999.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyServiceService extends GenericService<PropertyService, Integer> {

	List<PropertyService> findAll();

	ResultDTO addPropertyService(PropertyServiceDTO propertyServiceDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyService(PropertyServiceDTO propertyServiceDTO, RequestDTO requestDTO);

    Page<PropertyService> getAllPropertyServices(Pageable pageable);

    Page<PropertyService> getAllPropertyServices(Specification<PropertyService> spec, Pageable pageable);

	ResponseEntity<PropertyServicePageDTO> getPropertyServices(PropertyServiceSearchDTO propertyServiceSearchDTO);
	
	List<PropertyServiceDTO> convertPropertyServicesToPropertyServiceDTOs(List<PropertyService> propertyServices, PropertyServiceConvertCriteriaDTO convertCriteria);

	PropertyServiceDTO getPropertyServiceDTOById(Integer propertyServiceId);







}





