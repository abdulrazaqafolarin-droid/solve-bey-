package com.azure.json.implementation.jackson.core.sym;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class Name3 extends Name {
    public final int a;
    public final int b;
    public final int c;

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int i) {
        return false;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int i, int i2) {
        return false;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int i, int i2, int i3) {
        return this.a == i && this.b == i2 && this.c == i3;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int[] iArr, int i) {
        return i == 3 && iArr[0] == this.a && iArr[1] == this.b && iArr[2] == this.c;
    }
}
