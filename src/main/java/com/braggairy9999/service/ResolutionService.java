package com.braggairy9999.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy9999.domain.Resolution;
import com.braggairy9999.dto.ResolutionDTO;
import com.braggairy9999.dto.ResolutionSearchDTO;
import com.braggairy9999.dto.ResolutionPageDTO;
import com.braggairy9999.dto.ResolutionConvertCriteriaDTO;
import com.braggairy9999.service.GenericService;
import com.braggairy9999.dto.common.RequestDTO;
import com.braggairy9999.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ResolutionService extends GenericService<Resolution, Integer> {

	List<Resolution> findAll();

	ResultDTO addResolution(ResolutionDTO resolutionDTO, RequestDTO requestDTO);

	ResultDTO updateResolution(ResolutionDTO resolutionDTO, RequestDTO requestDTO);

    Page<Resolution> getAllResolutions(Pageable pageable);

    Page<Resolution> getAllResolutions(Specification<Resolution> spec, Pageable pageable);

	ResponseEntity<ResolutionPageDTO> getResolutions(ResolutionSearchDTO resolutionSearchDTO);
	
	List<ResolutionDTO> convertResolutionsToResolutionDTOs(List<Resolution> resolutions, ResolutionConvertCriteriaDTO convertCriteria);

	ResolutionDTO getResolutionDTOById(Integer resolutionId);







}





