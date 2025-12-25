package com;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RestTemplate1 {
	@Autowired
	RestTemplate rt;
	
	@GetMapping(value="/getthis")
	public String get() {
		String url="http://localhost:8080/get";
		ResponseEntity<String>x=rt.exchange(url,HttpMethod.GET,null,String.class);
		String x1=x.getBody();
		return x1;
		
	}
	@GetMapping(value="/getget")
	public String gett() {
		String url="http://localhost:8080/getName/Vino";
		ResponseEntity<String>x=rt.exchange(url, HttpMethod.GET,null,String.class);
		String x1=x.getBody();
		return x1;
	}
	@GetMapping(value="/getAll")
	public List<EmployeePojo> getEmp(){
		String url="http://localhost:8090/emp/api/getMed";
		ResponseEntity<List<EmployeePojo>>aa=rt.exchange(url, HttpMethod.GET,null,new ParameterizedTypeReference
				<List<EmployeePojo>>() {});
		List<EmployeePojo>bb=aa.getBody();
		return bb;
	}
	@GetMapping(value="/getUp/{name}")
	public List<Integer> getDump(@PathVariable String name){
		String url="http://localhost:8090/emp/api/getNam/";
		ResponseEntity<List<Integer>>cc=rt.exchange(url+name, HttpMethod.GET,null,new ParameterizedTypeReference
			<List<Integer>>	() {});
		List<Integer>dd=cc.getBody();
		return dd;
	}

}
