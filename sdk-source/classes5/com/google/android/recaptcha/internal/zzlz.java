package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class zzlz extends IllegalArgumentException {
    public zzlz(int i, int i2) {
        super("Unpaired surrogate at index " + i + " of " + i2);
    }
}
