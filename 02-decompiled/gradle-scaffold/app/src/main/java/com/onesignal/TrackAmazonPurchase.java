package com.onesignal;

import android.content.Context;
import com.amazon.device.iap.PurchasingListener;
import com.amazon.device.iap.PurchasingService;
import com.amazon.device.iap.model.Product;
import com.amazon.device.iap.model.ProductDataResponse;
import com.amazon.device.iap.model.PurchaseResponse;
import com.amazon.device.iap.model.Receipt;
import com.amazon.device.iap.model.RequestId;
import com.amazon.device.iap.model.UserData;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class TrackAmazonPurchase {
    private boolean canTrack;
    private android.content.Context context;
    private java.lang.reflect.Field listenerHandlerField;
    private Object listenerHandlerObject;
    private com.onesignal.TrackAmazonPurchase$OSPurchasingListener osPurchasingListener;
    private boolean registerListenerOnMainThread;

    TrackAmazonPurchase(android.content.Context p0) {
        super();
        this.canTrack = 0;
        this.registerListenerOnMainThread = 0;
        this.context = p0;
        try {
            Class p0 = Class.forName("com.amazon.device.iap.internal.d");
        }
        try {
            Method v3 = p0.getMethod("d", new Class[][0]);
            Object v3 = v3.invoke(0, new Object[][0]);
            this.listenerHandlerObject = v3;
        }
        catch (NullPointerException e) {
            try {
                Method v3 = p0.getMethod("e", new Class[][0]);
                Object v0 = v3.invoke(0, new Object[][0]);
                this.listenerHandlerObject = v0;
                this.registerListenerOnMainThread = 1;
                Field p0 = p0.getDeclaredField("f");
                this.listenerHandlerField = p0;
                p0.setAccessible(1);
                TrackAmazonPurchase$OSPurchasingListener p0 = new TrackAmazonPurchase$OSPurchasingListener(this, 0);
                this.osPurchasingListener = p0;
                Object v0 = this.listenerHandlerField.get(this.listenerHandlerObject);
                p0.orgPurchasingListener = ((PurchasingListener) v0);
                this.canTrack = 1;
                this.setListener();
            }
            catch (ClassCastException e) {
                catch (ClassCastException e) {
                    catch (ClassCastException e) {
                        TrackAmazonPurchase.logAmazonIAPListenerError(e);
                        catch (NoSuchFieldException e) {
                            catch (NoSuchFieldException e) {
                                catch (NoSuchFieldException e) {
                                TrackAmazonPurchase.logAmazonIAPListenerError(e);
                                catch (NoSuchMethodException e) {
                                catch (NoSuchMethodException e) {
                                catch (NoSuchMethodException e) {
                                TrackAmazonPurchase.logAmazonIAPListenerError(e);
                                catch (InvocationTargetException e) {
                                catch (InvocationTargetException e) {
                                catch (InvocationTargetException e) {
                                TrackAmazonPurchase.logAmazonIAPListenerError(e);
                                catch (IllegalAccessException e) {
                                catch (IllegalAccessException e) {
                                catch (IllegalAccessException e) {
                                TrackAmazonPurchase.logAmazonIAPListenerError(e);
                                catch (ClassNotFoundException e) {
                                catch (ClassNotFoundException e) {
                                catch (ClassNotFoundException e) {
                                TrackAmazonPurchase.logAmazonIAPListenerError(e);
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
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static android.content.Context access$100(com.onesignal.TrackAmazonPurchase p0) {
        return p0.context;
    }

    static com.onesignal.TrackAmazonPurchase$OSPurchasingListener access$200(com.onesignal.TrackAmazonPurchase p0) {
        return p0.osPurchasingListener;
    }

    private static void logAmazonIAPListenerError(Exception p0) {
        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error adding Amazon IAP listener.", p0);
        p0.printStackTrace();
    }

    private void setListener() {
        if (this.registerListenerOnMainThread != 0) {
            TrackAmazonPurchase$1 v0 = new TrackAmazonPurchase$1(this);
            OSUtils.runOnMainUIThread(v0);
        } else {
            PurchasingService.registerListener(this.context, this.osPurchasingListener);
        }
    }

    void checkListener() {
        if (this.canTrack == 0) {
            return;
        }
        try {
            Object v0 = this.listenerHandlerField.get(this.listenerHandlerObject);
            if (((PurchasingListener) v0) != this.osPurchasingListener) {
                this.osPurchasingListener.orgPurchasingListener = ((PurchasingListener) v0);
                this.setListener();
            }
            catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    // === Inner / Anonymous Class: TrackAmazonPurchase$1 ===
    // Source file: SourceFile
    class TrackAmazonPurchase$1 implements Runnable {
        final com.onesignal.TrackAmazonPurchase this$0;

        TrackAmazonPurchase$1(com.onesignal.TrackAmazonPurchase p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            Context v0 = TrackAmazonPurchase.access$100(this.this$0);
            TrackAmazonPurchase$OSPurchasingListener v1 = TrackAmazonPurchase.access$200(this.this$0);
            PurchasingService.registerListener(v0, v1);
        }

    }

    // === Inner / Anonymous Class: TrackAmazonPurchase$2 ===
    // Source file: SourceFile
    class TrackAmazonPurchase$2 {
        static final int[] $SwitchMap$com$amazon$device$iap$model$ProductDataResponse$RequestStatus;

        static {
            ProductDataResponse$RequestStatus[] v0 = ProductDataResponse$RequestStatus.values();
            TrackAmazonPurchase$2.$SwitchMap$com$amazon$device$iap$model$ProductDataResponse$RequestStatus = new int[][v0.length];
            try {
                int v1 = ProductDataResponse$RequestStatus.SUCCESSFUL.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
            }
        }

    }

    // === Inner / Anonymous Class: TrackAmazonPurchase$OSPurchasingListener ===
    // Source file: SourceFile
    class TrackAmazonPurchase$OSPurchasingListener implements com.amazon.device.iap.PurchasingListener {
        private String currentMarket;
        private com.amazon.device.iap.model.RequestId lastRequestId;
        com.amazon.device.iap.PurchasingListener orgPurchasingListener;
        final com.onesignal.TrackAmazonPurchase this$0;

        private TrackAmazonPurchase$OSPurchasingListener(com.onesignal.TrackAmazonPurchase p0) {
            this.this$0 = p0;
            super();
        }

        TrackAmazonPurchase$OSPurchasingListener(com.onesignal.TrackAmazonPurchase p0, com.onesignal.TrackAmazonPurchase$1 p1) {
            super(p0);
        }

        private String marketToCurrencyCode(String p0) {
            p0.hashCode();
            int v0 = p0.hashCode();
            switch (v0) {
                case 2100: /* branch -> @0x76 */ break;
                case 2128: /* branch -> @0x6b */ break;
                case 2142: /* branch -> @0x60 */ break;
                case 2177: /* branch -> @0x55 */ break;
                case 2222: /* branch -> @0x4a */ break;
                case 2252: /* branch -> @0x3f */ break;
                case 2267: /* branch -> @0x34 */ break;
                case 2347: /* branch -> @0x29 */ break;
                case 2374: /* branch -> @0x1b */ break;
                case 2718: /* branch -> @0xd */ break;
            }
            boolean p0 = p0.equals("US");
            if (p0 == 0) {
            } else {
                boolean p0 = p0.equals("JP");
                if (p0 == 0) {
                } else {
                    boolean p0 = p0.equals("IT");
                    if (p0 == 0) {
                    } else {
                        boolean p0 = p0.equals("GB");
                        if (p0 == 0) {
                        } else {
                            boolean p0 = p0.equals("FR");
                            if (p0 == 0) {
                            } else {
                                boolean p0 = p0.equals("ES");
                                if (p0 == 0) {
                                } else {
                                    boolean p0 = p0.equals("DE");
                                    if (p0 == 0) {
                                    } else {
                                    boolean p0 = p0.equals("CA");
                                    if (p0 == 0) {
                                    } else {
                                    boolean p0 = p0.equals("BR");
                                    if (p0 != 0) { /* -> :cond_74 */ }
                                    boolean p0 = p0.equals("AU");
                                    if (p0 != 0) { /* -> :cond_7f */ }
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            switch (0) {
                case 0: /* branch -> @0x98 */ break;
                case 1: /* branch -> @0x95 */ break;
                case 2: /* branch -> @0x92 */ break;
                case 3: /* branch -> @0x8f */ break;
                case 4: /* branch -> @0x8f */ break;
                case 5: /* branch -> @0x8f */ break;
                case 6: /* branch -> @0x8c */ break;
                case 7: /* branch -> @0x8f */ break;
                case 8: /* branch -> @0x89 */ break;
                case 9: /* branch -> @0x86 */ break;
            }
            return "";
            return "USD";
            return "JPY";
            return "GBP";
            return "EUR";
            return "CDN";
            return "BRL";
            return "AUD";
        }

        public void onProductDataResponse(com.amazon.device.iap.model.ProductDataResponse p0) {
            if (this.lastRequestId != 0) {
                String v0 = this.lastRequestId.toString();
                RequestId v1 = p0.getRequestId();
                String v1 = v1.toString();
                boolean v0 = v0.equals(v1);
                if (v0 != 0) {
                    try {
                        ProductDataResponse$RequestStatus v1 = p0.getRequestStatus();
                        int v1 = v1.ordinal();
                        if (TrackAmazonPurchase$2.$SwitchMap$com$amazon$device$iap$model$ProductDataResponse$RequestStatus[v1] != 1) {
                        } else {
                            JSONArray v0 = new JSONArray();
                            Map p0 = p0.getProductData();
                            Set v2 = p0.keySet();
                            Iterator v2 = v2.iterator();
                            boolean v3 = v2.hasNext();
                            if (v3 != 0) {
                                Object v3 = v2.next();
                                Object v3 = p0.get(((String) v3));
                                JSONObject v4 = new JSONObject();
                                String v6 = ((Product) v3).getSku();
                                v4.put("sku", v6);
                                String v6 = this.marketToCurrencyCode(this.currentMarket);
                                v4.put("iso", v6);
                                String v3 = ((Product) v3).getPrice();
                                boolean v5 = v3.matches("^[0-9]");
                                if (v5 == 0) {
                                    String v3 = v3.substring(1);
                                }
                                v4.put("amount", v3);
                                v0.put(v4);
                                // loop back -> :goto_37
                            }
                            OneSignal.sendPurchases(v0, 0, 0);
                        }
                        catch (JSONException e) {
                            e.printStackTrace();
                            if (this.orgPurchasingListener != 0) {
                                this.orgPurchasingListener.onProductDataResponse(e);
                            }
                        }
                    }
                }
            }
        }

        public void onPurchaseResponse(com.amazon.device.iap.model.PurchaseResponse p0) {
            PurchaseResponse$RequestStatus v0 = p0.getRequestStatus();
            if (v0 == PurchaseResponse$RequestStatus.SUCCESSFUL) {
                UserData v0 = p0.getUserData();
                String v0 = v0.getMarketplace();
                this.currentMarket = v0;
                HashSet v0 = new HashSet();
                Receipt v1 = p0.getReceipt();
                String v1 = v1.getSku();
                v0.add(v1);
                RequestId v0 = PurchasingService.getProductData(v0);
                this.lastRequestId = v0;
            }
            if (this.orgPurchasingListener != 0) {
                this.orgPurchasingListener.onPurchaseResponse(p0);
            }
        }

        public void onPurchaseUpdatesResponse(com.amazon.device.iap.model.PurchaseUpdatesResponse p0) {
            if (this.orgPurchasingListener != 0) {
                this.orgPurchasingListener.onPurchaseUpdatesResponse(p0);
            }
        }

        public void onUserDataResponse(com.amazon.device.iap.model.UserDataResponse p0) {
            if (this.orgPurchasingListener != 0) {
                this.orgPurchasingListener.onUserDataResponse(p0);
            }
        }

    }
}
