package com.institution.insController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.institution.insEntity.Institution;
import com.institution.insService.InsService;

@RestController
public class InsController {
	
	@Autowired
	InsService ic;
	
	
@PostMapping(value="postdata")
public String postData(@RequestBody List<Institution> i) {
	return ic.postData(i);	
}

@GetMapping(value="getdata")
public List<Institution> getData() {
	return ic.getData();
}


@GetMapping(value="maxSalary")
public int maxSalary() {
	return ic.maxSalary();
}



@GetMapping(value="maxObject")
public Institution maxObject() {
	
	return ic.maxObject();
}

@GetMapping(value="getLocation")
public List<String> getLocation() {
	
	return ic.getLocation();

}

@GetMapping(value="getName/{a}")
public List<Institution>getName(@PathVariable String a){
	
	return ic.getName(a);

	
}
@GetMapping(value="getNames/{a}/{b}")
public List<Institution>getNames(@PathVariable int a,@PathVariable int b){
	
	return ic.getNames(a,b);

	
}

@GetMapping(value="getValue/{a}/{b}")
public Long getValue(@PathVariable String a,@PathVariable String b){
	 
	return ic.getValue(a,b);

	
}


}




	
	
	


