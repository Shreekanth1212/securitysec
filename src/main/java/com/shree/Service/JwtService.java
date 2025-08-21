package com.shree.Service;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	private String scrtky="";
	
	public JwtService() {
		try {
			KeyGenerator keygen=KeyGenerator.getInstance("HmacSHA256");
			SecretKey sk =keygen.generateKey();
			scrtky=Base64.getEncoder().encodeToString(sk.getEncoded());
			
			
			
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public String generateToken(String Username)
	
	{
		
		Map<String,Object>claims = new HashMap<>();
		
		
		return Jwts.builder().claims().add(claims)
				.subject(Username).issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis()+60*60*10)).and().signWith(getkey()).compact();
		
		
		
	}

	private Key getkey() {
	byte[]keybytes=Decoders.BASE64.decode(scrtky);
		return Keys.hmacShaKeyFor(keybytes);
	}
}
