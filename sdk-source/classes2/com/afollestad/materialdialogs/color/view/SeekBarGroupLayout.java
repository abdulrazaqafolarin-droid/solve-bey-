package com.afollestad.materialdialogs.color.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.api.InAppSlotParams;
import com.afollestad.materialdialogs.color.R;
import com.afollestad.materialdialogs.utils.MDUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SeekBarGroupLayout.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u0017*\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010#¨\u0006%"}, d2 = {"Lcom/afollestad/materialdialogs/color/view/SeekBarGroupLayout;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onFinishInflate", "()V", "Landroid/view/MotionEvent;", InAppSlotParams.SLOT_KEY.EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/widget/SeekBar;", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/MotionEvent;)Landroid/widget/SeekBar;", "Landroid/view/View;", "", "d", "(Landroid/view/View;)F", "", "b", "(Landroid/widget/SeekBar;)Ljava/lang/String;", "message", "c", "(Ljava/lang/String;)V", "", "I", "tolerance", "", "Ljava/util/List;", "seekBars", "Landroid/widget/SeekBar;", "grabbedBar", TtmlNode.ATTR_TTS_COLOR}, k = 1, mv = {1, 4, 0})
public final class SeekBarGroupLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int tolerance;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List<? extends SeekBar> seekBars;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public SeekBar grabbedBar;

    public /* synthetic */ SeekBarGroupLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public final SeekBar a(MotionEvent event) {
        float y = event.getY();
        SeekBar seekBar = null;
        int i2 = -1;
        for (SeekBar seekBar2 : this.seekBars) {
            int iAbs = (int) Math.abs(y - d(seekBar2));
            c("Diff from " + b(seekBar2) + " = " + iAbs + ", tolerance = " + this.tolerance);
            if (iAbs <= this.tolerance && (i2 == -1 || iAbs < i2)) {
                c("New closest: " + b(seekBar2));
                seekBar = seekBar2;
                i2 = iAbs;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Final closest: ");
        sb.append(seekBar != null ? b(seekBar) : null);
        c(sb.toString());
        return seekBar;
    }

    public final String b(@Nullable SeekBar seekBar) {
        if (seekBar == null) {
            return "";
        }
        String resourceEntryName = seekBar.getResources().getResourceEntryName(seekBar.getId());
        Intrinsics.checkExpressionValueIsNotNull(resourceEntryName, "this.resources.getResourceEntryName(this.id)");
        return resourceEntryName;
    }

    public final float d(@NotNull View view) {
        return view.getY() + (view.getMeasuredHeight() / 2.0f);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (!(childAt instanceof SeekBar)) {
                childAt = null;
            }
            SeekBar seekBar = (SeekBar) childAt;
            if (seekBar != null) {
                arrayList.add(seekBar);
            }
        }
        this.seekBars = arrayList;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        SeekBar seekBar;
        Intrinsics.checkParameterIsNotNull(event, InAppSlotParams.SLOT_KEY.EVENT);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            SeekBar seekBarA = a(event);
            if (seekBarA != null) {
                c("Grabbed: " + b(seekBarA));
                this.grabbedBar = seekBarA;
                seekBarA.dispatchTouchEvent(event);
                return true;
            }
        } else if (actionMasked != 1) {
            if (actionMasked == 2 && (seekBar = this.grabbedBar) != null) {
                if (seekBar == null) {
                    Intrinsics.throwNpe();
                }
                seekBar.dispatchTouchEvent(event);
                return true;
            }
        } else if (this.grabbedBar != null) {
            c("Released: " + b(this.grabbedBar));
            SeekBar seekBar2 = this.grabbedBar;
            if (seekBar2 == null) {
                Intrinsics.throwNpe();
            }
            seekBar2.dispatchTouchEvent(event);
            this.grabbedBar = null;
            return true;
        }
        return super.onTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBarGroupLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.tolerance = MDUtil.INSTANCE.dimenPx(this, R.dimen.seekbar_grouplayout_tolerance);
        this.seekBars = CollectionsKt.emptyList();
    }

    public final void c(String message) {
    }
}
