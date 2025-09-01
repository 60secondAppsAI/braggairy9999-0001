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
import com.braggairy9999.dao.ResolutionDAO;
import com.braggairy9999.domain.Resolution;
import com.braggairy9999.dto.ResolutionDTO;
import com.braggairy9999.dto.ResolutionSearchDTO;
import com.braggairy9999.dto.ResolutionPageDTO;
import com.braggairy9999.dto.ResolutionConvertCriteriaDTO;
import com.braggairy9999.dto.common.RequestDTO;
import com.braggairy9999.dto.common.ResultDTO;
import com.braggairy9999.service.ResolutionService;
import com.braggairy9999.util.ControllerUtils;





@Service
public class ResolutionServiceImpl extends GenericServiceImpl<Resolution, Integer> implements ResolutionService {

    private final static Logger logger = LoggerFactory.getLogger(ResolutionServiceImpl.class);

	@Autowired
	ResolutionDAO resolutionDao;

	


	@Override
	public GenericDAO<Resolution, Integer> getDAO() {
		return (GenericDAO<Resolution, Integer>) resolutionDao;
	}
	
	public List<Resolution> findAll () {
		List<Resolution> resolutions = resolutionDao.findAll();
		
		return resolutions;	
		
	}

	public ResultDTO addResolution(ResolutionDTO resolutionDTO, RequestDTO requestDTO) {

		Resolution resolution = new Resolution();

		resolution.setResolutionId(resolutionDTO.getResolutionId());


		resolution.setIssueId(resolutionDTO.getIssueId());


		resolution.setResolvedDate(resolutionDTO.getResolvedDate());


		resolution.setComments(resolutionDTO.getComments());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		resolution = resolutionDao.save(resolution);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Resolution> getAllResolutions(Pageable pageable) {
		return resolutionDao.findAll(pageable);
	}

	public Page<Resolution> getAllResolutions(Specification<Resolution> spec, Pageable pageable) {
		return resolutionDao.findAll(spec, pageable);
	}

	public ResponseEntity<ResolutionPageDTO> getResolutions(ResolutionSearchDTO resolutionSearchDTO) {
	
			Integer resolutionId = resolutionSearchDTO.getResolutionId(); 
 			Integer issueId = resolutionSearchDTO.getIssueId(); 
   			String comments = resolutionSearchDTO.getComments(); 
 			String sortBy = resolutionSearchDTO.getSortBy();
			String sortOrder = resolutionSearchDTO.getSortOrder();
			String searchQuery = resolutionSearchDTO.getSearchQuery();
			Integer page = resolutionSearchDTO.getPage();
			Integer size = resolutionSearchDTO.getSize();

	        Specification<Resolution> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, resolutionId, "resolutionId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, issueId, "issueId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, comments, "comments"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("comments")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Resolution> resolutions = this.getAllResolutions(spec, pageable);
		
		//System.out.println(String.valueOf(resolutions.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(resolutions.getTotalPages()));
		
		List<Resolution> resolutionsList = resolutions.getContent();
		
		ResolutionConvertCriteriaDTO convertCriteria = new ResolutionConvertCriteriaDTO();
		List<ResolutionDTO> resolutionDTOs = this.convertResolutionsToResolutionDTOs(resolutionsList,convertCriteria);
		
		ResolutionPageDTO resolutionPageDTO = new ResolutionPageDTO();
		resolutionPageDTO.setResolutions(resolutionDTOs);
		resolutionPageDTO.setTotalElements(resolutions.getTotalElements());
		return ResponseEntity.ok(resolutionPageDTO);
	}

	public List<ResolutionDTO> convertResolutionsToResolutionDTOs(List<Resolution> resolutions, ResolutionConvertCriteriaDTO convertCriteria) {
		
		List<ResolutionDTO> resolutionDTOs = new ArrayList<ResolutionDTO>();
		
		for (Resolution resolution : resolutions) {
			resolutionDTOs.add(convertResolutionToResolutionDTO(resolution,convertCriteria));
		}
		
		return resolutionDTOs;

	}
	
	public ResolutionDTO convertResolutionToResolutionDTO(Resolution resolution, ResolutionConvertCriteriaDTO convertCriteria) {
		
		ResolutionDTO resolutionDTO = new ResolutionDTO();
		
		resolutionDTO.setResolutionId(resolution.getResolutionId());

	
		resolutionDTO.setIssueId(resolution.getIssueId());

	
		resolutionDTO.setResolvedDate(resolution.getResolvedDate());

	
		resolutionDTO.setComments(resolution.getComments());

	

		
		return resolutionDTO;
	}

	public ResultDTO updateResolution(ResolutionDTO resolutionDTO, RequestDTO requestDTO) {
		
		Resolution resolution = resolutionDao.getById(resolutionDTO.getResolutionId());

		resolution.setResolutionId(ControllerUtils.setValue(resolution.getResolutionId(), resolutionDTO.getResolutionId()));

		resolution.setIssueId(ControllerUtils.setValue(resolution.getIssueId(), resolutionDTO.getIssueId()));

		resolution.setResolvedDate(ControllerUtils.setValue(resolution.getResolvedDate(), resolutionDTO.getResolvedDate()));

		resolution.setComments(ControllerUtils.setValue(resolution.getComments(), resolutionDTO.getComments()));



        resolution = resolutionDao.save(resolution);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ResolutionDTO getResolutionDTOById(Integer resolutionId) {
	
		Resolution resolution = resolutionDao.getById(resolutionId);
			
		
		ResolutionConvertCriteriaDTO convertCriteria = new ResolutionConvertCriteriaDTO();
		return(this.convertResolutionToResolutionDTO(resolution,convertCriteria));
	}







}
