package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.InitializeEventsMetricSender;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.domain.ResultExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InitializeSDK.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.unity3d.services.core.domain.task.InitializeSDK$doWork$2", f = "InitializeSDK.kt", i = {0, 1, 2, 2, 3, 4, 4, 5, 5, 5, 6, 6, 6, 7, 8, 9, 9, 10, 11}, l = {48, 53, 58, 60, 65, 67, 71, 74, 89, 92, 100, 103, 106}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "$this$withContext", "configuration", "resetResult", "$this$withContext", "configuration", "$this$withContext", "configResult", "configuration", "$this$withContext", "configResult", "configuration", "loadCacheResult", "configResult", "configResult", "loadWebResult", "configResult", "configResult"}, s = {"L$0", "L$0", "L$0", "L$2", "L$0", "L$0", "L$2", "L$0", "L$2", "L$3", "L$0", "L$2", "L$3", "L$0", "L$1", "L$1", "L$2", "L$1", "L$1"})
@SourceDebugExtension({"SMAP\nInitializeSDK.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitializeSDK.kt\ncom/unity3d/services/core/domain/task/InitializeSDK$doWork$2\n+ 2 CoroutineExtensions.kt\ncom/unity3d/services/core/extensions/CoroutineExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n24#2:130\n14#2,2:131\n16#2,10:134\n26#2:145\n1#3:133\n1#3:144\n*S KotlinDebug\n*F\n+ 1 InitializeSDK.kt\ncom/unity3d/services/core/domain/task/InitializeSDK$doWork$2\n*L\n41#1:130\n41#1:131,2\n41#1:134,10\n41#1:145\n41#1:144\n*E\n"})
public final class InitializeSDK$doWork$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ InitializeSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeSDK$doWork$2(InitializeSDK initializeSDK, Continuation<? super InitializeSDK$doWork$2> continuation) {
        super(2, continuation);
        this.this$0 = initializeSDK;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        InitializeSDK$doWork$2 initializeSDK$doWork$2 = new InitializeSDK$doWork$2(this.this$0, continuation);
        initializeSDK$doWork$2.L$0 = obj;
        return initializeSDK$doWork$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0261 A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x026b A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x02b0 A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x02cf A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ff A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0311 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x032e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:130:0x0339 A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0351  */
    /* JADX WARN: Code duplicated, block: B:136:0x0356  */
    /* JADX WARN: Code duplicated, block: B:138:0x035c  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0158 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x015f A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0182  */
    /* JADX WARN: Code duplicated, block: B:67:0x019e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x01a5 A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c2 A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ce A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ed A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0202 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0223 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x022a A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0242 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x0243  */
    /* JADX WARN: Code duplicated, block: B:97:0x024a A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0256 A[Catch: all -> 0x001e, CancellationException -> 0x0021, TryCatch #2 {CancellationException -> 0x0021, all -> 0x001e, blocks: (B:6:0x0013, B:129:0x032f, B:13:0x002a, B:126:0x0312, B:16:0x0035, B:121:0x02f9, B:123:0x02ff, B:19:0x0048, B:114:0x02c5, B:117:0x02d5, B:22:0x0053, B:109:0x02aa, B:111:0x02b0, B:26:0x0063, B:95:0x0244, B:97:0x024a, B:98:0x0255, B:29:0x007b, B:89:0x0224, B:91:0x022a, B:99:0x0256, B:101:0x0261, B:103:0x026b, B:105:0x0271, B:106:0x0288, B:115:0x02cf, B:130:0x0339, B:131:0x0340, B:32:0x0094, B:86:0x0203, B:35:0x00a5, B:81:0x01e7, B:83:0x01ed, B:38:0x00b5, B:74:0x01bc, B:76:0x01c2, B:77:0x01cd, B:41:0x00cb, B:68:0x019f, B:70:0x01a5, B:78:0x01ce, B:44:0x00de, B:59:0x0159, B:61:0x015f, B:62:0x0177, B:65:0x0183, B:48:0x00f2, B:56:0x013d, B:51:0x0100, B:53:0x011d), top: B:142:0x0008 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x015f, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM282constructorimpl;
        Throwable thM285exceptionOrNullimpl;
        CoroutineScope coroutineScope;
        InitializeSDK initializeSDK;
        Object objMo33invokegIAlus;
        InitializeSDK initializeSDK2;
        Throwable thM285exceptionOrNullimpl2;
        Configuration configuration;
        Configuration configuration2;
        Object objMo33invokegIAlus2;
        Object objMo33invokegIAlus3;
        ErrorState errorState;
        Throwable thM285exceptionOrNullimpl3;
        Object obj2;
        Throwable thM285exceptionOrNullimpl4;
        CoroutineScope coroutineScope2;
        InitializeSDK initializeSDK3;
        Object obj3;
        InitializationException initializationExceptionOrThrow;
        Object objMo33invokegIAlus4;
        InitializeStateLoadCache.LoadCacheResult loadCacheResult;
        String webViewData;
        Object objMo33invokegIAlus5;
        ErrorState errorState2;
        Throwable thM285exceptionOrNullimpl5;
        Object obj4;
        Throwable thM285exceptionOrNullimpl6;
        Object obj5;
        InitializationException initializationExceptionOrThrow2;
        Object objMo33invokegIAlus6;
        Object obj6;
        InitializeSDK initializeSDK4;
        InitializationException initializationExceptionOrThrow3;
        Object objMo33invokegIAlus7;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = (CoroutineScope) this.L$0;
                    initializeSDK = this.this$0;
                    Result.Companion companion = Result.INSTANCE;
                    SdkProperties.setInitializationTime(Device.getElapsedRealtime());
                    SdkProperties.setInitializationTimeSinceEpoch(System.currentTimeMillis());
                    InitializeEventsMetricSender.getInstance().didInitStart();
                    if (ClientProperties.getGameId() == null) {
                        InitializationException initializationException = new InitializationException(ErrorState.InvalidGameId, new Exception("gameId is null."), new Configuration());
                        this.L$0 = coroutineScope;
                        this.L$1 = initializeSDK;
                        this.label = 1;
                        if (initializeSDK.handleInitializationException(initializationException, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    DeviceLog.debug("Unity Ads Init: Loading Config File From Local Storage");
                    ConfigFileFromLocalStorage configFileFromLocalStorage = initializeSDK.configFileFromLocalStorage;
                    ConfigFileFromLocalStorage.Params params = new ConfigFileFromLocalStorage.Params(null, 1, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK;
                    this.label = 2;
                    objMo33invokegIAlus = configFileFromLocalStorage.mo33invokegIAlus(params, this);
                    if (objMo33invokegIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    initializeSDK2 = initializeSDK;
                    thM285exceptionOrNullimpl2 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus);
                    if (thM285exceptionOrNullimpl2 != null) {
                        DeviceLog.debug("Unity Ads Init: Could not load config file from local storage: " + thM285exceptionOrNullimpl2.getMessage());
                    }
                    configuration = new Configuration();
                    if (Result.m287isFailureimpl(objMo33invokegIAlus)) {
                        objMo33invokegIAlus = configuration;
                    }
                    configuration2 = (Configuration) objMo33invokegIAlus;
                    InitializeStateReset initializeStateReset = initializeSDK2.initializeStateReset;
                    InitializeStateReset.Params params2 = new InitializeStateReset.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 3;
                    objMo33invokegIAlus2 = initializeStateReset.mo33invokegIAlus(params2, this);
                    if (objMo33invokegIAlus2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m287isFailureimpl(objMo33invokegIAlus2)) {
                        errorState = ErrorState.ResetWebApp;
                        thM285exceptionOrNullimpl3 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus2);
                        this.L$0 = objMo33invokegIAlus2;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        if (initializeSDK2.m37executeErrorStateBWLJW6A(errorState, thM285exceptionOrNullimpl3, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objMo33invokegIAlus2;
                        thM285exceptionOrNullimpl4 = Result.m285exceptionOrNullimpl(obj2);
                        if (thM285exceptionOrNullimpl4 == null) {
                            throw new Exception(ErrorState.ResetWebApp.toString());
                        }
                        throw thM285exceptionOrNullimpl4;
                    }
                    InitializeStateConfig initializeStateConfig = initializeSDK2.initializeStateConfig;
                    InitializeStateConfig.Params params3 = new InitializeStateConfig.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 5;
                    objMo33invokegIAlus3 = initializeStateConfig.mo33invokegIAlus(params3, this);
                    if (objMo33invokegIAlus3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope2 = coroutineScope;
                    initializeSDK3 = initializeSDK2;
                    obj3 = objMo33invokegIAlus3;
                    if (Result.m287isFailureimpl(obj3)) {
                        initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj3);
                        this.L$0 = coroutineScope2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = obj3;
                        this.L$3 = configuration2;
                        this.label = 6;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateLoadCache initializeStateLoadCache = initializeSDK3.initializeStateLoadCache;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateLoadCache.Params params4 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 7;
                    objMo33invokegIAlus4 = initializeStateLoadCache.mo33invokegIAlus(params4, this);
                    if (objMo33invokegIAlus4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m287isFailureimpl(objMo33invokegIAlus4)) {
                        errorState2 = ErrorState.LoadCache;
                        thM285exceptionOrNullimpl5 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus4);
                        this.L$0 = objMo33invokegIAlus4;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        if (initializeSDK3.m37executeErrorStateBWLJW6A(errorState2, thM285exceptionOrNullimpl5, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = objMo33invokegIAlus4;
                        thM285exceptionOrNullimpl6 = Result.m285exceptionOrNullimpl(obj4);
                        if (thM285exceptionOrNullimpl6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM285exceptionOrNullimpl6;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus4);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo33invokegIAlus4;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    } else if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled() || loadCacheResult.getWebViewData() == null) {
                        InitializeStateLoadWeb initializeStateLoadWeb = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.throwOnFailure(obj3);
                        InitializeStateLoadWeb.Params params5 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 9;
                        objMo33invokegIAlus5 = initializeStateLoadWeb.mo33invokegIAlus(params5, this);
                        if (objMo33invokegIAlus5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objMo33invokegIAlus5;
                        if (Result.m287isFailureimpl(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 10;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        ResultKt.throwOnFailure(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                    } else {
                        BuildersKt.launch$default(coroutineScope2, new CoroutineName("LaunchLoadWeb"), (CoroutineStart) null, new InitializeSDK$doWork$2$1$webViewData$1(initializeSDK3, obj3, null), 2, (Object) null);
                        webViewData = loadCacheResult.getWebViewData();
                    }
                    InitializeStateCreate initializeStateCreate = initializeSDK3.initializeStateCreate;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateCreate.Params params6 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    objMo33invokegIAlus6 = initializeStateCreate.mo33invokegIAlus(params6, this);
                    if (objMo33invokegIAlus6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m287isFailureimpl(objMo33invokegIAlus6)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo33invokegIAlus6);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateComplete initializeStateComplete = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params7 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete.mo33invokegIAlus(params7, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 1:
                    initializeSDK = (InitializeSDK) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    DeviceLog.debug("Unity Ads Init: Loading Config File From Local Storage");
                    ConfigFileFromLocalStorage configFileFromLocalStorage2 = initializeSDK.configFileFromLocalStorage;
                    ConfigFileFromLocalStorage.Params params8 = new ConfigFileFromLocalStorage.Params(null, 1, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK;
                    this.label = 2;
                    objMo33invokegIAlus = configFileFromLocalStorage2.mo33invokegIAlus(params8, this);
                    if (objMo33invokegIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    initializeSDK2 = initializeSDK;
                    thM285exceptionOrNullimpl2 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus);
                    if (thM285exceptionOrNullimpl2 != null) {
                        DeviceLog.debug("Unity Ads Init: Could not load config file from local storage: " + thM285exceptionOrNullimpl2.getMessage());
                    }
                    configuration = new Configuration();
                    if (Result.m287isFailureimpl(objMo33invokegIAlus)) {
                        objMo33invokegIAlus = configuration;
                    }
                    configuration2 = (Configuration) objMo33invokegIAlus;
                    InitializeStateReset initializeStateReset2 = initializeSDK2.initializeStateReset;
                    InitializeStateReset.Params params9 = new InitializeStateReset.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 3;
                    objMo33invokegIAlus2 = initializeStateReset2.mo33invokegIAlus(params9, this);
                    if (objMo33invokegIAlus2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m287isFailureimpl(objMo33invokegIAlus2)) {
                        errorState = ErrorState.ResetWebApp;
                        thM285exceptionOrNullimpl3 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus2);
                        this.L$0 = objMo33invokegIAlus2;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        if (initializeSDK2.m37executeErrorStateBWLJW6A(errorState, thM285exceptionOrNullimpl3, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objMo33invokegIAlus2;
                        thM285exceptionOrNullimpl4 = Result.m285exceptionOrNullimpl(obj2);
                        if (thM285exceptionOrNullimpl4 == null) {
                            throw new Exception(ErrorState.ResetWebApp.toString());
                        }
                        throw thM285exceptionOrNullimpl4;
                    }
                    InitializeStateConfig initializeStateConfig2 = initializeSDK2.initializeStateConfig;
                    InitializeStateConfig.Params params10 = new InitializeStateConfig.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 5;
                    objMo33invokegIAlus3 = initializeStateConfig2.mo33invokegIAlus(params10, this);
                    if (objMo33invokegIAlus3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope2 = coroutineScope;
                    initializeSDK3 = initializeSDK2;
                    obj3 = objMo33invokegIAlus3;
                    if (Result.m287isFailureimpl(obj3)) {
                        initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj3);
                        this.L$0 = coroutineScope2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = obj3;
                        this.L$3 = configuration2;
                        this.label = 6;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateLoadCache initializeStateLoadCache2 = initializeSDK3.initializeStateLoadCache;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateLoadCache.Params params11 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 7;
                    objMo33invokegIAlus4 = initializeStateLoadCache2.mo33invokegIAlus(params11, this);
                    if (objMo33invokegIAlus4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m287isFailureimpl(objMo33invokegIAlus4)) {
                        errorState2 = ErrorState.LoadCache;
                        thM285exceptionOrNullimpl5 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus4);
                        this.L$0 = objMo33invokegIAlus4;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        if (initializeSDK3.m37executeErrorStateBWLJW6A(errorState2, thM285exceptionOrNullimpl5, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = objMo33invokegIAlus4;
                        thM285exceptionOrNullimpl6 = Result.m285exceptionOrNullimpl(obj4);
                        if (thM285exceptionOrNullimpl6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM285exceptionOrNullimpl6;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus4);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo33invokegIAlus4;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb2 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.throwOnFailure(obj3);
                        InitializeStateLoadWeb.Params params12 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 9;
                        objMo33invokegIAlus5 = initializeStateLoadWeb2.mo33invokegIAlus(params12, this);
                        if (objMo33invokegIAlus5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objMo33invokegIAlus5;
                        if (Result.m287isFailureimpl(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 10;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        ResultKt.throwOnFailure(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate2 = initializeSDK3.initializeStateCreate;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateCreate.Params params13 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    objMo33invokegIAlus6 = initializeStateCreate2.mo33invokegIAlus(params13, this);
                    if (objMo33invokegIAlus6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m287isFailureimpl(objMo33invokegIAlus6)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo33invokegIAlus6);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateComplete initializeStateComplete2 = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params14 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete2.mo33invokegIAlus(params14, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 2:
                    initializeSDK = (InitializeSDK) this.L$1;
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo33invokegIAlus = ((Result) obj).getValue();
                    coroutineScope = coroutineScope3;
                    initializeSDK2 = initializeSDK;
                    thM285exceptionOrNullimpl2 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus);
                    if (thM285exceptionOrNullimpl2 != null) {
                        DeviceLog.debug("Unity Ads Init: Could not load config file from local storage: " + thM285exceptionOrNullimpl2.getMessage());
                    }
                    configuration = new Configuration();
                    if (Result.m287isFailureimpl(objMo33invokegIAlus)) {
                        objMo33invokegIAlus = configuration;
                    }
                    configuration2 = (Configuration) objMo33invokegIAlus;
                    InitializeStateReset initializeStateReset3 = initializeSDK2.initializeStateReset;
                    InitializeStateReset.Params params15 = new InitializeStateReset.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 3;
                    objMo33invokegIAlus2 = initializeStateReset3.mo33invokegIAlus(params15, this);
                    if (objMo33invokegIAlus2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m287isFailureimpl(objMo33invokegIAlus2)) {
                        errorState = ErrorState.ResetWebApp;
                        thM285exceptionOrNullimpl3 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus2);
                        this.L$0 = objMo33invokegIAlus2;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        if (initializeSDK2.m37executeErrorStateBWLJW6A(errorState, thM285exceptionOrNullimpl3, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objMo33invokegIAlus2;
                        thM285exceptionOrNullimpl4 = Result.m285exceptionOrNullimpl(obj2);
                        if (thM285exceptionOrNullimpl4 == null) {
                            throw new Exception(ErrorState.ResetWebApp.toString());
                        }
                        throw thM285exceptionOrNullimpl4;
                    }
                    InitializeStateConfig initializeStateConfig3 = initializeSDK2.initializeStateConfig;
                    InitializeStateConfig.Params params16 = new InitializeStateConfig.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 5;
                    objMo33invokegIAlus3 = initializeStateConfig3.mo33invokegIAlus(params16, this);
                    if (objMo33invokegIAlus3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope2 = coroutineScope;
                    initializeSDK3 = initializeSDK2;
                    obj3 = objMo33invokegIAlus3;
                    if (Result.m287isFailureimpl(obj3)) {
                        initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj3);
                        this.L$0 = coroutineScope2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = obj3;
                        this.L$3 = configuration2;
                        this.label = 6;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateLoadCache initializeStateLoadCache3 = initializeSDK3.initializeStateLoadCache;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateLoadCache.Params params17 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 7;
                    objMo33invokegIAlus4 = initializeStateLoadCache3.mo33invokegIAlus(params17, this);
                    if (objMo33invokegIAlus4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m287isFailureimpl(objMo33invokegIAlus4)) {
                        errorState2 = ErrorState.LoadCache;
                        thM285exceptionOrNullimpl5 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus4);
                        this.L$0 = objMo33invokegIAlus4;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        if (initializeSDK3.m37executeErrorStateBWLJW6A(errorState2, thM285exceptionOrNullimpl5, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = objMo33invokegIAlus4;
                        thM285exceptionOrNullimpl6 = Result.m285exceptionOrNullimpl(obj4);
                        if (thM285exceptionOrNullimpl6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM285exceptionOrNullimpl6;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus4);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo33invokegIAlus4;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb3 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.throwOnFailure(obj3);
                        InitializeStateLoadWeb.Params params18 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 9;
                        objMo33invokegIAlus5 = initializeStateLoadWeb3.mo33invokegIAlus(params18, this);
                        if (objMo33invokegIAlus5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objMo33invokegIAlus5;
                        if (Result.m287isFailureimpl(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 10;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        ResultKt.throwOnFailure(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate3 = initializeSDK3.initializeStateCreate;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateCreate.Params params19 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    objMo33invokegIAlus6 = initializeStateCreate3.mo33invokegIAlus(params19, this);
                    if (objMo33invokegIAlus6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m287isFailureimpl(objMo33invokegIAlus6)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo33invokegIAlus6);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateComplete initializeStateComplete3 = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params110 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete3.mo33invokegIAlus(params110, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 3:
                    configuration2 = (Configuration) this.L$2;
                    initializeSDK2 = (InitializeSDK) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo33invokegIAlus2 = ((Result) obj).getValue();
                    if (Result.m287isFailureimpl(objMo33invokegIAlus2)) {
                        errorState = ErrorState.ResetWebApp;
                        thM285exceptionOrNullimpl3 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus2);
                        this.L$0 = objMo33invokegIAlus2;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        if (initializeSDK2.m37executeErrorStateBWLJW6A(errorState, thM285exceptionOrNullimpl3, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objMo33invokegIAlus2;
                        thM285exceptionOrNullimpl4 = Result.m285exceptionOrNullimpl(obj2);
                        if (thM285exceptionOrNullimpl4 == null) {
                            throw new Exception(ErrorState.ResetWebApp.toString());
                        }
                        throw thM285exceptionOrNullimpl4;
                    }
                    InitializeStateConfig initializeStateConfig4 = initializeSDK2.initializeStateConfig;
                    InitializeStateConfig.Params params111 = new InitializeStateConfig.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 5;
                    objMo33invokegIAlus3 = initializeStateConfig4.mo33invokegIAlus(params111, this);
                    if (objMo33invokegIAlus3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope2 = coroutineScope;
                    initializeSDK3 = initializeSDK2;
                    obj3 = objMo33invokegIAlus3;
                    if (Result.m287isFailureimpl(obj3)) {
                        initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj3);
                        this.L$0 = coroutineScope2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = obj3;
                        this.L$3 = configuration2;
                        this.label = 6;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateLoadCache initializeStateLoadCache4 = initializeSDK3.initializeStateLoadCache;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateLoadCache.Params params112 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 7;
                    objMo33invokegIAlus4 = initializeStateLoadCache4.mo33invokegIAlus(params112, this);
                    if (objMo33invokegIAlus4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m287isFailureimpl(objMo33invokegIAlus4)) {
                        errorState2 = ErrorState.LoadCache;
                        thM285exceptionOrNullimpl5 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus4);
                        this.L$0 = objMo33invokegIAlus4;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        if (initializeSDK3.m37executeErrorStateBWLJW6A(errorState2, thM285exceptionOrNullimpl5, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = objMo33invokegIAlus4;
                        thM285exceptionOrNullimpl6 = Result.m285exceptionOrNullimpl(obj4);
                        if (thM285exceptionOrNullimpl6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM285exceptionOrNullimpl6;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus4);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo33invokegIAlus4;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb4 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.throwOnFailure(obj3);
                        InitializeStateLoadWeb.Params params113 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 9;
                        objMo33invokegIAlus5 = initializeStateLoadWeb4.mo33invokegIAlus(params113, this);
                        if (objMo33invokegIAlus5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objMo33invokegIAlus5;
                        if (Result.m287isFailureimpl(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 10;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        ResultKt.throwOnFailure(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate4 = initializeSDK3.initializeStateCreate;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateCreate.Params params114 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    objMo33invokegIAlus6 = initializeStateCreate4.mo33invokegIAlus(params114, this);
                    if (objMo33invokegIAlus6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m287isFailureimpl(objMo33invokegIAlus6)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo33invokegIAlus6);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateComplete initializeStateComplete4 = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params115 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete4.mo33invokegIAlus(params115, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 4:
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                    thM285exceptionOrNullimpl4 = Result.m285exceptionOrNullimpl(obj2);
                    if (thM285exceptionOrNullimpl4 == null) {
                        throw new Exception(ErrorState.ResetWebApp.toString());
                    }
                    throw thM285exceptionOrNullimpl4;
                case 5:
                    configuration2 = (Configuration) this.L$2;
                    initializeSDK2 = (InitializeSDK) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo33invokegIAlus3 = ((Result) obj).getValue();
                    coroutineScope2 = coroutineScope;
                    initializeSDK3 = initializeSDK2;
                    obj3 = objMo33invokegIAlus3;
                    if (Result.m287isFailureimpl(obj3)) {
                        initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj3);
                        this.L$0 = coroutineScope2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = obj3;
                        this.L$3 = configuration2;
                        this.label = 6;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateLoadCache initializeStateLoadCache5 = initializeSDK3.initializeStateLoadCache;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateLoadCache.Params params116 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 7;
                    objMo33invokegIAlus4 = initializeStateLoadCache5.mo33invokegIAlus(params116, this);
                    if (objMo33invokegIAlus4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m287isFailureimpl(objMo33invokegIAlus4)) {
                        errorState2 = ErrorState.LoadCache;
                        thM285exceptionOrNullimpl5 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus4);
                        this.L$0 = objMo33invokegIAlus4;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        if (initializeSDK3.m37executeErrorStateBWLJW6A(errorState2, thM285exceptionOrNullimpl5, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = objMo33invokegIAlus4;
                        thM285exceptionOrNullimpl6 = Result.m285exceptionOrNullimpl(obj4);
                        if (thM285exceptionOrNullimpl6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM285exceptionOrNullimpl6;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus4);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo33invokegIAlus4;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb5 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.throwOnFailure(obj3);
                        InitializeStateLoadWeb.Params params117 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 9;
                        objMo33invokegIAlus5 = initializeStateLoadWeb5.mo33invokegIAlus(params117, this);
                        if (objMo33invokegIAlus5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objMo33invokegIAlus5;
                        if (Result.m287isFailureimpl(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 10;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        ResultKt.throwOnFailure(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate5 = initializeSDK3.initializeStateCreate;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateCreate.Params params118 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    objMo33invokegIAlus6 = initializeStateCreate5.mo33invokegIAlus(params118, this);
                    if (objMo33invokegIAlus6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m287isFailureimpl(objMo33invokegIAlus6)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo33invokegIAlus6);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateComplete initializeStateComplete5 = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params119 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete5.mo33invokegIAlus(params119, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 6:
                    configuration2 = (Configuration) this.L$3;
                    obj3 = this.L$2;
                    initializeSDK3 = (InitializeSDK) this.L$1;
                    coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    InitializeStateLoadCache initializeStateLoadCache6 = initializeSDK3.initializeStateLoadCache;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateLoadCache.Params params1110 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 7;
                    objMo33invokegIAlus4 = initializeStateLoadCache6.mo33invokegIAlus(params1110, this);
                    if (objMo33invokegIAlus4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m287isFailureimpl(objMo33invokegIAlus4)) {
                        errorState2 = ErrorState.LoadCache;
                        thM285exceptionOrNullimpl5 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus4);
                        this.L$0 = objMo33invokegIAlus4;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        if (initializeSDK3.m37executeErrorStateBWLJW6A(errorState2, thM285exceptionOrNullimpl5, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = objMo33invokegIAlus4;
                        thM285exceptionOrNullimpl6 = Result.m285exceptionOrNullimpl(obj4);
                        if (thM285exceptionOrNullimpl6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM285exceptionOrNullimpl6;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus4);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo33invokegIAlus4;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb6 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.throwOnFailure(obj3);
                        InitializeStateLoadWeb.Params params1111 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 9;
                        objMo33invokegIAlus5 = initializeStateLoadWeb6.mo33invokegIAlus(params1111, this);
                        if (objMo33invokegIAlus5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objMo33invokegIAlus5;
                        if (Result.m287isFailureimpl(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 10;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        ResultKt.throwOnFailure(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate6 = initializeSDK3.initializeStateCreate;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateCreate.Params params1112 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    objMo33invokegIAlus6 = initializeStateCreate6.mo33invokegIAlus(params1112, this);
                    if (objMo33invokegIAlus6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m287isFailureimpl(objMo33invokegIAlus6)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo33invokegIAlus6);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateComplete initializeStateComplete6 = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params1113 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete6.mo33invokegIAlus(params1113, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 7:
                    configuration2 = (Configuration) this.L$3;
                    obj3 = this.L$2;
                    initializeSDK3 = (InitializeSDK) this.L$1;
                    coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo33invokegIAlus4 = ((Result) obj).getValue();
                    if (Result.m287isFailureimpl(objMo33invokegIAlus4)) {
                        errorState2 = ErrorState.LoadCache;
                        thM285exceptionOrNullimpl5 = Result.m285exceptionOrNullimpl(objMo33invokegIAlus4);
                        this.L$0 = objMo33invokegIAlus4;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        if (initializeSDK3.m37executeErrorStateBWLJW6A(errorState2, thM285exceptionOrNullimpl5, configuration2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = objMo33invokegIAlus4;
                        thM285exceptionOrNullimpl6 = Result.m285exceptionOrNullimpl(obj4);
                        if (thM285exceptionOrNullimpl6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM285exceptionOrNullimpl6;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus4);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo33invokegIAlus4;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb7 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.throwOnFailure(obj3);
                        InitializeStateLoadWeb.Params params1114 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 9;
                        objMo33invokegIAlus5 = initializeStateLoadWeb7.mo33invokegIAlus(params1114, this);
                        if (objMo33invokegIAlus5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj5 = objMo33invokegIAlus5;
                        if (Result.m287isFailureimpl(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 10;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        ResultKt.throwOnFailure(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate7 = initializeSDK3.initializeStateCreate;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateCreate.Params params1115 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    objMo33invokegIAlus6 = initializeStateCreate7.mo33invokegIAlus(params1115, this);
                    if (objMo33invokegIAlus6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m287isFailureimpl(objMo33invokegIAlus6)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo33invokegIAlus6);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateComplete initializeStateComplete7 = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params1116 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete7.mo33invokegIAlus(params1116, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 8:
                    obj4 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                    thM285exceptionOrNullimpl6 = Result.m285exceptionOrNullimpl(obj4);
                    if (thM285exceptionOrNullimpl6 == null) {
                        throw new Exception(ErrorState.LoadCache.toString());
                    }
                    throw thM285exceptionOrNullimpl6;
                case 9:
                    Object obj7 = this.L$1;
                    InitializeSDK initializeSDK5 = (InitializeSDK) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo33invokegIAlus5 = ((Result) obj).getValue();
                    initializeSDK3 = initializeSDK5;
                    obj3 = obj7;
                    obj5 = objMo33invokegIAlus5;
                    if (Result.m287isFailureimpl(obj5)) {
                        initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = obj5;
                        this.label = 10;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    ResultKt.throwOnFailure(obj5);
                    webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                    InitializeStateCreate initializeStateCreate8 = initializeSDK3.initializeStateCreate;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateCreate.Params params1117 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    objMo33invokegIAlus6 = initializeStateCreate8.mo33invokegIAlus(params1117, this);
                    if (objMo33invokegIAlus6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m287isFailureimpl(objMo33invokegIAlus6)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo33invokegIAlus6);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateComplete initializeStateComplete8 = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params1118 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete8.mo33invokegIAlus(params1118, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 10:
                    obj5 = this.L$2;
                    obj3 = this.L$1;
                    initializeSDK3 = (InitializeSDK) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ResultKt.throwOnFailure(obj5);
                    webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                    InitializeStateCreate initializeStateCreate9 = initializeSDK3.initializeStateCreate;
                    ResultKt.throwOnFailure(obj3);
                    InitializeStateCreate.Params params1119 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    objMo33invokegIAlus6 = initializeStateCreate9.mo33invokegIAlus(params1119, this);
                    if (objMo33invokegIAlus6 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m287isFailureimpl(objMo33invokegIAlus6)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo33invokegIAlus6);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateComplete initializeStateComplete9 = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params11110 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete9.mo33invokegIAlus(params11110, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 11:
                    obj6 = this.L$1;
                    initializeSDK4 = (InitializeSDK) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo33invokegIAlus6 = ((Result) obj).getValue();
                    if (Result.m287isFailureimpl(objMo33invokegIAlus6)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo33invokegIAlus6);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    InitializeStateComplete initializeStateComplete10 = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params11111 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete10.mo33invokegIAlus(params11111, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 12:
                    obj6 = this.L$1;
                    initializeSDK4 = (InitializeSDK) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    InitializeStateComplete initializeStateComplete11 = initializeSDK4.initializeStateComplete;
                    ResultKt.throwOnFailure(obj6);
                    InitializeStateComplete.Params params11112 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    objMo33invokegIAlus7 = initializeStateComplete11.mo33invokegIAlus(params11112, this);
                    if (objMo33invokegIAlus7 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                case 13:
                    ResultKt.throwOnFailure(obj);
                    objMo33invokegIAlus7 = ((Result) obj).getValue();
                    ResultKt.throwOnFailure(objMo33invokegIAlus7);
                    objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Result<Unit>> continuation) {
        return ((InitializeSDK$doWork$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
