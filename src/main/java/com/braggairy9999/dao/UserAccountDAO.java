package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.UserAccount;





public interface UserAccountDAO extends GenericDAO<UserAccount, Integer> {
  
	List<UserAccount> findAll();
	






}


