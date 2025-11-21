package com.institution.insDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.institution.insEntity.Institution;
import com.institution.insRepository.InsRepository;

@Repository
public class InsDao {
	@Autowired
	InsRepository ie;
	
	
	public String postData(List<Institution> i) {
		ie.saveAll(i);
		return "Saved Sucessfully";
	}
	
	public List<Institution> getData() {
		List<Institution> a =ie.findAll();
		return a;
	}
	
	

	

}
