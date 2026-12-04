package com.mathsolvenow.panda.app.util;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveLanguageConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/app/util/SolveLanguageItem;", "Landroid/os/Parcelable;", "englishName", "", "appLocaleAbbr", "iso6391", "nativeName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnglishName", "()Ljava/lang/String;", "getAppLocaleAbbr", "getIso6391", "getNativeName", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SolveLanguageItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SolveLanguageItem> CREATOR = new Creator();

    @NotNull
    private final String appLocaleAbbr;

    @NotNull
    private final String englishName;

    @NotNull
    private final String iso6391;

    @NotNull
    private final String nativeName;

    /* JADX INFO: compiled from: SolveLanguageConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SolveLanguageItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SolveLanguageItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SolveLanguageItem(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SolveLanguageItem[] newArray(int i) {
            return new SolveLanguageItem[i];
        }
    }

    public SolveLanguageItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "englishName");
        Intrinsics.checkNotNullParameter(str2, "appLocaleAbbr");
        Intrinsics.checkNotNullParameter(str3, "iso6391");
        Intrinsics.checkNotNullParameter(str4, "nativeName");
        this.englishName = str;
        this.appLocaleAbbr = str2;
        this.iso6391 = str3;
        this.nativeName = str4;
    }

    public static /* synthetic */ SolveLanguageItem copy$default(SolveLanguageItem solveLanguageItem, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = solveLanguageItem.englishName;
        }
        if ((i & 2) != 0) {
            str2 = solveLanguageItem.appLocaleAbbr;
        }
        if ((i & 4) != 0) {
            str3 = solveLanguageItem.iso6391;
        }
        if ((i & 8) != 0) {
            str4 = solveLanguageItem.nativeName;
        }
        return solveLanguageItem.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnglishName() {
        return this.englishName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppLocaleAbbr() {
        return this.appLocaleAbbr;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIso6391() {
        return this.iso6391;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNativeName() {
        return this.nativeName;
    }

    @NotNull
    public final SolveLanguageItem copy(@NotNull String englishName, @NotNull String appLocaleAbbr, @NotNull String iso6391, @NotNull String nativeName) {
        Intrinsics.checkNotNullParameter(englishName, "englishName");
        Intrinsics.checkNotNullParameter(appLocaleAbbr, "appLocaleAbbr");
        Intrinsics.checkNotNullParameter(iso6391, "iso6391");
        Intrinsics.checkNotNullParameter(nativeName, "nativeName");
        return new SolveLanguageItem(englishName, appLocaleAbbr, iso6391, nativeName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolveLanguageItem)) {
            return false;
        }
        SolveLanguageItem solveLanguageItem = (SolveLanguageItem) other;
        return Intrinsics.areEqual(this.englishName, solveLanguageItem.englishName) && Intrinsics.areEqual(this.appLocaleAbbr, solveLanguageItem.appLocaleAbbr) && Intrinsics.areEqual(this.iso6391, solveLanguageItem.iso6391) && Intrinsics.areEqual(this.nativeName, solveLanguageItem.nativeName);
    }

    @NotNull
    public final String getAppLocaleAbbr() {
        return this.appLocaleAbbr;
    }

    @NotNull
    public final String getEnglishName() {
        return this.englishName;
    }

    @NotNull
    public final String getIso6391() {
        return this.iso6391;
    }

    @NotNull
    public final String getNativeName() {
        return this.nativeName;
    }

    public int hashCode() {
        return (((((this.englishName.hashCode() * 31) + this.appLocaleAbbr.hashCode()) * 31) + this.iso6391.hashCode()) * 31) + this.nativeName.hashCode();
    }

    @NotNull
    public String toString() {
        return "SolveLanguageItem(englishName=" + this.englishName + ", appLocaleAbbr=" + this.appLocaleAbbr + ", iso6391=" + this.iso6391 + ", nativeName=" + this.nativeName + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.englishName);
        dest.writeString(this.appLocaleAbbr);
        dest.writeString(this.iso6391);
        dest.writeString(this.nativeName);
    }
}
