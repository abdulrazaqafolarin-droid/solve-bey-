package com.tiktok.appevents;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTLogger;
import com.vungle.ads.internal.Constants;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTIdentifierFactory {
    public static final TTLogger a = new TTLogger(TTIdentifierFactory.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    public static class AdIdInfo {
        public final String a;
        public final boolean b;

        public String getAdId() {
            return this.a;
        }

        public boolean isAdTrackingEnabled() {
            return this.b;
        }

        public AdIdInfo(String str, boolean z) {
            this.a = str;
            this.b = z;
        }
    }

    public static class AdIdInterface implements IInterface {
        public final IBinder a;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.a;
        }

        public final String c() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }

        public final boolean d() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }

        public AdIdInterface(IBinder iBinder) {
            this.a = iBinder;
        }
    }

    public static AdIdInfo getGoogleAdIdInfo(Context context) {
        String str = "";
        try {
            context.getPackageManager().getPackageInfo(Constants.GOOGLE_PLAY_PACKAGE, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            a.info("Google play service not installed", new Object[0]);
        }
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        AdIdConnection adIdConnection = new AdIdConnection();
        boolean z = true;
        try {
            if (!context.bindService(intent, adIdConnection, 1)) {
                a.info("Failed to detect google play identifier service on this phone", new Object[0]);
                return new AdIdInfo(str, z);
            }
            AdIdInterface adIdInterface = new AdIdInterface(adIdConnection.a());
            String strC = adIdInterface.c();
            boolean zD = adIdInterface.d();
            return TextUtils.isEmpty(strC) ? new AdIdInfo(str, zD) : new AdIdInfo(strC, zD);
        } catch (Exception e) {
            a.error(e, "remote exception", new Object[0]);
            return new AdIdInfo(str, z);
        } finally {
            context.unbindService(adIdConnection);
        }
    }

    public static class AdIdConnection implements ServiceConnection {
        public final BlockingQueue<IBinder> a;

        public AdIdConnection() {
            this.a = new ArrayBlockingQueue(1);
        }

        public IBinder a() throws IllegalStateException {
            try {
                return this.a.take();
            } catch (InterruptedException unused) {
                throw new IllegalStateException("Exception trying to retrieve GMS connection");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws IllegalStateException {
            try {
                this.a.put(iBinder);
            } catch (InterruptedException unused) {
                throw new IllegalStateException("Exception trying to parse GMS connection");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
