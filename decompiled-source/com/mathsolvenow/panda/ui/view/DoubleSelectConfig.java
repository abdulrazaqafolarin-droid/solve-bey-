package com.mathsolvenow.panda.ui.view;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DoubleSelectDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0001/BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010!\u001a\u00020\u000bHÆ\u0003JZ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\bJ\u0013\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\bHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u00060"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/DoubleSelectConfig;", "Landroid/os/Parcelable;", "title", "", DoubleSelectConfig.KEY_CONTENT, "leftButtonText", "rightButtonText", "leftButtonColor", "", "rightButtonColor", "useAlertMetrics", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getTitle", "()Ljava/lang/String;", "getContent", "getLeftButtonText", "getRightButtonText", "getLeftButtonColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRightButtonColor", "getUseAlertMetrics", "()Z", "toBundle", "Landroid/os/Bundle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/mathsolvenow/panda/ui/view/DoubleSelectConfig;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDoubleSelectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoubleSelectDialog.kt\ncom/mathsolvenow/panda/ui/view/DoubleSelectConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
public final /* data */ class DoubleSelectConfig implements Parcelable {

    @NotNull
    private static final String KEY_ALERT_METRICS = "alert_metrics";

    @NotNull
    private static final String KEY_CONTENT = "content";

    @NotNull
    private static final String KEY_LEFT_BUTTON_COLOR = "left_button_color";

    @NotNull
    private static final String KEY_LEFT_BUTTON_TEXT = "left_button_text";

    @NotNull
    private static final String KEY_RIGHT_BUTTON_COLOR = "right_button_color";

    @NotNull
    private static final String KEY_RIGHT_BUTTON_TEXT = "right_button_text";

    @NotNull
    private static final String KEY_TITLE = "title";

    @NotNull
    private final String content;

    @Nullable
    private final Integer leftButtonColor;

    @NotNull
    private final String leftButtonText;

    @Nullable
    private final Integer rightButtonColor;

    @NotNull
    private final String rightButtonText;

    @Nullable
    private final String title;
    private final boolean useAlertMetrics;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DoubleSelectConfig> CREATOR = new Creator();

    /* JADX INFO: compiled from: DoubleSelectDialog.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/DoubleSelectConfig$Companion;", "", "<init>", "()V", "KEY_TITLE", "", "KEY_CONTENT", "KEY_LEFT_BUTTON_TEXT", "KEY_RIGHT_BUTTON_TEXT", "KEY_LEFT_BUTTON_COLOR", "KEY_RIGHT_BUTTON_COLOR", "KEY_ALERT_METRICS", "fromBundle", "Lcom/mathsolvenow/panda/ui/view/DoubleSelectConfig;", "bundle", "Landroid/os/Bundle;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DoubleSelectConfig fromBundle(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            String string = bundle.getString("title");
            String string2 = bundle.getString(DoubleSelectConfig.KEY_CONTENT);
            String str = string2 == null ? "" : string2;
            String string3 = bundle.getString(DoubleSelectConfig.KEY_LEFT_BUTTON_TEXT);
            String str2 = string3 == null ? "" : string3;
            String string4 = bundle.getString(DoubleSelectConfig.KEY_RIGHT_BUTTON_TEXT);
            return new DoubleSelectConfig(string, str, str2, string4 == null ? "" : string4, bundle.containsKey(DoubleSelectConfig.KEY_LEFT_BUTTON_COLOR) ? Integer.valueOf(bundle.getInt(DoubleSelectConfig.KEY_LEFT_BUTTON_COLOR)) : null, bundle.containsKey(DoubleSelectConfig.KEY_RIGHT_BUTTON_COLOR) ? Integer.valueOf(bundle.getInt(DoubleSelectConfig.KEY_RIGHT_BUTTON_COLOR)) : null, bundle.getBoolean(DoubleSelectConfig.KEY_ALERT_METRICS, false));
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: DoubleSelectDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DoubleSelectConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DoubleSelectConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DoubleSelectConfig(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DoubleSelectConfig[] newArray(int i) {
            return new DoubleSelectConfig[i];
        }
    }

    public DoubleSelectConfig() {
        this(null, null, null, null, null, null, false, 127, null);
    }

    public static /* synthetic */ DoubleSelectConfig copy$default(DoubleSelectConfig doubleSelectConfig, String str, String str2, String str3, String str4, Integer num, Integer num2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = doubleSelectConfig.title;
        }
        if ((i & 2) != 0) {
            str2 = doubleSelectConfig.content;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = doubleSelectConfig.leftButtonText;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = doubleSelectConfig.rightButtonText;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            num = doubleSelectConfig.leftButtonColor;
        }
        Integer num3 = num;
        if ((i & 32) != 0) {
            num2 = doubleSelectConfig.rightButtonColor;
        }
        Integer num4 = num2;
        if ((i & 64) != 0) {
            z = doubleSelectConfig.useAlertMetrics;
        }
        return doubleSelectConfig.copy(str, str5, str6, str7, num3, num4, z);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLeftButtonText() {
        return this.leftButtonText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRightButtonText() {
        return this.rightButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getLeftButtonColor() {
        return this.leftButtonColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getRightButtonColor() {
        return this.rightButtonColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getUseAlertMetrics() {
        return this.useAlertMetrics;
    }

    @NotNull
    public final DoubleSelectConfig copy(@Nullable String title, @NotNull String content, @NotNull String leftButtonText, @NotNull String rightButtonText, @Nullable Integer leftButtonColor, @Nullable Integer rightButtonColor, boolean useAlertMetrics) {
        Intrinsics.checkNotNullParameter(content, KEY_CONTENT);
        Intrinsics.checkNotNullParameter(leftButtonText, "leftButtonText");
        Intrinsics.checkNotNullParameter(rightButtonText, "rightButtonText");
        return new DoubleSelectConfig(title, content, leftButtonText, rightButtonText, leftButtonColor, rightButtonColor, useAlertMetrics);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoubleSelectConfig)) {
            return false;
        }
        DoubleSelectConfig doubleSelectConfig = (DoubleSelectConfig) other;
        return Intrinsics.areEqual(this.title, doubleSelectConfig.title) && Intrinsics.areEqual(this.content, doubleSelectConfig.content) && Intrinsics.areEqual(this.leftButtonText, doubleSelectConfig.leftButtonText) && Intrinsics.areEqual(this.rightButtonText, doubleSelectConfig.rightButtonText) && Intrinsics.areEqual(this.leftButtonColor, doubleSelectConfig.leftButtonColor) && Intrinsics.areEqual(this.rightButtonColor, doubleSelectConfig.rightButtonColor) && this.useAlertMetrics == doubleSelectConfig.useAlertMetrics;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final Integer getLeftButtonColor() {
        return this.leftButtonColor;
    }

    @NotNull
    public final String getLeftButtonText() {
        return this.leftButtonText;
    }

    @Nullable
    public final Integer getRightButtonColor() {
        return this.rightButtonColor;
    }

    @NotNull
    public final String getRightButtonText() {
        return this.rightButtonText;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final boolean getUseAlertMetrics() {
        return this.useAlertMetrics;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.content.hashCode()) * 31) + this.leftButtonText.hashCode()) * 31) + this.rightButtonText.hashCode()) * 31;
        Integer num = this.leftButtonColor;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.rightButtonColor;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.useAlertMetrics);
    }

    @NotNull
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("title", this.title);
        bundle.putString(KEY_CONTENT, this.content);
        bundle.putString(KEY_LEFT_BUTTON_TEXT, this.leftButtonText);
        bundle.putString(KEY_RIGHT_BUTTON_TEXT, this.rightButtonText);
        Integer num = this.leftButtonColor;
        if (num != null) {
            bundle.putInt(KEY_LEFT_BUTTON_COLOR, num.intValue());
        }
        Integer num2 = this.rightButtonColor;
        if (num2 != null) {
            bundle.putInt(KEY_RIGHT_BUTTON_COLOR, num2.intValue());
        }
        bundle.putBoolean(KEY_ALERT_METRICS, this.useAlertMetrics);
        return bundle;
    }

    @NotNull
    public String toString() {
        return "DoubleSelectConfig(title=" + this.title + ", content=" + this.content + ", leftButtonText=" + this.leftButtonText + ", rightButtonText=" + this.rightButtonText + ", leftButtonColor=" + this.leftButtonColor + ", rightButtonColor=" + this.rightButtonColor + ", useAlertMetrics=" + this.useAlertMetrics + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeString(this.leftButtonText);
        dest.writeString(this.rightButtonText);
        Integer num = this.leftButtonColor;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.rightButtonColor;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeInt(this.useAlertMetrics ? 1 : 0);
    }

    public DoubleSelectConfig(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Integer num, @Nullable Integer num2, boolean z) {
        Intrinsics.checkNotNullParameter(str2, KEY_CONTENT);
        Intrinsics.checkNotNullParameter(str3, "leftButtonText");
        Intrinsics.checkNotNullParameter(str4, "rightButtonText");
        this.title = str;
        this.content = str2;
        this.leftButtonText = str3;
        this.rightButtonText = str4;
        this.leftButtonColor = num;
        this.rightButtonColor = num2;
        this.useAlertMetrics = z;
    }

    public /* synthetic */ DoubleSelectConfig(String str, String str2, String str3, String str4, Integer num, Integer num2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) == 0 ? str4 : "", (i & 16) != 0 ? null : num, (i & 32) == 0 ? num2 : null, (i & 64) != 0 ? false : z);
    }
}
