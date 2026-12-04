package com.mathsolvenow.panda.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.annotation.RequiresPermission;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.speech.SpeechRecognitionError;
import com.mathsolvenow.panda.app.speech.SpeechRecognitionErrorType;
import com.mathsolvenow.panda.app.speech.SpeechRecognitionListener;
import com.mathsolvenow.panda.app.speech.SpeechRecognitionManager;
import com.mathsolvenow.panda.app.speech.SpeechRecognitionResult;
import com.mathsolvenow.panda.app.speech.SpeechTokenManager;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.databinding.ViewSolvelyInputBinding;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolvelyInputView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 º\u00012\u00020\u0001:\u0004º\u0001»\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ!\u0010\u001a\u001a\u00020\n2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\fJ\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\fJ\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\fJ\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\fJ\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\fJ\u000f\u0010+\u001a\u00020\nH\u0003¢\u0006\u0004\b+\u0010\fJ\u000f\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010\fJ\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\fJ\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0011\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b5\u0010\u0013J\r\u00106\u001a\u00020\n¢\u0006\u0004\b6\u0010\fJ\u0015\u00108\u001a\u00020\n2\u0006\u00107\u001a\u00020$¢\u0006\u0004\b8\u0010'J\r\u00109\u001a\u00020$¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020$2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u00020$2\b\u0010<\u001a\u0004\u0018\u00010;H\u0017¢\u0006\u0004\b?\u0010>J\u0015\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010B\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0006¢\u0006\u0004\bB\u0010EJ\u0015\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020@¢\u0006\u0004\bG\u0010CJ\r\u0010H\u001a\u00020@¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\n¢\u0006\u0004\bJ\u0010\fJ\r\u0010L\u001a\u00020K¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u0006¢\u0006\u0004\bO\u0010EJ\r\u0010P\u001a\u00020$¢\u0006\u0004\bP\u0010:J\r\u0010Q\u001a\u00020$¢\u0006\u0004\bQ\u0010:J\r\u0010R\u001a\u00020\n¢\u0006\u0004\bR\u0010\fJ\u0015\u0010S\u001a\u00020$2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\bS\u0010>J\r\u0010T\u001a\u00020\n¢\u0006\u0004\bT\u0010\fJ\r\u0010U\u001a\u00020\n¢\u0006\u0004\bU\u0010\fJ\r\u0010V\u001a\u00020$¢\u0006\u0004\bV\u0010:J\r\u0010W\u001a\u00020\n¢\u0006\u0004\bW\u0010\fJ\r\u0010X\u001a\u00020\n¢\u0006\u0004\bX\u0010\fJ\r\u0010Y\u001a\u00020\n¢\u0006\u0004\bY\u0010\fJ\u000f\u0010Z\u001a\u00020\nH\u0014¢\u0006\u0004\bZ\u0010\fJ\u000f\u0010[\u001a\u00020\nH\u0014¢\u0006\u0004\b[\u0010\fR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u00109\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\u0017R\u0016\u0010b\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010\u0017R\u0016\u0010d\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010\u0017R\u0016\u0010f\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010\u0017R\u0016\u0010h\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010\u0017R\u0016\u0010k\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010n\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\"\u0010t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010ER\"\u0010x\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010m\u001a\u0004\bv\u0010I\"\u0004\bw\u0010CR\u0016\u0010{\u001a\u00020y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010\u001cR\u0016\u0010}\u001a\u00020y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010\u001cR\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\u009b\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010\u0017R7\u0010¢\u0001\u001a\u0011\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\n\u0018\u00010\u009c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b+\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R0\u0010¨\u0001\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0005\b§\u0001\u0010\u001bR8\u0010¬\u0001\u001a\u0011\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\n\u0018\u00010\u009c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010\u009d\u0001\u001a\u0006\bª\u0001\u0010\u009f\u0001\"\u0006\b«\u0001\u0010¡\u0001R/\u0010¯\u0001\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b \u0010¤\u0001\u001a\u0006\b\u00ad\u0001\u0010¦\u0001\"\u0005\b®\u0001\u0010\u001bR/\u0010²\u0001\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0015\u0010¤\u0001\u001a\u0006\b°\u0001\u0010¦\u0001\"\u0005\b±\u0001\u0010\u001bR=\u0010¹\u0001\u001a\u0017\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b)\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001¨\u0006¼\u0001"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/SolvelyInputView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "L", "()V", "M", "S", "l0", "Lcom/mathsolvenow/panda/ui/view/SolvelyInputView$RightButtonState;", "state", "setRightButtonStateInternal", "(Lcom/mathsolvenow/panda/ui/view/SolvelyInputView$RightButtonState;)V", "j0", "y", "g0", "Z", "Lkotlin/Function0;", "onComplete", "B", "(Lkotlin/jvm/functions/Function0;)V", "J", "Y", "A", "a0", "x", "d0", "X", "K", "", "enabled", "m0", "(Z)V", "k0", "z", "E", "u", "e0", "R", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "H", "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setRightButtonState", "resetButtonToAutoState", "locked", "setLocked", "isLocked", "()Z", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "", "hint", "setHint", "(Ljava/lang/String;)V", "resId", "(I)V", MimeTypes.BASE_TYPE_TEXT, "setText", "getText", "()Ljava/lang/String;", "clearText", "Landroid/widget/EditText;", "getEditTextView", "()Landroid/widget/EditText;", "heightPx", "setVoicePanelHeight", "isVoicePanelVisible", "isInVoiceMode", "collapseInput", "handleOutsideTouch", "showKeyboard", "hideKeyboard", "inputViewIsResponder", "customResignFirstResponder", "becomeFirstResponderForInput", "release", "onAttachedToWindow", "onDetachedFromWindow", "Lcom/mathsolvenow/panda/databinding/ViewSolvelyInputBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewSolvelyInputBinding;", "binding", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "isVoiceMode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "isRecording", "e", "isTouchActive", "f", "isSpeechConfigured", "g", "Lcom/mathsolvenow/panda/ui/view/SolvelyInputView$RightButtonState;", "currentRightButtonState", "h", "Ljava/lang/String;", "textBeforeVoiceInput", "i", "I", "getVoicePanelHeightPx", "()I", "setVoicePanelHeightPx", "voicePanelHeightPx", "j", "getQuestionId", "setQuestionId", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", CampaignEx.JSON_KEY_AD_K, "recordStartTimestamp", "l", "lastRecordEndTimestamp", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionManager;", "m", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionManager;", "speechManager", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionListener;", "n", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionListener;", "speechListener", "Landroid/os/Handler;", "o", "Landroid/os/Handler;", "handler", "Lkotlinx/coroutines/CompletableJob;", TtmlNode.TAG_P, "Lkotlinx/coroutines/CompletableJob;", "scopeJob", "Landroid/animation/ValueAnimator;", CampaignEx.JSON_KEY_AD_Q, "Landroid/animation/ValueAnimator;", "panelAnimator", "Ljava/lang/Runnable;", CampaignEx.JSON_KEY_AD_R, "Ljava/lang/Runnable;", "longPressRunnable", "Landroid/animation/ObjectAnimator;", "s", "Landroid/animation/ObjectAnimator;", "tokenLoadingAnimator", "t", "hasSetupVipListener", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnSendClick", "()Lkotlin/jvm/functions/Function1;", "setOnSendClick", "(Lkotlin/jvm/functions/Function1;)V", "onSendClick", "v", "Lkotlin/jvm/functions/Function0;", "getOnStopClick", "()Lkotlin/jvm/functions/Function0;", "setOnStopClick", "onStopClick", "w", "getOnTextChanged", "setOnTextChanged", "onTextChanged", "getOnLockedClick", "setOnLockedClick", "onLockedClick", "getOnUnlockCallback", "setOnUnlockCallback", "onUnlockCallback", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "getOnVoicePanelVisibilityChanged", "()Lkotlin/jvm/functions/Function2;", "setOnVoicePanelVisibilityChanged", "(Lkotlin/jvm/functions/Function2;)V", "onVoicePanelVisibilityChanged", "Companion", "RightButtonState", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolvelyInputView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolvelyInputView.kt\ncom/mathsolvenow/panda/ui/view/SolvelyInputView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,979:1\n256#2,2:980\n256#2,2:982\n256#2,2:984\n256#2,2:986\n256#2,2:988\n256#2,2:990\n256#2,2:992\n254#2:994\n256#2,2:995\n256#2,2:997\n256#2,2:999\n256#2,2:1001\n256#2,2:1003\n256#2,2:1005\n256#2,2:1007\n256#2,2:1009\n254#2:1011\n254#2:1012\n1#3:1013\n*S KotlinDebug\n*F\n+ 1 SolvelyInputView.kt\ncom/mathsolvenow/panda/ui/view/SolvelyInputView\n*L\n253#1:980,2\n254#1:982,2\n255#1:984,2\n258#1:986,2\n263#1:988,2\n268#1:990,2\n355#1:992,2\n378#1:994\n410#1:995,2\n539#1:997,2\n555#1:999,2\n743#1:1001,2\n747#1:1003,2\n748#1:1005,2\n749#1:1007,2\n750#1:1009,2\n813#1:1011\n821#1:1012\n*E\n"})
public final class SolvelyInputView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewSolvelyInputBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isLocked;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isVoiceMode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isRecording;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isTouchActive;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isSpeechConfigured;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public RightButtonState currentRightButtonState;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String textBeforeVoiceInput;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int voicePanelHeightPx;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public String questionId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long recordStartTimestamp;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public long lastRecordEndTimestamp;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public SpeechRecognitionManager speechManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public SpeechRecognitionListener speechListener;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final CompletableJob scopeJob;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator panelAnimator;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Runnable longPressRunnable;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public ObjectAnimator tokenLoadingAnimator;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean hasSetupVipListener;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Function1<? super String, Unit> onSendClick;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onStopClick;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    public Function1<? super String, Unit> onTextChanged;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onLockedClick;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onUnlockCallback;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Boolean, ? super Integer, Unit> onVoicePanelVisibilityChanged;

    /* JADX INFO: compiled from: SolvelyInputView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/SolvelyInputView$RightButtonState;", "", "<init>", "(Ljava/lang/String;I)V", "VOICE", "KEYBOARD", "SEND", "STOP", "SEND_GRAY", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum RightButtonState {
        VOICE,
        KEYBOARD,
        SEND,
        STOP,
        SEND_GRAY;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<RightButtonState> getEntries() {
            return b;
        }
    }

    /* JADX INFO: compiled from: SolvelyInputView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RightButtonState.values().length];
            try {
                iArr[RightButtonState.SEND_GRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RightButtonState.SEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SolvelyInputView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void C(SolvelyInputView solvelyInputView, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        solvelyInputView.B(function0);
    }

    public static final void D(FrameLayout frameLayout, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animator");
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        frameLayout.setLayoutParams(layoutParams);
    }

    public static final Unit F(final SolvelyInputView solvelyInputView, final boolean z, final String str) {
        solvelyInputView.handler.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.d2
            @Override // java.lang.Runnable
            public final void run() {
                SolvelyInputView.G(z, solvelyInputView, str);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void G(boolean z, SolvelyInputView solvelyInputView, String str) {
        if (z) {
            solvelyInputView.isSpeechConfigured = true;
            LogUtils.INSTANCE.debugInfo("SolvelyInputView", "语音识别SDK配置成功");
        } else {
            LogUtils.INSTANCE.debugInfo("SolvelyInputView", "语音识别SDK配置失败: " + str);
        }
        solvelyInputView.A();
    }

    public static final void I(SolvelyInputView solvelyInputView, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && solvelyInputView.isLocked) {
            LogUtils.INSTANCE.debugInfo("SolvelyInputView", "VIP购买成功，解除追问锁定");
            solvelyInputView.setLocked(false);
            Function0<Unit> function0 = solvelyInputView.onUnlockCallback;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static final void N(SolvelyInputView solvelyInputView, View view) {
        if (solvelyInputView.isLocked) {
            return;
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_mic_click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, solvelyInputView.questionId)));
        solvelyInputView.j0();
    }

    public static final void O(SolvelyInputView solvelyInputView, View view) {
        solvelyInputView.g0();
    }

    public static final void P(SolvelyInputView solvelyInputView, View view) {
        Function1<? super String, Unit> function1;
        String text = solvelyInputView.getText();
        if (text.length() <= 0 || (function1 = solvelyInputView.onSendClick) == null) {
            return;
        }
        function1.invoke(text);
    }

    public static final void Q(SolvelyInputView solvelyInputView, View view) {
        Function0<Unit> function0 = solvelyInputView.onStopClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void T(SolvelyInputView solvelyInputView, View view) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_record_cancel, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, solvelyInputView.questionId)));
        solvelyInputView.textBeforeVoiceInput = "";
        solvelyInputView.clearText();
    }

    public static final void U(SolvelyInputView solvelyInputView, View view) {
        String text = solvelyInputView.getText();
        if (text.length() > 0) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_record_instant_send, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, solvelyInputView.questionId)));
            Function1<? super String, Unit> function1 = solvelyInputView.onSendClick;
            if (function1 != null) {
                function1.invoke(text);
            }
            solvelyInputView.clearText();
        }
    }

    public static final boolean V(final SolvelyInputView solvelyInputView, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            solvelyInputView.isTouchActive = true;
            Runnable runnable = new Runnable() { // from class: com.mathsolvenow.panda.ui.view.z1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a0();
                }
            };
            solvelyInputView.longPressRunnable = runnable;
            Handler handler = solvelyInputView.handler;
            Intrinsics.checkNotNull(runnable);
            handler.postDelayed(runnable, 150L);
            return true;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        solvelyInputView.isTouchActive = false;
        Runnable runnable2 = solvelyInputView.longPressRunnable;
        if (runnable2 != null) {
            solvelyInputView.handler.removeCallbacks(runnable2);
        }
        solvelyInputView.longPressRunnable = null;
        if (!solvelyInputView.isRecording) {
            return true;
        }
        solvelyInputView.d0();
        return true;
    }

    public static final void W(SolvelyInputView solvelyInputView) {
        if (!solvelyInputView.binding.editText.isFocused() || solvelyInputView.isLocked || solvelyInputView.isVoiceMode) {
            return;
        }
        Object systemService = solvelyInputView.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(solvelyInputView.binding.editText, 1);
    }

    public static final Unit b0(final SolvelyInputView solvelyInputView, final boolean z, String str) {
        solvelyInputView.handler.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.c2
            @Override // java.lang.Runnable
            public final void run() {
                SolvelyInputView.c0(this.a, z);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void c0(SolvelyInputView solvelyInputView, boolean z) {
        solvelyInputView.A();
        if (z) {
            solvelyInputView.isSpeechConfigured = true;
            solvelyInputView.x();
        } else {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_record_fail, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, solvelyInputView.questionId)));
            ToastUtils.showShort(R.string.voice_service_init_failed);
        }
    }

    public static final Unit f0(boolean z, String str) {
        return Unit.INSTANCE;
    }

    private final Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public static final Unit h0(final SolvelyInputView solvelyInputView) {
        solvelyInputView.handler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.e2
            @Override // java.lang.Runnable
            public final void run() {
                SolvelyInputView.i0(this.a);
            }
        }, 100L);
        return Unit.INSTANCE;
    }

    public static final void i0(SolvelyInputView solvelyInputView) {
        solvelyInputView.binding.editText.requestFocus();
        solvelyInputView.showKeyboard();
    }

    private final void setRightButtonStateInternal(RightButtonState state) {
        this.currentRightButtonState = state;
        AppCompatImageView appCompatImageView = this.binding.voiceButton;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "voiceButton");
        appCompatImageView.setVisibility(state == RightButtonState.VOICE ? 0 : 8);
        AppCompatImageView appCompatImageView2 = this.binding.keyboardButton;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "keyboardButton");
        appCompatImageView2.setVisibility(state == RightButtonState.KEYBOARD ? 0 : 8);
        AppCompatImageView appCompatImageView3 = this.binding.stopButton;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "stopButton");
        appCompatImageView3.setVisibility(state == RightButtonState.STOP ? 0 : 8);
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            AppCompatImageView appCompatImageView4 = this.binding.sendButton;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView4, "sendButton");
            appCompatImageView4.setVisibility(0);
            this.binding.sendButton.setImageResource(R.mipmap.ic_send_normal);
            this.binding.sendButton.setEnabled(false);
            return;
        }
        if (i != 2) {
            AppCompatImageView appCompatImageView5 = this.binding.sendButton;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView5, "sendButton");
            appCompatImageView5.setVisibility(8);
            this.binding.sendButton.setEnabled(true);
            return;
        }
        AppCompatImageView appCompatImageView6 = this.binding.sendButton;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView6, "sendButton");
        appCompatImageView6.setVisibility(0);
        this.binding.sendButton.setImageResource(R.mipmap.ic_send);
        this.binding.sendButton.setEnabled(true);
    }

    public static final Unit v(final SolvelyInputView solvelyInputView, boolean z, String str) {
        if (!z) {
            LogUtils.INSTANCE.debugInfo("SolvelyInputView", "启动识别失败: " + str);
            solvelyInputView.handler.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.f2
                @Override // java.lang.Runnable
                public final void run() {
                    SolvelyInputView.w(this.a);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final void w(SolvelyInputView solvelyInputView) {
        solvelyInputView.isRecording = false;
        solvelyInputView.K();
    }

    public final void A() {
        ObjectAnimator objectAnimator = this.tokenLoadingAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.tokenLoadingAnimator = null;
        this.binding.voiceRecordButton.setAlpha(1.0f);
        this.binding.holdToSpeakLabel.setText(R.string.voice_hold_to_speak);
        this.binding.holdToSpeakLabel.setTextColor(getResources().getColor(2131099847, null));
    }

    public final void B(final Function0<Unit> onComplete) {
        final FrameLayout frameLayout = this.binding.voicePanelLayout;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "voicePanelLayout");
        if (frameLayout.getVisibility() != 0) {
            if (onComplete != null) {
                onComplete.invoke();
                return;
            }
            return;
        }
        if (this.isRecording) {
            e0();
        }
        this.binding.waveformView.stopAnimation();
        ValueAnimator valueAnimator = this.panelAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(frameLayout.getHeight(), 0);
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mathsolvenow.panda.ui.view.i2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                SolvelyInputView.D(frameLayout, valueAnimator2);
            }
        });
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.mathsolvenow.panda.ui.view.SolvelyInputView$hideVoicePanel$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                frameLayout.setVisibility(8);
                Function2<Boolean, Integer, Unit> onVoicePanelVisibilityChanged = this.getOnVoicePanelVisibilityChanged();
                if (onVoicePanelVisibilityChanged != null) {
                    onVoicePanelVisibilityChanged.invoke(Boolean.FALSE, 0);
                }
                Function0<Unit> function0 = onComplete;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        valueAnimatorOfInt.start();
        this.panelAnimator = valueAnimatorOfInt;
    }

    public final void E() {
        if (this.speechManager == null) {
            this.speechManager = SpeechRecognitionManager.INSTANCE;
            this.speechListener = new SpeechRecognitionListener() { // from class: com.mathsolvenow.panda.ui.view.SolvelyInputView$initSpeechRecognition$1
                @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
                public void onAudioLevel(int level) {
                    if (this.a.isRecording) {
                        this.a.binding.waveformView.handleVolume(level);
                    }
                }

                @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
                public void onError(SpeechRecognitionError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    LogUtils logUtils = LogUtils.INSTANCE;
                    logUtils.debugInfo("SolvelyInputView", "语音识别错误: " + error.getErrorType() + " - " + error.getErrorMessage());
                    boolean z = this.a.isRecording;
                    this.a.isRecording = false;
                    this.a.K();
                    if (z) {
                        this.a.e0();
                    }
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_record_fail, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.a.getQuestionId()), TuplesKt.to("errorType", error.getErrorType().name()), TuplesKt.to("errorMessage", error.getErrorMessage())}));
                    if (error.getErrorType() == SpeechRecognitionErrorType.AUTHENTICATION_FAILURE) {
                        this.a.isSpeechConfigured = false;
                        logUtils.debugInfo("SolvelyInputView", "Token过期，已重置配置状态，下次录音将重新获取Token");
                    }
                    ToastUtils.showShort(R.string.voice_recognition_failed);
                }

                @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
                public void onRecognized(SpeechRecognitionResult result) {
                    String str;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (this.a.textBeforeVoiceInput.length() > 0) {
                        str = this.a.textBeforeVoiceInput + " ";
                    } else {
                        str = "";
                    }
                    String str2 = str + result.getText();
                    this.a.binding.editText.setText(str2);
                    AppCompatEditText appCompatEditText = this.a.binding.editText;
                    Editable text = this.a.binding.editText.getText();
                    appCompatEditText.setSelection(text != null ? text.length() : 0);
                    this.a.textBeforeVoiceInput = str2;
                }

                @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
                public void onRecognizing(SpeechRecognitionResult result) {
                    String str;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (this.a.textBeforeVoiceInput.length() > 0) {
                        str = this.a.textBeforeVoiceInput + " ";
                    } else {
                        str = "";
                    }
                    this.a.binding.editText.setText(str + result.getText() + "...");
                    AppCompatEditText appCompatEditText = this.a.binding.editText;
                    Editable text = this.a.binding.editText.getText();
                    appCompatEditText.setSelection(text != null ? text.length() : 0);
                }

                @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
                public void onSessionStarted() {
                    LogUtils.INSTANCE.debugInfo("SolvelyInputView", "语音识别会话已开始");
                }

                @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
                public void onSessionStopped() {
                    String string;
                    LogUtils.INSTANCE.debugInfo("SolvelyInputView", "语音识别会话已停止");
                    Editable text = this.a.binding.editText.getText();
                    if (text == null || (string = text.toString()) == null) {
                        string = "";
                    }
                    if (StringsKt.endsWith$default(string, "...", false, 2, (Object) null)) {
                        this.a.binding.editText.setText(StringsKt.dropLast(string, 3));
                        AppCompatEditText appCompatEditText = this.a.binding.editText;
                        Editable text2 = this.a.binding.editText.getText();
                        appCompatEditText.setSelection(text2 != null ? text2.length() : 0);
                    }
                }
            };
        }
        SpeechRecognitionManager speechRecognitionManager = this.speechManager;
        if (speechRecognitionManager != null) {
            speechRecognitionManager.setLanguage(LanguageUtil.INSTANCE.getSpeechLocale());
        }
        SpeechRecognitionManager speechRecognitionManager2 = this.speechManager;
        if (speechRecognitionManager2 != null) {
            speechRecognitionManager2.setListener(this.speechListener);
        }
        if (!this.isSpeechConfigured || SpeechTokenManager.INSTANCE.getInstance().isTokenExpiringSoon()) {
            Y();
        }
        SpeechRecognitionManager speechRecognitionManager3 = this.speechManager;
        if (speechRecognitionManager3 != null) {
            speechRecognitionManager3.configureWithAutoToken(new Function2() { // from class: com.mathsolvenow.panda.ui.view.o2
                public final Object invoke(Object obj, Object obj2) {
                    return SolvelyInputView.F(this.a, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            });
        }
    }

    public final void H(LifecycleOwner lifecycleOwner) {
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).observe(lifecycleOwner, new Observer() { // from class: com.mathsolvenow.panda.ui.view.g2
            public final void onChanged(Object obj) {
                SolvelyInputView.I(this.a, (Boolean) obj);
            }
        });
        this.hasSetupVipListener = true;
    }

    public final void J() {
        WaveformView waveformView = this.binding.waveformView;
        Intrinsics.checkNotNullExpressionValue(waveformView, "waveformView");
        waveformView.setVisibility(8);
        this.binding.holdToSpeakLabel.setText(R.string.voice_hold_to_speak);
        this.binding.holdToSpeakLabel.setTextColor(getResources().getColor(2131099847, null));
        this.binding.voiceClearButton.setAlpha(1.0f);
        this.binding.voiceSendButton.setAlpha(1.0f);
        this.binding.voiceRecordButton.setScaleX(1.0f);
        this.binding.voiceRecordButton.setScaleY(1.0f);
        m0(getText().length() > 0);
    }

    public final void K() {
        this.binding.waveformView.stopAnimation();
        WaveformView waveformView = this.binding.waveformView;
        Intrinsics.checkNotNullExpressionValue(waveformView, "waveformView");
        waveformView.setVisibility(8);
        ObjectAnimator.ofFloat(this.binding.voiceRecordButton, "scaleX", 1.2f, 1.0f).setDuration(200L).start();
        ObjectAnimator.ofFloat(this.binding.voiceRecordButton, "scaleY", 1.2f, 1.0f).setDuration(200L).start();
        this.binding.holdToSpeakLabel.setText(R.string.voice_hold_to_speak);
        this.binding.voiceClearButton.animate().alpha(1.0f).setDuration(200L).start();
        this.binding.voiceSendButton.animate().alpha(1.0f).setDuration(200L).start();
    }

    public final void L() {
        this.binding.editText.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.view.SolvelyInputView$setupEditText$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                String string;
                if (s == null || (string = s.toString()) == null) {
                    string = "";
                }
                Function1<String, Unit> onTextChanged = this.a.getOnTextChanged();
                if (onTextChanged != null) {
                    onTextChanged.invoke(string);
                }
                if (this.a.currentRightButtonState != SolvelyInputView.RightButtonState.STOP) {
                    this.a.l0();
                }
                this.a.m0(string.length() > 0);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
    }

    public final void M() {
        this.binding.voiceButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.k2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolvelyInputView.N(this.a, view);
            }
        });
        this.binding.keyboardButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.l2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolvelyInputView.O(this.a, view);
            }
        });
        this.binding.sendButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.m2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolvelyInputView.P(this.a, view);
            }
        });
        this.binding.stopButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolvelyInputView.Q(this.a, view);
            }
        });
    }

    public final void R() {
        final LifecycleOwner lifecycleOwner;
        if (this.hasSetupVipListener || (lifecycleOwner = ViewTreeLifecycleOwner.get(this)) == null) {
            return;
        }
        if (lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            H(lifecycleOwner);
        } else {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.mathsolvenow.panda.ui.view.SolvelyInputView$setupVipBuyListener$1
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event != Lifecycle.Event.ON_CREATE || this.a.hasSetupVipListener) {
                        return;
                    }
                    this.a.H(lifecycleOwner);
                    lifecycleOwner.getLifecycle().removeObserver(this);
                }
            });
        }
    }

    public final void S() {
        this.binding.voiceClearButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolvelyInputView.T(this.a, view);
            }
        });
        this.binding.voiceSendButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.view.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolvelyInputView.U(this.a, view);
            }
        });
        this.binding.voiceRecordButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.mathsolvenow.panda.ui.view.y1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SolvelyInputView.V(this.a, view, motionEvent);
            }
        });
    }

    public final void X() {
        WaveformView waveformView = this.binding.waveformView;
        Intrinsics.checkNotNullExpressionValue(waveformView, "waveformView");
        waveformView.setVisibility(0);
        this.binding.waveformView.startAnimation();
        ObjectAnimator.ofFloat(this.binding.voiceRecordButton, "scaleX", 1.0f, 1.2f).setDuration(200L).start();
        ObjectAnimator.ofFloat(this.binding.voiceRecordButton, "scaleY", 1.0f, 1.2f).setDuration(200L).start();
        this.binding.holdToSpeakLabel.setText(R.string.voice_release_to_end);
        this.binding.voiceClearButton.animate().alpha(0.0f).setDuration(200L).start();
        this.binding.voiceSendButton.animate().alpha(0.0f).setDuration(200L).start();
    }

    public final void Y() {
        this.binding.holdToSpeakLabel.setText(R.string.voice_initializing);
        ObjectAnimator objectAnimator = this.tokenLoadingAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.binding.voiceRecordButton, "alpha", 1.0f, 0.4f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.start();
        this.tokenLoadingAnimator = objectAnimatorOfFloat;
    }

    public final void Z() {
        FrameLayout frameLayout = this.binding.voicePanelLayout;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "voicePanelLayout");
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.height = this.voicePanelHeightPx;
        frameLayout.setLayoutParams(layoutParams);
        J();
        frameLayout.setTranslationY(this.voicePanelHeightPx);
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(0);
        frameLayout.animate().translationY(0.0f).alpha(1.0f).setDuration(250L).setListener(null).start();
        Function2<? super Boolean, ? super Integer, Unit> function2 = this.onVoicePanelVisibilityChanged;
        if (function2 != null) {
            function2.invoke(Boolean.TRUE, Integer.valueOf(this.voicePanelHeightPx));
        }
    }

    public final void a0() {
        SpeechRecognitionManager speechRecognitionManager;
        if (this.isRecording) {
            return;
        }
        ObjectAnimator objectAnimator = this.tokenLoadingAnimator;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.lastRecordEndTimestamp;
            if (jCurrentTimeMillis - j < 1000) {
                LogUtils.INSTANCE.debugInfo("SolvelyInputView", "录音间隔过短，忽略本次操作，距上次结束" + (jCurrentTimeMillis - j) + "ms");
                return;
            }
            z();
            if (this.isSpeechConfigured && (speechRecognitionManager = this.speechManager) != null && speechRecognitionManager.isConfigured() && !SpeechTokenManager.INSTANCE.getInstance().isTokenExpiringSoon()) {
                x();
                return;
            }
            LogUtils logUtils = LogUtils.INSTANCE;
            boolean z = this.isSpeechConfigured;
            SpeechRecognitionManager speechRecognitionManager2 = this.speechManager;
            logUtils.debugInfo("SolvelyInputView", "录音前Token未就绪，尝试获取Token: configured=" + z + ", managerConfigured=" + (speechRecognitionManager2 != null ? Boolean.valueOf(speechRecognitionManager2.isConfigured()) : null));
            Y();
            SpeechRecognitionManager speechRecognitionManager3 = this.speechManager;
            if (speechRecognitionManager3 != null) {
                speechRecognitionManager3.configureWithAutoToken(new Function2() { // from class: com.mathsolvenow.panda.ui.view.v1
                    public final Object invoke(Object obj, Object obj2) {
                        return SolvelyInputView.b0(this.a, ((Boolean) obj).booleanValue(), (String) obj2);
                    }
                });
            }
        }
    }

    public final void becomeFirstResponderForInput() {
        if (this.binding.editText.isFocused()) {
            return;
        }
        showKeyboard();
    }

    public final void clearText() {
        Editable text = this.binding.editText.getText();
        if (text != null) {
            text.clear();
        }
        this.textBeforeVoiceInput = "";
    }

    public final void collapseInput() {
        if (this.isLocked) {
            return;
        }
        if (!this.isVoiceMode) {
            if (this.binding.editText.isFocused()) {
                this.binding.editText.clearFocus();
                hideKeyboard();
                return;
            }
            return;
        }
        if (this.isRecording) {
            return;
        }
        this.isVoiceMode = false;
        C(this, null, 1, null);
        this.binding.editText.setFocusable(true);
        this.binding.editText.setFocusableInTouchMode(true);
        l0();
    }

    public final void customResignFirstResponder() {
        this.binding.editText.clearFocus();
        hideKeyboard();
    }

    public final void d0() {
        if (this.isRecording) {
            this.isRecording = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.lastRecordEndTimestamp = jCurrentTimeMillis;
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_record_end, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.questionId), TuplesKt.to("end_timestamp", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("duration_ms", String.valueOf(jCurrentTimeMillis - this.recordStartTimestamp)), TuplesKt.to("audio_status", "completed")}));
            K();
            e0();
        }
    }

    public final void e0() {
        SpeechRecognitionManager speechRecognitionManager = this.speechManager;
        if (speechRecognitionManager != null) {
            speechRecognitionManager.stopRecognition(new Function2() { // from class: com.mathsolvenow.panda.ui.view.j2
                public final Object invoke(Object obj, Object obj2) {
                    return SolvelyInputView.f0(((Boolean) obj).booleanValue(), (String) obj2);
                }
            });
        }
    }

    public final void g0() {
        if (this.isVoiceMode) {
            this.isVoiceMode = false;
            this.binding.editText.setFocusable(true);
            this.binding.editText.setFocusableInTouchMode(true);
            l0();
            B(new Function0() { // from class: com.mathsolvenow.panda.ui.view.a2
                public final Object invoke() {
                    return SolvelyInputView.h0(this.a);
                }
            });
        }
    }

    @NotNull
    public final EditText getEditTextView() {
        AppCompatEditText appCompatEditText = this.binding.editText;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText, "editText");
        return appCompatEditText;
    }

    @Nullable
    public final Function0<Unit> getOnLockedClick() {
        return this.onLockedClick;
    }

    @Nullable
    public final Function1<String, Unit> getOnSendClick() {
        return this.onSendClick;
    }

    @Nullable
    public final Function0<Unit> getOnStopClick() {
        return this.onStopClick;
    }

    @Nullable
    public final Function1<String, Unit> getOnTextChanged() {
        return this.onTextChanged;
    }

    @Nullable
    public final Function0<Unit> getOnUnlockCallback() {
        return this.onUnlockCallback;
    }

    @Nullable
    public final Function2<Boolean, Integer, Unit> getOnVoicePanelVisibilityChanged() {
        return this.onVoicePanelVisibilityChanged;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final String getText() {
        String string;
        String string2;
        Editable text = this.binding.editText.getText();
        return (text == null || (string = text.toString()) == null || (string2 = StringsKt.trim(string).toString()) == null) ? "" : string2;
    }

    public final int getVoicePanelHeightPx() {
        return this.voicePanelHeightPx;
    }

    public final boolean handleOutsideTouch(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.isLocked) {
            return false;
        }
        if (!this.binding.editText.isFocused() && !isVoicePanelVisible()) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int width = getWidth() + i;
        int height = getHeight() + i2;
        if (ev.getRawX() >= i && ev.getRawX() <= width && ev.getRawY() >= i2 && ev.getRawY() <= height) {
            return false;
        }
        collapseInput();
        return true;
    }

    public final void hideKeyboard() {
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(this.binding.editText.getWindowToken(), 0);
    }

    public final boolean inputViewIsResponder() {
        return this.binding.editText.isFocused();
    }

    /* JADX INFO: renamed from: isInVoiceMode, reason: from getter */
    public final boolean getIsVoiceMode() {
        return this.isVoiceMode;
    }

    /* JADX INFO: renamed from: isLocked, reason: from getter */
    public final boolean getIsLocked() {
        return this.isLocked;
    }

    public final boolean isVoicePanelVisible() {
        FrameLayout frameLayout = this.binding.voicePanelLayout;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "voicePanelLayout");
        return frameLayout.getVisibility() == 0;
    }

    public final void j0() {
        Activity activity;
        if (this.isVoiceMode || (activity = getActivity()) == null) {
            return;
        }
        XXPermissions.with(activity).permission(new String[]{"android.permission.RECORD_AUDIO"}).request(new OnPermissionCallback() { // from class: com.mathsolvenow.panda.ui.view.SolvelyInputView$switchToVoiceMode$1
            public void onDenied(List<String> permissions, boolean doNotAskAgain) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_micaccess_fail, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.a.getQuestionId())));
                ToastUtils.showShort(R.string.voice_mic_permission_required);
            }

            public void onGranted(List<String> permissions, boolean allGranted) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                if (allGranted) {
                    this.a.y();
                }
            }
        });
    }

    public final void k0() {
        try {
            Object systemService = getContext().getSystemService("vibrator");
            Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            if (vibrator != null) {
                vibrator.vibrate(VibrationEffect.createOneShot(50L, -1));
            }
        } catch (Exception unused) {
        }
    }

    public final void l0() {
        boolean z = getText().length() > 0;
        if (this.isVoiceMode) {
            setRightButtonStateInternal(RightButtonState.KEYBOARD);
        } else {
            setRightButtonStateInternal(z ? RightButtonState.SEND : RightButtonState.VOICE);
        }
    }

    public final void m0(boolean enabled) {
        this.binding.voiceSendButton.setImageResource(enabled ? R.mipmap.btn_voice_send : R.mipmap.btn_voice_send_disabled);
        this.binding.voiceSendButton.setEnabled(enabled);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        R();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.handler.removeCallbacksAndMessages(null);
        ValueAnimator valueAnimator = this.panelAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.binding.voicePanelLayout.animate().cancel();
        if (this.isRecording) {
            e0();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent ev) {
        if (this.isLocked) {
            return true;
        }
        return super.onInterceptTouchEvent(ev);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@Nullable MotionEvent ev) {
        if (!this.isLocked) {
            return super.onTouchEvent(ev);
        }
        if (ev != null && ev.getAction() == 1) {
            Function0<Unit> function0 = this.onLockedClick;
            if (function0 != null) {
                function0.invoke();
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_FreeLimit_Click);
        }
        return true;
    }

    public final void release() {
        Job.DefaultImpls.cancel$default(this.scopeJob, (CancellationException) null, 1, (Object) null);
        SpeechRecognitionManager speechRecognitionManager = this.speechManager;
        if (speechRecognitionManager != null) {
            speechRecognitionManager.release(this.speechListener);
        }
        this.speechManager = null;
        this.speechListener = null;
        this.binding.waveformView.stopAnimation();
    }

    public final void resetButtonToAutoState() {
        l0();
    }

    public final void setHint(@NotNull String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        this.binding.editText.setHint(hint);
    }

    public final void setLocked(boolean locked) {
        if (this.isLocked == locked) {
            return;
        }
        if (locked) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_FreeLimit_Lock);
        }
        this.isLocked = locked;
        LogUtils.INSTANCE.debugInfo("SolvelyInputView", "设置锁定状态: locked=" + locked);
        AppCompatEditText appCompatEditText = this.binding.editText;
        appCompatEditText.setFocusable(locked ^ true);
        appCompatEditText.setFocusableInTouchMode(locked ^ true);
        appCompatEditText.setClickable(!locked);
        if (locked) {
            appCompatEditText.setHint(appCompatEditText.getContext().getString(R.string.unlock_unlimited_followups));
            appCompatEditText.setText("");
            appCompatEditText.setPadding((int) (40 * appCompatEditText.getResources().getDisplayMetrics().density), appCompatEditText.getPaddingTop(), appCompatEditText.getPaddingRight(), appCompatEditText.getPaddingBottom());
        } else {
            appCompatEditText.setHint(appCompatEditText.getContext().getString(R.string.enter_text));
            appCompatEditText.setPadding((int) (12 * appCompatEditText.getResources().getDisplayMetrics().density), appCompatEditText.getPaddingTop(), appCompatEditText.getPaddingRight(), appCompatEditText.getPaddingBottom());
        }
        LottieAnimationView lottieAnimationView = this.binding.lottieView;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "lottieView");
        lottieAnimationView.setVisibility(locked ? 0 : 8);
        if (!locked) {
            this.binding.lottieView.pauseAnimation();
            l0();
            return;
        }
        this.binding.lottieView.playAnimation();
        AppCompatImageView appCompatImageView = this.binding.voiceButton;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "voiceButton");
        appCompatImageView.setVisibility(8);
        AppCompatImageView appCompatImageView2 = this.binding.keyboardButton;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "keyboardButton");
        appCompatImageView2.setVisibility(8);
        AppCompatImageView appCompatImageView3 = this.binding.sendButton;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "sendButton");
        appCompatImageView3.setVisibility(8);
        AppCompatImageView appCompatImageView4 = this.binding.stopButton;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView4, "stopButton");
        appCompatImageView4.setVisibility(8);
    }

    public final void setOnLockedClick(@Nullable Function0<Unit> function0) {
        this.onLockedClick = function0;
    }

    public final void setOnSendClick(@Nullable Function1<? super String, Unit> function1) {
        this.onSendClick = function1;
    }

    public final void setOnStopClick(@Nullable Function0<Unit> function0) {
        this.onStopClick = function0;
    }

    public final void setOnTextChanged(@Nullable Function1<? super String, Unit> function1) {
        this.onTextChanged = function1;
    }

    public final void setOnUnlockCallback(@Nullable Function0<Unit> function0) {
        this.onUnlockCallback = function0;
    }

    public final void setOnVoicePanelVisibilityChanged(@Nullable Function2<? super Boolean, ? super Integer, Unit> function2) {
        this.onVoicePanelVisibilityChanged = function2;
    }

    public final void setQuestionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionId = str;
    }

    public final void setRightButtonState(@NotNull RightButtonState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        setRightButtonStateInternal(state);
    }

    public final void setText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
        this.binding.editText.setText(text);
        this.binding.editText.setSelection(text.length());
    }

    public final void setVoicePanelHeight(int heightPx) {
        if (heightPx > 0) {
            this.voicePanelHeightPx = heightPx;
            FrameLayout frameLayout = this.binding.voicePanelLayout;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "voicePanelLayout");
            if (frameLayout.getVisibility() == 0) {
                ViewGroup.LayoutParams layoutParams = this.binding.voicePanelLayout.getLayoutParams();
                layoutParams.height = this.voicePanelHeightPx;
                this.binding.voicePanelLayout.setLayoutParams(layoutParams);
            }
        }
    }

    public final void setVoicePanelHeightPx(int i) {
        this.voicePanelHeightPx = i;
    }

    public final void showKeyboard() {
        if (this.isLocked || this.isVoiceMode) {
            return;
        }
        this.binding.editText.setFocusable(true);
        this.binding.editText.setFocusableInTouchMode(true);
        this.binding.editText.requestFocus();
        this.binding.editText.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.view.h2
            @Override // java.lang.Runnable
            public final void run() {
                SolvelyInputView.W(this.a);
            }
        });
    }

    @RequiresPermission("android.permission.RECORD_AUDIO")
    public final void u() {
        SpeechRecognitionManager speechRecognitionManager = this.speechManager;
        if (speechRecognitionManager != null) {
            SpeechRecognitionManager.startRecognition$default(speechRecognitionManager, null, false, new Function2() { // from class: com.mathsolvenow.panda.ui.view.b2
                public final Object invoke(Object obj, Object obj2) {
                    return SolvelyInputView.v(this.a, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            }, 3, null);
        }
    }

    public final void x() {
        if (this.isRecording) {
            return;
        }
        if (!this.isTouchActive) {
            LogUtils.INSTANCE.debugInfo("SolvelyInputView", "手指已抬起，取消录音启动");
            return;
        }
        this.isRecording = true;
        this.recordStartTimestamp = System.currentTimeMillis();
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_record_start, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.questionId), TuplesKt.to("start_timestamp", String.valueOf(this.recordStartTimestamp))}));
        k0();
        X();
        Activity activity = getActivity();
        if (activity == null || ContextCompat.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") != 0) {
            return;
        }
        u();
    }

    public final void y() {
        this.isVoiceMode = true;
        this.textBeforeVoiceInput = getText();
        this.binding.editText.clearFocus();
        this.binding.editText.setFocusable(false);
        this.binding.editText.setFocusableInTouchMode(false);
        hideKeyboard();
        Z();
        l0();
        E();
    }

    public final void z() {
        if (this.speechManager == null && this.speechListener != null) {
            this.speechManager = SpeechRecognitionManager.INSTANCE;
        }
        SpeechRecognitionManager speechRecognitionManager = this.speechManager;
        if (speechRecognitionManager != null) {
            speechRecognitionManager.setListener(this.speechListener);
        }
        SpeechRecognitionManager speechRecognitionManager2 = this.speechManager;
        if (speechRecognitionManager2 != null) {
            speechRecognitionManager2.setLanguage(LanguageUtil.INSTANCE.getSpeechLocale());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SolvelyInputView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setHint(int resId) {
        this.binding.editText.setHint(resId);
    }

    public /* synthetic */ SolvelyInputView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SolvelyInputView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewSolvelyInputBinding viewSolvelyInputBindingInflate = ViewSolvelyInputBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewSolvelyInputBindingInflate, "inflate(...)");
        this.binding = viewSolvelyInputBindingInflate;
        this.currentRightButtonState = RightButtonState.SEND_GRAY;
        this.textBeforeVoiceInput = "";
        this.voicePanelHeightPx = (int) (280 * getResources().getDisplayMetrics().density);
        this.questionId = "";
        this.handler = new Handler(Looper.getMainLooper());
        this.scopeJob = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        L();
        M();
        S();
        l0();
    }
}
