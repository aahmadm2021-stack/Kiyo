package com.juxiao.kiyo;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

// Source file: SourceFile
public abstract class a {
    static String a(String p0, String p1, String p2) {
        byte[] p1 = p1.getBytes();
        SecretKeySpec v0 = new SecretKeySpec(p1, "AES");
        Cipher p1 = Cipher.getInstance("AES/CBC/PKCS5Padding");
        byte[] p2 = p2.getBytes();
        IvParameterSpec v1 = new IvParameterSpec(p2);
        p1.init(2, v0, v1);
        byte[] p0 = Base64.decode(p0, 2);
        byte[] p0 = p1.doFinal(p0);
        String p1 = new String(p0, StandardCharsets.UTF_8);
        return p1;
    }

    static String b(String p0, String p1, String p2) {
        byte[] p1 = p1.getBytes();
        SecretKeySpec v0 = new SecretKeySpec(p1, "AES");
        Cipher p1 = Cipher.getInstance("AES/CBC/PKCS5Padding");
        byte[] p2 = p2.getBytes();
        IvParameterSpec v1 = new IvParameterSpec(p2);
        p1.init(1, v0, v1);
        byte[] p0 = p0.getBytes(StandardCharsets.UTF_8);
        byte[] p0 = p1.doFinal(p0);
        String p0 = Base64.encodeToString(p0, 2);
        return p0;
    }

}