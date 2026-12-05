package com.microsoft.cognitiveservices.speech.util;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TelemetryManager {
    public static volatile TelemetryManager b;
    public HttpClient a = new HttpClient();

    public static TelemetryManager getSingleton() {
        if (b == null) {
            synchronized (TelemetryManager.class) {
                if (b == null) {
                    try {
                        System.loadLibrary("Microsoft.CognitiveServices.Speech.extension.telemetry");
                    } catch (Exception unused) {
                        System.loadLibrary("Microsoft.CognitiveServices.Speech.extension.telemetry");
                    }
                    b = new TelemetryManager();
                }
            }
        }
        return b;
    }
}
