package com.braggairy9999.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.service.GenericService;
import com.braggairy9999.service.impl.GenericServiceImpl;
import com.braggairy9999.dao.PropertyServiceDAO;
import com.braggairy9999.domain.PropertyService;
import com.braggairy9999.dto.PropertyServiceDTO;
import com.braggairy9999.dto.PropertyServiceSearchDTO;
import com.braggairy9999.dto.PropertyServicePageDTO;
import com.braggairy9999.dto.PropertyServiceConvertCriteriaDTO;
import com.braggairy9999.dto.common.RequestDTO;
import com.braggairy9999.dto.common.ResultDTO;
import com.braggairy9999.service.PropertyServiceService;
import com.braggairy9999.util.ControllerUtils;





@Service
public class PropertyServiceServiceImpl extends GenericServiceImpl<PropertyService, Integer> implements PropertyServiceService {

    private final static Logger logger = LoggerFactory.getLogger(PropertyServiceServiceImpl.class);

	@Autowired
	PropertyServiceDAO propertyServiceDao;

	


	@Override
	public GenericDAO<PropertyService, Integer> getDAO() {
		return (GenericDAO<PropertyService, Integer>) propertyServiceDao;
	}
	
	public List<PropertyService> findAll () {
		List<PropertyService> propertyServices = propertyServiceDao.findAll();
		
		return propertyServices;	
		
	}

	public ResultDTO addPropertyService(PropertyServiceDTO propertyServiceDTO, RequestDTO requestDTO) {

		PropertyService propertyService = new PropertyService();

		propertyService.setPropertyServiceId(propertyServiceDTO.getPropertyServiceId());


		propertyService.setPropertyId(propertyServiceDTO.getPropertyId());


		propertyService.setServiceId(propertyServiceDTO.getServiceId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		propertyService = propertyServiceDao.save(propertyService);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PropertyService> getAllPropertyServices(Pageable pageable) {
		return propertyServiceDao.findAll(pageable);
	}

	public Page<PropertyService> getAllPropertyServices(Specification<PropertyService> spec, Pageable pageable) {
		return propertyServiceDao.findAll(spec, pageable);
	}

	public ResponseEntity<PropertyServicePageDTO> getPropertyServices(PropertyServiceSearchDTO propertyServiceSearchDTO) {
	
			Integer propertyServiceId = propertyServiceSearchDTO.getPropertyServiceId(); 
 			Integer propertyId = propertyServiceSearchDTO.getPropertyId(); 
 			Integer serviceId = propertyServiceSearchDTO.getServiceId(); 
 			String sortBy = propertyServiceSearchDTO.getSortBy();
			String sortOrder = propertyServiceSearchDTO.getSortOrder();
			String searchQuery = propertyServiceSearchDTO.getSearchQuery();
			Integer page = propertyServiceSearchDTO.getPage();
			Integer size = propertyServiceSearchDTO.getSize();

	        Specification<PropertyService> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, propertyServiceId, "propertyServiceId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, propertyId, "propertyId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, serviceId, "serviceId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<PropertyService> propertyServices = this.getAllPropertyServices(spec, pageable);
		
		//System.out.println(String.valueOf(propertyServices.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(propertyServices.getTotalPages()));
		
		List<PropertyService> propertyServicesList = propertyServices.getContent();
		
		PropertyServiceConvertCriteriaDTO convertCriteria = new PropertyServiceConvertCriteriaDTO();
		List<PropertyServiceDTO> propertyServiceDTOs = this.convertPropertyServicesToPropertyServiceDTOs(propertyServicesList,convertCriteria);
		
		PropertyServicePageDTO propertyServicePageDTO = new PropertyServicePageDTO();
		propertyServicePageDTO.setPropertyServices(propertyServiceDTOs);
		propertyServicePageDTO.setTotalElements(propertyServices.getTotalElements());
		return ResponseEntity.ok(propertyServicePageDTO);
	}

	public List<PropertyServiceDTO> convertPropertyServicesToPropertyServiceDTOs(List<PropertyService> propertyServices, PropertyServiceConvertCriteriaDTO convertCriteria) {
		
		List<PropertyServiceDTO> propertyServiceDTOs = new ArrayList<PropertyServiceDTO>();
		
		for (PropertyService propertyService : propertyServices) {
			propertyServiceDTOs.add(convertPropertyServiceToPropertyServiceDTO(propertyService,convertCriteria));
		}
		
		return propertyServiceDTOs;

	}
	
	public PropertyServiceDTO convertPropertyServiceToPropertyServiceDTO(PropertyService propertyService, PropertyServiceConvertCriteriaDTO convertCriteria) {
		
		PropertyServiceDTO propertyServiceDTO = new PropertyServiceDTO();
		
		propertyServiceDTO.setPropertyServiceId(propertyService.getPropertyServiceId());

	
		propertyServiceDTO.setPropertyId(propertyService.getPropertyId());

	
		propertyServiceDTO.setServiceId(propertyService.getServiceId());

	

		
		return propertyServiceDTO;
	}

	public ResultDTO updatePropertyService(PropertyServiceDTO propertyServiceDTO, RequestDTO requestDTO) {
		
		PropertyService propertyService = propertyServiceDao.getById(propertyServiceDTO.getPropertyServiceId());

		propertyService.setPropertyServiceId(ControllerUtils.setValue(propertyService.getPropertyServiceId(), propertyServiceDTO.getPropertyServiceId()));

		propertyService.setPropertyId(ControllerUtils.setValue(propertyService.getPropertyId(), propertyServiceDTO.getPropertyId()));

		propertyService.setServiceId(ControllerUtils.setValue(propertyService.getServiceId(), propertyServiceDTO.getServiceId()));



        propertyService = propertyServiceDao.save(propertyService);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PropertyServiceDTO getPropertyServiceDTOById(Integer propertyServiceId) {
	
		PropertyService propertyService = propertyServiceDao.getById(propertyServiceId);
			
		
		PropertyServiceConvertCriteriaDTO convertCriteria = new PropertyServiceConvertCriteriaDTO();
		return(this.convertPropertyServiceToPropertyServiceDTO(propertyService,convertCriteria));
	}







}
