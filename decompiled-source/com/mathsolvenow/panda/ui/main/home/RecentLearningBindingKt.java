package com.mathsolvenow.panda.ui.main.home;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ItemNewHomeRecentBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecentLearningBinding.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\u0010\u0005\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0000¨\u0006\n"}, d2 = {"bindRecentProgress", "", "Lcom/mathsolvenow/panda/databinding/ItemNewHomeRecentBinding;", "percent", "", "(Lcom/mathsolvenow/panda/databinding/ItemNewHomeRecentBinding;Ljava/lang/Integer;)V", "bindRecentIcon", "record", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "sizeDp", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecentLearningBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentLearningBinding.kt\ncom/mathsolvenow/panda/ui/main/home/RecentLearningBindingKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,42:1\n256#2,2:43\n310#2:45\n326#2,4:46\n311#2:50\n310#2:51\n326#2,4:52\n311#2:56\n*S KotlinDebug\n*F\n+ 1 RecentLearningBinding.kt\ncom/mathsolvenow/panda/ui/main/home/RecentLearningBindingKt\n*L\n13#1:43,2\n16#1:45\n16#1:46,4\n16#1:50\n37#1:51\n37#1:52,4\n37#1:56\n*E\n"})
public final class RecentLearningBindingKt {

    /* JADX INFO: compiled from: RecentLearningBinding.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecentLearning.Kind.values().length];
            try {
                iArr[RecentLearning.Kind.EXAM_PREP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecentLearning.Kind.LECTURE_NOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecentLearning.Kind.QUIZ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecentLearning.Kind.STUDY_SET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void bindRecentIcon(@NotNull ItemNewHomeRecentBinding itemNewHomeRecentBinding, @NotNull RecentLearning recentLearning, int i) throws NoWhenBranchMatchedException {
        int iResource;
        int i2;
        ColorStateList colorStateListValueOf;
        int i3;
        Intrinsics.checkNotNullParameter(itemNewHomeRecentBinding, "<this>");
        Intrinsics.checkNotNullParameter(recentLearning, "record");
        int color = 0;
        boolean z = recentLearning.getKind() == RecentLearning.Kind.LECTURE_NOTES;
        boolean z2 = recentLearning.getKind() == RecentLearning.Kind.EXAM_PREP;
        Context context = itemNewHomeRecentBinding.getRoot().getContext();
        boolean z3 = z2 && recentLearning.getPublicExam();
        ShapeDrawableBuilder shapeDrawableBuilder = itemNewHomeRecentBinding.iconBackground.getShapeDrawableBuilder();
        if (!z3) {
            if (z) {
                i3 = R.color.new_home_green;
            } else {
                i3 = z2 ? R.color.new_home_yellow : R.color.new_home_blue;
            }
            color = ContextCompat.getColor(context, i3);
        }
        shapeDrawableBuilder.setSolidColor(color).intoBackground();
        AppCompatImageView appCompatImageView = itemNewHomeRecentBinding.thumbnail;
        if (z3) {
            iResource = RecentLearningIllustration.INSTANCE.resource(recentLearning.getExamCode(), recentLearning.getTitle());
        } else {
            int i4 = WhenMappings.$EnumSwitchMapping$0[recentLearning.getKind().ordinal()];
            if (i4 == 1) {
                iResource = R.drawable.new_home_ep_glyph;
            } else if (i4 == 2) {
                iResource = R.drawable.new_home_tool_lecture_notes;
            } else if (i4 == 3) {
                iResource = R.drawable.new_home_tool_quiz;
            } else {
                if (i4 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                iResource = R.drawable.new_home_tool_study_guide;
            }
        }
        appCompatImageView.setImageResource(iResource);
        AppCompatImageView appCompatImageView2 = itemNewHomeRecentBinding.thumbnail;
        if (z3) {
            colorStateListValueOf = null;
        } else {
            if (z) {
                i2 = R.color.new_home_green_text;
            } else {
                i2 = z2 ? R.color.new_home_yellow_text : R.color.new_home_blue_text;
            }
            colorStateListValueOf = ColorStateList.valueOf(ContextCompat.getColor(context, i2));
        }
        appCompatImageView2.setImageTintList(colorStateListValueOf);
        AppCompatImageView appCompatImageView3 = itemNewHomeRecentBinding.thumbnail;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "thumbnail");
        ViewGroup.LayoutParams layoutParams = appCompatImageView3.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int i5 = (int) (i * context.getResources().getDisplayMetrics().density);
        layoutParams.width = i5;
        layoutParams.height = i5;
        appCompatImageView3.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void bindRecentIcon$default(ItemNewHomeRecentBinding itemNewHomeRecentBinding, RecentLearning recentLearning, int i, int i2, Object obj) throws NoWhenBranchMatchedException {
        if ((i2 & 2) != 0) {
            i = 24;
        }
        bindRecentIcon(itemNewHomeRecentBinding, recentLearning, i);
    }

    public static final void bindRecentProgress(@NotNull ItemNewHomeRecentBinding itemNewHomeRecentBinding, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(itemNewHomeRecentBinding, "<this>");
        ShapeFrameLayout shapeFrameLayout = itemNewHomeRecentBinding.progress;
        Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "progress");
        shapeFrameLayout.setVisibility(num != null ? 0 : 8);
        int iCoerceIn = num != null ? RangesKt.coerceIn(num.intValue(), 0, 100) : 0;
        ShapeView shapeView = itemNewHomeRecentBinding.progressFill;
        Intrinsics.checkNotNullExpressionValue(shapeView, "progressFill");
        ViewGroup.LayoutParams layoutParams = shapeView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = (int) (((32 * itemNewHomeRecentBinding.getRoot().getResources().getDisplayMetrics().density) * iCoerceIn) / 100);
        shapeView.setLayoutParams(layoutParams);
    }
}
