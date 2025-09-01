package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.Image;





public interface ImageDAO extends GenericDAO<Image, Integer> {
  
	List<Image> findAll();
	






}


