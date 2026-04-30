/**
 * 
 */
package com.mobile.traxxamsapi.controller;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mobile.traxxamsapi.encryption.AESencrypt_decrypt;
import com.mobile.traxxamsapi.encryption.EncrypterDecrypter;
import com.mobile.traxxamsapi.entity.LoginEntity;
import com.mobile.traxxamsapi.repository.LoginRepository;
import com.mobile.traxxamsapi.encryption.PasswordEncryption;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

/**
 * @author Aswin
 *
 */
@RestController
@RequestMapping(value="/Login")
public class LoginController {
	@Autowired
	private LoginRepository loginRepository;
	
	

	
	
	@PostMapping(value="/LoginToApp")
	public LoginEntity findUser(String login_name, String password){
		
		final String secretKey = "RCS19082019#1$@123";
		
		String IV="Rc$15AMST@2022Mb";
		System.out.println("Test Login Name Post man -->"+EncrypterDecrypter.encrypt("super",secretKey));
		System.out.println("Test Password  postman-->"+EncrypterDecrypter.encrypt("Dhl@1234",secretKey));






			//logger.info("User trying to login using encLoginName-->"+login_name+" and encLoginPass--> "+password+" as Password at--> "+ java.time.LocalDateTime.now());
			String DecryptedLoginName = EncrypterDecrypter.decrypt(login_name, secretKey) ;// encdec.DecryptString(login_name);
			String DecryptedPassword = EncrypterDecrypter.decrypt(password, secretKey) ;//encdec.DecryptString(password);
		//Dha@123

		System.out.println("DecryptedLoginName"+DecryptedLoginName);

			String DcyPass = PasswordEncryption.enc(DecryptedPassword);
		    String token = getJWTToken(DecryptedLoginName);
		    LoginEntity user = new LoginEntity();
		try {
		    user.setLogin_name(DecryptedLoginName);
			user.setAuth_token(token);
		}catch(Exception e) {
			System.out.println("Error in LoginToApp mappin-->"+e);
			//logger.info("Error in LoginToApp mapping"+e);
		}	
			
		return loginRepository.findUser(DecryptedLoginName, DcyPass);
		
	}
	private String getJWTToken(String username) {
		String secretKey = "RCS22092020#1$@163";
		List<GrantedAuthority> grantedAuthorities = AuthorityUtils
				.commaSeparatedStringToAuthorityList("ROLE_USER");
		
		String token = Jwts
				.builder()
				.setId("softtekJWT")
				.setSubject(username)
				.claim("authorities",
						grantedAuthorities.stream()
								.map(GrantedAuthority::getAuthority)
								.collect(Collectors.toList()))
				.setIssuedAt(new Date(System.currentTimeMillis()))
				
				.signWith(SignatureAlgorithm.HS512,
						secretKey.getBytes()).compact();

		return "Rcs " + token;

	}
}
