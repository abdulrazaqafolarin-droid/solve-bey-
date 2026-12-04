package com.mathsolvenow.panda.ui.detail.v9.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImageGalleryItem.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 92\u00020\u0001:\u00019B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u0081\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005HÆ\u0001J\u0006\u0010-\u001a\u00020\u0005J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020\u0005HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u0006:"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryItem;", "Landroid/os/Parcelable;", "imageUrl", "", "imageWidth", "", "imageHeight", "thumbnailUrl", "thumbnailWidth", "thumbnailHeight", "describe", "source", "domain", "link", "feedback", "originalIndex", "<init>", "(Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getImageUrl", "()Ljava/lang/String;", "getImageWidth", "()I", "getImageHeight", "getThumbnailUrl", "getThumbnailWidth", "getThumbnailHeight", "getDescribe", "getSource", "getDomain", "getLink", "getFeedback", "getOriginalIndex", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ImageGalleryItem implements Parcelable {
    public static final int FEEDBACK_DISLIKE = 0;
    public static final int FEEDBACK_LIKE = 1;
    public static final int FEEDBACK_NOT_DETERMINED = -1;

    @NotNull
    private final String describe;

    @NotNull
    private final String domain;
    private final int feedback;
    private final int imageHeight;

    @NotNull
    private final String imageUrl;
    private final int imageWidth;

    @NotNull
    private final String link;
    private final int originalIndex;

    @NotNull
    private final String source;
    private final int thumbnailHeight;

    @NotNull
    private final String thumbnailUrl;
    private final int thumbnailWidth;

    @NotNull
    public static final Parcelable.Creator<ImageGalleryItem> CREATOR = new Creator();

    /* JADX INFO: compiled from: ImageGalleryItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ImageGalleryItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageGalleryItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageGalleryItem(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageGalleryItem[] newArray(int i) {
            return new ImageGalleryItem[i];
        }
    }

    public ImageGalleryItem(@NotNull String str, int i, int i2, @NotNull String str2, int i3, int i4, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i5, int i6) {
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(str2, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(str3, "describe");
        Intrinsics.checkNotNullParameter(str4, "source");
        Intrinsics.checkNotNullParameter(str5, "domain");
        Intrinsics.checkNotNullParameter(str6, "link");
        this.imageUrl = str;
        this.imageWidth = i;
        this.imageHeight = i2;
        this.thumbnailUrl = str2;
        this.thumbnailWidth = i3;
        this.thumbnailHeight = i4;
        this.describe = str3;
        this.source = str4;
        this.domain = str5;
        this.link = str6;
        this.feedback = i5;
        this.originalIndex = i6;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getFeedback() {
        return this.feedback;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getOriginalIndex() {
        return this.originalIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getImageWidth() {
        return this.imageWidth;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getImageHeight() {
        return this.imageHeight;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getThumbnailWidth() {
        return this.thumbnailWidth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getThumbnailHeight() {
        return this.thumbnailHeight;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescribe() {
        return this.describe;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final ImageGalleryItem copy(@NotNull String imageUrl, int imageWidth, int imageHeight, @NotNull String thumbnailUrl, int thumbnailWidth, int thumbnailHeight, @NotNull String describe, @NotNull String source, @NotNull String domain, @NotNull String link, int feedback, int originalIndex) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(describe, "describe");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(link, "link");
        return new ImageGalleryItem(imageUrl, imageWidth, imageHeight, thumbnailUrl, thumbnailWidth, thumbnailHeight, describe, source, domain, link, feedback, originalIndex);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageGalleryItem)) {
            return false;
        }
        ImageGalleryItem imageGalleryItem = (ImageGalleryItem) other;
        return Intrinsics.areEqual(this.imageUrl, imageGalleryItem.imageUrl) && this.imageWidth == imageGalleryItem.imageWidth && this.imageHeight == imageGalleryItem.imageHeight && Intrinsics.areEqual(this.thumbnailUrl, imageGalleryItem.thumbnailUrl) && this.thumbnailWidth == imageGalleryItem.thumbnailWidth && this.thumbnailHeight == imageGalleryItem.thumbnailHeight && Intrinsics.areEqual(this.describe, imageGalleryItem.describe) && Intrinsics.areEqual(this.source, imageGalleryItem.source) && Intrinsics.areEqual(this.domain, imageGalleryItem.domain) && Intrinsics.areEqual(this.link, imageGalleryItem.link) && this.feedback == imageGalleryItem.feedback && this.originalIndex == imageGalleryItem.originalIndex;
    }

    @NotNull
    public final String getDescribe() {
        return this.describe;
    }

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    public final int getFeedback() {
        return this.feedback;
    }

    public final int getImageHeight() {
        return this.imageHeight;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    public final int getOriginalIndex() {
        return this.originalIndex;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    public final int getThumbnailHeight() {
        return this.thumbnailHeight;
    }

    @NotNull
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final int getThumbnailWidth() {
        return this.thumbnailWidth;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.imageUrl.hashCode() * 31) + Integer.hashCode(this.imageWidth)) * 31) + Integer.hashCode(this.imageHeight)) * 31) + this.thumbnailUrl.hashCode()) * 31) + Integer.hashCode(this.thumbnailWidth)) * 31) + Integer.hashCode(this.thumbnailHeight)) * 31) + this.describe.hashCode()) * 31) + this.source.hashCode()) * 31) + this.domain.hashCode()) * 31) + this.link.hashCode()) * 31) + Integer.hashCode(this.feedback)) * 31) + Integer.hashCode(this.originalIndex);
    }

    @NotNull
    public String toString() {
        return "ImageGalleryItem(imageUrl=" + this.imageUrl + ", imageWidth=" + this.imageWidth + ", imageHeight=" + this.imageHeight + ", thumbnailUrl=" + this.thumbnailUrl + ", thumbnailWidth=" + this.thumbnailWidth + ", thumbnailHeight=" + this.thumbnailHeight + ", describe=" + this.describe + ", source=" + this.source + ", domain=" + this.domain + ", link=" + this.link + ", feedback=" + this.feedback + ", originalIndex=" + this.originalIndex + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.imageUrl);
        dest.writeInt(this.imageWidth);
        dest.writeInt(this.imageHeight);
        dest.writeString(this.thumbnailUrl);
        dest.writeInt(this.thumbnailWidth);
        dest.writeInt(this.thumbnailHeight);
        dest.writeString(this.describe);
        dest.writeString(this.source);
        dest.writeString(this.domain);
        dest.writeString(this.link);
        dest.writeInt(this.feedback);
        dest.writeInt(this.originalIndex);
    }

    public /* synthetic */ ImageGalleryItem(String str, int i, int i2, String str2, int i3, int i4, String str3, String str4, String str5, String str6, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? 0 : i, (i7 & 4) != 0 ? 0 : i2, (i7 & 8) != 0 ? "" : str2, (i7 & 16) != 0 ? 0 : i3, (i7 & 32) != 0 ? 0 : i4, (i7 & 64) != 0 ? "" : str3, (i7 & 128) != 0 ? "" : str4, (i7 & 256) != 0 ? "" : str5, (i7 & 512) == 0 ? str6 : "", (i7 & 1024) != 0 ? -1 : i5, (i7 & MetaAppDataContract.PROPERTY_MAX_LENGTH) == 0 ? i6 : 0);
    }
}
