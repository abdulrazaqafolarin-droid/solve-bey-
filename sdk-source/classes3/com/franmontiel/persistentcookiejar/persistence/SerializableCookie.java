package com.franmontiel.persistentcookiejar.persistence;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import okhttp3.Cookie;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class SerializableCookie implements Serializable {
    public static final String b = "SerializableCookie";
    public static long c = -1;
    private static final long serialVersionUID = -8594045714036645534L;
    public transient Cookie a;

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            int i = b2 & 255;
            if (i < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString();
    }

    public static byte[] c(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        Cookie.Builder builder = new Cookie.Builder();
        builder.name((String) objectInputStream.readObject());
        builder.value((String) objectInputStream.readObject());
        long j = objectInputStream.readLong();
        if (j != c) {
            builder.expiresAt(j);
        }
        String str = (String) objectInputStream.readObject();
        builder.domain(str);
        builder.path((String) objectInputStream.readObject());
        if (objectInputStream.readBoolean()) {
            builder.secure();
        }
        if (objectInputStream.readBoolean()) {
            builder.httpOnly();
        }
        if (objectInputStream.readBoolean()) {
            builder.hostOnlyDomain(str);
        }
        this.a = builder.build();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.a.name());
        objectOutputStream.writeObject(this.a.value());
        objectOutputStream.writeLong(this.a.persistent() ? this.a.expiresAt() : c);
        objectOutputStream.writeObject(this.a.domain());
        objectOutputStream.writeObject(this.a.path());
        objectOutputStream.writeBoolean(this.a.secure());
        objectOutputStream.writeBoolean(this.a.httpOnly());
        objectOutputStream.writeBoolean(this.a.hostOnly());
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public Cookie decode(String str) throws Throwable {
        ObjectInputStream objectInputStream;
        Throwable th;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c(str));
        Cookie cookie = null;
        try {
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        cookie = ((SerializableCookie) objectInputStream.readObject()).a;
                        objectInputStream.close();
                    } catch (IOException e) {
                        e = e;
                        Log.d(b, "IOException in decodeCookie", e);
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                    } catch (ClassNotFoundException e2) {
                        e = e2;
                        Log.d(b, "ClassNotFoundException in decodeCookie", e);
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e3) {
                            Log.d(b, "Stream not closed in decodeCookie", e3);
                        }
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                objectInputStream = null;
            } catch (ClassNotFoundException e5) {
                e = e5;
                objectInputStream = null;
            } catch (Throwable th3) {
                objectInputStream = null;
                th = th3;
                if (objectInputStream != null) {
                    objectInputStream.close();
                }
                throw th;
            }
        } catch (IOException e6) {
            Log.d(b, "Stream not closed in decodeCookie", e6);
        }
        return cookie;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public String encode(Cookie cookie) throws Throwable {
        ObjectOutputStream objectOutputStream;
        this.a = cookie;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                try {
                    objectOutputStream.writeObject(this);
                    try {
                        objectOutputStream.close();
                    } catch (IOException e) {
                        Log.d(b, "Stream not closed in encodeCookie", e);
                    }
                    return a(byteArrayOutputStream.toByteArray());
                } catch (IOException e2) {
                    e = e2;
                    Log.d(b, "IOException in encodeCookie", e);
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e3) {
                            Log.d(b, "Stream not closed in encodeCookie", e3);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                objectOutputStream2 = objectOutputStream;
                if (objectOutputStream2 != null) {
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e4) {
                        Log.d(b, "Stream not closed in encodeCookie", e4);
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            objectOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (objectOutputStream2 != null) {
                objectOutputStream2.close();
            }
            throw th;
        }
    }
}
