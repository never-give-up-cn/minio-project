package com.wusuowei.oauthserver.auth.config;

import com.wusuowei.oauthserver.auth.exception.MyAccessDeniedHandler;
import com.wusuowei.oauthserver.auth.exception.MyAuthenticationEntryPoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
import org.springframework.security.oauth2.config.annotation.web.configuration.ResourceServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configurers.ResourceServerSecurityConfigurer;
import org.springframework.security.oauth2.provider.token.TokenStore;
import org.springframework.security.web.access.channel.ChannelProcessingFilter;
import org.springframework.web.filter.CorsFilter;


/**
 * @description 资源服务器配置
 * @author LGY
 * @date 2023/03/31 00:24
 * @version 1.0.0
 */
@Configuration
@EnableResourceServer//开启资源服务器
public class ResourceServerConfig extends ResourceServerConfigurerAdapter {

    @Autowired
    CorsFilter corsFilter;

    @Autowired
    TokenStore tokenStore;
    @Override
    public void configure(ResourceServerSecurityConfigurer resources) {

        resources.resourceId("ssodemo")
                .tokenStore(tokenStore)//令牌策略
                .authenticationEntryPoint(new MyAuthenticationEntryPoint())
                .accessDeniedHandler(new MyAccessDeniedHandler())
        ;
    }

    @Override
    public void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests().antMatchers( "/oauth/**","/user/check","/user/register").permitAll();
        http.csrf().disable()
                .authorizeRequests()
                .antMatchers("/**").authenticated()//所有/**的请求必须认证通过
                .and()
                .addFilterBefore(corsFilter, ChannelProcessingFilter.class)

        ;

    }
}
