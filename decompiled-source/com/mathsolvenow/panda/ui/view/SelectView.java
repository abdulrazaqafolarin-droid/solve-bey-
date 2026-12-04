package com.mathsolvenow.panda.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SelectView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0014\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Å\u00012\u00020\u0001:\u0006Å\u0001Æ\u0001Ç\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J7\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0014H\u0002¢\u0006\u0004\b,\u0010+J7\u00100\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\u0006\u0010-\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u001dH\u0002¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\u0006\u0010-\u001a\u00020\u0014H\u0002¢\u0006\u0004\b2\u0010+J\u001f\u00103\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\u0006\u0010-\u001a\u00020\u0014H\u0002¢\u0006\u0004\b3\u0010+J\u0015\u00106\u001a\u00020\n2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u001d¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u001d¢\u0006\u0004\bC\u0010AJ\u0015\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0014¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020\n2\b\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0004\bI\u0010JJ7\u0010L\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\n¢\u0006\u0004\bN\u0010\fJ\u0017\u0010O\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\bO\u0010\u0012J\u0017\u0010R\u001a\u00020\u001d2\u0006\u0010Q\u001a\u00020PH\u0017¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020'¢\u0006\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010YR\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010YR\u0016\u0010\\\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010YR\u0016\u0010^\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010]R\u0016\u0010_\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010aR\u0014\u0010c\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010YR\u0014\u0010d\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010YR\u0014\u0010e\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010YR\u0014\u0010f\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010]R\u0014\u0010h\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010]R\u001b\u0010l\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010i\u001a\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010YR\u0014\u0010n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010YR\u0014\u0010o\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010YR\u0014\u0010q\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010YR\u0016\u0010s\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010YR\u0016\u0010u\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010YR\u0016\u0010x\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010z\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010]R\u0014\u0010~\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0015\u0010\u0080\u0001\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010]R\u0015\u0010\u0081\u0001\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010]R\u0015\u0010\u0082\u0001\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010}R\u0016\u0010\u0084\u0001\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010}R\u0016\u0010\u0086\u0001\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010}R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u008c\u0001\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008e\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010]R\u0018\u0010\u0090\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010]R\u0017\u0010\u0091\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010wR\u0018\u0010\u0093\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010wR\u0016\u0010\u0095\u0001\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010]R\u0015\u0010\u0096\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010YR\u0016\u0010\u0098\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010YR\u0016\u0010\u009a\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010YR\u0018\u0010\u009c\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010wR\u0018\u0010\u009e\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010wR\u001a\u0010¡\u0001\u001a\u00030\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u0097\u0001R\u0018\u0010£\u0001\u001a\u00030\u009f\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b¢\u0001\u0010\u0097\u0001R\u0018\u0010¥\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¤\u0001\u0010]R\u0018\u0010§\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¦\u0001\u0010]R\u0016\u0010©\u0001\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0007\n\u0005\b¨\u0001\u0010]R\u0016\u0010«\u0001\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0007\n\u0005\bª\u0001\u0010]R\u0016\u0010\u00ad\u0001\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0007\n\u0005\b¬\u0001\u0010]R\u0018\u0010¯\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b®\u0001\u0010wR\u0018\u0010±\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b°\u0001\u0010wR\u001b\u0010´\u0001\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0016\u0010¶\u0001\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bµ\u0001\u0010}R\u0018\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0018\u0010º\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¹\u0001\u0010]R\u0016\u0010¼\u0001\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0007\n\u0005\b»\u0001\u0010YR\u0018\u0010À\u0001\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0018\u0010Ä\u0001\u001a\u00030Á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001¨\u0006È\u0001"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/SelectView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", TtmlNode.TAG_P, "()V", "m", "o", "Landroid/graphics/Canvas;", "canvas", "g", "(Landroid/graphics/Canvas;)V", "f", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "e", "(Landroid/graphics/Canvas;FFFF)V", "x", "y", "", "isHorizontal", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Canvas;FFZ)V", "touchX", "touchY", "h", "(FF)I", "n", "(FF)V", "Landroid/graphics/RectF;", "updatedRect", "deltaY", CampaignEx.JSON_KEY_AD_K, "(Landroid/graphics/RectF;F)V", "i", "deltaX", "isRight", "isBottom", "j", "(Landroid/graphics/RectF;FFZZ)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "", MimeTypes.BASE_TYPE_TEXT, "setText", "(Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/ui/view/SelectView$OnSelectClickListener;", "listener", "setOnSelectClickListener", "(Lcom/mathsolvenow/panda/ui/view/SelectView$OnSelectClickListener;)V", "Lcom/mathsolvenow/panda/ui/view/SelectView$OnModeSwitchListener;", "setOnModeSwitchListener", "(Lcom/mathsolvenow/panda/ui/view/SelectView$OnModeSwitchListener;)V", "enabled", "setGestureEnabled", "(Z)V", "show", "setCornerAndEdgeLinesVisible", "ratio", "setVerticalPositionRatio", "(F)V", "Landroid/view/ScaleGestureDetector;", "detector", "setCameraScaleGestureDetector", "(Landroid/view/ScaleGestureDetector;)V", "changed", "onLayout", "(ZIIII)V", "resetToOriginalSize", "onDraw", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "getSelectedRect", "()Landroid/graphics/RectF;", "a", "Landroid/graphics/RectF;", "cropViewRect", "I", "thisWidth", "thisHeight", "currentTouchIndex", "F", "previousTouchX", "previousTouchY", "", "[F", "cropGridCorners", "minWidth", "minHeight", "screenMargin", "topMargin", "l", "bottomMargin", "Lkotlin/Lazy;", "getMaxWidth", "()I", "maxWidth", "touchPointThreshold", "centerLineWidth", "cornerLineLength", CampaignEx.JSON_KEY_AD_Q, "cornerRadius", CampaignEx.JSON_KEY_AD_R, "originalWidth", "s", "originalHeight", "t", "Z", "isOriginalSizeSet", "u", "verticalPositionRatio", "Landroid/graphics/Paint;", "v", "Landroid/graphics/Paint;", "dimPaint", "w", "rectStrokeWidth", "paintStrokeWidth", "clearPaint", "z", "borderPaint", "A", "cornerPaint", "B", "Lcom/mathsolvenow/panda/ui/view/SelectView$OnSelectClickListener;", "onSelectClickListener", "C", "Lcom/mathsolvenow/panda/ui/view/SelectView$OnModeSwitchListener;", "onModeSwitchListener", "D", "swipeStartX", "E", "swipeStartY", "swipeConsumed", "G", "isInCropRect", "H", "swipeThreshold", "swipeTopGuard", "J", "swipeBottomGuard", "K", "cropRectPadding", "L", "isMultiPointerActive", "M", "isClick", "", "N", "downTime", "O", "CLICK_THRESHOLD", "P", "startX", "Q", "startY", "R", "CLICK_DISTANCE_THRESHOLD", "S", "SWIPE_THRESHOLD", "T", "SWIPE_DIRECTION_THRESHOLD", "U", "isGestureEnabled", "V", "showCornerAndEdgeLines", "W", "Landroid/view/ScaleGestureDetector;", "cameraScaleGestureDetector", "a0", "textPaint", "b0", "Ljava/lang/String;", "c0", "textY", "d0", "textPadding", "Landroid/graphics/Rect;", "e0", "Landroid/graphics/Rect;", "textBounds", "Landroid/graphics/Path;", "f0", "Landroid/graphics/Path;", "cornerPath", "Companion", "OnSelectClickListener", "OnModeSwitchListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectView.kt\ncom/mathsolvenow/panda/ui/view/SelectView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1168:1\n470#2:1169\n2423#3,14:1170\n2423#3,14:1184\n*S KotlinDebug\n*F\n+ 1 SelectView.kt\ncom/mathsolvenow/panda/ui/view/SelectView\n*L\n104#1:1169\n830#1:1170,14\n860#1:1184,14\n*E\n"})
public final class SelectView extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Paint cornerPaint;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @Nullable
    public OnSelectClickListener onSelectClickListener;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @Nullable
    public OnModeSwitchListener onModeSwitchListener;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public float swipeStartX;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public float swipeStartY;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public boolean swipeConsumed;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public boolean isInCropRect;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final float swipeThreshold;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final int swipeTopGuard;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final int swipeBottomGuard;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final int cropRectPadding;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public boolean isMultiPointerActive;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public boolean isClick;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public long downTime;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final long CLICK_THRESHOLD;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public float startX;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public float startY;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final float CLICK_DISTANCE_THRESHOLD;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final float SWIPE_THRESHOLD;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final float SWIPE_DIRECTION_THRESHOLD;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public boolean isGestureEnabled;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public boolean showCornerAndEdgeLines;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @Nullable
    public ScaleGestureDetector cameraScaleGestureDetector;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RectF cropViewRect;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    @NotNull
    public final Paint textPaint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int thisWidth;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    @NotNull
    public String text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int thisHeight;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public float textY;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int currentTouchIndex;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public final int textPadding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public float previousTouchX;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public final Rect textBounds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public float previousTouchY;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    @NotNull
    public final Path cornerPath;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public float[] cropGridCorners;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int minWidth;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int minHeight;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int screenMargin;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final float topMargin;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final float bottomMargin;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy maxWidth;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int touchPointThreshold;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final int centerLineWidth;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final int cornerLineLength;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final int cornerRadius;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public int originalWidth;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int originalHeight;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean isOriginalSizeSet;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public float verticalPositionRatio;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Paint dimPaint;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final float rectStrokeWidth;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final float paintStrokeWidth;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Paint clearPaint;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Paint borderPaint;

    /* JADX INFO: compiled from: SelectView.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/SelectView$OnModeSwitchListener;", "", "onModeSwitch", "", "toMultiple", "", "source", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnModeSwitchListener {
        void onModeSwitch(boolean toMultiple, @NotNull String source);
    }

    /* JADX INFO: compiled from: SelectView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/SelectView$OnSelectClickListener;", "", "onSelectClick", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnSelectClickListener {
        void onSelectClick();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getMaxWidth() {
        return ((Number) this.maxWidth.getValue()).intValue();
    }

    public static final int l(Context context, SelectView selectView) {
        return context.getResources().getDisplayMetrics().widthPixels - (selectView.screenMargin * 2);
    }

    public final void b(RectF updatedRect, float deltaX) {
        float f = updatedRect.left + deltaX;
        float f2 = updatedRect.right;
        float f3 = f2 - f;
        int i = this.minWidth;
        if (f3 < i) {
            updatedRect.left = f2 - i;
            return;
        }
        if (f2 - f > getMaxWidth()) {
            updatedRect.left = updatedRect.right - getMaxWidth();
            return;
        }
        int i2 = this.screenMargin;
        if (f < i2) {
            updatedRect.left = i2;
        } else {
            updatedRect.left = f;
        }
    }

    public final void c(RectF updatedRect, float deltaX) {
        float f = updatedRect.right + deltaX;
        float f2 = updatedRect.left;
        float f3 = f - f2;
        int i = this.minWidth;
        if (f3 < i) {
            updatedRect.right = f2 + i;
            return;
        }
        if (f - f2 > getMaxWidth()) {
            updatedRect.right = updatedRect.left + getMaxWidth();
        } else if (f > getWidth() - this.screenMargin) {
            updatedRect.right = getWidth() - this.screenMargin;
        } else {
            updatedRect.right = f;
        }
    }

    public final void d(Canvas canvas, float x, float y, boolean isHorizontal) {
        if (isHorizontal) {
            int i = this.centerLineWidth;
            canvas.drawLine(x - (i / 2), y, x + (i / 2), y, this.cornerPaint);
        } else {
            int i2 = this.centerLineWidth;
            canvas.drawLine(x, y - (i2 / 2), x, y + (i2 / 2), this.cornerPaint);
        }
    }

    public final void e(Canvas canvas, float left, float top, float right, float bottom) {
        this.cornerPath.reset();
        this.cornerPath.moveTo(this.cornerRadius + left, top);
        this.cornerPath.lineTo(this.cornerLineLength + left, top);
        this.cornerPath.moveTo(left, this.cornerRadius + top);
        this.cornerPath.lineTo(left, this.cornerLineLength + top);
        Path path = this.cornerPath;
        int i = this.cornerRadius;
        path.addArc(new RectF(left, top, (i * 2) + left, (i * 2) + top), 180.0f, 90.0f);
        this.cornerPath.moveTo(right - this.cornerRadius, top);
        this.cornerPath.lineTo(right - this.cornerLineLength, top);
        this.cornerPath.moveTo(right, this.cornerRadius + top);
        this.cornerPath.lineTo(right, this.cornerLineLength + top);
        Path path2 = this.cornerPath;
        int i2 = this.cornerRadius;
        path2.addArc(new RectF(right - (i2 * 2), top, right, (i2 * 2) + top), 270.0f, 90.0f);
        this.cornerPath.moveTo(right - this.cornerRadius, bottom);
        this.cornerPath.lineTo(right - this.cornerLineLength, bottom);
        this.cornerPath.moveTo(right, bottom - this.cornerRadius);
        this.cornerPath.lineTo(right, bottom - this.cornerLineLength);
        Path path3 = this.cornerPath;
        int i3 = this.cornerRadius;
        path3.addArc(new RectF(right - (i3 * 2), bottom - (i3 * 2), right, bottom), 0.0f, 90.0f);
        this.cornerPath.moveTo(this.cornerRadius + left, bottom);
        this.cornerPath.lineTo(this.cornerLineLength + left, bottom);
        this.cornerPath.moveTo(left, bottom - this.cornerRadius);
        this.cornerPath.lineTo(left, bottom - this.cornerLineLength);
        Path path4 = this.cornerPath;
        int i4 = this.cornerRadius;
        path4.addArc(new RectF(left, bottom - (i4 * 2), (i4 * 2) + left, bottom), 90.0f, 90.0f);
        canvas.drawPath(this.cornerPath, this.cornerPaint);
    }

    public final void f(Canvas canvas) {
        if (this.showCornerAndEdgeLines) {
            RectF rectF = this.cropViewRect;
            e(canvas, rectF.left, rectF.top, rectF.right, rectF.bottom);
            d(canvas, this.cropViewRect.centerX(), this.cropViewRect.top, true);
            RectF rectF2 = this.cropViewRect;
            d(canvas, rectF2.right, rectF2.centerY(), false);
            d(canvas, this.cropViewRect.centerX(), this.cropViewRect.bottom, true);
            RectF rectF3 = this.cropViewRect;
            d(canvas, rectF3.left, rectF3.centerY(), false);
        }
    }

    public final void g(Canvas canvas) {
        RectF rectF = this.cropViewRect;
        int i = this.cornerRadius;
        canvas.drawRoundRect(rectF, i, i, this.borderPaint);
        f(canvas);
    }

    @NotNull
    public final RectF getSelectedRect() {
        return new RectF(this.cropViewRect);
    }

    public final int h(float touchX, float touchY) {
        String str;
        int i;
        boolean z;
        int i2;
        Object next;
        Object next2;
        if (this.cropGridCorners == null) {
            o();
            LogUtils.INSTANCE.debugInfo("SelectView", "getCurrentTouchIndex - 初始化角点坐标");
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.touchPointThreshold, 150);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.touchPointThreshold, 300);
        boolean zContains = this.cropViewRect.contains(touchX, touchY);
        float[] fArr = this.cropGridCorners;
        if (fArr != null) {
            ArrayList arrayList = new ArrayList();
            float fHypot = (float) Math.hypot(touchX - fArr[0], touchY - fArr[1]);
            i = iCoerceAtLeast2;
            z = zContains;
            float fHypot2 = (float) Math.hypot(touchX - fArr[2], touchY - fArr[3]);
            float fHypot3 = (float) Math.hypot(touchX - fArr[4], touchY - fArr[5]);
            float fHypot4 = (float) Math.hypot(touchX - fArr[6], touchY - fArr[7]);
            arrayList.add(TuplesKt.to(0, Float.valueOf(fHypot)));
            arrayList.add(TuplesKt.to(1, Float.valueOf(fHypot2)));
            arrayList.add(TuplesKt.to(2, Float.valueOf(fHypot3)));
            arrayList.add(TuplesKt.to(3, Float.valueOf(fHypot4)));
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next2 = it.next();
                if (it.hasNext()) {
                    float fFloatValue = ((Number) ((Pair) next2).getSecond()).floatValue();
                    do {
                        Object next3 = it.next();
                        float fFloatValue2 = ((Number) ((Pair) next3).getSecond()).floatValue();
                        if (Float.compare(fFloatValue, fFloatValue2) > 0) {
                            next2 = next3;
                            fFloatValue = fFloatValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next2 = null;
            }
            Pair pair = (Pair) next2;
            if (pair != null) {
                i2 = iCoerceAtLeast;
                if (((Number) pair.getSecond()).floatValue() < i2) {
                    LogUtils.INSTANCE.debugInfo("SelectView", "触摸检测 - 最近角: " + pair.getFirst() + ", 距离: " + pair.getSecond());
                    return ((Number) pair.getFirst()).intValue();
                }
                str = "SelectView";
            } else {
                str = "SelectView";
                i2 = iCoerceAtLeast;
            }
        } else {
            str = "SelectView";
            i = iCoerceAtLeast2;
            z = zContains;
            i2 = iCoerceAtLeast;
        }
        ArrayList arrayList2 = new ArrayList();
        float fAbs = Math.abs(touchY - this.cropViewRect.top);
        float fAbs2 = Math.abs(touchX - this.cropViewRect.right);
        float fAbs3 = Math.abs(touchY - this.cropViewRect.bottom);
        float fAbs4 = Math.abs(touchX - this.cropViewRect.left);
        RectF rectF = this.cropViewRect;
        float f = i2;
        if (touchX > rectF.left + f && touchX < rectF.right - f) {
            arrayList2.add(TuplesKt.to(5, Float.valueOf(fAbs)));
            arrayList2.add(TuplesKt.to(7, Float.valueOf(fAbs3)));
        }
        RectF rectF2 = this.cropViewRect;
        if (touchY > rectF2.top + f && touchY < rectF2.bottom - f) {
            arrayList2.add(TuplesKt.to(6, Float.valueOf(fAbs2)));
            arrayList2.add(TuplesKt.to(8, Float.valueOf(fAbs4)));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                float fFloatValue3 = ((Number) ((Pair) next).getSecond()).floatValue();
                do {
                    Object next4 = it2.next();
                    float fFloatValue4 = ((Number) ((Pair) next4).getSecond()).floatValue();
                    if (Float.compare(fFloatValue3, fFloatValue4) > 0) {
                        next = next4;
                        fFloatValue3 = fFloatValue4;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Pair pair2 = (Pair) next;
        if (pair2 == null || ((Number) pair2.getSecond()).floatValue() >= i) {
            if (z) {
                LogUtils.INSTANCE.debugInfo(str, "触摸检测 - 内部区域");
                return 4;
            }
            LogUtils.INSTANCE.debugInfo(str, "触摸检测 - 无效区域");
            return -1;
        }
        LogUtils.INSTANCE.debugInfo(str, "触摸检测 - 最近边: " + pair2.getFirst() + ", 距离: " + pair2.getSecond());
        return ((Number) pair2.getFirst()).intValue();
    }

    public final void i(RectF updatedRect, float deltaY) {
        float f = updatedRect.bottom + deltaY;
        if (((int) (f - updatedRect.top)) >= this.minHeight) {
            if (f > getHeight() - this.bottomMargin) {
                updatedRect.bottom = getHeight() - this.bottomMargin;
                return;
            }
            float f2 = updatedRect.top;
            float f3 = updatedRect.bottom;
            float f4 = f2 - (f - f3);
            float f5 = this.topMargin;
            if (f4 >= f5) {
                updatedRect.bottom = f;
                updatedRect.top = f2 - (f - f3);
            } else {
                updatedRect.bottom = f;
                updatedRect.top = f5;
            }
        }
    }

    public final void j(RectF updatedRect, float deltaX, float deltaY, boolean isRight, boolean isBottom) {
        boolean z;
        boolean z2 = updatedRect.left <= ((float) this.screenMargin);
        boolean z3 = updatedRect.right >= ((float) (getWidth() - this.screenMargin));
        boolean z4 = updatedRect.top <= this.topMargin;
        boolean z5 = updatedRect.bottom >= ((float) getHeight()) - this.bottomMargin;
        float f = updatedRect.left;
        if (!isRight) {
            f += deltaX;
        }
        float f2 = updatedRect.right;
        if (isRight) {
            f2 += deltaX;
        }
        float f3 = updatedRect.top;
        if (!isBottom) {
            f3 += deltaY;
        }
        float f4 = updatedRect.bottom;
        if (isBottom) {
            f4 += deltaY;
        }
        boolean z6 = !(isRight && isBottom) ? !isRight || isBottom ? isRight || !isBottom ? deltaX <= 0.0f || deltaY <= 0.0f : deltaX <= 0.0f || deltaY >= 0.0f : deltaX >= 0.0f || deltaY <= 0.0f : deltaX >= 0.0f || deltaY >= 0.0f;
        boolean z7 = ((int) updatedRect.width()) <= this.minWidth;
        boolean z8 = ((int) updatedRect.height()) <= this.minHeight;
        if ((z6 && !z2 && !z3 && !z4 && !z5) || ((z6 && ((z2 && !z3 && !z4 && !z5) || ((z3 && !z2 && !z4 && !z5) || ((z4 && !z5 && !z2 && !z3) || (z5 && !z4 && !z2 && !z3))))) || (!z6 && !z2 && !z3 && !z4 && !z5))) {
            float fCenterX = updatedRect.centerX();
            float fCenterY = updatedRect.centerY();
            float fWidth = f2 - f;
            float fHeight = f4 - f3;
            int i = (int) fWidth;
            boolean z9 = this.minWidth <= i && i <= getMaxWidth();
            z = ((int) fHeight) >= this.minHeight;
            if ((z9 && z) || ((z9 && z8) || (z && z7))) {
                if (!z9) {
                    fWidth = updatedRect.width();
                }
                if (!z) {
                    fHeight = updatedRect.height();
                }
                float f5 = 2;
                float f6 = fWidth / f5;
                updatedRect.left = fCenterX - f6;
                updatedRect.right = fCenterX + f6;
                float f7 = fHeight / f5;
                updatedRect.top = fCenterY - f7;
                updatedRect.bottom = fCenterY + f7;
                LogUtils.INSTANCE.debugInfo("SelectView", "角点拖动 - 保持中心点不变，整体缩放");
                return;
            }
            return;
        }
        float f8 = f4 - f3;
        int i2 = (int) (f2 - f);
        boolean z10 = this.minWidth <= i2 && i2 <= getMaxWidth();
        boolean z11 = ((int) f8) >= this.minHeight;
        if ((z10 && z11) || ((z10 && z8) || (z11 && z7))) {
            boolean z12 = f >= ((float) this.screenMargin);
            int width = getWidth();
            int i3 = this.screenMargin;
            boolean z13 = f2 <= ((float) (width - i3));
            if (z12 && z13) {
                updatedRect.left = f;
                updatedRect.right = f2;
            } else if (!z12 && z13) {
                updatedRect.left = i3;
                updatedRect.right = updatedRect.right;
            } else if (z12 && !z13) {
                updatedRect.right = getWidth() - this.screenMargin;
                updatedRect.left = updatedRect.left;
            }
            boolean z14 = f3 >= this.topMargin;
            z = f4 <= ((float) getHeight()) - this.bottomMargin;
            if (z14 && z) {
                updatedRect.top = f3;
                updatedRect.bottom = f4;
            } else if (!z14 && z) {
                updatedRect.top = this.topMargin;
                updatedRect.bottom = updatedRect.bottom;
            } else if (z14 && !z) {
                updatedRect.bottom = getHeight() - this.bottomMargin;
                updatedRect.top = updatedRect.top;
            }
            LogUtils.INSTANCE.debugInfo("SelectView", "角点拖动 - 允许中心点移动");
        }
    }

    public final void k(RectF updatedRect, float deltaY) {
        float f = updatedRect.top;
        float f2 = deltaY + f;
        float f3 = updatedRect.bottom;
        if (((int) (f3 - f2)) >= this.minHeight) {
            float f4 = this.topMargin;
            if (f2 < f4) {
                updatedRect.top = f4;
                return;
            }
            if (f3 - (f2 - f) > getHeight() - this.bottomMargin) {
                updatedRect.top = f2;
                updatedRect.bottom = getHeight() - this.bottomMargin;
            } else {
                float f5 = f2 - updatedRect.top;
                updatedRect.top = f2;
                updatedRect.bottom -= f5;
            }
        }
    }

    public final void m() {
        int i = this.thisWidth;
        if (i <= 0 || this.thisHeight <= 0) {
            LogUtils.INSTANCE.debugInfo("SelectView", "setupCropBounds: View 尺寸无效，跳过计算 (thisWidth=" + i + ", thisHeight=" + this.thisHeight + ")");
            return;
        }
        int i2 = i - (this.screenMargin * 2);
        int dp = NumberExtKt.getDp(184);
        float f = this.thisHeight;
        float f2 = this.topMargin;
        float f3 = dp;
        float f4 = f2 + ((((f - f2) - this.bottomMargin) - f3) * this.verticalPositionRatio);
        RectF rectF = this.cropViewRect;
        int i3 = this.thisWidth;
        rectF.set((i3 - i2) / 2.0f, f4, (i3 + i2) / 2.0f, f3 + f4);
        if (!this.isOriginalSizeSet) {
            this.originalWidth = i2;
            this.originalHeight = dp;
            this.isOriginalSizeSet = true;
            LogUtils.INSTANCE.debugInfo("SelectView", "setupCropBounds: 记录原始尺寸 width=" + i2 + ", height=" + dp);
        }
        LogUtils.INSTANCE.debugInfo("SelectView", "setupCropBounds: 计算完成 rect=" + this.cropViewRect + ", ratio=" + this.verticalPositionRatio);
        o();
    }

    public final void n(float x, float y) {
        float f = x - this.previousTouchX;
        float f2 = y - this.previousTouchY;
        RectF rectF = new RectF(this.cropViewRect);
        switch (this.currentTouchIndex) {
            case 0:
                j(rectF, f, f2, false, false);
                break;
            case 1:
                j(rectF, f, f2, true, false);
                break;
            case 2:
                j(rectF, f, f2, true, true);
                break;
            case 3:
                j(rectF, f, f2, false, true);
                break;
            case 5:
                k(rectF, f2);
                break;
            case 6:
                c(rectF, f);
                break;
            case 7:
                i(rectF, f2);
                break;
            case 8:
                b(rectF, f);
                break;
        }
        int i = this.minWidth;
        int maxWidth = getMaxWidth();
        int iWidth = (int) rectF.width();
        if (i > iWidth || iWidth > maxWidth || ((int) rectF.height()) < this.minHeight) {
            return;
        }
        this.cropViewRect.set(rectF);
        o();
        invalidate();
    }

    public final void o() {
        if (this.cropGridCorners == null) {
            this.cropGridCorners = new float[8];
        }
        float[] fArr = this.cropGridCorners;
        if (fArr != null) {
            RectF rectF = this.cropViewRect;
            float f = rectF.left;
            fArr[0] = f;
            float f2 = rectF.top;
            fArr[1] = f2;
            float f3 = rectF.right;
            fArr[2] = f3;
            fArr[3] = f2;
            fArr[4] = f3;
            float f4 = rectF.bottom;
            fArr[5] = f4;
            fArr[6] = f;
            fArr[7] = f4;
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.dimPaint);
        RectF rectF = this.cropViewRect;
        int i = this.cornerRadius;
        canvas.drawRoundRect(rectF, i, i, this.clearPaint);
        g(canvas);
        canvas.restoreToCount(iSaveLayer);
        if (this.text.length() > 0) {
            if (this.textBounds.isEmpty()) {
                Paint paint = this.textPaint;
                String str = this.text;
                paint.getTextBounds(str, 0, str.length(), this.textBounds);
            }
            int iWidth = this.textBounds.width();
            int iHeight = this.textBounds.height();
            float fCenterX = this.cropViewRect.centerX();
            float f = iHeight;
            float fCoerceAtLeast = RangesKt.coerceAtLeast(f, this.cropViewRect.top - this.textPadding);
            float f2 = iWidth / 2;
            if (fCenterX - f2 < 20.0f) {
                fCenterX = f2 + 20.0f;
            } else if (fCenterX + f2 > getWidth() - 20.0f) {
                fCenterX = (getWidth() - 20.0f) - f2;
            }
            if (fCoerceAtLeast - f < 30.0f) {
                fCoerceAtLeast = f + 30.0f;
            } else if (fCoerceAtLeast > getHeight() - 30.0f) {
                fCoerceAtLeast = getHeight() - 30.0f;
            }
            canvas.drawText(this.text, fCenterX, fCoerceAtLeast, this.textPaint);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed) {
            this.thisWidth = ((right - left) - getPaddingLeft()) - getPaddingRight();
            this.thisHeight = ((bottom - top) - getPaddingTop()) - getPaddingBottom();
            m();
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4  */
    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        OnSelectClickListener onSelectClickListener;
        ScaleGestureDetector scaleGestureDetector;
        OnModeSwitchListener onModeSwitchListener;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnTouchEvent = false;
        if (this.onModeSwitchListener != null && event.getPointerCount() == 1 && !this.isMultiPointerActive) {
            if (event.getActionMasked() == 0 && this.isGestureEnabled) {
                float x = event.getX();
                float y = event.getY();
                RectF rectF = this.cropViewRect;
                float f = rectF.left;
                int i = this.cropRectPadding;
                this.isInCropRect = f - ((float) i) <= x && x <= rectF.right + ((float) i) && rectF.top - ((float) i) <= y && y <= rectF.bottom + ((float) i);
                if (h(x, y) != -1) {
                    this.isInCropRect = true;
                }
                if (!this.isInCropRect) {
                    this.swipeConsumed = false;
                    this.swipeStartX = x;
                    this.swipeStartY = y;
                }
            }
            if (!this.isInCropRect) {
                int actionMasked = event.getActionMasked();
                if (actionMasked == 0) {
                    this.swipeConsumed = false;
                    this.swipeStartX = event.getX();
                    this.swipeStartY = event.getY();
                    ScaleGestureDetector scaleGestureDetector2 = this.cameraScaleGestureDetector;
                    if (scaleGestureDetector2 != null) {
                        scaleGestureDetector2.onTouchEvent(event);
                    }
                    return true;
                }
                if (actionMasked == 1) {
                    scaleGestureDetector = this.cameraScaleGestureDetector;
                    if (scaleGestureDetector != null) {
                        scaleGestureDetector.onTouchEvent(event);
                    }
                    if (this.swipeConsumed) {
                        this.swipeConsumed = false;
                        this.isInCropRect = false;
                        return true;
                    }
                    this.isInCropRect = false;
                    this.swipeConsumed = false;
                } else {
                    if (actionMasked == 2) {
                        ScaleGestureDetector scaleGestureDetector3 = this.cameraScaleGestureDetector;
                        if (scaleGestureDetector3 != null) {
                            scaleGestureDetector3.onTouchEvent(event);
                        }
                        if (!this.isMultiPointerActive && !this.swipeConsumed) {
                            float y2 = event.getY();
                            float x2 = event.getX();
                            boolean z = y2 >= ((float) this.swipeTopGuard) && y2 <= ((float) (getHeight() - this.swipeBottomGuard));
                            float f2 = x2 - this.swipeStartX;
                            float f3 = y2 - this.swipeStartY;
                            float fAbs = Math.abs(f2);
                            float fAbs2 = Math.abs(f3);
                            if (fAbs > this.swipeThreshold && fAbs > fAbs2) {
                                zOnTouchEvent = true;
                            }
                            if (z && zOnTouchEvent) {
                                this.swipeConsumed = true;
                                if (f2 > 0.0f && (onModeSwitchListener = this.onModeSwitchListener) != null) {
                                    onModeSwitchListener.onModeSwitch(true, "swipe");
                                }
                            }
                        }
                        return true;
                    }
                    if (actionMasked == 3) {
                        scaleGestureDetector = this.cameraScaleGestureDetector;
                        if (scaleGestureDetector != null) {
                            scaleGestureDetector.onTouchEvent(event);
                        }
                        if (this.swipeConsumed) {
                            this.swipeConsumed = false;
                            this.isInCropRect = false;
                            return true;
                        }
                        this.isInCropRect = false;
                        this.swipeConsumed = false;
                    }
                }
            } else if (event.getActionMasked() == 1 || event.getActionMasked() == 3) {
                this.isInCropRect = false;
            } else {
                event.getActionMasked();
            }
        }
        if (!this.isGestureEnabled) {
            ScaleGestureDetector scaleGestureDetector4 = this.cameraScaleGestureDetector;
            if (scaleGestureDetector4 != null) {
                return scaleGestureDetector4.onTouchEvent(event);
            }
            return false;
        }
        int actionMasked2 = event.getActionMasked();
        if (actionMasked2 == 5) {
            LogUtils.INSTANCE.debugInfo("SelectView", "检测到第二个手指按下，取消当前操作，切换到缩放模式");
            this.isMultiPointerActive = true;
            this.currentTouchIndex = -1;
            this.previousTouchX = -1.0f;
            this.previousTouchY = -1.0f;
            this.isClick = false;
            this.swipeConsumed = false;
            this.swipeStartX = 0.0f;
            this.swipeStartY = 0.0f;
            this.isInCropRect = false;
            ScaleGestureDetector scaleGestureDetector5 = this.cameraScaleGestureDetector;
            if (scaleGestureDetector5 != null) {
                scaleGestureDetector5.onTouchEvent(event);
            }
            return true;
        }
        if (event.getPointerCount() > 1) {
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo("SelectView", "多指操作中，传递给相机缩放: " + event.getPointerCount());
            this.isMultiPointerActive = true;
            ScaleGestureDetector scaleGestureDetector6 = this.cameraScaleGestureDetector;
            zOnTouchEvent = scaleGestureDetector6 != null ? scaleGestureDetector6.onTouchEvent(event) : false;
            if (actionMasked2 == 6) {
                logUtils.debugInfo("SelectView", "多指操作中一个手指抬起，pointerCount: " + event.getPointerCount());
            }
            return zOnTouchEvent;
        }
        if ((actionMasked2 == 1 || actionMasked2 == 3) && this.isMultiPointerActive) {
            LogUtils.INSTANCE.debugInfo("SelectView", "多指操作完全结束，恢复单指模式");
            this.isMultiPointerActive = false;
            this.swipeConsumed = false;
            this.swipeStartX = 0.0f;
            this.swipeStartY = 0.0f;
            ScaleGestureDetector scaleGestureDetector7 = this.cameraScaleGestureDetector;
            if (scaleGestureDetector7 != null) {
                scaleGestureDetector7.onTouchEvent(event);
            }
            return true;
        }
        float x3 = event.getX();
        float y3 = event.getY();
        if (actionMasked2 == 0) {
            ScaleGestureDetector scaleGestureDetector8 = this.cameraScaleGestureDetector;
            if (scaleGestureDetector8 != null) {
                scaleGestureDetector8.onTouchEvent(event);
            }
            if (this.isMultiPointerActive) {
                return true;
            }
            int iH = h(x3, y3);
            this.currentTouchIndex = iH;
            if (iH != -1) {
                this.previousTouchX = x3;
                this.previousTouchY = y3;
                this.downTime = System.currentTimeMillis();
                this.startX = x3;
                this.startY = y3;
                this.isClick = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                return true;
            }
        } else if (actionMasked2 == 1) {
            ScaleGestureDetector scaleGestureDetector9 = this.cameraScaleGestureDetector;
            if (scaleGestureDetector9 != null) {
                scaleGestureDetector9.onTouchEvent(event);
            }
            if (this.isClick && System.currentTimeMillis() - this.downTime < this.CLICK_THRESHOLD && (onSelectClickListener = this.onSelectClickListener) != null) {
                onSelectClickListener.onSelectClick();
            }
            this.currentTouchIndex = -1;
            this.previousTouchX = -1.0f;
            this.previousTouchY = -1.0f;
            this.isClick = false;
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
        } else if (actionMasked2 != 2) {
            if (actionMasked2 == 3) {
                ScaleGestureDetector scaleGestureDetector10 = this.cameraScaleGestureDetector;
                if (scaleGestureDetector10 != null) {
                    scaleGestureDetector10.onTouchEvent(event);
                }
                this.currentTouchIndex = -1;
                this.previousTouchX = -1.0f;
                this.previousTouchY = -1.0f;
                this.isClick = false;
                ViewParent parent3 = getParent();
                if (parent3 != null) {
                    parent3.requestDisallowInterceptTouchEvent(false);
                }
            }
        } else {
            if (this.isMultiPointerActive) {
                ScaleGestureDetector scaleGestureDetector11 = this.cameraScaleGestureDetector;
                if (scaleGestureDetector11 != null) {
                    scaleGestureDetector11.onTouchEvent(event);
                }
                return true;
            }
            if (this.currentTouchIndex != -1) {
                if (((float) Math.hypot(x3 - this.startX, y3 - this.startY)) > this.CLICK_DISTANCE_THRESHOLD) {
                    this.isClick = false;
                }
                n(x3, y3);
                this.previousTouchX = x3;
                this.previousTouchY = y3;
                return true;
            }
        }
        return false;
    }

    public final void p() {
        if (this.text.length() > 0) {
            Paint paint = this.textPaint;
            String str = this.text;
            paint.getTextBounds(str, 0, str.length(), this.textBounds);
            LogUtils.INSTANCE.debugInfo("SelectView", "更新文字位置: y=" + this.textY);
        }
    }

    public final void resetToOriginalSize() {
        int i = this.thisWidth;
        if (i <= 0 || this.thisHeight <= 0) {
            LogUtils.INSTANCE.debugInfo("SelectView", "resetToOriginalSize: View 尺寸无效，跳过重置 (thisWidth=" + i + ", thisHeight=" + this.thisHeight + ")");
            return;
        }
        int i2 = i - (this.screenMargin * 2);
        int dp = NumberExtKt.getDp(184);
        float f = this.thisHeight;
        float f2 = this.topMargin;
        float f3 = dp;
        float f4 = f2 + ((((f - f2) - this.bottomMargin) - f3) * this.verticalPositionRatio);
        RectF rectF = this.cropViewRect;
        int i3 = this.thisWidth;
        rectF.set((i3 - i2) / 2.0f, f4, (i3 + i2) / 2.0f, f3 + f4);
        o();
        invalidate();
        LogUtils.INSTANCE.debugInfo("SelectView", "重置为原始尺寸: width=" + i2 + ", height=" + dp + ", ratio=" + this.verticalPositionRatio + ", thisWidth=" + this.thisWidth);
    }

    public final void setCameraScaleGestureDetector(@Nullable ScaleGestureDetector detector) {
        this.cameraScaleGestureDetector = detector;
        LogUtils.INSTANCE.debugInfo("SelectView", "设置相机缩放检测器: " + (detector != null));
    }

    public final void setCornerAndEdgeLinesVisible(boolean show) {
        this.showCornerAndEdgeLines = show;
        invalidate();
        LogUtils.INSTANCE.debugInfo("SelectView", "设置角和边线显示状态: " + show);
    }

    public final void setGestureEnabled(boolean enabled) {
        this.isGestureEnabled = enabled;
        if (!enabled) {
            this.currentTouchIndex = -1;
            this.previousTouchX = -1.0f;
            this.previousTouchY = -1.0f;
        }
        LogUtils.INSTANCE.debugInfo("SelectView", "设置手势使能状态: " + enabled);
    }

    public final void setOnModeSwitchListener(@Nullable OnModeSwitchListener listener) {
        this.onModeSwitchListener = listener;
    }

    public final void setOnSelectClickListener(@NotNull OnSelectClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSelectClickListener = listener;
    }

    public final void setText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        this.text = text;
        p();
        invalidate();
    }

    public final void setVerticalPositionRatio(float ratio) {
        this.verticalPositionRatio = RangesKt.coerceIn(ratio, 0.0f, 1.0f);
        int i = this.thisWidth;
        if (i > 0 && this.thisHeight > 0 && this.isOriginalSizeSet) {
            int i2 = i - (this.screenMargin * 2);
            int dp = NumberExtKt.getDp(184);
            float f = this.thisHeight;
            float f2 = this.topMargin;
            float f3 = dp;
            float f4 = f2 + ((((f - f2) - this.bottomMargin) - f3) * this.verticalPositionRatio);
            RectF rectF = this.cropViewRect;
            int i3 = this.thisWidth;
            rectF.set((i3 - i2) / 2.0f, f4, (i3 + i2) / 2.0f, f3 + f4);
            o();
            invalidate();
        }
        LogUtils.INSTANCE.debugInfo("SelectView", "设置垂直位置比例: " + ratio + ", 已应用=" + (this.thisWidth > 0 && this.thisHeight > 0));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SelectView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cropViewRect = new RectF();
        this.currentTouchIndex = -1;
        this.previousTouchX = -1.0f;
        this.previousTouchY = -1.0f;
        this.minWidth = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.minHeight = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.screenMargin = 70;
        this.topMargin = TypedValue.applyDimension(1, 122.0f, getResources().getDisplayMetrics());
        this.bottomMargin = TypedValue.applyDimension(1, 186.0f, getResources().getDisplayMetrics());
        this.maxWidth = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.view.r1
            public final Object invoke() {
                return Integer.valueOf(SelectView.l(context, this));
            }
        });
        this.touchPointThreshold = NumberExtKt.getDp(20);
        int dp = NumberExtKt.getDp(16);
        this.centerLineWidth = dp;
        this.cornerLineLength = dp;
        this.cornerRadius = NumberExtKt.getDp(8);
        this.verticalPositionRatio = 0.5f;
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#33111111"));
        this.dimPaint = paint;
        float fApplyDimension = TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics());
        this.rectStrokeWidth = fApplyDimension;
        float f = 3 * fApplyDimension;
        this.paintStrokeWidth = f;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.clearPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setStrokeWidth(fApplyDimension);
        paint3.setAntiAlias(true);
        this.borderPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-1);
        paint4.setStyle(style);
        paint4.setStrokeWidth(f);
        paint4.setAntiAlias(true);
        paint4.setStrokeCap(Paint.Cap.ROUND);
        this.cornerPaint = paint4;
        this.swipeThreshold = NumberExtKt.getDp(60);
        this.swipeTopGuard = NumberExtKt.getDp(100);
        this.swipeBottomGuard = NumberExtKt.getDp(120);
        this.cropRectPadding = NumberExtKt.getDp(16);
        this.CLICK_THRESHOLD = 500L;
        this.CLICK_DISTANCE_THRESHOLD = 10.0f;
        this.SWIPE_THRESHOLD = 100.0f;
        this.SWIPE_DIRECTION_THRESHOLD = 0.5f;
        this.isGestureEnabled = true;
        this.showCornerAndEdgeLines = true;
        Paint paint5 = new Paint();
        paint5.setColor(-1);
        paint5.setTextSize(NumberExtKt.getDp(18));
        paint5.setTypeface(Typeface.DEFAULT_BOLD);
        paint5.setTextAlign(Paint.Align.CENTER);
        paint5.setAntiAlias(true);
        this.textPaint = paint5;
        this.text = context.getText(R.string.take_a_clear_picture_of_your_question).toString();
        this.textPadding = 50;
        this.textBounds = new Rect();
        this.cornerPath = new Path();
    }
}
