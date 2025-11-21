package com.institution.insService;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.institution.insDao.InsDao;
import com.institution.insEntity.Institution;
//import com.institution.insRepository.InsRepository;

@Service
public class InsService {
	@Autowired
	InsDao sa;
	
	
	public String postData(List<Institution> i) {
		return sa.postData(i);
		
	}
	
	public List<Institution> getData() {
		return sa.getData();
	}
	
	public int maxSalary() {
		List<Institution> aa=sa.getData();
		
		int c=aa.stream().map(x->x.getFees()).max(Comparable::compareTo).get();
		return c;
		
	}
	
	
	public Institution maxObject() {
		List<Institution> b=sa.getData();
		
		Institution d=b.stream().max(Comparator.comparing(Institution::getFees)).get();
		return d;
		
	}
	
	public List<String> getLocation() {
		List<Institution> c=sa.getData();   
		
		List<String> e=c.stream().map(x->x.getLocation()).collect(Collectors.toList());
		return e;
	}
	
	public List<Institution> getName(String a){
		List<Institution>c=sa.getData();
	
		List<Institution> d=c.stream().filter(x->x.getName().equals(a)).collect(Collectors.toList());
		return d;
	}
	
	public List<Institution> getNames(int a,int b){
		List<Institution>c=sa.getData();
	
		List<Institution> d=c.stream().filter(x->x.getFees()>a && x.getFees()<b).collect(Collectors.toList());
		return d;
	}
	
	public Long getValue(String a,String b){
		List<Institution>c=sa.getData();
	
    Long y=c.stream().filter(x->x.getName().startsWith(a) || x.getName().endsWith(b)).count();
		return y ;
	}
	
	
	}
	

	


