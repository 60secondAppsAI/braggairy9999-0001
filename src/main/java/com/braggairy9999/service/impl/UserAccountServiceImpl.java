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
import com.braggairy9999.dao.UserAccountDAO;
import com.braggairy9999.domain.UserAccount;
import com.braggairy9999.dto.UserAccountDTO;
import com.braggairy9999.dto.UserAccountSearchDTO;
import com.braggairy9999.dto.UserAccountPageDTO;
import com.braggairy9999.dto.UserAccountConvertCriteriaDTO;
import com.braggairy9999.dto.common.RequestDTO;
import com.braggairy9999.dto.common.ResultDTO;
import com.braggairy9999.service.UserAccountService;
import com.braggairy9999.util.ControllerUtils;





@Service
public class UserAccountServiceImpl extends GenericServiceImpl<UserAccount, Integer> implements UserAccountService {

    private final static Logger logger = LoggerFactory.getLogger(UserAccountServiceImpl.class);

	@Autowired
	UserAccountDAO userAccountDao;

	


	@Override
	public GenericDAO<UserAccount, Integer> getDAO() {
		return (GenericDAO<UserAccount, Integer>) userAccountDao;
	}
	
	public List<UserAccount> findAll () {
		List<UserAccount> userAccounts = userAccountDao.findAll();
		
		return userAccounts;	
		
	}

	public ResultDTO addUserAccount(UserAccountDTO userAccountDTO, RequestDTO requestDTO) {

		UserAccount userAccount = new UserAccount();

		userAccount.setUserAccountId(userAccountDTO.getUserAccountId());


		userAccount.setUserId(userAccountDTO.getUserId());


		userAccount.setUsername(userAccountDTO.getUsername());


		userAccount.setPasswordHash(userAccountDTO.getPasswordHash());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		userAccount = userAccountDao.save(userAccount);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<UserAccount> getAllUserAccounts(Pageable pageable) {
		return userAccountDao.findAll(pageable);
	}

	public Page<UserAccount> getAllUserAccounts(Specification<UserAccount> spec, Pageable pageable) {
		return userAccountDao.findAll(spec, pageable);
	}

	public ResponseEntity<UserAccountPageDTO> getUserAccounts(UserAccountSearchDTO userAccountSearchDTO) {
	
			Integer userAccountId = userAccountSearchDTO.getUserAccountId(); 
 			Integer userId = userAccountSearchDTO.getUserId(); 
 			String username = userAccountSearchDTO.getUsername(); 
 			String passwordHash = userAccountSearchDTO.getPasswordHash(); 
 			String sortBy = userAccountSearchDTO.getSortBy();
			String sortOrder = userAccountSearchDTO.getSortOrder();
			String searchQuery = userAccountSearchDTO.getSearchQuery();
			Integer page = userAccountSearchDTO.getPage();
			Integer size = userAccountSearchDTO.getSize();

	        Specification<UserAccount> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, userAccountId, "userAccountId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, userId, "userId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, username, "username"); 
			
			spec = ControllerUtils.andIfNecessary(spec, passwordHash, "passwordHash"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("username")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("passwordHash")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<UserAccount> userAccounts = this.getAllUserAccounts(spec, pageable);
		
		//System.out.println(String.valueOf(userAccounts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(userAccounts.getTotalPages()));
		
		List<UserAccount> userAccountsList = userAccounts.getContent();
		
		UserAccountConvertCriteriaDTO convertCriteria = new UserAccountConvertCriteriaDTO();
		List<UserAccountDTO> userAccountDTOs = this.convertUserAccountsToUserAccountDTOs(userAccountsList,convertCriteria);
		
		UserAccountPageDTO userAccountPageDTO = new UserAccountPageDTO();
		userAccountPageDTO.setUserAccounts(userAccountDTOs);
		userAccountPageDTO.setTotalElements(userAccounts.getTotalElements());
		return ResponseEntity.ok(userAccountPageDTO);
	}

	public List<UserAccountDTO> convertUserAccountsToUserAccountDTOs(List<UserAccount> userAccounts, UserAccountConvertCriteriaDTO convertCriteria) {
		
		List<UserAccountDTO> userAccountDTOs = new ArrayList<UserAccountDTO>();
		
		for (UserAccount userAccount : userAccounts) {
			userAccountDTOs.add(convertUserAccountToUserAccountDTO(userAccount,convertCriteria));
		}
		
		return userAccountDTOs;

	}
	
	public UserAccountDTO convertUserAccountToUserAccountDTO(UserAccount userAccount, UserAccountConvertCriteriaDTO convertCriteria) {
		
		UserAccountDTO userAccountDTO = new UserAccountDTO();
		
		userAccountDTO.setUserAccountId(userAccount.getUserAccountId());

	
		userAccountDTO.setUserId(userAccount.getUserId());

	
		userAccountDTO.setUsername(userAccount.getUsername());

	
		userAccountDTO.setPasswordHash(userAccount.getPasswordHash());

	

		
		return userAccountDTO;
	}

	public ResultDTO updateUserAccount(UserAccountDTO userAccountDTO, RequestDTO requestDTO) {
		
		UserAccount userAccount = userAccountDao.getById(userAccountDTO.getUserAccountId());

		userAccount.setUserAccountId(ControllerUtils.setValue(userAccount.getUserAccountId(), userAccountDTO.getUserAccountId()));

		userAccount.setUserId(ControllerUtils.setValue(userAccount.getUserId(), userAccountDTO.getUserId()));

		userAccount.setUsername(ControllerUtils.setValue(userAccount.getUsername(), userAccountDTO.getUsername()));

		userAccount.setPasswordHash(ControllerUtils.setValue(userAccount.getPasswordHash(), userAccountDTO.getPasswordHash()));



        userAccount = userAccountDao.save(userAccount);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public UserAccountDTO getUserAccountDTOById(Integer userAccountId) {
	
		UserAccount userAccount = userAccountDao.getById(userAccountId);
			
		
		UserAccountConvertCriteriaDTO convertCriteria = new UserAccountConvertCriteriaDTO();
		return(this.convertUserAccountToUserAccountDTO(userAccount,convertCriteria));
	}







}
