package com.turingfd.sdk.pri_mini;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import java.util.concurrent.LinkedBlockingQueue;

public abstract class v {

    public static final class a {
        public final String a;
        public final boolean b;

        public a(String str, boolean z) {
            this.a = str;
            this.b = z;
        }
    }

    public static final class b implements ServiceConnection {
        public boolean a = false;
        public final LinkedBlockingQueue b = new LinkedBlockingQueue(1);

        public IBinder a() throws IllegalStateException {
            if (this.a) {
                throw new IllegalStateException();
            }
            this.a = true;
            return (IBinder) this.b.take();
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static a a() {
        Context context;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        synchronized (l4.class) {
            context = l4.a;
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            b bVar = new b();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, bVar, 1)) {
                try {
                    IBinder iBinderA = bVar.a();
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        iBinderA.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        String string = parcelObtain2.readString();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        Parcel parcelObtain3 = Parcel.obtain();
                        Parcel parcelObtain4 = Parcel.obtain();
                        try {
                            parcelObtain3.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            parcelObtain3.writeInt(1);
                            iBinderA.transact(2, parcelObtain3, parcelObtain4, 0);
                            parcelObtain4.readException();
                            boolean z = parcelObtain4.readInt() != 0;
                            parcelObtain4.recycle();
                            parcelObtain3.recycle();
                            a aVar = new a(string, z);
                            context.unbindService(bVar);
                            return aVar;
                        } catch (Throwable th2) {
                            parcelObtain4.recycle();
                            parcelObtain3.recycle();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th3;
                    }
                } catch (Exception unused) {
                    context.unbindService(bVar);
                } catch (Throwable th4) {
                    context.unbindService(bVar);
                    throw th4;
                }
            }
        } catch (Exception unused2) {
        }
        return null;
    }
}