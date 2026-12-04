package com.mathsolvenow.panda.ui.detail.v9;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.blankj.utilcode.util.ToastUtils;
import com.flyjingfish.openimagelib.OpenImage;
import com.flyjingfish.openimagelib.beans.CloseParams;
import com.flyjingfish.openimagelib.enums.MediaType;
import com.flyjingfish.openimagelib.utils.ScreenUtils;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.NotchModeUtil;
import com.mathsolvenow.panda.app.util.TeXViewV4;
import com.mathsolvenow.panda.app.util.ThirdPartyModelUsageTracker;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderV9Binding;
import com.mathsolvenow.panda.ui.detail.GraphActivity;
import com.mathsolvenow.panda.ui.detail.v9.media.AnimatedVideoFullscreenActivity;
import com.mathsolvenow.panda.ui.detail.v9.media.IllustrationVideoHelper;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J8\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0016J&\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u000bH\u0016J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u000bH\u0016J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u000bH\u0016J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u000bH\u0016J\u001a\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u000bH\u0016J\u001c\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020\u0003H\u0016J\u0010\u00103\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u000bH\u0016J\u0018\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000bH\u0016J\u0018\u00107\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000bH\u0016J=\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u000b2\b\u0010:\u001a\u0004\u0018\u00010\u000b2\b\u0010;\u001a\u0004\u0018\u00010\u000b2\b\u0010<\u001a\u0004\u0018\u00010\b2\b\u0010=\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010>J$\u0010?\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010@\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010A\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u000bH\u0016J\u0010\u0010C\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u000bH\u0016¨\u0006D"}, d2 = {"com/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$initTeXCallBack$1", "Lcom/mathsolvenow/panda/app/util/TeXViewV4$Callback;", "onReady", "", "onStepComplete", "onTypingComplete", "onHeightChange", "height", "", "onStepAsk", "qid", "", "stepId", CampaignEx.JSON_KEY_TITLE, "content", "stepHeight", "onStepAskClick", "titleStepId", "titleContent", "contentStepId", "onReAnswerClick", "onUpgradeVipClick", "onHelpfulSolutionYesClick", "onHelpfulSolutionNoClick", "onHelpfulSolutionTellClick", "onAskHistoryClick", "onHelpfulSolutionVisible", "onGraphTypingComplete", "onGraphLoadError", "onGraphFullScreenClick", "graphDataJson", "onTableFullscreen", "tableHtml", "onIllustrationFullscreen", "url", "onVideoEntryClick", "cardStatus", "onImageGalleryClick", "index", "onAnnotationSelected", "annoId", "onSectionTabClick", "tabKey", "tabTitle", "onH5Analytics", "payload", "Lorg/json/JSONObject;", "onRenderProcessGone", "didCrash", "", "onCompatSolveContentDispatched", "onIllustrationDownload", "onJsxGraphFullscreen", "containerId", "scriptContent", "onPlotlyFullscreen", "onH5StepAsk", "clickType", "stepTitle", "stepContent", "questionNumber", "stepNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "onCopyText", "id", "onChemistryCopy", "imageUrl", "onChemistryFullscreen", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnswerAttemptFragmentV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$initTeXCallBack$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3507:1\n1#2:3508\n*E\n"})
public final class AnswerAttemptFragmentV9$initTeXCallBack$1 implements TeXViewV4.Callback {
    public final /* synthetic */ AnswerAttemptFragmentV9 a;

    public AnswerAttemptFragmentV9$initTeXCallBack$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9) {
        this.a = answerAttemptFragmentV9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit e(AnswerAttemptFragmentV9 answerAttemptFragmentV9, boolean z) throws JSONException {
        if (answerAttemptFragmentV9.isActive()) {
            ((AnswerAttemptV9ViewModel) answerAttemptFragmentV9.getMViewModel()).setFeedback("0", answerAttemptFragmentV9.H0(), Integer.valueOf(answerAttemptFragmentV9.B0()));
            TeXViewV4 teXViewV4 = answerAttemptFragmentV9.texViewV4;
            if (teXViewV4 != null) {
                teXViewV4.updateHelpfulSolutionFeedback("0");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit f(AnswerAttemptFragmentV9 answerAttemptFragmentV9, boolean z) throws JSONException {
        if (answerAttemptFragmentV9.isActive()) {
            ((AnswerAttemptV9ViewModel) answerAttemptFragmentV9.getMViewModel()).setFeedback("1", answerAttemptFragmentV9.H0(), Integer.valueOf(answerAttemptFragmentV9.B0()));
            TeXViewV4 teXViewV4 = answerAttemptFragmentV9.texViewV4;
            if (teXViewV4 != null) {
                teXViewV4.updateHelpfulSolutionFeedback("1");
            }
        }
        return Unit.INSTANCE;
    }

    public static final void g(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str, Map map, List list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        if (z) {
            answerAttemptFragmentV9.H2(str, map);
        } else {
            answerAttemptFragmentV9.t1(str, IllustrationVideoHelper.REASON_PERMISSION_DENIED, map);
        }
    }

    public static final Unit h(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "contentText");
        if (!answerAttemptFragmentV9.isActive()) {
            return Unit.INSTANCE;
        }
        FragmentActivity activity = answerAttemptFragmentV9.getActivity();
        if (activity != null) {
            LifecycleOwner viewLifecycleOwner = answerAttemptFragmentV9.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$initTeXCallBack$1$onStepAskClick$2$1$1(answerAttemptFragmentV9, str, str2, activity, null), 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onAnnotationSelected(String annoId) {
        Intrinsics.checkNotNullParameter(annoId, "annoId");
        if (this.a.isActive()) {
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            Map<String, ? extends Object> mapI0 = this.a.I0();
            mapI0.put("source", "solutionSteps");
            Unit unit = Unit.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.solution_keyword_click, mapI0);
            this.a.B1(annoId);
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onAskHistoryClick() {
        FragmentActivity activity;
        if (this.a.isActive() && (activity = this.a.getActivity()) != null) {
            AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.a;
            LifecycleOwner viewLifecycleOwner = answerAttemptFragmentV9.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$initTeXCallBack$1$onAskHistoryClick$1$1(answerAttemptFragmentV9, activity, null), 2, (Object) null);
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onChemistryCopy(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        if (this.a.isActive()) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.chem_structure_copy_tap, this.a.I0());
            LifecycleOwner viewLifecycleOwner = this.a.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$initTeXCallBack$1$onChemistryCopy$1(this.a, imageUrl, null), 2, (Object) null);
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onChemistryFullscreen(String imageUrl) {
        Activity activity;
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        if (this.a.isActive() && (activity = this.a.getActivity()) != null) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.chem_structure_expand_tap, this.a.I0());
            CloseParams closeParams = new CloseParams();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) ScreenUtils.dp2px(activity, 24.0f), (int) ScreenUtils.dp2px(activity, 24.0f));
            layoutParams.gravity = 8388659;
            layoutParams.setMarginStart((int) ScreenUtils.dp2px(activity, 14.0f));
            Integer numValueOf = Integer.valueOf(NotchModeUtil.INSTANCE.getNotchHeight(activity));
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            layoutParams.topMargin = numValueOf != null ? numValueOf.intValue() : (int) ScreenUtils.dp2px(activity, 32.0f);
            closeParams.setCloseLayoutParams(layoutParams);
            OpenImage.with(activity).setNoneClickView().setShowClose(closeParams).setSrcImageViewScaleType(ImageView.ScaleType.FIT_CENTER, true).setImageUrlList(CollectionsKt.listOf(imageUrl), MediaType.IMAGE).setClickPosition(0).show();
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onCompatSolveContentDispatched() {
        this.a.x1();
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onCopyText(String clickType, String content, String id) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (this.a.isActive() && content != null) {
            Object systemService = this.a.requireContext().getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("answer", content));
            ToastUtils.showShort(R.string.copy_text);
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onGraphFullScreenClick(String graphDataJson) {
        Context activity;
        Intrinsics.checkNotNullParameter(graphDataJson, "graphDataJson");
        if (this.a.isActive() && (activity = this.a.getActivity()) != null) {
            AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.a;
            GraphActivity.INSTANCE.start(activity, graphDataJson);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_Click, answerAttemptFragmentV9.I0());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onGraphLoadError() {
        if (this.a.isActive()) {
            ((LayoutAnswerAttemptPlaceholderV9Binding) this.a.getMDatabind()).animationLayout.setVisibility(8);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_Load_Graph_Error, this.a.I0());
            LogUtils.INSTANCE.debugInfo(this.a.TAG, "画图题加载失败");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onGraphTypingComplete() {
        if (this.a.isActive()) {
            ((LayoutAnswerAttemptPlaceholderV9Binding) this.a.getMDatabind()).animationLayout.setVisibility(8);
            LogUtils.INSTANCE.debugInfo(this.a.TAG, "画图题渲染完成");
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onH5Analytics(JSONObject payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.a.X1(payload);
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onH5StepAsk(String clickType, String stepTitle, String stepContent, Integer questionNumber, Integer stepNumber) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (this.a.isActive()) {
            if (ThirdPartyModelUsageTracker.INSTANCE.shouldLockFollowup(this.a.H0())) {
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) activity, VipBuyMoreAIActivity.FROM_ANSWER_STEP, true, false, 8, (Object) null);
                    return;
                }
                return;
            }
            FragmentActivity activity2 = this.a.getActivity();
            if (activity2 != null) {
                AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.a;
                LifecycleOwner viewLifecycleOwner = answerAttemptFragmentV9.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$initTeXCallBack$1$onH5StepAsk$2$1(answerAttemptFragmentV9, activity2, stepTitle, stepContent, null), 2, (Object) null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onHelpfulSolutionNoClick() {
        if (this.a.isActive()) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Solving_PageEnter_nohelp_click, this.a.I0());
            AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) this.a.getMViewModel();
            String strH0 = this.a.H0();
            int iB0 = this.a.B0();
            String strA0 = this.a.A0();
            final AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.a;
            answerAttemptV9ViewModel.questionFeedback(strH0, "0", iB0, strA0, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.e1
                public final Object invoke(Object obj) {
                    return AnswerAttemptFragmentV9$initTeXCallBack$1.e(answerAttemptFragmentV9, ((Boolean) obj).booleanValue());
                }
            });
            this.a.l2();
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onHelpfulSolutionTellClick() {
        if (this.a.isActive()) {
            this.a.l2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onHelpfulSolutionYesClick() {
        if (this.a.isActive()) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Solving_PageEnter_helpful_click, this.a.I0());
            AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) this.a.getMViewModel();
            String strH0 = this.a.H0();
            int iB0 = this.a.B0();
            String strA0 = this.a.A0();
            final AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.a;
            answerAttemptV9ViewModel.questionFeedback(strH0, "1", iB0, strA0, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.h1
                public final Object invoke(Object obj) {
                    return AnswerAttemptFragmentV9$initTeXCallBack$1.f(answerAttemptFragmentV9, ((Boolean) obj).booleanValue());
                }
            });
            this.a.s2();
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onIllustrationDownload(final String url) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.a.isActive() && (activity = this.a.getActivity()) != null) {
            final Map<String, ? extends Object> map = MapsKt.toMap(this.a.I0());
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.animation_download_tap, map);
            if (!IllustrationVideoHelper.INSTANCE.needsLegacyStoragePermission()) {
                this.a.H2(url, map);
                return;
            }
            XXPermissions xXPermissionsPermission = XXPermissions.with(activity).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
            final AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.a;
            xXPermissionsPermission.request(new OnPermissionCallback() { // from class: com.mathsolvenow.panda.ui.detail.v9.g1
                public final void onGranted(List list, boolean z) {
                    AnswerAttemptFragmentV9$initTeXCallBack$1.g(answerAttemptFragmentV9, url, map, list, z);
                }
            });
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onIllustrationFullscreen(String url) {
        Context activity;
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.a.isActive() && (activity = this.a.getActivity()) != null) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.animation_expand_tap, this.a.I0());
            AnimatedVideoFullscreenActivity.INSTANCE.start(activity, url);
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onImageGalleryClick(int index, String url) {
        if (this.a.isActive()) {
            this.a.T0(index, url);
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onJsxGraphFullscreen(String containerId, String scriptContent) {
        Context activity;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(scriptContent, "scriptContent");
        if (this.a.isActive() && (activity = this.a.getActivity()) != null) {
            AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.a;
            ChartFullscreenActivity.INSTANCE.start(activity, "jsxgraph", scriptContent);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_Click, answerAttemptFragmentV9.I0());
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onPageFinished() {
        TeXViewV4.Callback.DefaultImpls.onPageFinished(this);
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onPlotlyFullscreen(String containerId, String scriptContent) {
        Context activity;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(scriptContent, "scriptContent");
        if (this.a.isActive() && (activity = this.a.getActivity()) != null) {
            AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.a;
            ChartFullscreenActivity.INSTANCE.start(activity, "plotly", scriptContent);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_Click, answerAttemptFragmentV9.I0());
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onReady() {
        if (this.a.isActive()) {
            LogUtils.INSTANCE.debugInfo(this.a.TAG, "TeXViewV4 onReady");
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onRenderProcessGone(boolean didCrash) {
        SolveyStreamDetailActivityV9 activity = this.a.getActivity();
        SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
        if (solveyStreamDetailActivityV9 != null) {
            solveyStreamDetailActivityV9.onCompatWebViewRenderProcessGone(this.a.A0(), didCrash);
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onScrollToOffset(int i, boolean z) {
        TeXViewV4.Callback.DefaultImpls.onScrollToOffset(this, i, z);
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onSectionTabClick(String tabKey, String tabTitle) {
        if (this.a.isActive()) {
            SolveyStreamDetailActivityV9 activity = this.a.getActivity();
            SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
            if (solveyStreamDetailActivityV9 != null) {
                solveyStreamDetailActivityV9.onSectionTabClickFromH5(tabKey, tabTitle);
            }
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onStepAskClick(String titleStepId, final String titleContent, String contentStepId) {
        if (!this.a.isActive() || titleStepId == null) {
            return;
        }
        if (ThirdPartyModelUsageTracker.INSTANCE.shouldLockFollowup(this.a.H0())) {
            FragmentActivity activity = this.a.getActivity();
            if (activity != null) {
                VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) activity, VipBuyMoreAIActivity.FROM_ANSWER_STEP, true, false, 8, (Object) null);
                return;
            }
            return;
        }
        if (contentStepId == null || contentStepId.length() == 0) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Followup_Step_Clicked, this.a.I0());
            return;
        }
        TeXViewV4 teXViewV4 = this.a.texViewV4;
        if (teXViewV4 != null) {
            final AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.a;
            teXViewV4.getStepContentText(contentStepId, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.f1
                public final Object invoke(Object obj) {
                    return AnswerAttemptFragmentV9$initTeXCallBack$1.h(answerAttemptFragmentV9, titleContent, (String) obj);
                }
            });
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onStepComplete() {
        LogUtils.INSTANCE.debugInfo(this.a.TAG, "TeXViewV4 onStepComplete");
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onTableFullscreen(String tableHtml) {
        Context activity;
        Intrinsics.checkNotNullParameter(tableHtml, "tableHtml");
        if (this.a.isActive() && (activity = this.a.getActivity()) != null) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.param_table_view_full_click, this.a.I0());
            TableFullscreenActivity.INSTANCE.start(activity, tableHtml);
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onTypingComplete() throws JSONException {
        if (this.a.isActive()) {
            LogUtils.INSTANCE.debugInfo(this.a.TAG, "TeXViewV4 onTypingComplete - 渲染完成");
            SolveyStreamDetailActivityV9 activity = this.a.getActivity();
            SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = activity instanceof SolveyStreamDetailActivityV9 ? activity : null;
            if (solveyStreamDetailActivityV9 != null) {
                solveyStreamDetailActivityV9.setPageShowFinalTime();
            }
            boolean zIsPlusUser = CacheUtil.INSTANCE.isPlusUser();
            TeXViewV4 teXViewV4 = this.a.texViewV4;
            if (teXViewV4 != null) {
                teXViewV4.createUpgradeVip(!zIsPlusUser);
            }
            this.a.U2();
            LifecycleOwner viewLifecycleOwner = this.a.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new AnswerAttemptFragmentV9$initTeXCallBack$1$onTypingComplete$1(this.a, null), 2, (Object) null);
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onUpgradeVipClick() {
        FragmentActivity activity;
        if (this.a.isActive() && (activity = this.a.getActivity()) != null) {
            AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.a;
            VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) activity, VipBuyMoreAIActivity.FROM_ANSWER, false, false, 12, (Object) null);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Page_Plus_Entry_Click, answerAttemptFragmentV9.I0());
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onVideoEntryClick(String cardStatus) {
        Intrinsics.checkNotNullParameter(cardStatus, "cardStatus");
        if (this.a.isActive()) {
            this.a.b1(cardStatus);
        }
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onHelpfulSolutionVisible() {
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onReAnswerClick() {
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onHeightChange(int height) {
    }

    @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
    public void onStepAsk(String qid, String stepId, String title, String content, int stepHeight) {
    }
}
