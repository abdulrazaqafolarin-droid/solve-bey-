package com.chad.library.adapter.base.dragswipe;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.share.internal.ShareConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DragSwipeExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aê\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00012:\b\u0006\u0010\u0002\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00032b\b\u0006\u0010\u000b\u001a\\\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\n0\f28\b\u0006\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003H\u0086\bø\u0001\u0000\u001aÎ\u0002\u0010\u0012\u001a\u00020\u0001*\u00020\u00012:\b\u0006\u0010\u0013\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n0\u00032w\b\u0006\u0010\u0015\u001aq\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n0\u00162M\b\u0006\u0010\u001e\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n0\u001f28\b\u0006\u0010!\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n0\u0003H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\""}, d2 = {"setItemDragListener", "Lcom/chad/library/adapter/base/dragswipe/QuickDragAndSwipe;", "onItemDragStart", "Lkotlin/Function2;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlin/ParameterName;", "name", "viewHolder", "", "pos", "", "onItemDragMoving", "Lkotlin/Function4;", ShareConstants.FEED_SOURCE_PARAM, "from", "target", "to", "onItemDragEnd", "setItemSwipeListener", "onItemSwipeStart", "bindingAdapterPosition", "onItemSwipeMoving", "Lkotlin/Function5;", "Landroid/graphics/Canvas;", "canvas", "", "dX", "dY", "", "isCurrentlyActive", "onItemSwiped", "Lkotlin/Function3;", "direction", "onItemSwipeEnd", "com.github.CymChad.brvah"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DragSwipeExtKt {
    @NotNull
    public static final QuickDragAndSwipe setItemDragListener(@NotNull QuickDragAndSwipe quickDragAndSwipe, @NotNull Function2<? super RecyclerView.ViewHolder, ? super Integer, Unit> function2, @NotNull Function4<? super RecyclerView.ViewHolder, ? super Integer, ? super RecyclerView.ViewHolder, ? super Integer, Unit> function4, @NotNull Function2<? super RecyclerView.ViewHolder, ? super Integer, Unit> function3) {
        Intrinsics.checkNotNullParameter(quickDragAndSwipe, "<this>");
        Intrinsics.checkNotNullParameter(function2, "onItemDragStart");
        Intrinsics.checkNotNullParameter(function4, "onItemDragMoving");
        Intrinsics.checkNotNullParameter(function3, "onItemDragEnd");
        quickDragAndSwipe.setItemDragListener(new DragSwipeExtKt$setItemDragListener$4$listener$1(function2, function4, function3));
        return quickDragAndSwipe;
    }

    public static /* synthetic */ QuickDragAndSwipe setItemDragListener$default(QuickDragAndSwipe quickDragAndSwipe, Function2 function2, Function4 function4, Function2 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            function2 = new Function2<RecyclerView.ViewHolder, Integer, Unit>() { // from class: com.chad.library.adapter.base.dragswipe.DragSwipeExtKt.setItemDragListener.1
                public final void invoke(@Nullable RecyclerView.ViewHolder viewHolder, int i2) {
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((RecyclerView.ViewHolder) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 2) != 0) {
            function4 = new Function4<RecyclerView.ViewHolder, Integer, RecyclerView.ViewHolder, Integer, Unit>() { // from class: com.chad.library.adapter.base.dragswipe.DragSwipeExtKt.setItemDragListener.2
                public final void invoke(@NotNull RecyclerView.ViewHolder viewHolder, int i2, @NotNull RecyclerView.ViewHolder viewHolder2, int i3) {
                    Intrinsics.checkNotNullParameter(viewHolder, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(viewHolder2, "<anonymous parameter 2>");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    invoke((RecyclerView.ViewHolder) obj2, ((Number) obj3).intValue(), (RecyclerView.ViewHolder) obj4, ((Number) obj5).intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            function3 = new Function2<RecyclerView.ViewHolder, Integer, Unit>() { // from class: com.chad.library.adapter.base.dragswipe.DragSwipeExtKt.setItemDragListener.3
                public final void invoke(@NotNull RecyclerView.ViewHolder viewHolder, int i2) {
                    Intrinsics.checkNotNullParameter(viewHolder, "<anonymous parameter 0>");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((RecyclerView.ViewHolder) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(quickDragAndSwipe, "<this>");
        Intrinsics.checkNotNullParameter(function2, "onItemDragStart");
        Intrinsics.checkNotNullParameter(function4, "onItemDragMoving");
        Intrinsics.checkNotNullParameter(function3, "onItemDragEnd");
        quickDragAndSwipe.setItemDragListener(new DragSwipeExtKt$setItemDragListener$4$listener$1(function2, function4, function3));
        return quickDragAndSwipe;
    }

    @NotNull
    public static final QuickDragAndSwipe setItemSwipeListener(@NotNull QuickDragAndSwipe quickDragAndSwipe, @NotNull Function2<? super RecyclerView.ViewHolder, ? super Integer, Unit> function2, @NotNull Function5<? super Canvas, ? super RecyclerView.ViewHolder, ? super Float, ? super Float, ? super Boolean, Unit> function5, @NotNull Function3<? super RecyclerView.ViewHolder, ? super Integer, ? super Integer, Unit> function3, @NotNull Function2<? super RecyclerView.ViewHolder, ? super Integer, Unit> function4) {
        Intrinsics.checkNotNullParameter(quickDragAndSwipe, "<this>");
        Intrinsics.checkNotNullParameter(function2, "onItemSwipeStart");
        Intrinsics.checkNotNullParameter(function5, "onItemSwipeMoving");
        Intrinsics.checkNotNullParameter(function3, "onItemSwiped");
        Intrinsics.checkNotNullParameter(function4, "onItemSwipeEnd");
        quickDragAndSwipe.setItemSwipeListener(new DragSwipeExtKt$setItemSwipeListener$5$listener$1(function2, function5, function3, function4));
        return quickDragAndSwipe;
    }

    public static /* synthetic */ QuickDragAndSwipe setItemSwipeListener$default(QuickDragAndSwipe quickDragAndSwipe, Function2 function2, Function5 function5, Function3 function3, Function2 function4, int i, Object obj) {
        if ((i & 1) != 0) {
            function2 = new Function2<RecyclerView.ViewHolder, Integer, Unit>() { // from class: com.chad.library.adapter.base.dragswipe.DragSwipeExtKt.setItemSwipeListener.1
                public final void invoke(@Nullable RecyclerView.ViewHolder viewHolder, int i2) {
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((RecyclerView.ViewHolder) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 2) != 0) {
            function5 = new Function5<Canvas, RecyclerView.ViewHolder, Float, Float, Boolean, Unit>() { // from class: com.chad.library.adapter.base.dragswipe.DragSwipeExtKt.setItemSwipeListener.2
                public final void invoke(@NotNull Canvas canvas, @NotNull RecyclerView.ViewHolder viewHolder, float f, float f2, boolean z2) {
                    Intrinsics.checkNotNullParameter(canvas, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(viewHolder, "<anonymous parameter 1>");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    invoke((Canvas) obj2, (RecyclerView.ViewHolder) obj3, ((Number) obj4).floatValue(), ((Number) obj5).floatValue(), ((Boolean) obj6).booleanValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            function3 = new Function3<RecyclerView.ViewHolder, Integer, Integer, Unit>() { // from class: com.chad.library.adapter.base.dragswipe.DragSwipeExtKt.setItemSwipeListener.3
                public final void invoke(@NotNull RecyclerView.ViewHolder viewHolder, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(viewHolder, "<anonymous parameter 0>");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    invoke((RecyclerView.ViewHolder) obj2, ((Number) obj3).intValue(), ((Number) obj4).intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 8) != 0) {
            function4 = new Function2<RecyclerView.ViewHolder, Integer, Unit>() { // from class: com.chad.library.adapter.base.dragswipe.DragSwipeExtKt.setItemSwipeListener.4
                public final void invoke(@NotNull RecyclerView.ViewHolder viewHolder, int i2) {
                    Intrinsics.checkNotNullParameter(viewHolder, "<anonymous parameter 0>");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((RecyclerView.ViewHolder) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(quickDragAndSwipe, "<this>");
        Intrinsics.checkNotNullParameter(function2, "onItemSwipeStart");
        Intrinsics.checkNotNullParameter(function5, "onItemSwipeMoving");
        Intrinsics.checkNotNullParameter(function3, "onItemSwiped");
        Intrinsics.checkNotNullParameter(function4, "onItemSwipeEnd");
        quickDragAndSwipe.setItemSwipeListener(new DragSwipeExtKt$setItemSwipeListener$5$listener$1(function2, function5, function3, function4));
        return quickDragAndSwipe;
    }
}
