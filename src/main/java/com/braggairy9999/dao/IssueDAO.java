package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.Issue;





public interface IssueDAO extends GenericDAO<Issue, Integer> {
  
	List<Issue> findAll();
	






}


