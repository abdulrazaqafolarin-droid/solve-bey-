package io.cloudx.sdk.internal.store;

import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXPendingEventStore.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lio/cloudx/sdk/internal/store/CXPendingEventStore;", "T", "", "Ljava/io/File;", "file", "Lkotlin/Function1;", "", "serialize", "deserialize", "", "maxFileSizeBytes", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;J)V", "event", "", "append", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "readAllAndClear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/io/File;", "b", "Lkotlin/jvm/functions/Function1;", "c", "d", "J", "Lkotlinx/coroutines/sync/Mutex;", "e", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lio/cloudx/sdk/CloudXLogger;", "f", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCXPendingEventStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXPendingEventStore.kt\nio/cloudx/sdk/internal/store/CXPendingEventStore\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n116#2,11:70\n116#2,10:81\n774#3:91\n865#3,2:92\n1617#3,9:94\n1869#3:103\n1870#3:105\n1626#3:106\n1#4:104\n*S KotlinDebug\n*F\n+ 1 CXPendingEventStore.kt\nio/cloudx/sdk/internal/store/CXPendingEventStore\n*L\n23#1:70,11\n38#1:81,10\n52#1:91\n52#1:92,2\n53#1:94,9\n53#1:103\n53#1:105\n53#1:106\n53#1:104\n*E\n"})
public final class CXPendingEventStore<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File file;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<T, String> serialize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, T> deserialize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long maxFileSizeBytes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Mutex mutex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.store.CXPendingEventStore$append$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXPendingEventStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.store.CXPendingEventStore", f = "CXPendingEventStore.kt", i = {0, 0}, l = {75}, m = "append", n = {"event", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ CXPendingEventStore<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CXPendingEventStore<T> cXPendingEventStore, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = cXPendingEventStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return this.this$0.append(null, this);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.store.CXPendingEventStore$readAllAndClear$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXPendingEventStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.store.CXPendingEventStore", f = "CXPendingEventStore.kt", i = {0}, l = {75}, m = "readAllAndClear", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ CXPendingEventStore<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CXPendingEventStore<T> cXPendingEventStore, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = cXPendingEventStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return this.this$0.readAllAndClear(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CXPendingEventStore(@NotNull File file, @NotNull Function1<? super T, String> serialize, @NotNull Function1<? super String, ? extends T> deserialize, long j) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serialize, "serialize");
        Intrinsics.checkNotNullParameter(deserialize, "deserialize");
        this.file = file;
        this.serialize = serialize;
        this.deserialize = deserialize;
        this.maxFileSizeBytes = j;
        this.mutex = MutexKt.Mutex$default(false, 1, (Object) null);
        this.logger = CXLogger.INSTANCE.forComponent("CXPendingEventStore");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    public final Object append(T t, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.mutex;
            anonymousClass1.L$0 = t;
            anonymousClass1.L$1 = mutex;
            anonymousClass1.label = 1;
            if (mutex.lock((Object) null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) anonymousClass1.L$1;
            Object obj2 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            t = (T) obj2;
        }
        try {
            try {
                File parentFile = this.file.getParentFile();
                if (parentFile != null) {
                    Boxing.boxBoolean(parentFile.mkdirs());
                }
                if (!this.file.exists() || this.file.length() < this.maxFileSizeBytes) {
                    FilesKt.appendText$default(this.file, ((String) this.serialize.invoke(t)) + '\n', null, 2, null);
                    Unit unit = Unit.INSTANCE;
                    return Unit.INSTANCE;
                }
                CloudXLogger.DefaultImpls.w$default(this.logger, "Pending store " + this.file.getName() + " at capacity (" + this.maxFileSizeBytes + " bytes), dropping event", null, 2, null);
                return Unit.INSTANCE;
            } catch (Exception e) {
                CloudXLogger.DefaultImpls.e$default(this.logger, "Failed to append event to " + this.file.getName() + ": " + e.getMessage(), null, 2, null);
            }
        } finally {
            mutex.unlock((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public final Object readAllAndClear(@NotNull Continuation<? super List<? extends T>> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        T tInvoke;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.mutex;
            anonymousClass1.L$0 = mutex2;
            anonymousClass1.label = 1;
            if (mutex2.lock((Object) null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (!this.file.exists()) {
                List listEmptyList = CollectionsKt.emptyList();
                mutex.unlock((Object) null);
                return listEmptyList;
            }
            if (this.file.length() > this.maxFileSizeBytes) {
                CloudXLogger.DefaultImpls.w$default(this.logger, "Pending store file " + this.file.getName() + " exceeds " + this.maxFileSizeBytes + " bytes (" + this.file.length() + "), clearing without retry", null, 2, null);
                this.file.delete();
                List listEmptyList2 = CollectionsKt.emptyList();
                mutex.unlock((Object) null);
                return listEmptyList2;
            }
            try {
                List lines$default = FilesKt.readLines$default(this.file, null, 1, null);
                ArrayList arrayList = new ArrayList();
                for (T t : lines$default) {
                    if (!StringsKt.isBlank((String) t)) {
                        arrayList.add(t);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        tInvoke = this.deserialize.invoke((String) it.next());
                    } catch (Exception e) {
                        CloudXLogger.DefaultImpls.w$default(this.logger, "Skipping corrupt line in " + this.file.getName() + ": " + e.getMessage(), null, 2, null);
                        tInvoke = null;
                    }
                    if (tInvoke != null) {
                        arrayList2.add(tInvoke);
                    }
                }
                if (this.file.delete()) {
                    mutex.unlock((Object) null);
                    return arrayList2;
                }
                CloudXLogger.DefaultImpls.e$default(this.logger, "Failed to delete " + this.file.getName() + ", skipping to prevent duplicate delivery", null, 2, null);
                List listEmptyList3 = CollectionsKt.emptyList();
                mutex.unlock((Object) null);
                return listEmptyList3;
            } catch (Exception e2) {
                CloudXLogger.DefaultImpls.e$default(this.logger, "Failed to read " + this.file.getName() + ": " + e2.getMessage(), null, 2, null);
                List listEmptyList4 = CollectionsKt.emptyList();
                mutex.unlock((Object) null);
                return listEmptyList4;
            }
        } catch (Throwable th) {
            mutex.unlock((Object) null);
            throw th;
        }
    }

    public /* synthetic */ CXPendingEventStore(File file, Function1 function1, Function1 function2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, function1, function2, (i & 8) != 0 ? 5242880L : j);
    }
}
