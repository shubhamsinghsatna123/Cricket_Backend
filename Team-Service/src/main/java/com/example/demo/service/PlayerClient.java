package com.example.demo.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
@Component
@FeignClient(url="http://localhost:8082",name="Player-Service")
public interface PlayerClient {
	
	@DeleteMapping("/player/delete101/{id}")
	public ResponseEntity<String> deleteAll1(@PathVariable String id);

}
