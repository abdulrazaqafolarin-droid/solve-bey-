package com.microsoft.cognitiveservices.speech.audio;

import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.PropertyId;
import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class AudioConfig implements AutoCloseable {
    public SafeHandle a;
    public AudioInputStream b;
    public AudioOutputStream c;
    public boolean d;
    public PropertyCollection e;

    static {
        try {
            Class.forName(SpeechConfig.class.getName());
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    public AudioConfig(IntRef intRef) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = null;
        Contracts.throwIfNull(intRef, "config");
        this.a = new SafeHandle(intRef.getValue(), SafeHandleType.AudioConfig);
        this.b = null;
        this.c = null;
        IntRef intRef2 = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBag(this.a, intRef2));
        this.e = new PropertyCollection(intRef2);
    }

    private static final native long createAudioInputFromDefaultMicrophone(IntRef intRef, SafeHandle safeHandle);

    private static final native long createAudioInputFromMicrophoneInput(IntRef intRef, String str, SafeHandle safeHandle);

    private static final native long createAudioInputFromStream(IntRef intRef, SafeHandle safeHandle, SafeHandle safeHandle2);

    private static final native long createAudioInputFromWavFileName(IntRef intRef, String str, SafeHandle safeHandle);

    private static final native long createAudioOutputFromDefaultSpeaker(IntRef intRef);

    private static final native long createAudioOutputFromSpeakerOutput(IntRef intRef, String str);

    private static final native long createAudioOutputFromStream(IntRef intRef, SafeHandle safeHandle);

    private static final native long createAudioOutputFromWavFileName(IntRef intRef, String str);

    public static AudioConfig fromDefaultMicrophoneInput() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioInputFromDefaultMicrophone(intRef, null));
        return new AudioConfig(intRef);
    }

    public static AudioConfig fromDefaultSpeakerOutput() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioOutputFromDefaultSpeaker(intRef));
        return new AudioConfig(intRef);
    }

    public static AudioConfig fromMicrophoneInput(String str) {
        Contracts.throwIfNull(str, "deviceName");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioInputFromMicrophoneInput(intRef, str, null));
        return new AudioConfig(intRef);
    }

    public static AudioConfig fromSpeakerOutput(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioOutputFromSpeakerOutput(intRef, str));
        return new AudioConfig(intRef);
    }

    public static AudioConfig fromStreamInput(AudioInputStream audioInputStream) {
        Contracts.throwIfNull(audioInputStream, "audioStream");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioInputFromStream(intRef, audioInputStream.getImpl(), null));
        return new AudioConfig(intRef, audioInputStream);
    }

    public static AudioConfig fromStreamOutput(AudioOutputStream audioOutputStream) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioOutputFromStream(intRef, audioOutputStream.getImpl()));
        return new AudioConfig(intRef, audioOutputStream);
    }

    public static AudioConfig fromWavFileInput(String str) {
        Contracts.throwIfNull(str, "fileName");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioInputFromWavFileName(intRef, str, null));
        return new AudioConfig(intRef);
    }

    public static AudioConfig fromWavFileOutput(String str) {
        Contracts.throwIfNull(str, "fileName");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioOutputFromWavFileName(intRef, str));
        return new AudioConfig(intRef);
    }

    private final native long getAudioProcessingOptions(SafeHandle safeHandle, IntRef intRef);

    private final native long getPropertyBag(SafeHandle safeHandle, IntRef intRef);

    @Override // java.lang.AutoCloseable
    public void close() {
        AudioInputStream audioInputStream = this.b;
        if (audioInputStream != null && this.d) {
            audioInputStream.close();
        }
        this.b = null;
        PropertyCollection propertyCollection = this.e;
        if (propertyCollection != null) {
            propertyCollection.close();
            this.e = null;
        }
        SafeHandle safeHandle = this.a;
        if (safeHandle != null) {
            safeHandle.close();
            this.a = null;
        }
    }

    public AudioProcessingOptions getAudioProcessingOptions() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getAudioProcessingOptions(this.a, intRef));
        return new AudioProcessingOptions(intRef);
    }

    public SafeHandle getImpl() {
        return this.a;
    }

    public void setProperty(PropertyId propertyId, String str) {
        this.e.setProperty(propertyId, str);
    }

    public AudioConfig(IntRef intRef, AudioInputStream audioInputStream) {
        this(intRef);
        this.b = audioInputStream;
    }

    public static AudioConfig fromDefaultMicrophoneInput(AudioProcessingOptions audioProcessingOptions) {
        Contracts.throwIfNull(audioProcessingOptions, "audioProcessingOptions");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioInputFromDefaultMicrophone(intRef, audioProcessingOptions.getImpl()));
        return new AudioConfig(intRef);
    }

    public static AudioConfig fromMicrophoneInput(String str, AudioProcessingOptions audioProcessingOptions) {
        Contracts.throwIfNull(str, "deviceName");
        Contracts.throwIfNull(audioProcessingOptions, "audioProcessingOptions");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioInputFromMicrophoneInput(intRef, str, audioProcessingOptions.getImpl()));
        return new AudioConfig(intRef);
    }

    public static AudioConfig fromStreamInput(AudioInputStream audioInputStream, AudioProcessingOptions audioProcessingOptions) {
        Contracts.throwIfNull(audioInputStream, "audioStream");
        Contracts.throwIfNull(audioProcessingOptions, "audioProcessingOptions");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioInputFromStream(intRef, audioInputStream.getImpl(), audioProcessingOptions.getImpl()));
        return new AudioConfig(intRef, audioInputStream);
    }

    public static AudioConfig fromWavFileInput(String str, AudioProcessingOptions audioProcessingOptions) {
        Contracts.throwIfNull(str, "fileName");
        Contracts.throwIfNull(audioProcessingOptions, "audioProcessingOptions");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioInputFromWavFileName(intRef, str, audioProcessingOptions.getImpl()));
        return new AudioConfig(intRef);
    }

    public void setProperty(String str, String str2) {
        Contracts.throwIfNullOrWhitespace(str, MediationMetaData.KEY_NAME);
        this.e.setProperty(str, str2);
    }

    public AudioConfig(IntRef intRef, AudioOutputStream audioOutputStream) {
        this(intRef);
        this.c = audioOutputStream;
    }

    public static AudioConfig fromStreamInput(PullAudioInputStreamCallback pullAudioInputStreamCallback) {
        Contracts.throwIfNull(pullAudioInputStreamCallback, "callback");
        PullAudioInputStream pullAudioInputStreamCreate = PullAudioInputStream.create(pullAudioInputStreamCallback);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioInputFromStream(intRef, pullAudioInputStreamCreate.getImpl(), null));
        AudioConfig audioConfig = new AudioConfig(intRef, pullAudioInputStreamCreate);
        audioConfig.d = true;
        return audioConfig;
    }

    public static AudioConfig fromStreamInput(PullAudioInputStreamCallback pullAudioInputStreamCallback, AudioProcessingOptions audioProcessingOptions) {
        Contracts.throwIfNull(pullAudioInputStreamCallback, "callback");
        Contracts.throwIfNull(audioProcessingOptions, "audioProcessingOptions");
        PullAudioInputStream pullAudioInputStreamCreate = PullAudioInputStream.create(pullAudioInputStreamCallback);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createAudioInputFromStream(intRef, pullAudioInputStreamCreate.getImpl(), audioProcessingOptions.getImpl()));
        AudioConfig audioConfig = new AudioConfig(intRef, pullAudioInputStreamCreate);
        audioConfig.d = true;
        return audioConfig;
    }
}
