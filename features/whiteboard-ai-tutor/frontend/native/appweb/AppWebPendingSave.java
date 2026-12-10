package com.mathsolvenow.panda.ui.appweb;

import android.os.Bundle;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebPendingSave.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebPendingSave;", "", "", "uid", "stagedName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "state", "", "save", "(Landroid/os/Bundle;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebPendingSave;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUid", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getStagedName", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppWebPendingSave {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Regex c = new Regex("save-[0-9a-f]{32}\\.bin");

    @NotNull
    public static final CoroutineDispatcher d = CoroutineDispatcher.limitedParallelism$default(Dispatchers.getIO(), 1, (String) null, 2, (Object) null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String stagedName;

    /* JADX INFO: compiled from: AppWebPendingSave.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J#\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u0017J\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0005J(\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\tJJ\u0010\"\u001a\u0004\u0018\u00010\u00052\u001c\u0010#\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0%\u0012\u0006\u0012\u0004\u0018\u00010\u00010$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0'H\u0086@¢\u0006\u0002\u0010*J0\u0010+\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010\u001a2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0'2\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0'J\u001e\u00100\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001a2\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0'R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\u00020\r¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010¨\u00061"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebPendingSave$Companion;", "", "<init>", "()V", "KEY_UID", "", "KEY_STAGED", "DIRECTORY", "EXPIRE_MS", "", "STAGED_NAME", "Lkotlin/text/Regex;", "io", "Lkotlinx/coroutines/CoroutineDispatcher;", "getIo$annotations", "getIo", "()Lkotlinx/coroutines/CoroutineDispatcher;", "restore", "Lcom/mathsolvenow/panda/ui/appweb/AppWebPendingSave;", "state", "Landroid/os/Bundle;", "uid", "stagedName", "restore$Solvely_v3_0_6_11_27_00_41_release", "newStagedName", "directory", "Ljava/io/File;", "cacheDir", "stagedFile", "writeStaged", "", "bytes", "", "now", "stageThenLaunch", "stage", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "valid", "Lkotlin/Function0;", "launch", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeSelected", "staged", "fallback", "open", "Ljava/io/OutputStream;", "copyStaged", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppWebPendingSave.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebPendingSave.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebPendingSave$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1#2:98\n3829#3:99\n4344#3,2:100\n1869#4,2:102\n*S KotlinDebug\n*F\n+ 1 AppWebPendingSave.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebPendingSave$Companion\n*L\n53#1:99\n53#1:100,2\n53#1:102,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ boolean writeStaged$default(Companion companion, File file, String str, byte[] bArr, long j, int i, Object obj) {
            if ((i & 8) != 0) {
                j = System.currentTimeMillis();
            }
            return companion.writeStaged(file, str, bArr, j);
        }

        public final boolean copyStaged(@NotNull File staged, @NotNull Function0<? extends OutputStream> open) {
            OutputStream outputStream;
            Intrinsics.checkNotNullParameter(staged, "staged");
            Intrinsics.checkNotNullParameter(open, "open");
            try {
                boolean z = false;
                if (staged.isFile() && (outputStream = (OutputStream) open.invoke()) != null) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(staged);
                        try {
                            ByteStreamsKt.copyTo$default(fileInputStream, outputStream, 0, 2, (Object) null);
                            CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                            CloseableKt.closeFinally(outputStream, (Throwable) null);
                            z = true;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileInputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(outputStream, th3);
                            throw th4;
                        }
                    }
                }
                staged.delete();
                return z;
            } catch (Throwable th5) {
                staged.delete();
                throw th5;
            }
        }

        @NotNull
        public final File directory(@NotNull File cacheDir) {
            Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
            return new File(cacheDir, "app-web-save");
        }

        @NotNull
        public final CoroutineDispatcher getIo() {
            return AppWebPendingSave.d;
        }

        @NotNull
        public final String newStagedName() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return "save-" + StringsKt.replace$default(string, "-", "", false, 4, (Object) null) + ".bin";
        }

        @Nullable
        public final AppWebPendingSave restore(@Nullable Bundle state) {
            if (state != null) {
                return AppWebPendingSave.INSTANCE.restore$Solvely_v3_0_6_11_27_00_41_release(state.getString("appWebPendingSaveUid"), state.getString("appWebPendingSaveStaged"));
            }
            return null;
        }

        @Nullable
        public final AppWebPendingSave restore$Solvely_v3_0_6_11_27_00_41_release(@Nullable String uid, @Nullable String stagedName) {
            if (uid == null) {
                return null;
            }
            if (StringsKt.isBlank(uid)) {
                uid = null;
            }
            if (uid == null || stagedName == null) {
                return null;
            }
            if (!AppWebPendingSave.c.matches(stagedName)) {
                stagedName = null;
            }
            if (stagedName == null) {
                return null;
            }
            return new AppWebPendingSave(uid, stagedName);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public final Object stageThenLaunch(@NotNull Function1<? super Continuation<? super Boolean>, ? extends Object> function1, @NotNull Function0<Boolean> function0, @NotNull Function0<Unit> function2, @NotNull Continuation<? super String> continuation) {
            AppWebPendingSave$Companion$stageThenLaunch$1 appWebPendingSave$Companion$stageThenLaunch$1;
            if (continuation instanceof AppWebPendingSave$Companion$stageThenLaunch$1) {
                appWebPendingSave$Companion$stageThenLaunch$1 = (AppWebPendingSave$Companion$stageThenLaunch$1) continuation;
                int i = appWebPendingSave$Companion$stageThenLaunch$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    appWebPendingSave$Companion$stageThenLaunch$1.label = i - Integer.MIN_VALUE;
                } else {
                    appWebPendingSave$Companion$stageThenLaunch$1 = new AppWebPendingSave$Companion$stageThenLaunch$1(this, continuation);
                }
            } else {
                appWebPendingSave$Companion$stageThenLaunch$1 = new AppWebPendingSave$Companion$stageThenLaunch$1(this, continuation);
            }
            Object objInvoke = appWebPendingSave$Companion$stageThenLaunch$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = appWebPendingSave$Companion$stageThenLaunch$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                appWebPendingSave$Companion$stageThenLaunch$1.L$0 = function0;
                appWebPendingSave$Companion$stageThenLaunch$1.L$1 = function2;
                appWebPendingSave$Companion$stageThenLaunch$1.label = 1;
                objInvoke = function1.invoke(appWebPendingSave$Companion$stageThenLaunch$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function2 = (Function0) appWebPendingSave$Companion$stageThenLaunch$1.L$1;
                function0 = (Function0) appWebPendingSave$Companion$stageThenLaunch$1.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            boolean zBooleanValue = ((Boolean) objInvoke).booleanValue();
            if (!((Boolean) function0.invoke()).booleanValue()) {
                return "CANCELLED";
            }
            if (!zBooleanValue) {
                return "WRITE_FAILED";
            }
            function2.invoke();
            return null;
        }

        @Nullable
        public final File stagedFile(@NotNull File cacheDir, @NotNull String stagedName) {
            Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
            Intrinsics.checkNotNullParameter(stagedName, "stagedName");
            if (!AppWebPendingSave.c.matches(stagedName)) {
                stagedName = null;
            }
            if (stagedName != null) {
                return new File(AppWebPendingSave.INSTANCE.directory(cacheDir), stagedName);
            }
            return null;
        }

        public final boolean writeSelected(@Nullable File staged, @NotNull Function0<byte[]> fallback, @NotNull Function0<? extends OutputStream> open) {
            OutputStream outputStream;
            Intrinsics.checkNotNullParameter(fallback, "fallback");
            Intrinsics.checkNotNullParameter(open, "open");
            if (staged != null && staged.isFile()) {
                return copyStaged(staged, open);
            }
            byte[] bArr = (byte[]) fallback.invoke();
            if (bArr == null || (outputStream = (OutputStream) open.invoke()) == null) {
                return false;
            }
            try {
                outputStream.write(bArr);
                CloseableKt.closeFinally(outputStream, (Throwable) null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStream, th);
                    throw th2;
                }
            }
        }

        public final boolean writeStaged(@NotNull File cacheDir, @NotNull String stagedName, @NotNull byte[] bytes, long now) {
            Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
            Intrinsics.checkNotNullParameter(stagedName, "stagedName");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            File fileStagedFile = stagedFile(cacheDir, stagedName);
            if (fileStagedFile == null) {
                return false;
            }
            File fileDirectory = directory(cacheDir);
            if (!fileDirectory.isDirectory() && !fileDirectory.mkdirs()) {
                return false;
            }
            File[] fileArrListFiles = fileDirectory.listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.lastModified() < now - 86400000) {
                        arrayList.add(file);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
            File file2 = new File(fileDirectory, stagedName + ".part");
            try {
                FilesKt.writeBytes(file2, bytes);
                boolean z = file2.renameTo(fileStagedFile) && fileStagedFile.length() == ((long) bytes.length);
                if (!z) {
                    fileStagedFile.delete();
                }
                return z;
            } catch (IOException unused) {
                fileStagedFile.delete();
                return false;
            } finally {
                file2.delete();
            }
        }

        public Companion() {
        }

        public static /* synthetic */ void getIo$annotations() {
        }
    }

    public AppWebPendingSave(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "uid");
        Intrinsics.checkNotNullParameter(str2, "stagedName");
        this.uid = str;
        this.stagedName = str2;
    }

    public static /* synthetic */ AppWebPendingSave copy$default(AppWebPendingSave appWebPendingSave, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appWebPendingSave.uid;
        }
        if ((i & 2) != 0) {
            str2 = appWebPendingSave.stagedName;
        }
        return appWebPendingSave.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStagedName() {
        return this.stagedName;
    }

    @NotNull
    public final AppWebPendingSave copy(@NotNull String uid, @NotNull String stagedName) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(stagedName, "stagedName");
        return new AppWebPendingSave(uid, stagedName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppWebPendingSave)) {
            return false;
        }
        AppWebPendingSave appWebPendingSave = (AppWebPendingSave) other;
        return Intrinsics.areEqual(this.uid, appWebPendingSave.uid) && Intrinsics.areEqual(this.stagedName, appWebPendingSave.stagedName);
    }

    @NotNull
    public final String getStagedName() {
        return this.stagedName;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (this.uid.hashCode() * 31) + this.stagedName.hashCode();
    }

    public final void save(@NotNull Bundle state) {
        Intrinsics.checkNotNullParameter(state, "state");
        state.putString("appWebPendingSaveUid", this.uid);
        state.putString("appWebPendingSaveStaged", this.stagedName);
    }

    @NotNull
    public String toString() {
        return "AppWebPendingSave(uid=" + this.uid + ", stagedName=" + this.stagedName + ")";
    }
}
