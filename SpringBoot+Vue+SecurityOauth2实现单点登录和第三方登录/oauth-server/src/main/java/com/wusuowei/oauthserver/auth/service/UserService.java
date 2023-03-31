package com.wusuowei.oauthserver.auth.service;

import com.wusuowei.oauthserver.auth.model.User;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {
    

    
    @Override
    public UserDetails loadUserByUsername(String s) throws UsernameNotFoundException {

        System.out.println(s);
        return new User("admin","", AuthorityUtils.commaSeparatedStringToAuthorityList("admin"));
    }
}
