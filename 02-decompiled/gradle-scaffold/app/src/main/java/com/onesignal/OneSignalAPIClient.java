package com.onesignal;

// Source file: SourceFile
public abstract interface OneSignalAPIClient {
    public abstract void get(String p0, com.onesignal.OneSignalApiResponseHandler p1, String p2);

    public abstract void getSync(String p0, com.onesignal.OneSignalApiResponseHandler p1, String p2);

    public abstract void post(String p0, org.json.JSONObject p1, com.onesignal.OneSignalApiResponseHandler p2);

    public abstract void postSync(String p0, org.json.JSONObject p1, com.onesignal.OneSignalApiResponseHandler p2);

    public abstract void put(String p0, org.json.JSONObject p1, com.onesignal.OneSignalApiResponseHandler p2);

    public abstract void putSync(String p0, org.json.JSONObject p1, com.onesignal.OneSignalApiResponseHandler p2);

}