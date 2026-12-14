package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public abstract class p {
    public static String a(Context context, String str) {
        ByteArrayInputStream byteArrayInputStream;
        try {
            try {
                PackageManager packageManager = context.getPackageManager();
                byteArrayInputStream = new ByteArrayInputStream(packageManager.getPackageInfo(packageManager.getPackagesForUid(context.getPackageManager().getApplicationInfo(str, 0).uid)[0], 64).signatures[0].toByteArray());
                try {
                    String strA = j3.a(CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream).getEncoded());
                    byteArrayInputStream.close();
                    return strA;
                } catch (Throwable unused) {
                    context = "";
                    if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                    return context;
                }
            } catch (Throwable unused2) {
                byteArrayInputStream = null;
            }
        } catch (Throwable unused3) {
        }
    }

    public static List b(File file) {
        ArrayList arrayList = new ArrayList();
        JarFile jarFile = new JarFile(file);
        try {
            Certificate[] certificateArrC = c(jarFile, jarFile.getJarEntry("AndroidManifest.xml"), new byte[8192]);
            if (certificateArrC != null) {
                for (Certificate certificate : certificateArrC) {
                    arrayList.add(j3.a(certificate.getEncoded()));
                }
            }
        } catch (Exception unused) {
        } finally {
            jarFile.close();
        }
        return arrayList;
    }

    public static Certificate[] c(JarFile jarFile, JarEntry jarEntry, byte[] bArr) throws Throwable {
        InputStream inputStream;
        InputStream inputStream2 = null;
        try {
            inputStream = jarFile.getInputStream(jarEntry);
            do {
                try {
                } catch (IOException unused) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } while (inputStream.read(bArr, 0, bArr.length) != -1);
            Certificate[] certificates = jarEntry != null ? jarEntry.getCertificates() : null;
            try {
                inputStream.close();
            } catch (IOException unused4) {
            }
            return certificates;
        } catch (IOException unused5) {
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}