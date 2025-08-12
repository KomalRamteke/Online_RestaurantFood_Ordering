package com.restaurant.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.config.JwtProvider;
import com.restaurant.model.Cart;
import com.restaurant.model.User;
import com.restaurant.repo.CartRepository;
import com.restaurant.repo.UserRepository;
import com.restaurant.response.AuthResponse;
import com.restaurant.service.CustomUserDetailService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private JwtProvider  jwtProvider;
	@Autowired
	private CustomUserDetailService customUserDetailService;
	@Autowired
	private CartRepository cartRepository;
	
	public ResponseEntity<AuthResponse> createUserHandler(@RequestBody User user)
	{
		User isEmailExist=userRepository.findByEmail((user.getEmail());
		if(isEmailExist !=null)
		{
		throw new Exception("email is already used with another account");
		}
		User createdUser=new User();
		createdUser.setEmail(user.getEmail());
		createdUser.setName(user.getName());
		createdUser.setRole(user.getRole());
		createdUser.setPassword(PasswordEncoder.encode(user.getPassword()));
		User saveUser=userRepository.save(createdUser);
		Cart cart=new Cart();
		cart.setCustomer(saveUser);
		cartRepository.save(cart);
		Authentication authentication=new UsernamePasswordAuthenticationToken(user.getEmail(),user.getPassword());
		SecurityContextHolder.getContext().setAuthentication(authentication);
		String jwt=jwtProvider.genateToken(authentication);
		Authentication
		
		return null;
		
		
	}
	

}
