package com.mathsolvenow.panda.data.model.bean;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MoreAIType.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/MoreAIType;", "", "value", "", "realValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getRealValue", "Solvely", "MultiModel", "GPT", "Google", "Claude", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum MoreAIType {
    Solvely("Fast Answer", "FastAnswer"),
    MultiModel("Multi-Model", "MultiModel"),
    GPT("GPT-5 Pro", "GPT5Pro"),
    Google("Gemini Pro", "GeminiPro"),
    Claude("Claude Max", "ClaudeMax");


    @NotNull
    private final String realValue;

    @NotNull
    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MoreAIType.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\r\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/MoreAIType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/mathsolvenow/panda/data/model/bean/MoreAIType;", "value", "", "fromRealValue", "realValue", "fromModelId", "modelId", "normalizeValue", "toRealValue", "isMultiModel", "", "isProModel", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMoreAIType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreAIType.kt\ncom/mathsolvenow/panda/data/model/bean/MoreAIType$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n295#2,2:82\n295#2,2:84\n295#2,2:86\n1#3:88\n*S KotlinDebug\n*F\n+ 1 MoreAIType.kt\ncom/mathsolvenow/panda/data/model/bean/MoreAIType$Companion\n*L\n25#1:82,2\n33#1:84,2\n44#1:86,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final MoreAIType fromModelId(@Nullable String modelId) {
            Object next;
            Iterator it = MoreAIType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                MoreAIType moreAIType = (MoreAIType) next;
                if (Intrinsics.areEqual(moreAIType.getValue(), modelId) || Intrinsics.areEqual(moreAIType.getRealValue(), modelId)) {
                    return (MoreAIType) next;
                }
            }
            next = null;
            return (MoreAIType) next;
        }

        @JvmStatic
        @Nullable
        public final MoreAIType fromRealValue(@Nullable String realValue) {
            Object next;
            Iterator it = MoreAIType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((MoreAIType) next).getRealValue(), realValue)) {
                    return (MoreAIType) next;
                }
            }
            next = null;
            return (MoreAIType) next;
        }

        @JvmStatic
        @Nullable
        public final MoreAIType fromValue(@NotNull String value) {
            Object next;
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator it = MoreAIType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((MoreAIType) next).getValue(), value)) {
                    return (MoreAIType) next;
                }
            }
            next = null;
            return (MoreAIType) next;
        }

        @JvmStatic
        public final boolean isMultiModel(@Nullable String modelId) {
            return fromModelId(modelId) == MoreAIType.MultiModel;
        }

        @JvmStatic
        public final boolean isProModel(@Nullable String modelId) {
            MoreAIType moreAITypeFromModelId = fromModelId(modelId);
            return (moreAITypeFromModelId == null || moreAITypeFromModelId == MoreAIType.Solvely) ? false : true;
        }

        @JvmStatic
        @NotNull
        public final String normalizeValue(@Nullable String modelId) {
            String value;
            MoreAIType moreAITypeFromModelId = fromModelId(modelId);
            return (moreAITypeFromModelId == null || (value = moreAITypeFromModelId.getValue()) == null) ? MoreAIType.Solvely.getValue() : value;
        }

        @JvmStatic
        @NotNull
        public final String toRealValue(@Nullable String modelId) {
            String realValue;
            MoreAIType moreAITypeFromModelId = fromModelId(modelId);
            return (moreAITypeFromModelId == null || (realValue = moreAITypeFromModelId.getRealValue()) == null) ? MoreAIType.Solvely.getRealValue() : realValue;
        }

        private Companion() {
        }
    }

    MoreAIType(String str, String str2) {
        this.value = str;
        this.realValue = str2;
    }

    @JvmStatic
    @Nullable
    public static final MoreAIType fromModelId(@Nullable String str) {
        return INSTANCE.fromModelId(str);
    }

    @JvmStatic
    @Nullable
    public static final MoreAIType fromRealValue(@Nullable String str) {
        return INSTANCE.fromRealValue(str);
    }

    @JvmStatic
    @Nullable
    public static final MoreAIType fromValue(@NotNull String str) {
        return INSTANCE.fromValue(str);
    }

    @NotNull
    public static EnumEntries<MoreAIType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final boolean isMultiModel(@Nullable String str) {
        return INSTANCE.isMultiModel(str);
    }

    @JvmStatic
    public static final boolean isProModel(@Nullable String str) {
        return INSTANCE.isProModel(str);
    }

    @JvmStatic
    @NotNull
    public static final String normalizeValue(@Nullable String str) {
        return INSTANCE.normalizeValue(str);
    }

    @JvmStatic
    @NotNull
    public static final String toRealValue(@Nullable String str) {
        return INSTANCE.toRealValue(str);
    }

    @NotNull
    public final String getRealValue() {
        return this.realValue;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
