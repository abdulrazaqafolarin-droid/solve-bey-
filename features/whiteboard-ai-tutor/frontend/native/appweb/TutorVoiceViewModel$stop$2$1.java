package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.panda.app.auth.FirebaseIdTokenProvider;
import com.mathsolvenow.panda.app.auth.IdTokenResult;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TutorVoiceViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$stop$2$1", f = "TutorVoiceViewModel.kt", i = {0, 1, 1, 2}, l = {193, 199, 204}, m = "invokeSuspend", n = {"recording", "recording", "bytes", "recording"}, s = {"L$0", "L$0", "L$1", "L$0"})
public final class TutorVoiceViewModel$stop$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TutorVoiceViewModel.Session $current;
    final /* synthetic */ boolean $stopped;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TutorVoiceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorVoiceViewModel$stop$2$1(TutorVoiceViewModel tutorVoiceViewModel, TutorVoiceViewModel.Session session, boolean z, Continuation<? super TutorVoiceViewModel$stop$2$1> continuation) {
        super(2, continuation);
        this.this$0 = tutorVoiceViewModel;
        this.$current = session;
        this.$stopped = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TutorVoiceViewModel$stop$2$1(this.this$0, this.$current, this.$stopped, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3 A[Catch: all -> 0x0053, Exception -> 0x0057, TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, TryCatch #8 {TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, Exception -> 0x0057, all -> 0x0053, blocks: (B:56:0x00cd, B:58:0x00d3, B:60:0x00df, B:64:0x00eb, B:76:0x013a, B:78:0x013e, B:79:0x0170, B:80:0x0171, B:81:0x0176, B:29:0x004f, B:52:0x00af), top: B:110:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00df A[Catch: all -> 0x0053, Exception -> 0x0057, TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, TRY_LEAVE, TryCatch #8 {TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, Exception -> 0x0057, all -> 0x0053, blocks: (B:56:0x00cd, B:58:0x00d3, B:60:0x00df, B:64:0x00eb, B:76:0x013a, B:78:0x013e, B:79:0x0170, B:80:0x0171, B:81:0x0176, B:29:0x004f, B:52:0x00af), top: B:110:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00eb A[Catch: all -> 0x0053, Exception -> 0x0057, TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #8 {TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, Exception -> 0x0057, all -> 0x0053, blocks: (B:56:0x00cd, B:58:0x00d3, B:60:0x00df, B:64:0x00eb, B:76:0x013a, B:78:0x013e, B:79:0x0170, B:80:0x0171, B:81:0x0176, B:29:0x004f, B:52:0x00af), top: B:110:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[Catch: all -> 0x001b, TutorVoiceFailure -> 0x001e, CancellationException -> 0x0021, Exception -> 0x0190, TryCatch #13 {all -> 0x001b, blocks: (B:8:0x0016, B:68:0x0105, B:70:0x0111, B:72:0x0117, B:73:0x0128, B:96:0x01ad, B:98:0x01b7, B:103:0x01d1, B:91:0x0190, B:93:0x019a), top: B:108:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0117 A[Catch: all -> 0x001b, TutorVoiceFailure -> 0x001e, CancellationException -> 0x0021, Exception -> 0x0190, TryCatch #13 {all -> 0x001b, blocks: (B:8:0x0016, B:68:0x0105, B:70:0x0111, B:72:0x0117, B:73:0x0128, B:96:0x01ad, B:98:0x01b7, B:103:0x01d1, B:91:0x0190, B:93:0x019a), top: B:108:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0128 A[Catch: all -> 0x001b, TutorVoiceFailure -> 0x001e, CancellationException -> 0x0021, Exception -> 0x0190, TRY_LEAVE, TryCatch #13 {all -> 0x001b, blocks: (B:8:0x0016, B:68:0x0105, B:70:0x0111, B:72:0x0117, B:73:0x0128, B:96:0x01ad, B:98:0x01b7, B:103:0x01d1, B:91:0x0190, B:93:0x019a), top: B:108:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0131 A[PHI: r0
  0x0131: PHI (r0v18 java.io.File) = (r0v16 java.io.File), (r0v17 java.io.File), (r0v19 java.io.File) binds: [B:95:0x01ac, B:99:0x01ca, B:74:0x012f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x013a A[Catch: all -> 0x0053, Exception -> 0x0057, TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, TRY_ENTER, TryCatch #8 {TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, Exception -> 0x0057, all -> 0x0053, blocks: (B:56:0x00cd, B:58:0x00d3, B:60:0x00df, B:64:0x00eb, B:76:0x013a, B:78:0x013e, B:79:0x0170, B:80:0x0171, B:81:0x0176, B:29:0x004f, B:52:0x00af), top: B:110:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:78:0x013e A[Catch: all -> 0x0053, Exception -> 0x0057, TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, TryCatch #8 {TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, Exception -> 0x0057, all -> 0x0053, blocks: (B:56:0x00cd, B:58:0x00d3, B:60:0x00df, B:64:0x00eb, B:76:0x013a, B:78:0x013e, B:79:0x0170, B:80:0x0171, B:81:0x0176, B:29:0x004f, B:52:0x00af), top: B:110:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0171 A[Catch: all -> 0x0053, Exception -> 0x0057, TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, TryCatch #8 {TutorVoiceFailure -> 0x005a, CancellationException -> 0x005e, Exception -> 0x0057, all -> 0x0053, blocks: (B:56:0x00cd, B:58:0x00d3, B:60:0x00df, B:64:0x00eb, B:76:0x013a, B:78:0x013e, B:79:0x0170, B:80:0x0171, B:81:0x0176, B:29:0x004f, B:52:0x00af), top: B:110:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:93:0x019a A[Catch: all -> 0x001b, TryCatch #13 {all -> 0x001b, blocks: (B:8:0x0016, B:68:0x0105, B:70:0x0111, B:72:0x0117, B:73:0x0128, B:96:0x01ad, B:98:0x01b7, B:103:0x01d1, B:91:0x0190, B:93:0x019a), top: B:108:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b7 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #13 {all -> 0x001b, blocks: (B:8:0x0016, B:68:0x0105, B:70:0x0111, B:72:0x0117, B:73:0x0128, B:96:0x01ad, B:98:0x01b7, B:103:0x01d1, B:91:0x0190, B:93:0x019a), top: B:108:0x000a }] */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x013e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final Object invokeSuspend(Object obj) throws Throwable {
        File file;
        TutorVoiceFailure e;
        File file2;
        byte[] bArr;
        Object idToken$default;
        byte[] bArr2;
        IdTokenResult idTokenResult;
        IdTokenResult.Success success;
        String str;
        File coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.this$0.d(this.$current)) {
                    return Unit.INSTANCE;
                }
                String strLocalText = this.$current.getResult().localText(this.$stopped, this.$current.getApiOnly());
                if (strLocalText != null) {
                    this.this$0.f(this.$current, strLocalText);
                    return Unit.INSTANCE;
                }
                File file3 = this.this$0.file;
                try {
                    if (file3 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    CoroutineDispatcher io = Dispatchers.getIO();
                    TutorVoiceViewModel$stop$2$1$bytes$1 tutorVoiceViewModel$stop$2$1$bytes$1 = new TutorVoiceViewModel$stop$2$1$bytes$1(file3, null);
                    this.L$0 = file3;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(io, tutorVoiceViewModel$stop$2$1$bytes$1, this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    file2 = file3;
                    obj = objWithContext;
                    bArr = (byte[]) obj;
                    FirebaseIdTokenProvider firebaseIdTokenProvider = FirebaseIdTokenProvider.INSTANCE;
                    String uid = this.$current.getUid();
                    this.L$0 = file2;
                    this.L$1 = bArr;
                    this.label = 2;
                    idToken$default = FirebaseIdTokenProvider.getIdToken$default(firebaseIdTokenProvider, uid, false, this, 2, null);
                    if (idToken$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bArr2 = bArr;
                    obj = idToken$default;
                    idTokenResult = (IdTokenResult) obj;
                    if (!(idTokenResult instanceof IdTokenResult.Success)) {
                        if (!(idTokenResult instanceof IdTokenResult.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        String strName = ((IdTokenResult.Failure) idTokenResult).getReason().name();
                        Locale locale = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                        String lowerCase = strName.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        throw new TutorVoiceFailure("stt_auth_" + lowerCase, null, 2, null);
                    }
                    success = (IdTokenResult.Success) idTokenResult;
                    if (!this.this$0.d(this.$current)) {
                        Unit unit = Unit.INSTANCE;
                        if (file2 != null) {
                            Boxing.boxBoolean(file2.delete());
                        }
                        return unit;
                    }
                    TutorVoiceViewModel tutorVoiceViewModel = this.this$0;
                    String token = success.getToken();
                    String uid2 = this.$current.getUid();
                    this.L$0 = file2;
                    this.L$1 = null;
                    this.label = 3;
                    obj = tutorVoiceViewModel.o(bArr2, token, uid2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    file = file2;
                    str = (String) obj;
                    if (this.this$0.d(this.$current)) {
                        if (StringsKt.isBlank(str)) {
                            this.this$0.i(this.$current, "Done", "empty", "recognition", "stt_empty");
                        } else {
                            this.this$0.f(this.$current, str);
                        }
                    }
                    if (file != null) {
                        Boxing.boxBoolean(file.delete());
                    }
                } catch (TutorVoiceFailure e2) {
                    file = file3;
                    e = e2;
                    if (this.this$0.d(this.$current)) {
                        this.this$0.i(this.$current, "Done", "failure", e.getStage(), e.getCode());
                    }
                    if (file != null) {
                    }
                    return Unit.INSTANCE;
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception unused) {
                    file = file3;
                    if (this.this$0.d(this.$current)) {
                        this.this$0.i(this.$current, "Done", "failure", "recognition", "stt_failed");
                    }
                    if (file != null) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    coroutine_suspended = file3;
                    th = th;
                    if (coroutine_suspended != 0) {
                        Boxing.boxBoolean(coroutine_suspended.delete());
                    }
                    throw th;
                }
            } else if (i == 1) {
                file2 = (File) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    bArr = (byte[]) obj;
                    FirebaseIdTokenProvider firebaseIdTokenProvider2 = FirebaseIdTokenProvider.INSTANCE;
                    String uid3 = this.$current.getUid();
                    this.L$0 = file2;
                    this.L$1 = bArr;
                    this.label = 2;
                    idToken$default = FirebaseIdTokenProvider.getIdToken$default(firebaseIdTokenProvider2, uid3, false, this, 2, null);
                    if (idToken$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bArr2 = bArr;
                    obj = idToken$default;
                    idTokenResult = (IdTokenResult) obj;
                    if (!(idTokenResult instanceof IdTokenResult.Success)) {
                        if (!(idTokenResult instanceof IdTokenResult.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        String strName2 = ((IdTokenResult.Failure) idTokenResult).getReason().name();
                        Locale locale2 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
                        String lowerCase2 = strName2.toLowerCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        throw new TutorVoiceFailure("stt_auth_" + lowerCase2, null, 2, null);
                    }
                    success = (IdTokenResult.Success) idTokenResult;
                    if (!this.this$0.d(this.$current)) {
                        Unit unit2 = Unit.INSTANCE;
                        if (file2 != null) {
                            Boxing.boxBoolean(file2.delete());
                        }
                        return unit2;
                    }
                    TutorVoiceViewModel tutorVoiceViewModel2 = this.this$0;
                    String token2 = success.getToken();
                    String uid4 = this.$current.getUid();
                    this.L$0 = file2;
                    this.L$1 = null;
                    this.label = 3;
                    obj = tutorVoiceViewModel2.o(bArr2, token2, uid4, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    file = file2;
                    str = (String) obj;
                    if (this.this$0.d(this.$current)) {
                        if (StringsKt.isBlank(str)) {
                            this.this$0.i(this.$current, "Done", "empty", "recognition", "stt_empty");
                        } else {
                            this.this$0.f(this.$current, str);
                        }
                    }
                    if (file != null) {
                        Boxing.boxBoolean(file.delete());
                    }
                } catch (TutorVoiceFailure e4) {
                    e = e4;
                    file = file2;
                    if (this.this$0.d(this.$current)) {
                        this.this$0.i(this.$current, "Done", "failure", e.getStage(), e.getCode());
                    }
                    if (file != null) {
                    }
                    return Unit.INSTANCE;
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception unused2) {
                    file = file2;
                    if (this.this$0.d(this.$current)) {
                        this.this$0.i(this.$current, "Done", "failure", "recognition", "stt_failed");
                    }
                    if (file != null) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    coroutine_suspended = file2;
                    if (coroutine_suspended != 0) {
                        Boxing.boxBoolean(coroutine_suspended.delete());
                    }
                    throw th;
                }
            } else if (i == 2) {
                byte[] bArr3 = (byte[]) this.L$1;
                File file4 = (File) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    bArr2 = bArr3;
                    file2 = file4;
                    idTokenResult = (IdTokenResult) obj;
                    if (!(idTokenResult instanceof IdTokenResult.Success)) {
                        if (!(idTokenResult instanceof IdTokenResult.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        String strName3 = ((IdTokenResult.Failure) idTokenResult).getReason().name();
                        Locale locale3 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(locale3, "ROOT");
                        String lowerCase3 = strName3.toLowerCase(locale3);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                        throw new TutorVoiceFailure("stt_auth_" + lowerCase3, null, 2, null);
                    }
                    success = (IdTokenResult.Success) idTokenResult;
                    if (!this.this$0.d(this.$current)) {
                        Unit unit3 = Unit.INSTANCE;
                        if (file2 != null) {
                            Boxing.boxBoolean(file2.delete());
                        }
                        return unit3;
                    }
                    TutorVoiceViewModel tutorVoiceViewModel3 = this.this$0;
                    String token3 = success.getToken();
                    String uid5 = this.$current.getUid();
                    this.L$0 = file2;
                    this.L$1 = null;
                    this.label = 3;
                    obj = tutorVoiceViewModel3.o(bArr2, token3, uid5, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    file = file2;
                    str = (String) obj;
                    if (this.this$0.d(this.$current)) {
                        if (StringsKt.isBlank(str)) {
                            this.this$0.i(this.$current, "Done", "empty", "recognition", "stt_empty");
                        } else {
                            this.this$0.f(this.$current, str);
                        }
                    }
                    if (file != null) {
                        Boxing.boxBoolean(file.delete());
                    }
                } catch (TutorVoiceFailure e6) {
                    e = e6;
                    file = file4;
                    if (this.this$0.d(this.$current)) {
                        this.this$0.i(this.$current, "Done", "failure", e.getStage(), e.getCode());
                    }
                    if (file != null) {
                    }
                    return Unit.INSTANCE;
                } catch (CancellationException e7) {
                    throw e7;
                } catch (Exception unused3) {
                    file = file4;
                    if (this.this$0.d(this.$current)) {
                        this.this$0.i(this.$current, "Done", "failure", "recognition", "stt_failed");
                    }
                    if (file != null) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    coroutine_suspended = file4;
                    if (coroutine_suspended != 0) {
                        Boxing.boxBoolean(coroutine_suspended.delete());
                    }
                    throw th;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = (File) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    str = (String) obj;
                    if (this.this$0.d(this.$current)) {
                        if (StringsKt.isBlank(str)) {
                            this.this$0.i(this.$current, "Done", "empty", "recognition", "stt_empty");
                        } else {
                            this.this$0.f(this.$current, str);
                        }
                    }
                    if (file != null) {
                        Boxing.boxBoolean(file.delete());
                    }
                } catch (TutorVoiceFailure e8) {
                    e = e8;
                    if (this.this$0.d(this.$current)) {
                        this.this$0.i(this.$current, "Done", "failure", e.getStage(), e.getCode());
                    }
                    if (file != null) {
                    }
                    return Unit.INSTANCE;
                } catch (CancellationException e9) {
                    throw e9;
                } catch (Exception unused4) {
                    if (this.this$0.d(this.$current)) {
                        this.this$0.i(this.$current, "Done", "failure", "recognition", "stt_failed");
                    }
                    if (file != null) {
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
