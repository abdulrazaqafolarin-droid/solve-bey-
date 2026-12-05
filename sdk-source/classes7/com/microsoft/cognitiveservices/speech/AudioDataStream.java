package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class AudioDataStream implements AutoCloseable {
    public SafeHandle a;
    public PropertyCollection b;
    public boolean c = false;
    public final Object d = new Object();
    public int e = 0;

    public AudioDataStream(IntRef intRef) {
        this.a = null;
        Contracts.throwIfNull(intRef, "stream");
        AsyncThreadService.initialize();
        this.a = new SafeHandle(intRef.getValue(), SafeHandleType.AudioDataStream);
        IntRef intRef2 = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromStreamHandle(this.a, intRef2));
        this.b = new PropertyCollection(intRef2);
    }

    private final native boolean canReadData(SafeHandle safeHandle, long j);

    private final native boolean canReadData(SafeHandle safeHandle, long j, long j2);

    private static final native long createFromKeywordResult(IntRef intRef, SafeHandle safeHandle);

    private static final native long createFromResult(IntRef intRef, SafeHandle safeHandle);

    private final native long detachInput(SafeHandle safeHandle);

    public static AudioDataStream fromResult(KeywordRecognitionResult keywordRecognitionResult) {
        Contracts.throwIfNull(keywordRecognitionResult, "result");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createFromKeywordResult(intRef, keywordRecognitionResult.getImpl()));
        return new AudioDataStream(intRef);
    }

    private final native long getPosition(SafeHandle safeHandle, IntRef intRef);

    private final native long getPropertyBagFromStreamHandle(SafeHandle safeHandle, IntRef intRef);

    private final native long getStatus(SafeHandle safeHandle, IntRef intRef);

    private final native long readData(SafeHandle safeHandle, byte[] bArr, long j, IntRef intRef);

    private final native long readData(SafeHandle safeHandle, byte[] bArr, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long saveToWaveFile(SafeHandle safeHandle, String str);

    private final native long setPosition(SafeHandle safeHandle, long j);

    public boolean canReadData(long j) {
        return canReadData(this.a, j);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.d) {
            try {
                if (this.e != 0) {
                    throw new IllegalStateException("Cannot dispose an audio data stream while async saving to wave file is running. Await async operation to avoid unexpected disposals.");
                }
                d(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(boolean z) {
        if (!this.c && z) {
            SafeHandle safeHandle = this.a;
            if (safeHandle != null) {
                safeHandle.close();
                this.a = null;
            }
            PropertyCollection propertyCollection = this.b;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.b = null;
            }
            AsyncThreadService.shutdown();
            this.c = true;
        }
    }

    public void detachInput() {
        Contracts.throwIfFail(detachInput(this.a));
    }

    public final void e(Runnable runnable) {
        synchronized (this.d) {
            this.e++;
        }
        if (this.c) {
            throw new IllegalStateException(AudioDataStream.class.getName());
        }
        try {
            runnable.run();
            synchronized (this.d) {
                this.e--;
            }
        } catch (Throwable th) {
            synchronized (this.d) {
                this.e--;
                throw th;
            }
        }
    }

    public SafeHandle getImpl() {
        return this.a;
    }

    public long getPosition() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPosition(this.a, intRef));
        return intRef.getValue();
    }

    public PropertyCollection getProperties() {
        return this.b;
    }

    public StreamStatus getStatus() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getStatus(this.a, intRef));
        return StreamStatus.values()[(int) intRef.getValue()];
    }

    public long readData(long j, byte[] bArr) {
        if (j < 0) {
            throw new IndexOutOfBoundsException();
        }
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(readData(this.a, bArr, j, intRef));
        return intRef.getValue();
    }

    public void saveToWavFile(String str) {
        Contracts.throwIfFail(saveToWaveFile(this.a, str));
    }

    public Future<Void> saveToWavFileAsync(final String str) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.AudioDataStream.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.e(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.AudioDataStream.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        Contracts.throwIfFail(AudioDataStream.this.saveToWaveFile(this.a, str));
                    }
                });
                return null;
            }
        });
    }

    public void setPosition(long j) {
        if (j < 0) {
            throw new IndexOutOfBoundsException();
        }
        Contracts.throwIfFail(setPosition(this.a, j));
    }

    public static AudioDataStream fromResult(SpeechSynthesisResult speechSynthesisResult) {
        Contracts.throwIfNull(speechSynthesisResult, "result");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createFromResult(intRef, speechSynthesisResult.getImpl()));
        return new AudioDataStream(intRef);
    }

    public boolean canReadData(long j, long j2) {
        if (j >= 0) {
            return canReadData(this.a, j, j2);
        }
        throw new IndexOutOfBoundsException();
    }

    public long readData(byte[] bArr) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(readData(this.a, bArr, intRef));
        return intRef.getValue();
    }
}
