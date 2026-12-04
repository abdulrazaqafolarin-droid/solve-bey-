package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ViewStarRatingBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StarRatingView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0016\u0010\u001e\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR0\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/StarRatingView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", CampaignEx.JSON_KEY_STAR, "", "setRating", "(I)V", "getCurStarNumber", "()I", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/databinding/ViewStarRatingBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewStarRatingBinding;", "binding", "", "Landroid/widget/ImageView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "starViews", "value", "c", "I", "getRating", "mCurStarNumber", "Lkotlin/Function1;", "e", "Lkotlin/jvm/functions/Function1;", "getOnRatingChanged", "()Lkotlin/jvm/functions/Function1;", "setOnRatingChanged", "(Lkotlin/jvm/functions/Function1;)V", "onRatingChanged", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStarRatingView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StarRatingView.kt\ncom/mathsolvenow/panda/ui/view/StarRatingView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
public final class StarRatingView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewStarRatingBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<ImageView> starViews;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int rating;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int mCurStarNumber;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Integer, Unit> onRatingChanged;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public StarRatingView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final void c(int i, StarRatingView starRatingView, View view) {
        int i2 = i + 1;
        if (i2 == starRatingView.mCurStarNumber) {
            return;
        }
        starRatingView.mCurStarNumber = i2;
        starRatingView.setRating(i2);
        Function1<? super Integer, Unit> function1 = starRatingView.onRatingChanged;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(starRatingView.rating));
        }
        starRatingView.d(i);
    }

    public static final void e(StarRatingView starRatingView, int i, int i2) {
        LottieAnimationView lottieAnimationView = starRatingView.binding.lottieStar;
        lottieAnimationView.setX(i - (lottieAnimationView.getWidth() / 2.0f));
        lottieAnimationView.setY(i2 - (lottieAnimationView.getHeight() / 2.0f));
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.playAnimation();
    }

    private final void setRating(int rating) {
        this.rating = rating;
        int size = this.starViews.size();
        int i = 0;
        while (i < size) {
            this.starViews.get(i).setImageResource(i < rating ? R.mipmap.kid_star : R.mipmap.kid_star_gray);
            i++;
        }
    }

    public final void d(int index) {
        ImageView imageView = this.starViews.get(index);
        int[] iArr = new int[2];
        imageView.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        this.binding.starRatingRoot.getLocationInWindow(iArr2);
        final int width = (iArr[0] - iArr2[0]) + (imageView.getWidth() / 2);
        final int height = (iArr[1] - iArr2[1]) + (imageView.getHeight() / 2);
        this.binding.lottieStar.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.q2
            @Override // java.lang.Runnable
            public final void run() {
                StarRatingView.e(this.a, width, height);
            }
        });
    }

    /* JADX INFO: renamed from: getCurStarNumber, reason: from getter */
    public final int getMCurStarNumber() {
        return this.mCurStarNumber;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnRatingChanged() {
        return this.onRatingChanged;
    }

    public final int getRating() {
        return this.rating;
    }

    public final void setOnRatingChanged(@Nullable Function1<? super Integer, Unit> function1) {
        this.onRatingChanged = function1;
    }

    public /* synthetic */ StarRatingView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StarRatingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewStarRatingBinding viewStarRatingBindingInflate = ViewStarRatingBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewStarRatingBindingInflate, "inflate(...)");
        this.binding = viewStarRatingBindingInflate;
        List<ImageView> listListOf = CollectionsKt.listOf(new AppCompatImageView[]{viewStarRatingBindingInflate.star1, viewStarRatingBindingInflate.star2, viewStarRatingBindingInflate.star3, viewStarRatingBindingInflate.star4, viewStarRatingBindingInflate.star5});
        this.starViews = listListOf;
        int size = listListOf.size();
        for (final int i = 0; i < size; i++) {
            this.starViews.get(i).setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.p2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StarRatingView.c(i, this, view);
                }
            });
        }
        setRating(0);
    }
}
