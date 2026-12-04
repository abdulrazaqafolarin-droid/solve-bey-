package com.mathsolvenow.panda.ui.calculator.backend;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: latex.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0001H&¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0005\u0010\u0014R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00158\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00158\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/calculator/backend/Parser;", "", "", "inputString", "", "isRadMode", "<init>", "(Ljava/lang/String;Z)V", "", "tokenize", "()V", "shuntingyard", "parse", "()Ljava/lang/Object;", "a", "Ljava/lang/String;", "getInputString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "", "c", "Ljava/util/List;", "getOutputStack", "()Ljava/util/List;", "outputStack", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getOperStack", "operStack", "e", "getStream", "setStream", "(Ljava/util/List;)V", "stream", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Parser {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String inputString;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean isRadMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<Object> outputStack;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Object> operStack;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public List<Object> stream;

    public Parser(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "inputString");
        this.inputString = str;
        this.isRadMode = z;
        this.outputStack = new ArrayList();
        this.operStack = new ArrayList();
        this.stream = new ArrayList();
    }

    @NotNull
    public final String getInputString() {
        return this.inputString;
    }

    @NotNull
    public final List<Object> getOperStack() {
        return this.operStack;
    }

    @NotNull
    public final List<Object> getOutputStack() {
        return this.outputStack;
    }

    @NotNull
    public final List<Object> getStream() {
        return this.stream;
    }

    /* JADX INFO: renamed from: isRadMode, reason: from getter */
    public boolean getIsRadMode() {
        return this.isRadMode;
    }

    @NotNull
    public abstract Object parse();

    public final void setStream(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.stream = list;
    }

    public abstract void shuntingyard();

    public abstract void tokenize();
}
