package com.onesignal;

import android.net.TrafficStats;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.Scanner;

// Source file: SourceFile
class OneSignalRestClient {
    private static final String BASE_URL;
    static final String CACHE_KEY_GET_TAGS;
    static final String CACHE_KEY_REMOTE_PARAMS;
    private static final int GET_TIMEOUT;
    private static final String OS_ACCEPT_HEADER;
    private static final String OS_API_VERSION;
    private static final int THREAD_ID;
    private static final int TIMEOUT;

    OneSignalRestClient() {
        super();
    }

    static void access$000(String p0, String p1, org.json.JSONObject p2, com.onesignal.OneSignalRestClient$ResponseHandler p3, int p4, String p5) {
        OneSignalRestClient.makeRequest(p0, p1, p2, p3, p4, p5);
    }

    static Thread access$100(String p0, String p1, org.json.JSONObject p2, com.onesignal.OneSignalRestClient$ResponseHandler p3, int p4, String p5) {
        Thread p0 = OneSignalRestClient.startHTTPConnection(p0, p1, p2, p3, p4, p5);
        return p0;
    }

    private static Thread callResponseHandlerOnFailure(com.onesignal.OneSignalRestClient$ResponseHandler p0, int p1, String p2, Throwable p3) {
        if (p0 == 0) {
            return 0;
        }
        OneSignalRestClient$6 v1 = new OneSignalRestClient$6(0, p1, p2, p3);
        Thread v0 = new Thread(v1, "OS_REST_FAILURE_CALLBACK");
        v0.start();
        return v0;
    }

    private static Thread callResponseHandlerOnSuccess(com.onesignal.OneSignalRestClient$ResponseHandler p0, String p1) {
        if (p0 == 0) {
            return 0;
        }
        OneSignalRestClient$5 v1 = new OneSignalRestClient$5(0, p1);
        Thread v0 = new Thread(v1, "OS_REST_SUCCESS_CALLBACK");
        v0.start();
        return v0;
    }

    public static void get(String p0, com.onesignal.OneSignalRestClient$ResponseHandler p1, String p2) {
        OneSignalRestClient$3 v1 = new OneSignalRestClient$3(p0, p1, p2);
        Thread v0 = new Thread(v1, "OS_REST_ASYNC_GET");
        v0.start();
    }

    public static void getSync(String p0, com.onesignal.OneSignalRestClient$ResponseHandler p1, String p2) {
        OneSignalRestClient.makeRequest(p0, 0, 0, p1, 60000, p2);
    }

    private static int getThreadTimeout(int p0) {
        return (p0 + 5000);
    }

    private static void makeRequest(String p0, String p1, org.json.JSONObject p2, com.onesignal.OneSignalRestClient$ResponseHandler p3, int p4, String p5) {
        boolean v1 = OSUtils.isRunningOnMainThread();
        if (v1 == 0) {
            if (p1 != 0) {
                boolean v1 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(0);
                if (v1 != 0) {
                    return;
                }
            }
            new OneSignalRestClient$4().<init>(new Thread[][1], p0, p1, p2, p3, p4, p5);
            Thread v10 = new Thread(new OneSignalRestClient$4(), "OS_HTTPConnection");
            v10.start();
            try {
                int v0 = OneSignalRestClient.getThreadTimeout(p4);
                v10.join(((long) v0), new OneSignalRestClient$4());
                Thread$State v0 = v10.getState();
                if (v0 != Thread$State.TERMINATED) {
                    v10.interrupt();
                }
                if (new Thread[][1][0] != 0) {
                    new Thread[][1][0].join();
                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                    return;
                    StringBuilder v2 = new StringBuilder();
                    v2.append("Method: ");
                    v2.append(p1);
                    v2.append(" was called from the Main Thread!");
                    String v0 = v2.toString();
                    OSThrowable$OSMainThreadException v1 = new OSThrowable$OSMainThreadException(v0);
                    throw v1;
                }
            }
        }
    }

    private static java.net.HttpURLConnection newHttpURLConnection(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("https://api.onesignal.com/");
        v1.append(p0);
        String p0 = v1.toString();
        URL v0 = new URL(p0);
        URLConnection p0 = v0.openConnection();
        return ((HttpURLConnection) p0);
    }

    public static void post(String p0, org.json.JSONObject p1, com.onesignal.OneSignalRestClient$ResponseHandler p2) {
        OneSignalRestClient$2 v1 = new OneSignalRestClient$2(p0, p1, p2);
        Thread v0 = new Thread(v1, "OS_REST_ASYNC_POST");
        v0.start();
    }

    public static void postSync(String p0, org.json.JSONObject p1, com.onesignal.OneSignalRestClient$ResponseHandler p2) {
        OneSignalRestClient.makeRequest(p0, "POST", p1, p2, 120000, 0);
    }

    public static void put(String p0, org.json.JSONObject p1, com.onesignal.OneSignalRestClient$ResponseHandler p2) {
        OneSignalRestClient$1 v1 = new OneSignalRestClient$1(p0, p1, p2);
        Thread v0 = new Thread(v1, "OS_REST_ASYNC_PUT");
        v0.start();
    }

    public static void putSync(String p0, org.json.JSONObject p1, com.onesignal.OneSignalRestClient$ResponseHandler p2) {
        OneSignalRestClient.makeRequest(p0, "PUT", p1, p2, 120000, 0);
    }

    private static Thread startHTTPConnection(String p0, String p1, org.json.JSONObject p2, com.onesignal.OneSignalRestClient$ResponseHandler p3, int p4, String p5) {
        if (Build$VERSION.SDK_INT >= 26) {
            TrafficStats.setThreadStatsTag(10000);
        }
        try {
            StringBuilder v9 = new StringBuilder();
            v9.append("OneSignalRestClient: Making request to: https://api.onesignal.com/");
            v9.append(p0);
            String v9 = v9.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v9);
            HttpURLConnection v9 = OneSignalRestClient.newHttpURLConnection(p0);
        }
        try {
            v9.setUseCaches(0);
            v9.setConnectTimeout(p4);
            v9.setReadTimeout(p4);
            StringBuilder v10 = new StringBuilder();
            v10.append("onesignal/android/");
            String v11 = OneSignal.getSdkVersionRaw();
            v10.append(v11);
            String v10 = v10.toString();
            v9.setRequestProperty("SDK-Version", v10);
            v9.setRequestProperty("Accept", "application/vnd.onesignal.v1+json");
            if (p2 != 0) {
                v9.setDoInput(1);
            }
            if (p1 != 0) {
                v9.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                v9.setRequestMethod(p1);
                v9.setDoOutput(1);
            }
        }
        if (p2 != 0) {
            try {
                String v10 = JSONUtils.toUnescapedEUIDString(p2);
                StringBuilder v11 = new StringBuilder();
                v11.append("OneSignalRestClient: ");
                v11.append(p1);
                v11.append(" SEND JSON: ");
                v11.append(v10);
                String v11 = v11.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v11);
                byte[] v10 = v10.getBytes("UTF-8");
                v9.setFixedLengthStreamingMode(v10.length);
                OutputStream v11 = v9.getOutputStream();
                v11.write(v10);
            }
        }
        if (p5 != 0) {
            try {
                StringBuilder v12 = new StringBuilder();
                v12.append("PREFS_OS_ETAG_PREFIX_");
                v12.append(p5);
                String v12 = v12.toString();
                String v11 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, v12, 0);
                if (v11 != 0) {
                    v9.setRequestProperty("if-none-match", v11);
                    StringBuilder v12 = new StringBuilder();
                    v12.append("OneSignalRestClient: Adding header if-none-match: ");
                    v12.append(v11);
                    String v11 = v12.toString();
                    OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v11);
                }
            }
            int v6 = v9.getResponseCode();
        }
        try {
            StringBuilder v12 = new StringBuilder();
            v12.append("OneSignalRestClient: After con.getResponseCode to: https://api.onesignal.com/");
            v12.append(p0);
            String v12 = v12.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, v12);
        }
        if (v6 != 200) {
            if (v6 != 202) {
                if (v6 != 304) {
                    try {
                        StringBuilder v4 = new StringBuilder();
                        v4.append("OneSignalRestClient: Failed request to: https://api.onesignal.com/");
                        v4.append(p0);
                        String v0 = v4.toString();
                        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v0);
                        InputStream v0 = v9.getErrorStream();
                        if (v0 == 0) {
                            InputStream v0 = v9.getInputStream();
                        }
                        if (v0 != 0) {
                            Scanner v4 = new Scanner(v0, "UTF-8");
                            Scanner v0 = v4.useDelimiter("\\A");
                            boolean v0 = v0.hasNext();
                            if (v0 != 0) {
                                String v13 = v4.next();
                            }
                            v4.close();
                            StringBuilder v3 = new StringBuilder();
                            v3.append("OneSignalRestClient: ");
                            v3.append(p1);
                            v3.append(" RECEIVED JSON: ");
                            v3.append(v13);
                            String v3 = v3.toString();
                            OneSignal.Log(OneSignal$LOG_LEVEL.WARN, v3);
                        } else {
                            StringBuilder v3 = new StringBuilder();
                            v3.append("OneSignalRestClient: ");
                            v3.append(p1);
                            v3.append(" HTTP Code: ");
                            v3.append(v6);
                            v3.append(" No response body!");
                            String v3 = v3.toString();
                            OneSignal.Log(OneSignal$LOG_LEVEL.WARN, v3);
                        }
                        Thread v0 = OneSignalRestClient.callResponseHandlerOnFailure(p3, v6, 0, 0);
                    } else {
                        StringBuilder v3 = new StringBuilder();
                        v3.append("OneSignalRestClient: Failed request to: https://api.onesignal.com/");
                        v3.append(" No response body!");
                        String v3 = v3.toString();
                        String v0 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, v3, 0);
                        StringBuilder v3 = new StringBuilder();
                        v3.append("OneSignalRestClient: ");
                        if (p1 == 0) {
                        } else {
                        }
                        v3.append(p1);
                        v3.append(" - Using Cached response due to 304: ");
                        v3.append(v0);
                        String v3 = v3.toString();
                        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v3);
                        Thread v0 = OneSignalRestClient.callResponseHandlerOnSuccess(p3, v0);
                    }
                    try {
                        StringBuilder v11 = new StringBuilder();
                    }
                    try {
                        v11.append("OneSignalRestClient: Successfully finished request to: https://api.onesignal.com/");
                        v11.append(v0);
                        String v0 = v11.toString();
                        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v0);
                        InputStream v0 = v9.getInputStream();
                        Scanner v6 = new Scanner(v0, v3);
                        Scanner v0 = v6.useDelimiter("\\A");
                        boolean v0 = v0.hasNext();
                        if (v0 != 0) {
                            String v13 = v6.next();
                        }
                        v6.close();
                        StringBuilder v0 = new StringBuilder();
                        v0.append("OneSignalRestClient: ");
                        if (p1 == 0) {
                        } else {
                        }
                        v0.append(p1);
                        v0.append(" RECEIVED JSON: ");
                        v0.append(v13);
                        String v0 = v0.toString();
                        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v0);
                        if (" - Using Cached response due to 304: " != 0) {
                            String v0 = v9.getHeaderField("etag");
                            if (v0 != 0) {
                                StringBuilder v3 = new StringBuilder();
                                v3.append("OneSignalRestClient: Response has etag of ");
                                v3.append(v0);
                                v3.append(" so caching the response.");
                                String v3 = v3.toString();
                                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v3);
                                StringBuilder v6 = new StringBuilder();
                                v6.append(304);
                                v6.append(" - Using Cached response due to 304: ");
                                String v6 = v6.toString();
                                OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, v6, v0);
                                StringBuilder v0 = new StringBuilder();
                                v0.append("OneSignalRestClient: Failed request to: https://api.onesignal.com/");
                                v0.append(" - Using Cached response due to 304: ");
                                String v0 = v0.toString();
                                OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, v0, v13);
                            }
                        }
                        Thread v0 = OneSignalRestClient.callResponseHandlerOnSuccess(p3, v13);
                    }
                }
                v9.disconnect();
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                try {
                                if ((e instanceof ConnectException) != 0) { /* -> :cond_289 */ }
                                if ((e instanceof UnknownHostException) == 0) { /* -> :cond_26f */ }
                                StringBuilder v4 = new StringBuilder();
                                v4.append("OneSignalRestClient: ");
                                v4.append(p1);
                                v4.append(" Error thrown from network stack. ");
                                String v1 = v4.toString();
                                OneSignal.Log(OneSignal$LOG_LEVEL.WARN, v1, e);
                                StringBuilder v3 = new StringBuilder();
                                v3.append("OneSignalRestClient: Could not send last request, device is offline. Throwable: ");
                                Class v4 = e.getClass();
                                String v4 = v4.getName();
                                v3.append(v4);
                                String v3 = v3.toString();
                                OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v3);
                                Thread v0 = OneSignalRestClient.callResponseHandlerOnFailure(p3, v6, 0, e);
                                }
                                if (0 == 0) { /* -> :cond_2af */ }
                                // loop back -> :goto_256
                                return v0;
                                catch (Throwable e) {
                                if (0 == 0) { /* -> :cond_2b6 */ }
                                0.disconnect();
                                throw e;
                                }
                                }
                                }
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: OneSignalRestClient$1 ===
    // Source file: SourceFile
    class OneSignalRestClient$1 implements Runnable {
        final org.json.JSONObject val$jsonBody;
        final com.onesignal.OneSignalRestClient$ResponseHandler val$responseHandler;
        final String val$url;

        OneSignalRestClient$1(String p0, org.json.JSONObject p1, com.onesignal.OneSignalRestClient$ResponseHandler p2) {
            this.val$url = p0;
            this.val$jsonBody = p1;
            this.val$responseHandler = p2;
            super();
        }

        public void run() {
            OneSignalRestClient.access$000(this.val$url, "PUT", this.val$jsonBody, this.val$responseHandler, 120000, 0);
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClient$2 ===
    // Source file: SourceFile
    class OneSignalRestClient$2 implements Runnable {
        final org.json.JSONObject val$jsonBody;
        final com.onesignal.OneSignalRestClient$ResponseHandler val$responseHandler;
        final String val$url;

        OneSignalRestClient$2(String p0, org.json.JSONObject p1, com.onesignal.OneSignalRestClient$ResponseHandler p2) {
            this.val$url = p0;
            this.val$jsonBody = p1;
            this.val$responseHandler = p2;
            super();
        }

        public void run() {
            OneSignalRestClient.access$000(this.val$url, "POST", this.val$jsonBody, this.val$responseHandler, 120000, 0);
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClient$3 ===
    // Source file: SourceFile
    class OneSignalRestClient$3 implements Runnable {
        final String val$cacheKey;
        final com.onesignal.OneSignalRestClient$ResponseHandler val$responseHandler;
        final String val$url;

        OneSignalRestClient$3(String p0, com.onesignal.OneSignalRestClient$ResponseHandler p1, String p2) {
            this.val$url = p0;
            this.val$responseHandler = p1;
            this.val$cacheKey = p2;
            super();
        }

        public void run() {
            OneSignalRestClient.access$000(this.val$url, 0, 0, this.val$responseHandler, 60000, this.val$cacheKey);
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClient$4 ===
    // Source file: SourceFile
    class OneSignalRestClient$4 implements Runnable {
        final String val$cacheKey;
        final Thread[] val$callbackThread;
        final org.json.JSONObject val$jsonBody;
        final String val$method;
        final com.onesignal.OneSignalRestClient$ResponseHandler val$responseHandler;
        final int val$timeout;
        final String val$url;

        OneSignalRestClient$4(Thread[] p0, String p1, String p2, org.json.JSONObject p3, com.onesignal.OneSignalRestClient$ResponseHandler p4, int p5, String p6) {
            this.val$callbackThread = p0;
            this.val$url = p1;
            this.val$method = p2;
            this.val$jsonBody = p3;
            this.val$responseHandler = p4;
            this.val$timeout = p5;
            this.val$cacheKey = p6;
            super();
        }

        public void run() {
            Thread v1 = OneSignalRestClient.access$100(this.val$url, this.val$method, this.val$jsonBody, this.val$responseHandler, this.val$timeout, this.val$cacheKey);
            this.val$callbackThread[0] = v1;
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClient$5 ===
    // Source file: SourceFile
    class OneSignalRestClient$5 implements Runnable {
        final com.onesignal.OneSignalRestClient$ResponseHandler val$handler;
        final String val$response;

        OneSignalRestClient$5(com.onesignal.OneSignalRestClient$ResponseHandler p0, String p1) {
            this.val$handler = p0;
            this.val$response = p1;
            super();
        }

        public void run() {
            this.val$handler.onSuccess(this.val$response);
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClient$6 ===
    // Source file: SourceFile
    class OneSignalRestClient$6 implements Runnable {
        final com.onesignal.OneSignalRestClient$ResponseHandler val$handler;
        final String val$response;
        final int val$statusCode;
        final Throwable val$throwable;

        OneSignalRestClient$6(com.onesignal.OneSignalRestClient$ResponseHandler p0, int p1, String p2, Throwable p3) {
            this.val$handler = p0;
            this.val$statusCode = p1;
            this.val$response = p2;
            this.val$throwable = p3;
            super();
        }

        public void run() {
            this.val$handler.onFailure(this.val$statusCode, this.val$response, this.val$throwable);
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClient$ResponseHandler ===
    // Source file: SourceFile
    abstract class OneSignalRestClient$ResponseHandler {
        OneSignalRestClient$ResponseHandler() {
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            return;
        }

        void onSuccess(String p0) {
            return;
        }

    }
}
