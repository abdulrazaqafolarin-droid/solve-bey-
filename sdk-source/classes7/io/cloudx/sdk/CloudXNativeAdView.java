package io.cloudx.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXNativeAdView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R(\u0010\u0018\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u001b\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R(\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\nR(\u0010%\u001a\u0004\u0018\u00010 2\b\u0010\u0013\u001a\u0004\u0018\u00010 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R(\u0010+\u001a\u0004\u0018\u00010&2\b\u0010\u0013\u001a\u0004\u0018\u00010&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R(\u0010.\u001a\u0004\u0018\u00010&2\b\u0010\u0013\u001a\u0004\u0018\u00010&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R(\u00101\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010\u0015\u001a\u0004\b0\u0010\u0017R(\u00104\u001a\u0004\u0018\u00010&2\b\u0010\u0013\u001a\u0004\u0018\u00010&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u0010*R\u0018\u00106\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010\u001d¨\u00067"}, d2 = {"Lio/cloudx/sdk/CloudXNativeAdView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/CloudXNativeAdViewBinder;", "binder", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/CloudXNativeAdViewBinder;)V", "Landroid/view/View;", "getMainView", "()Landroid/view/View;", "", "prepareForReuse", "()V", "root", "a", "(Landroid/view/View;)V", "Lio/cloudx/sdk/CloudXNativeAdViewBinder;", "Landroid/widget/TextView;", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "b", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "titleView", "c", "getBodyView", "bodyView", "d", "Landroid/view/View;", "getCallToActionView", "callToActionView", "Landroid/widget/ImageView;", "e", "Landroid/widget/ImageView;", "getIconView", "()Landroid/widget/ImageView;", "iconView", "Landroid/view/ViewGroup;", "f", "Landroid/view/ViewGroup;", "getMediaContentViewGroup", "()Landroid/view/ViewGroup;", "mediaContentViewGroup", "g", "getOptionsContentViewGroup", "optionsContentViewGroup", "h", "getAdvertiserView", "advertiserView", "i", "getStarRatingContentViewGroup", "starRatingContentViewGroup", "j", "mainView", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nCloudXNativeAdView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudXNativeAdView.kt\nio/cloudx/sdk/CloudXNativeAdView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n92#1,2:97\n92#1,2:100\n92#1,2:102\n92#1,2:104\n92#1,2:106\n92#1,2:108\n92#1,2:110\n92#1,2:112\n1#2:99\n*S KotlinDebug\n*F\n+ 1 CloudXNativeAdView.kt\nio/cloudx/sdk/CloudXNativeAdView\n*L\n81#1:97,2\n82#1:100,2\n83#1:102,2\n84#1:104,2\n85#1:106,2\n86#1:108,2\n87#1:110,2\n88#1:112,2\n*E\n"})
public final class CloudXNativeAdView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CloudXNativeAdViewBinder binder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public TextView titleView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public TextView bodyView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public View callToActionView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public ImageView iconView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public ViewGroup mediaContentViewGroup;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public ViewGroup optionsContentViewGroup;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public TextView advertiserView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public ViewGroup starRatingContentViewGroup;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public View mainView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudXNativeAdView(@NotNull Context context, @NotNull CloudXNativeAdViewBinder binder) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(binder, "binder");
        this.binder = binder;
        View viewInflate = LayoutInflater.from(context).inflate(binder.getLayoutResourceId(), (ViewGroup) this, false);
        addView(viewInflate);
        this.mainView = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        a(viewInflate);
    }

    public final void a(View root) {
        TextView textView;
        TextView textView2;
        View viewFindViewById;
        ImageView imageView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        TextView textView3;
        int titleTextViewId = this.binder.getTitleTextViewId();
        ViewGroup viewGroup3 = null;
        if (titleTextViewId == 0) {
            textView = null;
        } else {
            View viewFindViewById2 = root.findViewById(titleTextViewId);
            if (!(viewFindViewById2 instanceof TextView)) {
                viewFindViewById2 = null;
            }
            textView = (TextView) viewFindViewById2;
        }
        if (textView != null) {
            this.titleView = textView;
        }
        int bodyTextViewId = this.binder.getBodyTextViewId();
        if (bodyTextViewId == 0) {
            textView2 = null;
        } else {
            View viewFindViewById3 = root.findViewById(bodyTextViewId);
            if (!(viewFindViewById3 instanceof TextView)) {
                viewFindViewById3 = null;
            }
            textView2 = (TextView) viewFindViewById3;
        }
        if (textView2 != null) {
            this.bodyView = textView2;
        }
        int callToActionButtonId = this.binder.getCallToActionButtonId();
        if (callToActionButtonId == 0 || (viewFindViewById = root.findViewById(callToActionButtonId)) == null) {
            viewFindViewById = null;
        }
        if (viewFindViewById != null) {
            this.callToActionView = viewFindViewById;
        }
        int iconImageViewId = this.binder.getIconImageViewId();
        if (iconImageViewId == 0) {
            imageView = null;
        } else {
            View viewFindViewById4 = root.findViewById(iconImageViewId);
            if (!(viewFindViewById4 instanceof ImageView)) {
                viewFindViewById4 = null;
            }
            imageView = (ImageView) viewFindViewById4;
        }
        if (imageView != null) {
            this.iconView = imageView;
        }
        int mediaContentViewGroupId = this.binder.getMediaContentViewGroupId();
        if (mediaContentViewGroupId == 0) {
            viewGroup = null;
        } else {
            View viewFindViewById5 = root.findViewById(mediaContentViewGroupId);
            if (!(viewFindViewById5 instanceof ViewGroup)) {
                viewFindViewById5 = null;
            }
            viewGroup = (ViewGroup) viewFindViewById5;
        }
        if (viewGroup != null) {
            this.mediaContentViewGroup = viewGroup;
        }
        int optionsContentViewGroupId = this.binder.getOptionsContentViewGroupId();
        if (optionsContentViewGroupId == 0) {
            viewGroup2 = null;
        } else {
            View viewFindViewById6 = root.findViewById(optionsContentViewGroupId);
            if (!(viewFindViewById6 instanceof ViewGroup)) {
                viewFindViewById6 = null;
            }
            viewGroup2 = (ViewGroup) viewFindViewById6;
        }
        if (viewGroup2 != null) {
            this.optionsContentViewGroup = viewGroup2;
        }
        int advertiserTextViewId = this.binder.getAdvertiserTextViewId();
        if (advertiserTextViewId == 0) {
            textView3 = null;
        } else {
            View viewFindViewById7 = root.findViewById(advertiserTextViewId);
            if (!(viewFindViewById7 instanceof TextView)) {
                viewFindViewById7 = null;
            }
            textView3 = (TextView) viewFindViewById7;
        }
        if (textView3 != null) {
            this.advertiserView = textView3;
        }
        int starRatingContentViewGroupId = this.binder.getStarRatingContentViewGroupId();
        if (starRatingContentViewGroupId != 0) {
            View viewFindViewById8 = root.findViewById(starRatingContentViewGroupId);
            viewGroup3 = (ViewGroup) (viewFindViewById8 instanceof ViewGroup ? viewFindViewById8 : null);
        }
        if (viewGroup3 != null) {
            this.starRatingContentViewGroup = viewGroup3;
        }
    }

    @Nullable
    public final TextView getAdvertiserView() {
        return this.advertiserView;
    }

    @Nullable
    public final TextView getBodyView() {
        return this.bodyView;
    }

    @Nullable
    public final View getCallToActionView() {
        return this.callToActionView;
    }

    @Nullable
    public final ImageView getIconView() {
        return this.iconView;
    }

    @Nullable
    public final View getMainView() {
        return this.mainView;
    }

    @Nullable
    public final ViewGroup getMediaContentViewGroup() {
        return this.mediaContentViewGroup;
    }

    @Nullable
    public final ViewGroup getOptionsContentViewGroup() {
        return this.optionsContentViewGroup;
    }

    @Nullable
    public final ViewGroup getStarRatingContentViewGroup() {
        return this.starRatingContentViewGroup;
    }

    @Nullable
    public final TextView getTitleView() {
        return this.titleView;
    }

    public final void prepareForReuse() {
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText((CharSequence) null);
        }
        TextView textView2 = this.bodyView;
        if (textView2 != null) {
            textView2.setText((CharSequence) null);
        }
        TextView textView3 = this.advertiserView;
        if (textView3 != null) {
            textView3.setText((CharSequence) null);
        }
        ImageView imageView = this.iconView;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        View view = this.callToActionView;
        if (view instanceof TextView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view).setText((CharSequence) null);
        }
        ViewGroup viewGroup = this.mediaContentViewGroup;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        ViewGroup viewGroup2 = this.optionsContentViewGroup;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        ViewGroup viewGroup3 = this.starRatingContentViewGroup;
        if (viewGroup3 != null) {
            viewGroup3.removeAllViews();
        }
    }
}
