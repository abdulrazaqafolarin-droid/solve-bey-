package com.azure.json.implementation.jackson.core;

import com.azure.json.implementation.jackson.core.io.CharacterEscapes;
import com.azure.json.implementation.jackson.core.io.SerializedString;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class JsonpCharacterEscapes extends CharacterEscapes {
    public static final int[] a = CharacterEscapes.standardAsciiEscapesForJSON();
    public static final SerializedString b = new SerializedString("\\u2028");
    public static final SerializedString c = new SerializedString("\\u2029");
    public static final JsonpCharacterEscapes d = new JsonpCharacterEscapes();
    private static final long serialVersionUID = 1;

    public static JsonpCharacterEscapes instance() {
        return d;
    }

    @Override // com.azure.json.implementation.jackson.core.io.CharacterEscapes
    public int[] getEscapeCodesForAscii() {
        return a;
    }

    @Override // com.azure.json.implementation.jackson.core.io.CharacterEscapes
    public SerializableString getEscapeSequence(int i) {
        if (i == 8232) {
            return b;
        }
        if (i != 8233) {
            return null;
        }
        return c;
    }
}
