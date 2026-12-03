package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class TrackGooglePurchase {
    private static Class IInAppBillingServiceClass;
    private static int iapEnabled;
    private android.content.Context appContext;
    private java.lang.reflect.Method getPurchasesMethod;
    private java.lang.reflect.Method getSkuDetailsMethod;
    private boolean isWaitingForPurchasesRequest;
    private Object mIInAppBillingService;
    private android.content.ServiceConnection mServiceConn;
    private boolean newAsExisting;
    private java.util.ArrayList purchaseTokens;

    static {
        return;
    }

    TrackGooglePurchase(android.content.Context p0) {
        super();
        this.newAsExisting = 1;
        this.isWaitingForPurchasesRequest = 0;
        this.appContext = p0;
        ArrayList p0 = new ArrayList();
        this.purchaseTokens = p0;
        try {
            String p0 = OneSignalPrefs.getString("GTPlayerPurchases", "purchaseTokens", "[]");
            JSONArray v3 = new JSONArray(p0);
            int v4 = v3.length();
            if (0 < v4) {
                Object v5 = v3.get(0);
                String v5 = v5.toString();
                this.purchaseTokens.add(v5);
                // loop back -> :goto_22
            }
            int p0 = v3.length();
            if (p0 == 0) {
            }
            this.newAsExisting = 1;
            if (1 != 0) {
                boolean p0 = OneSignalPrefs.getBool("GTPlayerPurchases", "ExistingPurchases", 1);
                this.newAsExisting = p0;
            }
            catch (JSONException e) {
                e.printStackTrace();
                this.trackIAP();
            }
        }
    }

    static boolean CanTrack(android.content.Context p0) {
        if (TrackGooglePurchase.iapEnabled == -99) {
            int p0 = p0.checkCallingOrSelfPermission("com.android.vending.BILLING");
            TrackGooglePurchase.iapEnabled = p0;
        }
        try {
            if (TrackGooglePurchase.iapEnabled == 0) {
                Class v0 = Class.forName("com.android.vending.billing.IInAppBillingService");
                TrackGooglePurchase.IInAppBillingServiceClass = v0;
            }
        }
        if (TrackGooglePurchase.iapEnabled == 0) {
        }
        return 1;
        catch (Throwable e) {
            TrackGooglePurchase.iapEnabled = 1;
            return 1;
        }
    }

    private void QueryBoughtItems() {
        if (this.isWaitingForPurchasesRequest != 0) {
            return;
        }
        TrackGooglePurchase$2 v1 = new TrackGooglePurchase$2(this);
        Thread v0 = new Thread(v1);
        v0.start();
    }

    static int access$002(int p0) {
        TrackGooglePurchase.iapEnabled = p0;
        return p0;
    }

    static Object access$100(com.onesignal.TrackGooglePurchase p0) {
        return p0.mIInAppBillingService;
    }

    static void access$1000(com.onesignal.TrackGooglePurchase p0, java.util.ArrayList p1, java.util.ArrayList p2) {
        p0.sendPurchases(p1, p2);
    }

    static Object access$102(com.onesignal.TrackGooglePurchase p0, Object p1) {
        p0.mIInAppBillingService = p1;
        return p1;
    }

    static boolean access$1102(com.onesignal.TrackGooglePurchase p0, boolean p1) {
        p0.newAsExisting = p1;
        return p1;
    }

    static java.lang.reflect.Method access$200(Class p0) {
        Method p0 = TrackGooglePurchase.getAsInterfaceMethod(p0);
        return p0;
    }

    static void access$300(com.onesignal.TrackGooglePurchase p0) {
        p0.QueryBoughtItems();
    }

    static boolean access$402(com.onesignal.TrackGooglePurchase p0, boolean p1) {
        p0.isWaitingForPurchasesRequest = p1;
        return p1;
    }

    static java.lang.reflect.Method access$500(com.onesignal.TrackGooglePurchase p0) {
        return p0.getPurchasesMethod;
    }

    static java.lang.reflect.Method access$502(com.onesignal.TrackGooglePurchase p0, java.lang.reflect.Method p1) {
        p0.getPurchasesMethod = p1;
        return p1;
    }

    static Class access$600() {
        return TrackGooglePurchase.IInAppBillingServiceClass;
    }

    static java.lang.reflect.Method access$700(Class p0) {
        Method p0 = TrackGooglePurchase.getGetPurchasesMethod(p0);
        return p0;
    }

    static android.content.Context access$800(com.onesignal.TrackGooglePurchase p0) {
        return p0.appContext;
    }

    static java.util.ArrayList access$900(com.onesignal.TrackGooglePurchase p0) {
        return p0.purchaseTokens;
    }

    private static java.lang.reflect.Method getAsInterfaceMethod(Class p0) {
        Method[] p0 = p0.getMethods();
        if (0 < p0.length) {
            Class[] v4 = p0[0].getParameterTypes();
            if (v4.length == 1) {
                if (v4[0] == IBinder.class) {
                    return p0[0];
                }
            }
            // loop back -> :goto_7
        }
        return 0;
    }

    private static java.lang.reflect.Method getGetPurchasesMethod(Class p0) {
        Method[] p0 = p0.getMethods();
        if (0 < p0.length) {
            Class[] v4 = p0[0].getParameterTypes();
            if (v4.length == 4) {
                if (v4[0] == Integer.TYPE) {
                    if (v4[1] == String.class) {
                        if (v4[2] == String.class) {
                            if (v4[3] == String.class) {
                                return p0[0];
                            }
                        }
                    }
                }
            }
            // loop back -> :goto_7
        }
        return 0;
    }

    private static java.lang.reflect.Method getGetSkuDetailsMethod(Class p0) {
        Method[] p0 = p0.getMethods();
        if (0 < p0.length) {
            Class[] v4 = p0[0].getParameterTypes();
            Class v5 = p0[0].getReturnType();
            if (v4.length == 4) {
                if (v4[0] == Integer.TYPE) {
                    if (v4[1] == String.class) {
                        if (v4[2] == String.class) {
                            if (v4[3] == Bundle.class) {
                                if (v5 == Bundle.class) {
                                return p0[0];
                                }
                            }
                        }
                    }
                }
            }
            // loop back -> :goto_7
        }
        return 0;
    }

    // Signature: (Ljava/util/ArrayList<Ljava/lang/String;>;Ljava/util/ArrayList<Ljava/lang/String;>;)V
    private void sendPurchases(java.util.ArrayList p0, java.util.ArrayList p1) {
        try {
            if (this.getSkuDetailsMethod == 0) {
                Method v0 = TrackGooglePurchase.getGetSkuDetailsMethod(TrackGooglePurchase.IInAppBillingServiceClass);
                this.getSkuDetailsMethod = v0;
                v0.setAccessible(1);
            }
            Bundle v0 = new Bundle();
            v0.putStringArrayList("ITEM_ID_LIST", p0);
            Integer v6 = Integer.valueOf(3);
            new Object[][4][0] = v6;
            String v6 = this.appContext.getPackageName();
            new Object[][4][1] = v6;
            new Object[][4][2] = "inapp";
            new Object[][4][3] = v0;
            Object v0 = this.getSkuDetailsMethod.invoke(this.mIInAppBillingService, new Object[][4]);
            int v1 = ((Bundle) v0).getInt("RESPONSE_CODE");
            if (v1 == 0) {
                ArrayList v0 = ((Bundle) v0).getStringArrayList("DETAILS_LIST");
                HashMap v1 = new HashMap();
                Iterator v0 = v0.iterator();
                boolean v2 = v0.hasNext();
                if (v2 != 0) {
                    Object v2 = v0.next();
                    JSONObject v3 = new JSONObject(((String) v2));
                    String v2 = v3.getString("productId");
                    String v5 = v3.getString("price_amount_micros");
                    BigDecimal v4 = new BigDecimal(v5);
                    BigDecimal v5 = new BigDecimal(1000000);
                    BigDecimal v4 = v4.divide(v5);
                    JSONObject v5 = new JSONObject();
                    v5.put("sku", v2);
                    String v3 = v3.getString("price_currency_code");
                    v5.put("iso", v3);
                    String v4 = v4.toString();
                    v5.put("amount", v4);
                    v1.put(v2, v5);
                    // loop back -> :goto_55
                }
                JSONArray v0 = new JSONArray();
                Iterator p0 = p0.iterator();
                boolean v2 = p0.hasNext();
                if (v2 != 0) {
                    Object v2 = p0.next();
                    boolean v3 = v1.containsKey(((String) v2));
                    if (v3 == 0) {
                        // loop back -> :goto_ae
                    }
                    Object v2 = v1.get(((String) v2));
                    v0.put(v2);
                    // loop back -> :goto_ae
                }
                int p0 = v0.length();
                if (p0 > 0) {
                    TrackGooglePurchase$3 p0 = new TrackGooglePurchase$3(this, p1);
                    OneSignal.sendPurchases(v0, this.newAsExisting, p0);
                }
                catch (Throwable e) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "Failed to track IAP purchases", e);
                }
            }
        }
    }

    void trackIAP() {
        if (this.mServiceConn == 0) {
            TrackGooglePurchase$1 v0 = new TrackGooglePurchase$1(this);
            this.mServiceConn = v0;
            Intent v0 = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            v0.setPackage("com.android.vending");
            this.appContext.bindService(v0, this.mServiceConn, 1);
        } else {
            if (this.mIInAppBillingService != 0) {
                this.QueryBoughtItems();
            }
        }
    }

    // === Inner / Anonymous Class: TrackGooglePurchase$1 ===
    // Source file: SourceFile
    class TrackGooglePurchase$1 implements android.content.ServiceConnection {
        final com.onesignal.TrackGooglePurchase this$0;

        TrackGooglePurchase$1(com.onesignal.TrackGooglePurchase p0) {
            this.this$0 = p0;
            super();
        }

        public void onServiceConnected(android.content.ComponentName p0, android.os.IBinder p1) {
            try {
                Class p0 = Class.forName("com.android.vending.billing.IInAppBillingService$Stub");
                Method p0 = TrackGooglePurchase.access$200(p0);
                p0.setAccessible(1);
                new Object[][1][0] = p1;
                Object p0 = p0.invoke(0, new Object[][1]);
                TrackGooglePurchase.access$102(this.this$0, p0);
                TrackGooglePurchase.access$300(this.this$0);
            }
            catch (Throwable e) {
                e.printStackTrace();
            }
        }

        public void onServiceDisconnected(android.content.ComponentName p0) {
            TrackGooglePurchase.access$002(-99);
            TrackGooglePurchase.access$102(this.this$0, 0);
        }

    }

    // === Inner / Anonymous Class: TrackGooglePurchase$2 ===
    // Source file: SourceFile
    class TrackGooglePurchase$2 implements Runnable {
        final com.onesignal.TrackGooglePurchase this$0;

        TrackGooglePurchase$2(com.onesignal.TrackGooglePurchase p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            TrackGooglePurchase.access$402(this.this$0, 1);
            try {
                Method v2 = TrackGooglePurchase.access$500(this.this$0);
                if (v2 == 0) {
                    Class v3 = TrackGooglePurchase.access$600();
                    Method v3 = TrackGooglePurchase.access$700(v3);
                    TrackGooglePurchase.access$502(this.this$0, v3);
                    Method v2 = TrackGooglePurchase.access$500(this.this$0);
                    v2.setAccessible(1);
                }
                Method v2 = TrackGooglePurchase.access$500(this.this$0);
                Object v3 = TrackGooglePurchase.access$100(this.this$0);
                Integer v6 = Integer.valueOf(3);
                new Object[][4][0] = v6;
                Context v6 = TrackGooglePurchase.access$800(this.this$0);
                String v6 = v6.getPackageName();
                new Object[][4][1] = v6;
                new Object[][4][2] = "inapp";
                new Object[][4][3] = 0;
                Object v1 = v2.invoke(v3, new Object[][4]);
                int v2 = ((Bundle) v1).getInt("RESPONSE_CODE");
                if (v2 == 0) {
                    ArrayList v2 = new ArrayList();
                    ArrayList v3 = new ArrayList();
                    ArrayList v4 = ((Bundle) v1).getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    ArrayList v1 = ((Bundle) v1).getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    int v6 = v1.size();
                    if (0 < v6) {
                        Object v6 = v1.get(0);
                        Object v7 = v4.get(0);
                        JSONObject v8 = new JSONObject(((String) v6));
                        String v6 = v8.getString("purchaseToken");
                        ArrayList v8 = TrackGooglePurchase.access$900(this.this$0);
                        boolean v8 = v8.contains(v6);
                        if (v8 == 0) {
                            boolean v8 = v3.contains(v6);
                            if (v8 == 0) {
                                v3.add(v6);
                                v2.add(((String) v7));
                            }
                        }
                        // loop back -> :goto_74
                    }
                    int v4 = v2.size();
                    if (v4 > 0) {
                        TrackGooglePurchase.access$1000(this.this$0, v2, v3);
                    } else {
                        int v1 = this.this$0.size();
                        if (v1 == 0) {
                            TrackGooglePurchase.access$1102(this.this$0, 0);
                            OneSignalPrefs.saveBool("GTPlayerPurchases", "ExistingPurchases", 0);
                        }
                        catch (Throwable e) {
                            e.printStackTrace();
                            TrackGooglePurchase.access$402(this.this$0, 0);
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: TrackGooglePurchase$3 ===
    // Source file: SourceFile
    class TrackGooglePurchase$3 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.TrackGooglePurchase this$0;
        final java.util.ArrayList val$newPurchaseTokens;

        TrackGooglePurchase$3(com.onesignal.TrackGooglePurchase p0, java.util.ArrayList p1) {
            this.this$0 = p0;
            this.val$newPurchaseTokens = p1;
            super();
        }

        public void onFailure(int p0, org.json.JSONObject p1, Throwable p2) {
            OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "HTTP sendPurchases failed to send.", p2);
            TrackGooglePurchase.access$402(this.this$0, 0);
        }

        public void onSuccess(String p0) {
            ArrayList p0 = TrackGooglePurchase.access$900(this.this$0);
            p0.addAll(this.val$newPurchaseTokens);
            ArrayList p0 = TrackGooglePurchase.access$900(this.this$0);
            String p0 = p0.toString();
            OneSignalPrefs.saveString("GTPlayerPurchases", "purchaseTokens", p0);
            OneSignalPrefs.saveBool("GTPlayerPurchases", "ExistingPurchases", 1);
            TrackGooglePurchase.access$1102(this.this$0, 0);
            TrackGooglePurchase.access$402(this.this$0, 0);
        }

    }
}
