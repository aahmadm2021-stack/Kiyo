package com.juxiao.library_utils;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

// Source file: SourceFile
public class DeviceUuidFactory {
    protected static final String PREFS_DEVICE_ID;
    protected static final String PREFS_FILE;
    private static String deviceId;

    static {
        return;
    }

    public DeviceUuidFactory() {
        super();
    }

    public static String generatorUuid(android.content.Context p0) {
        SharedPreferences p0 = p0.getSharedPreferences("device_id.xml", 0);
        UUID v0 = UUID.randomUUID();
        String v0 = v0.toString();
        SharedPreferences$Editor p0 = p0.edit();
        SharedPreferences$Editor p0 = p0.putString("device_id", v0);
        p0.apply();
        return v0;
    }

    @SuppressLint({"MissingPermission"})
    public static String getDeviceId(android.content.Context p0) {
        synchronized (DeviceUuidFactory.class) {
            try {
                boolean v1 = TextUtils.isEmpty(DeviceUuidFactory.deviceId);
                if (v1 != 0) {
                    SharedPreferences v1 = p0.getSharedPreferences("device_id.xml", 0);
                    String v2 = v1.getString("device_id", 0);
                    if (v2 != 0) {
                        UUID v1 = UUID.fromString(v2);
                    } else {
                        ContentResolver v2 = p0.getContentResolver();
                        String v2 = Settings$Secure.getString(v2, "android_id");
                        boolean v3 = "9774d56d682e549c".equals(v2);
                        if (v3 == 0) {
                            byte[] v2 = v2.getBytes(StandardCharsets.UTF_8);
                            UUID v2 = UUID.nameUUIDFromBytes(v2);
                        } else {
                            Object v2 = p0.getSystemService("phone");
                            String v2 = ((TelephonyManager) v2).getDeviceId();
                            if (v2 != 0) {
                                byte[] v2 = v2.getBytes(StandardCharsets.UTF_8);
                                UUID v2 = UUID.nameUUIDFromBytes(v2);
                            } else {
                                UUID v2 = UUID.randomUUID();
                            }
                        }
                        SharedPreferences$Editor v1 = v1.edit();
                        String v4 = v2.toString();
                        SharedPreferences$Editor v1 = v1.putString("device_id", v4);
                        v1.apply();
                    }
                    if (v2 == 0) {
                        String p0 = DeviceUuidFactory.generatorUuid(p0);
                        DeviceUuidFactory.deviceId = p0;
                    } else {
                        String p0 = v2.toString();
                        DeviceUuidFactory.deviceId = p0;
                    }
                }
            }
            return DeviceUuidFactory.deviceId;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    @SuppressLint({"MissingPermission"})
    public static String getPhoneIMEI(android.content.Context p0) {
        try {
            Object p0 = p0.getSystemService("phone");
            String p0 = ((TelephonyManager) p0).getSubscriberId();
        }
        if (p0 == 0) {
        } else {
        }
        return p0;
        catch (Exception e) {
            e.printStackTrace();
            return p0;
        }
    }

}