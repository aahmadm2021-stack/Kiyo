package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

public abstract class r {
    public static boolean a() {
        try {
            Enumeration networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return false;
            }
            for (NetworkInterface networkInterface : Collections.list(networkInterfaces)) {
                if (networkInterface.isUp() && networkInterface.getInterfaceAddresses().size() != 0 && networkInterface.getName().matches("tun\\d+")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean b(Context context) {
        List<WifiConfiguration> configuredNetworks;
        if (!TextUtils.isEmpty(System.getProperty("http.proxyHost")) && !TextUtils.equals(System.getProperty("http.proxyPort"), "-1")) {
            return true;
        }
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (m.a(context, "android.permission.ACCESS_WIFI_STATE") != 0) {
            return false;
        }
        try {
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            if (connectionInfo != null && connectionInfo.getNetworkId() != -1) {
                Object objInvoke = null;
                try {
                    configuredNetworks = wifiManager.getConfiguredNetworks();
                } catch (Throwable unused) {
                    configuredNetworks = null;
                }
                if (configuredNetworks == null) {
                    return false;
                }
                int networkId = connectionInfo.getNetworkId();
                for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                    if (wifiConfiguration.networkId == networkId) {
                        try {
                            Method methodC = u.c(WifiConfiguration.class, "getProxySettings", new Class[0]);
                            if (methodC != null) {
                                objInvoke = methodC.invoke(wifiConfiguration, new Object[0]);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        Object objB = u.b("android.net.IpConfiguration$ProxySettings", "STATIC");
                        if (objB != null && objB == objInvoke) {
                            return true;
                        }
                        Object objB2 = u.b("android.net.IpConfiguration$ProxySettings", "PAC");
                        if (objB2 == null || objB2 != objInvoke) {
                            break;
                        }
                        return true;
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return false;
    }
}