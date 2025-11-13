package com.mika.auth_code_flow;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public String home(OAuth2AuthenticationToken token) {
        String name = token.getPrincipal().getAttribute("name");
        String email = token.getPrincipal().getAttribute("email");
        String roles = token.getPrincipal().getAuthorities().toString();
        return "Welcome, " + name + "! Your email is " + email + " and your roles are " + roles + ".";
       
    }
}
