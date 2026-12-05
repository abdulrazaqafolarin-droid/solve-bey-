package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.util.TypeKey;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class ReadOnlyClassToSerializerMap {
    public final Bucket[] a;
    public final int b;
    public final int c;

    public static final class Bucket {
        public final JsonSerializer<Object> a;
        public final Bucket b;
        public final Class<?> c;
        public final JavaType d;
        public final boolean e;

        public Bucket(Bucket bucket, TypeKey typeKey, JsonSerializer<Object> jsonSerializer) {
            this.b = bucket;
            this.a = jsonSerializer;
            this.e = typeKey.isTyped();
            this.c = typeKey.getRawType();
            this.d = typeKey.getType();
        }

        public boolean a(JavaType javaType) {
            return this.e && javaType.equals(this.d);
        }

        public boolean b(Class<?> cls) {
            return this.c == cls && this.e;
        }

        public boolean c(JavaType javaType) {
            return !this.e && javaType.equals(this.d);
        }

        public boolean d(Class<?> cls) {
            return this.c == cls && !this.e;
        }
    }

    public ReadOnlyClassToSerializerMap(Map<TypeKey, JsonSerializer<Object>> map) {
        int iA = a(map.size());
        this.b = iA;
        this.c = iA - 1;
        Bucket[] bucketArr = new Bucket[iA];
        for (Map.Entry<TypeKey, JsonSerializer<Object>> entry : map.entrySet()) {
            TypeKey key = entry.getKey();
            int iHashCode = key.hashCode() & this.c;
            bucketArr[iHashCode] = new Bucket(bucketArr[iHashCode], key, entry.getValue());
        }
        this.a = bucketArr;
    }

    public static final int a(int i) {
        int i2 = 8;
        while (i2 < (i <= 64 ? i + i : i + (i >> 2))) {
            i2 += i2;
        }
        return i2;
    }

    public static ReadOnlyClassToSerializerMap from(HashMap<TypeKey, JsonSerializer<Object>> map) {
        return new ReadOnlyClassToSerializerMap(map);
    }

    public int size() {
        return this.b;
    }

    public JsonSerializer<Object> typedValueSerializer(JavaType javaType) {
        Bucket bucket = this.a[TypeKey.typedHash(javaType) & this.c];
        if (bucket == null) {
            return null;
        }
        if (bucket.a(javaType)) {
            return bucket.a;
        }
        do {
            bucket = bucket.b;
            if (bucket == null) {
                return null;
            }
        } while (!bucket.a(javaType));
        return bucket.a;
    }

    public JsonSerializer<Object> untypedValueSerializer(JavaType javaType) {
        Bucket bucket = this.a[TypeKey.untypedHash(javaType) & this.c];
        if (bucket == null) {
            return null;
        }
        if (bucket.c(javaType)) {
            return bucket.a;
        }
        do {
            bucket = bucket.b;
            if (bucket == null) {
                return null;
            }
        } while (!bucket.c(javaType));
        return bucket.a;
    }

    public JsonSerializer<Object> typedValueSerializer(Class<?> cls) {
        Bucket bucket = this.a[TypeKey.typedHash(cls) & this.c];
        if (bucket == null) {
            return null;
        }
        if (bucket.b(cls)) {
            return bucket.a;
        }
        do {
            bucket = bucket.b;
            if (bucket == null) {
                return null;
            }
        } while (!bucket.b(cls));
        return bucket.a;
    }

    public JsonSerializer<Object> untypedValueSerializer(Class<?> cls) {
        Bucket bucket = this.a[TypeKey.untypedHash(cls) & this.c];
        if (bucket == null) {
            return null;
        }
        if (bucket.d(cls)) {
            return bucket.a;
        }
        do {
            bucket = bucket.b;
            if (bucket == null) {
                return null;
            }
        } while (!bucket.d(cls));
        return bucket.a;
    }
}
