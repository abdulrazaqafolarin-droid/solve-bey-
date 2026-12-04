package com.mathsolvenow.panda.data.model.bean;

import androidx.annotation.Keep;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OcrErrorCode.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/OcrErrorCode;", "", "code", "", "<init>", "(Ljava/lang/String;II)V", "getCode", "()I", "FUZZY", "INCOMPLETE", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum OcrErrorCode {
    FUZZY(2003),
    INCOMPLETE(2004);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: OcrErrorCode.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/OcrErrorCode$Companion;", "", "<init>", "()V", "fromCode", "Lcom/mathsolvenow/panda/data/model/bean/OcrErrorCode;", "code", "", "(Ljava/lang/Integer;)Lcom/mathsolvenow/panda/data/model/bean/OcrErrorCode;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOcrErrorCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrErrorCode.kt\ncom/mathsolvenow/panda/data/model/bean/OcrErrorCode$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,25:1\n295#2,2:26\n*S KotlinDebug\n*F\n+ 1 OcrErrorCode.kt\ncom/mathsolvenow/panda/data/model/bean/OcrErrorCode$Companion\n*L\n21#1:26,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final OcrErrorCode fromCode(@Nullable Integer code) {
            Object next;
            Iterator it = OcrErrorCode.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                int code2 = ((OcrErrorCode) next).getCode();
                if (code != null && code2 == code.intValue()) {
                    return (OcrErrorCode) next;
                }
            }
            next = null;
            return (OcrErrorCode) next;
        }

        private Companion() {
        }
    }

    OcrErrorCode(int i) {
        this.code = i;
    }

    @NotNull
    public static EnumEntries<OcrErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
