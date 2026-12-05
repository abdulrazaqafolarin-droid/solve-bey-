package com.microsoft.cognitiveservices.speech.audio;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class MicrophoneCoordinates {
    public int a;
    public int b;
    public int c;

    public MicrophoneCoordinates(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public int getX() {
        return this.a;
    }

    public int getY() {
        return this.b;
    }

    public int getZ() {
        return this.c;
    }

    public MicrophoneCoordinates(MicrophoneCoordinates microphoneCoordinates) {
        this.a = microphoneCoordinates.a;
        this.b = microphoneCoordinates.b;
        this.c = microphoneCoordinates.c;
    }
}
