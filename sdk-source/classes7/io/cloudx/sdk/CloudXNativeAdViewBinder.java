package io.cloudx.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXNativeAdViewBinder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b!\u0018\u00002\u00020\u0001:\u0001\"BQ\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u000f\u001a\u0004\b!\u0010\u0011¨\u0006#"}, d2 = {"Lio/cloudx/sdk/CloudXNativeAdViewBinder;", "", "", "layoutResourceId", "titleTextViewId", "bodyTextViewId", "callToActionButtonId", "iconImageViewId", "mediaContentViewGroupId", "optionsContentViewGroupId", "advertiserTextViewId", "starRatingContentViewGroupId", "<init>", "(IIIIIIIII)V", "a", "I", "getLayoutResourceId", "()I", "b", "getTitleTextViewId", "c", "getBodyTextViewId", "d", "getCallToActionButtonId", "e", "getIconImageViewId", "f", "getMediaContentViewGroupId", "g", "getOptionsContentViewGroupId", "h", "getAdvertiserTextViewId", "i", "getStarRatingContentViewGroupId", "Builder", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXNativeAdViewBinder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int layoutResourceId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int titleTextViewId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int bodyTextViewId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int callToActionButtonId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int iconImageViewId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int mediaContentViewGroupId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int optionsContentViewGroupId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int advertiserTextViewId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int starRatingContentViewGroupId;

    /* JADX INFO: compiled from: CloudXNativeAdViewBinder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\bJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0016\u0010\u001a\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0016\u0010\u001c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014R\u0016\u0010\u001e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0014R\u0016\u0010\"\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0014R\u0016\u0010$\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0014¨\u0006%"}, d2 = {"Lio/cloudx/sdk/CloudXNativeAdViewBinder$Builder;", "", "", "layoutResourceId", "<init>", "(I)V", "id", "setTitleTextViewId", "(I)Lio/cloudx/sdk/CloudXNativeAdViewBinder$Builder;", "setBodyTextViewId", "setCallToActionButtonId", "setIconImageViewId", "setMediaContentViewGroupId", "setOptionsContentViewGroupId", "setAdvertiserTextViewId", "setStarRatingContentViewGroupId", "Lio/cloudx/sdk/CloudXNativeAdViewBinder;", "build", "()Lio/cloudx/sdk/CloudXNativeAdViewBinder;", "a", "I", "b", "titleTextViewId", "c", "bodyTextViewId", "d", "callToActionButtonId", "e", "iconImageViewId", "f", "mediaContentViewGroupId", "g", "optionsContentViewGroupId", "h", "advertiserTextViewId", "i", "starRatingContentViewGroupId", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCloudXNativeAdViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudXNativeAdViewBinder.kt\nio/cloudx/sdk/CloudXNativeAdViewBinder$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int layoutResourceId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int titleTextViewId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public int bodyTextViewId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public int callToActionButtonId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int iconImageViewId;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int mediaContentViewGroupId;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int optionsContentViewGroupId;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int advertiserTextViewId;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int starRatingContentViewGroupId;

        public Builder(int i) {
            this.layoutResourceId = i;
        }

        @NotNull
        public final CloudXNativeAdViewBinder build() {
            return new CloudXNativeAdViewBinder(this.layoutResourceId, this.titleTextViewId, this.bodyTextViewId, this.callToActionButtonId, this.iconImageViewId, this.mediaContentViewGroupId, this.optionsContentViewGroupId, this.advertiserTextViewId, this.starRatingContentViewGroupId, null);
        }

        @NotNull
        public final Builder setAdvertiserTextViewId(int id) {
            this.advertiserTextViewId = id;
            return this;
        }

        @NotNull
        public final Builder setBodyTextViewId(int id) {
            this.bodyTextViewId = id;
            return this;
        }

        @NotNull
        public final Builder setCallToActionButtonId(int id) {
            this.callToActionButtonId = id;
            return this;
        }

        @NotNull
        public final Builder setIconImageViewId(int id) {
            this.iconImageViewId = id;
            return this;
        }

        @NotNull
        public final Builder setMediaContentViewGroupId(int id) {
            this.mediaContentViewGroupId = id;
            return this;
        }

        @NotNull
        public final Builder setOptionsContentViewGroupId(int id) {
            this.optionsContentViewGroupId = id;
            return this;
        }

        @NotNull
        public final Builder setStarRatingContentViewGroupId(int id) {
            this.starRatingContentViewGroupId = id;
            return this;
        }

        @NotNull
        public final Builder setTitleTextViewId(int id) {
            this.titleTextViewId = id;
            return this;
        }
    }

    public /* synthetic */ CloudXNativeAdViewBinder(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9);
    }

    public final int getAdvertiserTextViewId() {
        return this.advertiserTextViewId;
    }

    public final int getBodyTextViewId() {
        return this.bodyTextViewId;
    }

    public final int getCallToActionButtonId() {
        return this.callToActionButtonId;
    }

    public final int getIconImageViewId() {
        return this.iconImageViewId;
    }

    public final int getLayoutResourceId() {
        return this.layoutResourceId;
    }

    public final int getMediaContentViewGroupId() {
        return this.mediaContentViewGroupId;
    }

    public final int getOptionsContentViewGroupId() {
        return this.optionsContentViewGroupId;
    }

    public final int getStarRatingContentViewGroupId() {
        return this.starRatingContentViewGroupId;
    }

    public final int getTitleTextViewId() {
        return this.titleTextViewId;
    }

    public CloudXNativeAdViewBinder(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.layoutResourceId = i;
        this.titleTextViewId = i2;
        this.bodyTextViewId = i3;
        this.callToActionButtonId = i4;
        this.iconImageViewId = i5;
        this.mediaContentViewGroupId = i6;
        this.optionsContentViewGroupId = i7;
        this.advertiserTextViewId = i8;
        this.starRatingContentViewGroupId = i9;
    }
}
