package com.example.demo;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;

import javax.crypto.NoSuchPaddingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/get")
public class GetPrimary {
	
	@Autowired
	private Authentication authenticator;
	
	@Operation(summary = "Fetch All Orders.", 
            description = "Endpoint to fetch all the orders")
	@GetMapping("/GetPrimaryOrders")
    public String GetPrimaryOrders() throws InvalidKeyException, NoSuchPaddingException, NoSuchAlgorithmException {
		
		String url = "https://prod.salescode.ai/v2/orders?type=primary";
		String token = authenticator.signInToProd();
		String bearerToken = "Bearer " + token;
		

		
		String params = url + "&" + 
		                "size=1000" + "&" + 
				         "sort=creationTime:desc"+ "&" + 
		                 "transformerOut=SpecificOrderDataTransformer" + "&" + 
				         "source=portal" + "&" + 
		                 "filter=type%3Aprimary";
		
		HttpClient client = HttpClient.newBuilder()
				.connectTimeout(Duration.ofSeconds(100))
				.build();
		
		if(token == "0") {
		     return "Failed at Authentication Itself.";
		}
		
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create(params))
				.header("Content-Type", "application/json")
				.header("Authorization", bearerToken)
				.GET()
				.build();
		
		try {
			HttpResponse response = client.send(request, HttpResponse.BodyHandlers.ofString());
			
			if(response.statusCode() >= 200 && response.statusCode()<300) {
				System.out.println(response.body());
				System.out.println(bearerToken);
				return response.body().toString();
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return e.toString();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return e.toString();
		}
		
		return "Request Failed.";
	}
}
