package com.azure.json.implementation.jackson.core.sym;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class Name1 extends Name {
    public static final Name1 b = new Name1("", 0, 0);
    public final int a;

    public Name1(String str, int i, int i2) {
        super(str, i);
        this.a = i2;
    }

    public static Name1 getEmptyName() {
        return b;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int i, int i2, int i3) {
        return false;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int i) {
        return i == this.a;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int i, int i2) {
        return i == this.a && i2 == 0;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int[] iArr, int i) {
        return i == 1 && iArr[0] == this.a;
    }
}
