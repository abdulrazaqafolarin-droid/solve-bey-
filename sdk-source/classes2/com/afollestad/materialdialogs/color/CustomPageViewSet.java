package com.afollestad.materialdialogs.color;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.color.view.ObservableSeekBar;
import com.afollestad.materialdialogs.color.view.PreviewFrameView;
import com.afollestad.materialdialogs.utils.MDUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CustomPageViewSet.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\fR\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010&\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0017\u0010)\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u001dR\u0017\u0010,\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"R\u0017\u0010/\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b-\u0010\u001b\u001a\u0004\b.\u0010\u001dR\u0017\u00102\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b0\u0010\u001b\u001a\u0004\b1\u0010\u001dR\u0017\u00105\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b3\u0010 \u001a\u0004\b4\u0010\"R\u0017\u00108\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b6\u0010\u001b\u001a\u0004\b7\u0010\u001dR\u0017\u0010;\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b9\u0010\u001b\u001a\u0004\b:\u0010\u001dR\u0017\u0010>\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b<\u0010 \u001a\u0004\b=\u0010\"R\u0017\u0010A\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b?\u0010\u001b\u001a\u0004\b@\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006\t"}, d2 = {"Lcom/afollestad/materialdialogs/color/CustomPageViewSet;", "", "Lcom/afollestad/materialdialogs/MaterialDialog;", "dialog", "<init>", "(Lcom/afollestad/materialdialogs/MaterialDialog;)V", "tint", "()Lcom/afollestad/materialdialogs/color/CustomPageViewSet;", "", TtmlNode.ATTR_TTS_COLOR, "", "setColorArgb", "(I)V", "alpha", "setColorAlpha", "red", "c", "green", "b", "blue", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "Lcom/afollestad/materialdialogs/color/view/PreviewFrameView;", "Lcom/afollestad/materialdialogs/color/view/PreviewFrameView;", "getPreviewFrame", "()Lcom/afollestad/materialdialogs/color/view/PreviewFrameView;", "previewFrame", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "getAlphaLabel", "()Landroid/widget/TextView;", "alphaLabel", "Lcom/afollestad/materialdialogs/color/view/ObservableSeekBar;", "Lcom/afollestad/materialdialogs/color/view/ObservableSeekBar;", "getAlphaSeeker", "()Lcom/afollestad/materialdialogs/color/view/ObservableSeekBar;", "alphaSeeker", "d", "getAlphaValue", "alphaValue", "e", "getRedLabel", "redLabel", "f", "getRedSeeker", "redSeeker", "g", "getRedValue", "redValue", CmcdData.Factory.STREAMING_FORMAT_HLS, "getGreenLabel", "greenLabel", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "getGreenSeeker", "greenSeeker", "j", "getGreenValue", "greenValue", "k", "getBlueLabel", "blueLabel", CmcdData.Factory.STREAM_TYPE_LIVE, "getBlueSeeker", "blueSeeker", "m", "getBlueValue", "blueValue", "n", "Lcom/afollestad/materialdialogs/MaterialDialog;"}, k = 1, mv = {1, 4, 0})
public final class CustomPageViewSet {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final PreviewFrameView previewFrame;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextView alphaLabel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ObservableSeekBar alphaSeeker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TextView alphaValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextView redLabel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ObservableSeekBar redSeeker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final TextView redValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final TextView greenLabel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ObservableSeekBar greenSeeker;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final TextView greenValue;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final TextView blueLabel;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final ObservableSeekBar blueSeeker;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final TextView blueValue;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final MaterialDialog dialog;

    public CustomPageViewSet(@NotNull MaterialDialog materialDialog) {
        Intrinsics.checkParameterIsNotNull(materialDialog, "dialog");
        this.dialog = materialDialog;
        View viewA = CustomPageViewSetKt.a(materialDialog);
        if (viewA == null) {
            throw new IllegalArgumentException("Page custom view is null");
        }
        View viewFindViewById = viewA.findViewById(R.id.preview_frame);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "customPage.findViewById(R.id.preview_frame)");
        this.previewFrame = (PreviewFrameView) viewFindViewById;
        View viewFindViewById2 = viewA.findViewById(R.id.alpha_label);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "customPage.findViewById(R.id.alpha_label)");
        this.alphaLabel = (TextView) viewFindViewById2;
        Object objFindViewById = viewA.findViewById(R.id.alpha_seeker);
        Intrinsics.checkExpressionValueIsNotNull(objFindViewById, "customPage.findViewById(R.id.alpha_seeker)");
        this.alphaSeeker = (ObservableSeekBar) objFindViewById;
        View viewFindViewById3 = viewA.findViewById(R.id.alpha_value);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "customPage.findViewById(R.id.alpha_value)");
        this.alphaValue = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewA.findViewById(R.id.red_label);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "customPage.findViewById(R.id.red_label)");
        this.redLabel = (TextView) viewFindViewById4;
        Object objFindViewById2 = viewA.findViewById(R.id.red_seeker);
        Intrinsics.checkExpressionValueIsNotNull(objFindViewById2, "customPage.findViewById(R.id.red_seeker)");
        this.redSeeker = (ObservableSeekBar) objFindViewById2;
        View viewFindViewById5 = viewA.findViewById(R.id.red_value);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "customPage.findViewById(R.id.red_value)");
        this.redValue = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewA.findViewById(R.id.green_label);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "customPage.findViewById(R.id.green_label)");
        this.greenLabel = (TextView) viewFindViewById6;
        Object objFindViewById3 = viewA.findViewById(R.id.green_seeker);
        Intrinsics.checkExpressionValueIsNotNull(objFindViewById3, "customPage.findViewById(R.id.green_seeker)");
        this.greenSeeker = (ObservableSeekBar) objFindViewById3;
        View viewFindViewById7 = viewA.findViewById(R.id.green_value);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById7, "customPage.findViewById(R.id.green_value)");
        this.greenValue = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewA.findViewById(R.id.blue_label);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById8, "customPage.findViewById(R.id.blue_label)");
        this.blueLabel = (TextView) viewFindViewById8;
        Object objFindViewById4 = viewA.findViewById(R.id.blue_seeker);
        Intrinsics.checkExpressionValueIsNotNull(objFindViewById4, "customPage.findViewById(R.id.blue_seeker)");
        this.blueSeeker = (ObservableSeekBar) objFindViewById4;
        View viewFindViewById9 = viewA.findViewById(R.id.blue_value);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById9, "customPage.findViewById(R.id.blue_value)");
        this.blueValue = (TextView) viewFindViewById9;
    }

    public final void a(int blue) {
        ObservableSeekBar.updateProgress$default(this.blueSeeker, blue, false, 2, null);
        this.blueValue.setText(String.valueOf(blue));
    }

    public final void b(int green) {
        ObservableSeekBar.updateProgress$default(this.greenSeeker, green, false, 2, null);
        this.greenValue.setText(String.valueOf(green));
    }

    public final void c(int red) {
        ObservableSeekBar.updateProgress$default(this.redSeeker, red, false, 2, null);
        this.redValue.setText(String.valueOf(red));
    }

    @NotNull
    public final TextView getAlphaLabel() {
        return this.alphaLabel;
    }

    @NotNull
    public final ObservableSeekBar getAlphaSeeker() {
        return this.alphaSeeker;
    }

    @NotNull
    public final TextView getAlphaValue() {
        return this.alphaValue;
    }

    @NotNull
    public final TextView getBlueLabel() {
        return this.blueLabel;
    }

    @NotNull
    public final ObservableSeekBar getBlueSeeker() {
        return this.blueSeeker;
    }

    @NotNull
    public final TextView getBlueValue() {
        return this.blueValue;
    }

    @NotNull
    public final TextView getGreenLabel() {
        return this.greenLabel;
    }

    @NotNull
    public final ObservableSeekBar getGreenSeeker() {
        return this.greenSeeker;
    }

    @NotNull
    public final TextView getGreenValue() {
        return this.greenValue;
    }

    @NotNull
    public final PreviewFrameView getPreviewFrame() {
        return this.previewFrame;
    }

    @NotNull
    public final TextView getRedLabel() {
        return this.redLabel;
    }

    @NotNull
    public final ObservableSeekBar getRedSeeker() {
        return this.redSeeker;
    }

    @NotNull
    public final TextView getRedValue() {
        return this.redValue;
    }

    public final void setColorAlpha(int alpha) {
        ObservableSeekBar.updateProgress$default(this.alphaSeeker, alpha, false, 2, null);
        this.alphaValue.setText(String.valueOf(alpha));
    }

    public final void setColorArgb(int color) {
        setColorAlpha(Color.alpha(color));
        c(Color.red(color));
        a(Color.blue(color));
        b(Color.green(color));
        this.previewFrame.setColor(color);
    }

    @NotNull
    public final CustomPageViewSet tint() {
        CustomPageViewSetKt.b(this.alphaSeeker, MDUtil.resolveColor$default(MDUtil.INSTANCE, this.dialog.getWindowContext(), null, Integer.valueOf(android.R.attr.textColorSecondary), null, 10, null));
        CustomPageViewSetKt.b(this.redSeeker, -65536);
        CustomPageViewSetKt.b(this.greenSeeker, -16711936);
        CustomPageViewSetKt.b(this.blueSeeker, -16776961);
        return this;
    }
}
