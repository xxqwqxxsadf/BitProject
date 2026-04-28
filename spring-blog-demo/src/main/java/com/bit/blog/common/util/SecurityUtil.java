package com.bit.blog.common.util;

/*import ch.qos.logback.core.util.StringUtil;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class SecurityUtil {
    *//**
     * 加密
     * md5(salt+明文)
     * @return  盐值 + md5(盐值+明文)
     *//*
    public static String encrypt(String password){
        String salt = UUID.randomUUID().toString().replace("-","");
        String securityPassword = DigestUtils.md5DigestAsHex((salt + password).getBytes(StandardCharsets.UTF_8));
        return salt+securityPassword;
    }

    *//**
     * 验证
     * 数据库存储的是  盐值 + md5(盐值+明文)
     * @return
     *//*
    public static boolean verify(String inputPassword, String sqlPassword){
        if (!StringUtils.hasLength(inputPassword)){
            return false;
        }
        if (sqlPassword==null || sqlPassword.length()!=64){
            return false;
        }
        String salt= sqlPassword.substring(0,32);
        String securityPassword = DigestUtils.md5DigestAsHex((salt + inputPassword).getBytes(StandardCharsets.UTF_8));
        return sqlPassword.equals(salt+securityPassword);
    }


}*/

import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class SecurityUtil {

    //生成加密密码。
    public static String encrypt(String password) {
        String sta = UUID.randomUUID().toString().replace("-", "");  //生成uuid，随机字符
        return DigestUtils.md5DigestAsHex((password + sta).getBytes(StandardCharsets.UTF_8));
    }

    //明文在前，随机数在后。
    public static Boolean verify(String inputPassword, String sqlPassword) {
        if (inputPassword == null) {
            return false;
        }
        if (sqlPassword == null || sqlPassword.length() != 64) {
            return false;
        }
        String sta = sqlPassword.substring(0, 32);
        String md5 = DigestUtils.md5DigestAsHex((inputPassword + sta).getBytes(StandardCharsets.UTF_8));
        return md5.equals(sqlPassword.substring(32, 64));
    }
}
