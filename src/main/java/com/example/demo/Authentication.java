package com.example.demo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.time.Duration;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
@RestController
@RequestMapping("/post")
public class Authentication {
//	https://api.sellinademo.io
	
	static private String publicKey = "";      //set in application.properties
	static private String url = "https://prod.salescode.ai/signin";


	
	private static String initializePassword() throws InvalidKeyException, NoSuchPaddingException, NoSuchAlgorithmException {
	    try {
	        return encrypt(publicKey);
	    } catch (IllegalBlockSizeException | BadPaddingException e) {
	        e.printStackTrace();
	        return "ENCRYPTION_FAILED"; 
	    }
	}
	
	
	public static String encrypt(String publicKey) throws InvalidKeyException, NoSuchPaddingException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException {
		 long currentTimestamp = System.currentTimeMillis();
       String data = currentTimestamp + ":" + "123Applicate$";
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.ENCRYPT_MODE, getPublicKey(publicKey));
        return Base64.getEncoder().encodeToString(cipher.doFinal(data.getBytes()));
    }

   
	
	public static PublicKey getPublicKey(String base64PublicKey){
        PublicKey publicKey = null;
        try{
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(Base64.getDecoder().decode(base64PublicKey.getBytes()));
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            publicKey = keyFactory.generatePublic(keySpec);
            return publicKey;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (InvalidKeySpecException e) {
            e.printStackTrace();
        }
        return publicKey;
    }

	@PostMapping("/authenticate")
	public String signInToProd() throws InvalidKeyException, NoSuchPaddingException, NoSuchAlgorithmException {
		String url = "https://prod.salescode.ai";
		String lob = "niine";
//		niinedemo
		String password = initializePassword();
		System.out.println(password);
		
		String jsonBody = new ObjectMapper()
			    .createObjectNode()
			    .put("loginId", "integration_user")   //C010383, c11226, integration_user
			    .put("password", password)
			    .toString();
		
		System.out.println(url);
		
		try {
			HttpClient client = HttpClient.newBuilder()
					.connectTimeout(Duration.ofSeconds(100))
					.build();
			
			HttpRequest request = HttpRequest.newBuilder()
					.uri(URI.create(url + "/signin?lob=niine&nostore=true"))  //add "&nostore=true" for 'ckt' token (required for PostOrderStatusUpdate API)
					.header("Content-Type", "application/json")
					.header("lob", lob)
					.POST(HttpRequest.BodyPublishers.ofString(jsonBody))
					.build();
//			

			HttpResponse response = client.send(request, HttpResponse.BodyHandlers.ofString());
			 
			
			if(response.statusCode() >= 200 && response.statusCode()<300) {
	            String body = response.body().toString();
				
				ObjectMapper objectMapper = new ObjectMapper();
				JsonNode jsonNode = objectMapper.readTree(body);
				
				String bearerToken = jsonNode.get("token").asText();
				
				System.out.println(response);
				System.out.println((String) response.body());
//				(String) response.body()
				return bearerToken;
			}else {
				System.out.println("Error Http: " + response.statusCode() + " - " + response.body());
				String responseString = "Status Code: " + response.statusCode() + ", Body: " + response.body();
				return responseString;
			}
		} catch(Exception e) {
			e.printStackTrace();
			return "0";
		}
	}
}









//	public static String encrypt(String data, String publicKey) {
//		Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
//		cipher.init(Cipher.ENCRYPT_MODE, getPublicKey(publicKey));
//		return Base64.getEncoder().encodeToString(cipher.doFinal(data.getBytes()));
//	}
//
//	public static PublicKey getPublicKey(String base64PublicKey){
//	 PublicKey publicKey = null;
//	 try{
//	 X509EncodedKeySpec keySpec = new
//	X509EncodedKeySpec(Base64.getDecoder().decode(base64PublicKey.getBytes()));
//	 KeyFactory keyFactory = KeyFactory.getInstance("RSA");
//	 publicKey = keyFactory.generatePublic(keySpec);
//	 return publicKey;
//	 } catch (NoSuchAlgorithmException e) {
//	 e.printStackTrace();
//	 } catch (InvalidKeySpecException e) {
//	 e.printStackTrace();
//	 }
//	 return publicKey;
//	 }
