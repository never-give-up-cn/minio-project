package com.wusuowei.oauthserver.ucenter.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.wusuowei.oauthserver.ucenter.mapper.UserMapper;
import com.wusuowei.oauthserver.ucenter.model.dto.UserExt;
import com.wusuowei.oauthserver.ucenter.model.po.User;
import com.wusuowei.oauthserver.ucenter.model.vo.AuthParamsVo;
import com.wusuowei.oauthserver.ucenter.service.AuthService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.io.UnsupportedEncodingException;
import java.time.LocalDateTime;
import java.util.Map;

@Service("gitee_authservice")
public class GiteeAuthServiceImpl implements AuthService {

    @Autowired
    UserMapper userMapper;

    @Value("${gitee.appid}")
    String appid;
    @Value("${gitee.secret}")
    String secret;

    @Value("${gitee.redirect-url}")
    String redirectUrl;

    @Autowired
    RestTemplate restTemplate;
//
//    @Autowired
//    XcUserRoleMapper userRoleMapper;

    @Autowired
    GiteeAuthServiceImpl currentProxy;

    //拿授权码申请令牌，查询用户
    public User giteeAuth(String code){
        //拿授权码获取access_token
        Map<String, String> access_token_map = getAccess_token(code);
        System.out.println(access_token_map);
        //得到令牌
        String access_token = access_token_map.get("access_token");
        //拿令牌获取用户信息
        Map<String, String> userinfo = getUserinfo(access_token);
        System.out.println(userinfo);
        //添加用户到数据库
        User user = currentProxy.addWxUser(userinfo);

        return user;
    }

    @Transactional
    public User addWxUser(Map userInfo_map) {

        //先取出unionid
        String unionid = userInfo_map.get("id").toString();
        //根据unionid查询数据库
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUnionid, unionid));
        if(user!=null){
            //该用户在系统存在
            return user;
        }
        user = new User();
        //用户id
//        UUID.randomUUID();
//        user.setId(id);
        user.setUnionid(unionid);
        //记录从微信得到的昵称
        String nickname = String.valueOf(userInfo_map.get("name"));
        try {
            nickname = new String(nickname.getBytes("ISO-8859-1"), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("昵称转换异常");
        }
        user.setNickName(nickname);
        user.setAvatar(userInfo_map.get("avatar_url").toString());
        user.setUsername(nickname);
        user.setEmail(userInfo_map.get("email").toString());
        user.setPassword(unionid);
        user.setStatus("1");//用户状态
        user.setCreateTime(LocalDateTime.now());
        userMapper.insert(user);
//        XcUserRole userRole = new XcUserRole();
//        userRole.setId(UUID.randomUUID().toString());
//        userRole.setUserId(id);
//        userRole.setRoleId("17");//学生角色
 //       userRoleMapper.insert(userRole);
        return user;

    }

    //请求微信获取令牌

    /**
     * 微信接口响应结果
     * {
     * "access_token":"ACCESS_TOKEN",
     * "expires_in":7200,
     * "refresh_token":"REFRESH_TOKEN",
     * "openid":"OPENID",
     * "scope":"SCOPE",
     * "unionid": "o6_bmasdasdsad6_2sgVt7hMZOPfL"
     * }
     */
    private Map<String, String> getAccess_token(String code) {
        String url_template = "https://gitee.com/oauth/token?grant_type=authorization_code" +
                "&client_id=%s" +
                "&client_secret=%s"  +
                "&code=%s" +
                "&redirect_uri=%s";
        String url = String.format(url_template, appid, secret, code,redirectUrl);
        //请求微信获取令牌
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, null, String.class);

        System.out.println(response);
        //得到响应串
        String responseString = response.getBody();
        //将json串转成map
        Map map = JSON.parseObject(responseString, Map.class);
        return map;
    }

    //携带令牌查询用户信息
    //http请求方式: GET
    //https://api.weixin.qq.com/sns/userinfo?access_token=ACCESS_TOKEN&openid=OPENID
    /**
     {
     "openid":"OPENID",
     "nickname":"NICKNAME",
     "sex":1,
     "province":"PROVINCE",
     "city":"CITY",
     "country":"COUNTRY",
     "headimgurl": "https://thirdwx.qlogo.cn/mmopen/g3MonUZtNHkdmzicIlibx6iaFqAc56vxLSUfpb6n5WKSYVY0ChQKkiaJSgQ1dZuTOgvLLrhJbERQQ4eMsv84eavHiaiceqxibJxCfHe/0",
     "privilege":[
     "PRIVILEGE1",
     "PRIVILEGE2"
     ],
     "unionid": " o6_bmasdasdsad6_2sgVt7hMZOPfL"

     }
    */
    private Map<String,String> getUserinfo(String access_token) {
        //请求微信查询用户信息
        String url_template = "https://gitee.com/api/v5/user?access_token=%s";
        String url = String.format(url_template,access_token);
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, null, String.class);
        String body = response.getBody();
        //将结果转成map
        Map map = JSON.parseObject(body, Map.class);
        return map;

    }

    //微信认证方法
    @Override
    public UserExt execute(AuthParamsVo authParamsVo) {
        //获取账号
        String unionId = authParamsVo.getUnionId();
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUnionid,unionId));
        if(user==null){
            throw new RuntimeException("用户不存在");
        }
        UserExt userExt = new UserExt();
        BeanUtils.copyProperties(user, userExt);

        return userExt;
    }
}
