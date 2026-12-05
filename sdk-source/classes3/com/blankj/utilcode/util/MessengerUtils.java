package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class MessengerUtils {
    public static ConcurrentHashMap<String, MessageCallback> a = new ConcurrentHashMap<>();
    public static Map<String, Client> b = new HashMap();
    public static Client c;

    public static class Client {
        public String a;
        public Messenger b;
        public LinkedList<Bundle> c = new LinkedList<>();

        @SuppressLint({"HandlerLeak"})
        public Handler d = new Handler() { // from class: com.blankj.utilcode.util.MessengerUtils.Client.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                MessageCallback messageCallback;
                Bundle data = message.getData();
                data.setClassLoader(MessengerUtils.class.getClassLoader());
                String string = data.getString("MESSENGER_UTILS");
                if (string == null || (messageCallback = (MessageCallback) MessengerUtils.a.get(string)) == null) {
                    return;
                }
                messageCallback.messageCall(data);
            }
        };
        public Messenger e = new Messenger(this.d);
        public ServiceConnection f = new ServiceConnection() { // from class: com.blankj.utilcode.util.MessengerUtils.Client.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                Log.d("MessengerUtils", "client service connected " + componentName);
                Client.this.b = new Messenger(iBinder);
                Message messageObtain = Message.obtain(Client.this.d, 0, UtilsBridge.N().hashCode(), 0);
                messageObtain.getData().setClassLoader(MessengerUtils.class.getClassLoader());
                Client client = Client.this;
                messageObtain.replyTo = client.e;
                try {
                    client.b.send(messageObtain);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                Client.this.d();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                Log.w("MessengerUtils", "client service disconnected:" + componentName);
                Client client = Client.this;
                client.b = null;
                if (client.b()) {
                    return;
                }
                Log.e("MessengerUtils", "client service rebind failed: " + componentName);
            }
        };

        public Client(String str) {
            this.a = str;
        }

        public boolean b() {
            if (TextUtils.isEmpty(this.a)) {
                return Utils.getApp().bindService(new Intent(Utils.getApp(), (Class<?>) ServerService.class), this.f, 1);
            }
            if (!UtilsBridge.r0(this.a)) {
                Log.e("MessengerUtils", "bind: the app is not installed -> " + this.a);
                return false;
            }
            if (!UtilsBridge.s0(this.a)) {
                Log.e("MessengerUtils", "bind: the app is not running -> " + this.a);
                return false;
            }
            Intent intent = new Intent(this.a + ".messenger");
            intent.setPackage(this.a);
            return Utils.getApp().bindService(intent, this.f, 1);
        }

        public final boolean c(Bundle bundle) {
            Message messageObtain = Message.obtain(this.d, 2);
            bundle.setClassLoader(MessengerUtils.class.getClassLoader());
            messageObtain.setData(bundle);
            messageObtain.replyTo = this.e;
            try {
                this.b.send(messageObtain);
                return true;
            } catch (RemoteException e) {
                e.printStackTrace();
                return false;
            }
        }

        public final void d() {
            if (this.c.isEmpty()) {
                return;
            }
            for (int size = this.c.size() - 1; size >= 0; size--) {
                if (c(this.c.get(size))) {
                    this.c.remove(size);
                }
            }
        }

        public void e(Bundle bundle) {
            if (this.b != null) {
                d();
                if (c(bundle)) {
                    return;
                }
                this.c.addFirst(bundle);
                return;
            }
            this.c.addFirst(bundle);
            Log.i("MessengerUtils", "save the bundle " + bundle);
        }

        public void f() {
            Message messageObtain = Message.obtain(this.d, 1, UtilsBridge.N().hashCode(), 0);
            messageObtain.replyTo = this.e;
            try {
                this.b.send(messageObtain);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            try {
                Utils.getApp().unbindService(this.f);
            } catch (Exception unused) {
            }
        }
    }

    public interface MessageCallback {
        void messageCall(Bundle bundle);
    }

    public static class ServerService extends Service {
        public final ConcurrentHashMap<Integer, Messenger> a = new ConcurrentHashMap<>();

        @SuppressLint({"HandlerLeak"})
        public final Handler b;
        public final Messenger c;

        public ServerService() {
            Handler handler = new Handler() { // from class: com.blankj.utilcode.util.MessengerUtils.ServerService.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    int i = message.what;
                    if (i == 0) {
                        ServerService.this.a.put(Integer.valueOf(message.arg1), message.replyTo);
                        return;
                    }
                    if (i == 1) {
                        ServerService.this.a.remove(Integer.valueOf(message.arg1));
                    } else if (i != 2) {
                        super.handleMessage(message);
                    } else {
                        ServerService.this.e(message);
                        ServerService.this.d(message);
                    }
                }
            };
            this.b = handler;
            this.c = new Messenger(handler);
        }

        public final void d(Message message) {
            String string;
            MessageCallback messageCallback;
            Bundle data = message.getData();
            if (data == null || (string = data.getString("MESSENGER_UTILS")) == null || (messageCallback = (MessageCallback) MessengerUtils.a.get(string)) == null) {
                return;
            }
            messageCallback.messageCall(data);
        }

        public final void e(Message message) {
            Message messageObtain = Message.obtain(message);
            for (Messenger messenger : this.a.values()) {
                if (messenger != null) {
                    try {
                        messenger.send(Message.obtain(messageObtain));
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
            messageObtain.recycle();
        }

        @Override // android.app.Service
        @Nullable
        public IBinder onBind(Intent intent) {
            return this.c.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Bundle extras;
            startForeground(1, UtilsBridge.b0(NotificationUtils.ChannelConfig.DEFAULT_CHANNEL_CONFIG, null));
            if (intent != null && (extras = intent.getExtras()) != null) {
                Message messageObtain = Message.obtain(this.b, 2);
                messageObtain.replyTo = this.c;
                messageObtain.setData(extras);
                e(messageObtain);
                d(messageObtain);
            }
            return 2;
        }
    }

    public static void b(Intent intent) {
        try {
            intent.setFlags(32);
            Utils.getApp().startForegroundService(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void post(@NonNull String str, @NonNull Bundle bundle) {
        bundle.putString("MESSENGER_UTILS", str);
        Client client = c;
        if (client != null) {
            client.e(bundle);
        } else {
            Intent intent = new Intent(Utils.getApp(), (Class<?>) ServerService.class);
            intent.putExtras(bundle);
            b(intent);
        }
        Iterator<Client> it = b.values().iterator();
        while (it.hasNext()) {
            it.next().e(bundle);
        }
    }

    public static void register() {
        if (UtilsBridge.y0()) {
            if (UtilsBridge.B0(ServerService.class.getName())) {
                Log.i("MessengerUtils", "Server service is running.");
                return;
            } else {
                b(new Intent(Utils.getApp(), (Class<?>) ServerService.class));
                return;
            }
        }
        if (c != null) {
            Log.i("MessengerUtils", "The client have been bind.");
            return;
        }
        Client client = new Client(null);
        if (client.b()) {
            c = client;
        } else {
            Log.e("MessengerUtils", "Bind service failed.");
        }
    }

    public static void subscribe(@NonNull String str, @NonNull MessageCallback messageCallback) {
        a.put(str, messageCallback);
    }

    public static void unregister() {
        if (UtilsBridge.y0()) {
            if (!UtilsBridge.B0(ServerService.class.getName())) {
                Log.i("MessengerUtils", "Server service isn't running.");
                return;
            } else {
                Utils.getApp().stopService(new Intent(Utils.getApp(), (Class<?>) ServerService.class));
            }
        }
        Client client = c;
        if (client != null) {
            client.f();
        }
    }

    public static void unsubscribe(@NonNull String str) {
        a.remove(str);
    }

    public static void unregister(String str) {
        if (!b.containsKey(str)) {
            Log.i("MessengerUtils", "unregister: client didn't register: " + str);
            return;
        }
        Client client = b.get(str);
        b.remove(str);
        if (client != null) {
            client.f();
        }
    }

    public static void register(String str) {
        if (b.containsKey(str)) {
            Log.i("MessengerUtils", "register: client registered: " + str);
            return;
        }
        Client client = new Client(str);
        if (client.b()) {
            b.put(str, client);
            return;
        }
        Log.e("MessengerUtils", "register: client bind failed: " + str);
    }
}
