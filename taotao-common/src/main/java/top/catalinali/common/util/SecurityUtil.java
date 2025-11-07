package top.catalinali.common.util;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;
import java.security.Security;
import java.util.Base64;

/**
 * <pre>
 * Description: 安全加密工具类，融合BCrypt双重加盐与国密SM4二次加密
 * Copyright: Copyright (c)2017
 * Author: lllx
 * Version: 1.0
 * Created at: 2023/10/10
 * </pre>
 */
public class SecurityUtil {

    // 国密SM4算法
    private static final String SM4_ALGORITHM = "SM4";
    private static final String SM4_TRANSFORMATION = "SM4/ECB/PKCS5Padding";
    private static final String BC_PROVIDER = "BC";

    // BCrypt加密器
    private static final BCryptPasswordEncoder bCryptEncoder = new BCryptPasswordEncoder();

    static {
        // 添加BouncyCastle作为安全提供者
        Security.addProvider(new BouncyCastleProvider());
    }

    /**
     * BCrypt加密
     * @param password 原始密码
     * @return 加密后的密码
     */
    public static String bcryptEncrypt(String password) {
        return bCryptEncoder.encode(password);
    }

    /**
     * BCrypt密码验证
     * @param rawPassword 原始密码
     * @param encodedPassword 加密后的密码
     * @return 是否匹配
     */
    public static boolean bcryptMatches(String rawPassword, String encodedPassword) {
        return bCryptEncoder.matches(rawPassword, encodedPassword);
    }

    /**
     * 生成SM4密钥
     * @return 密钥
     * @throws Exception 异常
     */
    public static SecretKey generateSM4Key() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(SM4_ALGORITHM, BC_PROVIDER);
        keyGenerator.init(128, new SecureRandom());
        return keyGenerator.generateKey();
    }

    /**
     * SM4加密
     * @param data 待加密数据
     * @param key 密钥
     * @return 加密后的数据（Base64编码）
     * @throws Exception 异常
     */
    public static String sm4Encrypt(String data, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance(SM4_TRANSFORMATION, BC_PROVIDER);
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encrypted = cipher.doFinal(data.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(encrypted);
    }

    /**
     * SM4解密
     * @param encryptedData 加密后的数据（Base64编码）
     * @param key 密钥
     * @return 解密后的数据
     * @throws Exception 异常
     */
    public static String sm4Decrypt(String encryptedData, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance(SM4_TRANSFORMATION, BC_PROVIDER);
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encryptedData));
        return new String(decrypted, "UTF-8");
    }

    /**
     * SM4加密（使用字符串密钥）
     * @param data 待加密数据
     * @param keyStr 密钥字符串（Base64编码）
     * @return 加密后的数据（Base64编码）
     * @throws Exception 异常
     */
    public static String sm4Encrypt(String data, String keyStr) throws Exception {
        SecretKey key = new SecretKeySpec(Base64.getDecoder().decode(keyStr), SM4_ALGORITHM);
        return sm4Encrypt(data, key);
    }

    /**
     * SM4解密（使用字符串密钥）
     * @param encryptedData 加密后的数据（Base64编码）
     * @param keyStr 密钥字符串（Base64编码）
     * @return 解密后的数据
     * @throws Exception 异常
     */
    public static String sm4Decrypt(String encryptedData, String keyStr) throws Exception {
        SecretKey key = new SecretKeySpec(Base64.getDecoder().decode(keyStr), SM4_ALGORITHM);
        return sm4Decrypt(encryptedData, key);
    }

    /**
     * 双重加密：先BCrypt加密，再SM4加密
     * @param password 原始密码
     * @param sm4Key SM4密钥
     * @return 双重加密后的密码
     * @throws Exception 异常
     */
    public static String doubleEncrypt(String password, SecretKey sm4Key) throws Exception {
        String bcryptPassword = bcryptEncrypt(password);
        return sm4Encrypt(bcryptPassword, sm4Key);
    }

    /**
     * 双重加密验证：先SM4解密，再BCrypt验证
     * @param rawPassword 原始密码
     * @param encryptedPassword 双重加密后的密码
     * @param sm4Key SM4密钥
     * @return 是否匹配
     * @throws Exception 异常
     */
    public static boolean doubleMatches(String rawPassword, String encryptedPassword, SecretKey sm4Key) throws Exception {
        String bcryptPassword = sm4Decrypt(encryptedPassword, sm4Key);
        return bcryptMatches(rawPassword, bcryptPassword);
    }

    /**
     * 生成SM4密钥字符串（Base64编码）
     * @return 密钥字符串
     * @throws Exception 异常
     */
    public static String generateSM4KeyString() throws Exception {
        SecretKey key = generateSM4Key();
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }
}