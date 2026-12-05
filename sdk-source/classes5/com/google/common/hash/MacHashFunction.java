package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class MacHashFunction extends AbstractHashFunction {
    public final Mac a;
    public final Key b;
    public final String e;
    public final int f;
    public final boolean g;

    public static final class MacHasher extends AbstractByteHasher {
        public final Mac b;
        public boolean c;

        @Override // com.google.common.hash.AbstractByteHasher
        public void b(byte b) {
            f();
            this.b.update(b);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void c(ByteBuffer byteBuffer) {
            f();
            Preconditions.checkNotNull(byteBuffer);
            this.b.update(byteBuffer);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void d(byte[] bArr) {
            f();
            this.b.update(bArr);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void e(byte[] bArr, int i, int i2) {
            f();
            this.b.update(bArr, i, i2);
        }

        public final void f() {
            Preconditions.checkState(!this.c, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.Hasher
        public HashCode hash() {
            f();
            this.c = true;
            return HashCode.d(this.b.doFinal());
        }

        public MacHasher(Mac mac) {
            this.b = mac;
        }
    }

    public MacHashFunction(String str, Key key, String str2) {
        Mac macA = a(str, key);
        this.a = macA;
        this.b = (Key) Preconditions.checkNotNull(key);
        this.e = (String) Preconditions.checkNotNull(str2);
        this.f = macA.getMacLength() * 8;
        this.g = c(macA);
    }

    public static Mac a(String str, Key key) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(key);
            return mac;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static boolean c(Mac mac) {
        try {
            mac.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return this.f;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        if (this.g) {
            try {
                return new MacHasher((Mac) this.a.clone());
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new MacHasher(a(this.a.getAlgorithm(), this.b));
    }

    public String toString() {
        return this.e;
    }
}
