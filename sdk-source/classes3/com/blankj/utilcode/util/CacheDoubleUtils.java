package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.blankj.utilcode.constant.CacheConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class CacheDoubleUtils implements CacheConstants {
    public static final Map<String, CacheDoubleUtils> c = new HashMap();
    public final CacheMemoryUtils a;
    public final CacheDiskUtils b;

    public CacheDoubleUtils(CacheMemoryUtils cacheMemoryUtils, CacheDiskUtils cacheDiskUtils) {
        this.a = cacheMemoryUtils;
        this.b = cacheDiskUtils;
    }

    public static CacheDoubleUtils getInstance() {
        return getInstance(CacheMemoryUtils.getInstance(), CacheDiskUtils.getInstance());
    }

    public void clear() {
        this.a.clear();
        this.b.clear();
    }

    public Bitmap getBitmap(@NonNull String str) {
        return getBitmap(str, null);
    }

    public byte[] getBytes(@NonNull String str) {
        return getBytes(str, null);
    }

    public int getCacheDiskCount() {
        return this.b.getCacheCount();
    }

    public long getCacheDiskSize() {
        return this.b.getCacheSize();
    }

    public int getCacheMemoryCount() {
        return this.a.getCacheCount();
    }

    public Drawable getDrawable(@NonNull String str) {
        return getDrawable(str, null);
    }

    public JSONArray getJSONArray(@NonNull String str) {
        return getJSONArray(str, null);
    }

    public JSONObject getJSONObject(@NonNull String str) {
        return getJSONObject(str, null);
    }

    public <T> T getParcelable(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        return (T) getParcelable(str, creator, null);
    }

    public Object getSerializable(@NonNull String str) {
        return getSerializable(str, null);
    }

    public String getString(@NonNull String str) {
        return getString(str, null);
    }

    public void put(@NonNull String str, byte[] bArr) {
        put(str, bArr, -1);
    }

    public void remove(@NonNull String str) {
        this.a.remove(str);
        this.b.remove(str);
    }

    public static CacheDoubleUtils getInstance(@NonNull CacheMemoryUtils cacheMemoryUtils, @NonNull CacheDiskUtils cacheDiskUtils) {
        String str = cacheDiskUtils.toString() + "_" + cacheMemoryUtils.toString();
        Map<String, CacheDoubleUtils> map = c;
        CacheDoubleUtils cacheDoubleUtils = map.get(str);
        if (cacheDoubleUtils == null) {
            synchronized (CacheDoubleUtils.class) {
                try {
                    cacheDoubleUtils = map.get(str);
                    if (cacheDoubleUtils == null) {
                        cacheDoubleUtils = new CacheDoubleUtils(cacheMemoryUtils, cacheDiskUtils);
                        map.put(str, cacheDoubleUtils);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cacheDoubleUtils;
    }

    public Bitmap getBitmap(@NonNull String str, Bitmap bitmap) {
        Bitmap bitmap2 = (Bitmap) this.a.get(str);
        if (bitmap2 != null) {
            return bitmap2;
        }
        Bitmap bitmap3 = this.b.getBitmap(str);
        if (bitmap3 == null) {
            return bitmap;
        }
        this.a.put(str, bitmap3);
        return bitmap3;
    }

    public byte[] getBytes(@NonNull String str, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.a.get(str);
        if (bArr2 != null) {
            return bArr2;
        }
        byte[] bytes = this.b.getBytes(str);
        if (bytes == null) {
            return bArr;
        }
        this.a.put(str, bytes);
        return bytes;
    }

    public Drawable getDrawable(@NonNull String str, Drawable drawable) {
        Drawable drawable2 = (Drawable) this.a.get(str);
        if (drawable2 != null) {
            return drawable2;
        }
        Drawable drawable3 = this.b.getDrawable(str);
        if (drawable3 == null) {
            return drawable;
        }
        this.a.put(str, drawable3);
        return drawable3;
    }

    public JSONArray getJSONArray(@NonNull String str, JSONArray jSONArray) {
        JSONArray jSONArray2 = (JSONArray) this.a.get(str);
        if (jSONArray2 != null) {
            return jSONArray2;
        }
        JSONArray jSONArray3 = this.b.getJSONArray(str);
        if (jSONArray3 == null) {
            return jSONArray;
        }
        this.a.put(str, jSONArray3);
        return jSONArray3;
    }

    public JSONObject getJSONObject(@NonNull String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = (JSONObject) this.a.get(str);
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        JSONObject jSONObject3 = this.b.getJSONObject(str);
        if (jSONObject3 == null) {
            return jSONObject;
        }
        this.a.put(str, jSONObject3);
        return jSONObject3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public <T> T getParcelable(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t2) {
        T t3 = (T) this.a.get(str);
        if (t3 != null) {
            return t3;
        }
        T t4 = (T) this.b.getParcelable(str, creator);
        if (t4 == null) {
            return t2;
        }
        this.a.put(str, t4);
        return t4;
    }

    public Object getSerializable(@NonNull String str, Object obj) {
        Object obj2 = this.a.get(str);
        if (obj2 != null) {
            return obj2;
        }
        Object serializable = this.b.getSerializable(str);
        if (serializable == null) {
            return obj;
        }
        this.a.put(str, serializable);
        return serializable;
    }

    public String getString(@NonNull String str, String str2) {
        String str3 = (String) this.a.get(str);
        if (str3 != null) {
            return str3;
        }
        String string = this.b.getString(str);
        if (string == null) {
            return str2;
        }
        this.a.put(str, string);
        return string;
    }

    public void put(@NonNull String str, byte[] bArr, int i) {
        this.a.put(str, bArr, i);
        this.b.put(str, bArr, i);
    }

    public void put(@NonNull String str, String str2) {
        put(str, str2, -1);
    }

    public void put(@NonNull String str, String str2, int i) {
        this.a.put(str, str2, i);
        this.b.put(str, str2, i);
    }

    public void put(@NonNull String str, JSONObject jSONObject) {
        put(str, jSONObject, -1);
    }

    public void put(@NonNull String str, JSONObject jSONObject, int i) {
        this.a.put(str, jSONObject, i);
        this.b.put(str, jSONObject, i);
    }

    public void put(@NonNull String str, JSONArray jSONArray) {
        put(str, jSONArray, -1);
    }

    public void put(@NonNull String str, JSONArray jSONArray, int i) {
        this.a.put(str, jSONArray, i);
        this.b.put(str, jSONArray, i);
    }

    public void put(@NonNull String str, Bitmap bitmap) {
        put(str, bitmap, -1);
    }

    public void put(@NonNull String str, Bitmap bitmap, int i) {
        this.a.put(str, bitmap, i);
        this.b.put(str, bitmap, i);
    }

    public void put(@NonNull String str, Drawable drawable) {
        put(str, drawable, -1);
    }

    public void put(@NonNull String str, Drawable drawable, int i) {
        this.a.put(str, drawable, i);
        this.b.put(str, drawable, i);
    }

    public void put(@NonNull String str, Parcelable parcelable) {
        put(str, parcelable, -1);
    }

    public void put(@NonNull String str, Parcelable parcelable, int i) {
        this.a.put(str, parcelable, i);
        this.b.put(str, parcelable, i);
    }

    public void put(@NonNull String str, Serializable serializable) {
        put(str, serializable, -1);
    }

    public void put(@NonNull String str, Serializable serializable, int i) {
        this.a.put(str, serializable, i);
        this.b.put(str, serializable, i);
    }
}
