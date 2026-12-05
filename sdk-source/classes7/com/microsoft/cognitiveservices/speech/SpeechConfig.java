package com.microsoft.cognitiveservices.speech;

import com.azure.core.credential.TokenCredential;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.metadata.MediationMetaData;
import java.net.URI;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SpeechConfig implements AutoCloseable {
    public static Class<?> speechConfigClass;
    public TokenCredential a;
    public SafeHandle b;
    public PropertyCollection c;
    public boolean d;

    static {
        boolean zEquals = System.getProperty("java.specification.vendor").equals("The Android Project");
        try {
            try {
                Class.forName("com.microsoft.cognitiveservices.speech.NativeLibraryLoader").getMethod("loadNativeBinding", null).invoke(null, null);
            } catch (Throwable th) {
                if (!zEquals) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (!zEquals) {
                String str = String.format("Error with native library loader: %s: %s", th2.getClass().getCanonicalName(), th2.getMessage());
                System.err.println(str);
                throw new UnsupportedOperationException(str);
            }
            System.loadLibrary("Microsoft.CognitiveServices.Speech.java.bindings");
            System.loadLibrary("Microsoft.CognitiveServices.Speech.core");
        }
        setTempDirectory(System.getProperty("java.io.tmpdir"));
        speechConfigClass = SpeechConfig.class;
    }

    public SpeechConfig(long j) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = false;
        Contracts.throwIfNull(j, "handleValue");
        this.b = new SafeHandle(j, SafeHandleType.SpeechConfig);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBag(this.b, intRef));
        PropertyCollection propertyCollection = new PropertyCollection(intRef);
        this.c = propertyCollection;
        propertyCollection.setProperty("AZAC-SDK-PROGRAMMING-LANGUAGE", "Java");
    }

    private static final native long fromAuthorizationToken(IntRef intRef, String str, String str2);

    public static SpeechConfig fromAuthorizationToken(String str, String str2) {
        Contracts.throwIfNullOrWhitespace(str, "authorizationToken");
        Contracts.throwIfNullOrWhitespace(str2, "region");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(fromAuthorizationToken(intRef, str, str2));
        return new SpeechConfig(intRef.getValue());
    }

    private static final native long fromEndpoint(IntRef intRef, String str, String str2);

    public static SpeechConfig fromEndpoint(URI uri) {
        Contracts.throwIfNull(uri, "endpoint");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(fromEndpoint(intRef, uri.toString(), null));
        return new SpeechConfig(intRef.getValue());
    }

    private static final native long fromHost(IntRef intRef, String str, String str2);

    public static SpeechConfig fromHost(URI uri) {
        Contracts.throwIfNull(uri, "host");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(fromHost(intRef, uri.toString(), null));
        return new SpeechConfig(intRef.getValue());
    }

    private static final native long fromSubscription(IntRef intRef, String str, String str2);

    public static SpeechConfig fromSubscription(String str, String str2) {
        Contracts.throwIfIllegalSubscriptionKey(str, "subscriptionKey");
        Contracts.throwIfNullOrWhitespace(str2, "region");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(fromSubscription(intRef, str, str2));
        return new SpeechConfig(intRef.getValue());
    }

    private final native long getPropertyBag(SafeHandle safeHandle, IntRef intRef);

    private final native long setAudioOutputFormat(SafeHandle safeHandle, int i);

    private final native long setProfanity(SafeHandle safeHandle, int i);

    private final native long setServiceProperty(SafeHandle safeHandle, String str, String str2, int i);

    private static final native void setTempDirectory(String str);

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.d) {
            return;
        }
        PropertyCollection propertyCollection = this.c;
        if (propertyCollection != null) {
            propertyCollection.close();
            this.c = null;
        }
        SafeHandle safeHandle = this.b;
        if (safeHandle != null) {
            safeHandle.close();
            this.b = null;
        }
        this.d = true;
    }

    public void enableAudioLogging() {
        this.c.setProperty(PropertyId.SpeechServiceConnection_EnableAudioLogging, "true");
    }

    public void enableDictation() {
        this.c.setProperty(PropertyId.SpeechServiceConnection_RecoMode, "DICTATION");
    }

    public String getAuthorizationToken() {
        return this.c.getProperty(PropertyId.SpeechServiceAuthorization_Token);
    }

    public String getEndpointId() {
        return this.c.getProperty(PropertyId.SpeechServiceConnection_EndpointId);
    }

    public SafeHandle getImpl() {
        return this.b;
    }

    public OutputFormat getOutputFormat() {
        return this.c.getProperty(PropertyId.SpeechServiceResponse_RequestDetailedResultTrueFalse).equals("true") ? OutputFormat.Detailed : OutputFormat.Simple;
    }

    public String getProperty(PropertyId propertyId) {
        return this.c.getProperty(propertyId);
    }

    public String getSpeechRecognitionLanguage() {
        return this.c.getProperty(PropertyId.SpeechServiceConnection_RecoLanguage);
    }

    public String getSpeechSynthesisLanguage() {
        return this.c.getProperty(PropertyId.SpeechServiceConnection_SynthLanguage);
    }

    public String getSpeechSynthesisOutputFormat() {
        return this.c.getProperty(PropertyId.SpeechServiceConnection_SynthOutputFormat);
    }

    public String getSpeechSynthesisVoiceName() {
        return this.c.getProperty(PropertyId.SpeechServiceConnection_SynthVoice);
    }

    public TokenCredential getTokenCredential() {
        return this.a;
    }

    public void requestWordLevelTimestamps() {
        this.c.setProperty(PropertyId.SpeechServiceResponse_RequestWordLevelTimestamps, "true");
    }

    public void setAuthorizationToken(String str) {
        Contracts.throwIfNullOrWhitespace(str, TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE);
        this.c.setProperty(PropertyId.SpeechServiceAuthorization_Token, str);
    }

    public void setEndpointId(String str) {
        Contracts.throwIfNullOrWhitespace(str, TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE);
        this.c.setProperty(PropertyId.SpeechServiceConnection_EndpointId, str);
    }

    public void setOutputFormat(OutputFormat outputFormat) {
        this.c.setProperty(PropertyId.SpeechServiceResponse_RequestDetailedResultTrueFalse, outputFormat == OutputFormat.Detailed ? "true" : "false");
    }

    public void setProfanity(ProfanityOption profanityOption) {
        Contracts.throwIfFail(setProfanity(this.b, profanityOption.getValue()));
    }

    public void setProperty(PropertyId propertyId, String str) {
        this.c.setProperty(propertyId, str);
    }

    public void setProxy(String str, int i, String str2, String str3) {
        Contracts.throwIfNullOrWhitespace(str, "proxyHostName");
        Contracts.throwIfNull(str2, "proxyUserName");
        Contracts.throwIfNull(str3, "proxyPassword");
        if (i <= 0) {
            throw new IllegalArgumentException("invalid proxy port");
        }
        this.c.setProperty(PropertyId.SpeechServiceConnection_ProxyHostName, str);
        this.c.setProperty(PropertyId.SpeechServiceConnection_ProxyPort, Integer.toString(i));
        if (str2 != "") {
            this.c.setProperty(PropertyId.SpeechServiceConnection_ProxyUserName, str2);
        }
        if (str3 != "") {
            this.c.setProperty(PropertyId.SpeechServiceConnection_ProxyPassword, str3);
        }
    }

    public void setServiceProperty(String str, String str2, ServicePropertyChannel servicePropertyChannel) {
        Contracts.throwIfNullOrWhitespace(str, MediationMetaData.KEY_NAME);
        Contracts.throwIfNullOrWhitespace(str2, TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE);
        Contracts.throwIfFail(setServiceProperty(this.b, str, str2, servicePropertyChannel.getValue()));
    }

    public void setSpeechRecognitionLanguage(String str) {
        Contracts.throwIfNullOrWhitespace(str, TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE);
        this.c.setProperty(PropertyId.SpeechServiceConnection_RecoLanguage, str);
    }

    public void setSpeechSynthesisLanguage(String str) {
        Contracts.throwIfNullOrWhitespace(str, TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE);
        this.c.setProperty(PropertyId.SpeechServiceConnection_SynthLanguage, str);
    }

    public void setSpeechSynthesisOutputFormat(SpeechSynthesisOutputFormat speechSynthesisOutputFormat) {
        Contracts.throwIfFail(setAudioOutputFormat(this.b, speechSynthesisOutputFormat.getValue()));
    }

    public void setSpeechSynthesisVoiceName(String str) {
        Contracts.throwIfNullOrWhitespace(str, TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE);
        this.c.setProperty(PropertyId.SpeechServiceConnection_SynthVoice, str);
    }

    public SpeechConfig(long j, TokenCredential tokenCredential) {
        this(j);
        this.a = tokenCredential;
    }

    public static SpeechConfig fromEndpoint(URI uri, TokenCredential tokenCredential) {
        Contracts.throwIfNull(uri, "endpoint");
        Contracts.throwIfNull(tokenCredential, "credential");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(fromEndpoint(intRef, uri.toString(), null));
        return new SpeechConfig(intRef.getValue(), tokenCredential);
    }

    public static SpeechConfig fromHost(URI uri, String str) {
        Contracts.throwIfNull(uri, "host");
        if (str == null) {
            throw new NullPointerException("subscriptionKey");
        }
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(fromHost(intRef, uri.toString(), str));
        return new SpeechConfig(intRef.getValue());
    }

    public String getProperty(String str) {
        return this.c.getProperty(str);
    }

    public void setProperty(String str, String str2) {
        Contracts.throwIfNullOrWhitespace(str, MediationMetaData.KEY_NAME);
        this.c.setProperty(str, str2);
    }

    public static SpeechConfig fromEndpoint(URI uri, String str) {
        Contracts.throwIfNull(uri, "endpoint");
        if (str == null) {
            throw new NullPointerException("subscriptionKey");
        }
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(fromEndpoint(intRef, uri.toString(), str));
        return new SpeechConfig(intRef.getValue());
    }
}
