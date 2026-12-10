package com.mathsolvenow.panda.app.service;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.data.model.bean.JPushMessageBean;
import com.mathsolvenow.panda.data.model.bean.RefreshReason;
import com.mathsolvenow.panda.ui.detail.v9.ChartFullscreenActivity;
import com.mathsolvenow.panda.ui.detail.v9.media.ImageGalleryFullscreenActivity;
import com.mathsolvenow.panda.ui.detail.v9.media.QuestionVideoFullscreenActivity;
import com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenActivity;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.tapadoo.alerter.Alerter;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PushBannerPresenter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/app/service/PushBannerPresenter;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;", "message", "", "showAppAlert", "(Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;)V", "Lcom/mathsolvenow/panda/app/service/VisualAnnotationBannerPayload;", "payload", "showVisualAnnotationBanner", "(Lcom/mathsolvenow/panda/app/service/VisualAnnotationBannerPayload;)V", "showQuestionVideoBannerIfReady", "(Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleRefreshReason", "", "e", "(Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;)I", "", "f", "()Z", "h", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PushBannerPresenter {

    @NotNull
    public static final PushBannerPresenter INSTANCE = new PushBannerPresenter();

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.PushBannerPresenter$showQuestionVideoBannerIfReady$1, reason: invalid class name */
    /* JADX INFO: compiled from: PushBannerPresenter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.PushBannerPresenter", f = "PushBannerPresenter.kt", i = {0, 0}, l = {103}, m = "showQuestionVideoBannerIfReady", n = {"this", "message"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PushBannerPresenter.this.showQuestionVideoBannerIfReady(null, this);
        }
    }

    public static final void g(JPushMessageBean jPushMessageBean, View view) {
        PushNavigationHandler pushNavigationHandler = PushNavigationHandler.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PushNavigationHandler.handleClickEvent$default(pushNavigationHandler, context, jPushMessageBean, null, 4, null);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Finish_Push_Click, MapsKt.mapOf(TuplesKt.to("question_id", jPushMessageBean.getExtras().getQuestionId())));
    }

    public static final void i(JPushMessageBean jPushMessageBean, View view) {
        PushNavigationHandler pushNavigationHandler = PushNavigationHandler.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        pushNavigationHandler.handleClickEvent(context, jPushMessageBean, RefreshReason.CHEMISTRY_DRAWING);
    }

    public static final void j(Activity activity, JPushMessageBean jPushMessageBean, View view) {
        PushNavigationHandler.INSTANCE.openQuestionFromVideoBanner(activity, jPushMessageBean);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.video_success_banner_click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, jPushMessageBean.getExtras().getQuestionId())));
    }

    public static final void k(Activity activity, VisualAnnotationBannerPayload visualAnnotationBannerPayload, View view) {
        PushNavigationHandler.INSTANCE.openVisualAnnotationFromBanner(activity, visualAnnotationBannerPayload);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.annotation_success_banner_click, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, visualAnnotationBannerPayload.getQuestionId()), TuplesKt.to("answerId", visualAnnotationBannerPayload.getAnswerId())}));
    }

    public final int e(JPushMessageBean message) {
        if (message.getExtras().getMessageType() != CustomMessageType.solve.getValue()) {
            CustomMessageType.aitutor.getValue();
            return R.mipmap.ic_alert_aitutor_success;
        }
        int requestStatus = message.getExtras().getRequestStatus();
        if (requestStatus == SolvedProblemStatus.SUCCESS.getValue()) {
            return R.mipmap.ic_alert_solvi_success;
        }
        return requestStatus == SolvedProblemStatus.FAIL.getValue() ? R.mipmap.ic_alert_solvi_fail : R.mipmap.ic_alert_solvi_unsolved;
    }

    public final boolean f() {
        Activity mCurrentActivity = App.INSTANCE.getMCurrentActivity();
        return ((mCurrentActivity instanceof QuestionVideoFullscreenActivity) || (mCurrentActivity instanceof ImageGalleryFullscreenActivity) || (mCurrentActivity instanceof VisualAnnotationFullscreenActivity) || (mCurrentActivity instanceof ChartFullscreenActivity)) ? false : true;
    }

    public final void h(final JPushMessageBean message) {
        Activity mCurrentActivity = App.INSTANCE.getMCurrentActivity();
        if (mCurrentActivity != null) {
            try {
                Alerter alerterCreate = Alerter.Companion.create(mCurrentActivity, R.layout.layout_app_alert);
                alerterCreate.setBackgroundColorRes(R.color.transparent);
                alerterCreate.enableClickAnimation(false);
                View layoutContainer = alerterCreate.getLayoutContainer();
                if (layoutContainer != null) {
                    TextView textView = (TextView) layoutContainer.findViewById(2131363429);
                    if (textView != null) {
                        textView.setText("🧬 " + mCurrentActivity.getString(R.string.push_chem_banner_title));
                    }
                    TextView textView2 = (TextView) layoutContainer.findViewById(2131362166);
                    if (textView2 != null) {
                        textView2.setText(mCurrentActivity.getString(R.string.push_chem_banner_subtitle));
                    }
                    ImageView imageView = (ImageView) layoutContainer.findViewById(2131362427);
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                }
                alerterCreate.enableSwipeToDismiss();
                alerterCreate.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.app.service.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PushBannerPresenter.i(message, view);
                    }
                });
                alerterCreate.show();
            } catch (Exception e) {
                e.printStackTrace();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void handleRefreshReason(@NotNull JPushMessageBean message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if ((App.INSTANCE.getMCurrentActivity() instanceof MainActivity) && Intrinsics.areEqual(message.getExtras().getRefreshReason(), RefreshReason.CHEMISTRY_DRAWING.getValue())) {
            h(message);
        }
    }

    public final void showAppAlert(@NotNull final JPushMessageBean message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!SetsKt.setOf(new Integer[]{Integer.valueOf(CustomMessageType.solve.getValue()), Integer.valueOf(CustomMessageType.aitutor.getValue())}).contains(Integer.valueOf(message.getExtras().getMessageType())) || message.getTitle().length() == 0 || message.getContent().length() == 0) {
            return;
        }
        int iE = e(message);
        Activity mCurrentActivity = App.INSTANCE.getMCurrentActivity();
        if (mCurrentActivity != null) {
            try {
                Alerter alerterCreate = Alerter.Companion.create(mCurrentActivity, R.layout.layout_app_alert);
                alerterCreate.setBackgroundColorRes(R.color.transparent);
                alerterCreate.enableClickAnimation(false);
                View layoutContainer = alerterCreate.getLayoutContainer();
                if (layoutContainer != null) {
                    TextView textView = (TextView) layoutContainer.findViewById(2131363429);
                    if (textView != null) {
                        textView.setText(message.getTitle());
                    }
                    TextView textView2 = (TextView) layoutContainer.findViewById(2131362166);
                    if (textView2 != null) {
                        textView2.setText(message.getContent());
                    }
                    ImageView imageView = (ImageView) layoutContainer.findViewById(2131362427);
                    if (imageView != null) {
                        imageView.setImageResource(iE);
                    }
                }
                alerterCreate.enableSwipeToDismiss();
                alerterCreate.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.app.service.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PushBannerPresenter.g(message, view);
                    }
                });
                alerterCreate.show();
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Finish_Push_Show, MapsKt.mapOf(TuplesKt.to("question_id", message.getExtras().getQuestionId())));
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                String message2 = e.getMessage();
                if (message2 != null) {
                    if (message2.length() > 150) {
                        message2 = message2.substring(0, 150);
                        Intrinsics.checkNotNullExpressionValue(message2, "substring(...)");
                    }
                    FirebaseLogger.INSTANCE.logEvent("in_app_alerter_err", MapsKt.mapOf(TuplesKt.to("err_msg", message2)));
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object showQuestionVideoBannerIfReady(@NotNull final JPushMessageBean jPushMessageBean, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        PushBannerPresenter pushBannerPresenter;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objIsQuestionVideoReady = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsQuestionVideoReady);
            JPushSolveDataRepository jPushSolveDataRepository = JPushSolveDataRepository.INSTANCE;
            String questionId = jPushMessageBean.getExtras().getQuestionId();
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = jPushMessageBean;
            anonymousClass1.label = 1;
            objIsQuestionVideoReady = jPushSolveDataRepository.isQuestionVideoReady(questionId, anonymousClass1);
            if (objIsQuestionVideoReady == coroutine_suspended) {
                return coroutine_suspended;
            }
            pushBannerPresenter = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jPushMessageBean = (JPushMessageBean) anonymousClass1.L$1;
            pushBannerPresenter = (PushBannerPresenter) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objIsQuestionVideoReady);
        }
        if (!((Boolean) objIsQuestionVideoReady).booleanValue()) {
            return Unit.INSTANCE;
        }
        if (!pushBannerPresenter.f()) {
            return Unit.INSTANCE;
        }
        final Activity mCurrentActivity = App.INSTANCE.getMCurrentActivity();
        if (mCurrentActivity != null) {
            try {
                Alerter alerterCreate = Alerter.Companion.create(mCurrentActivity, R.layout.layout_app_alert);
                alerterCreate.setBackgroundColorRes(R.color.transparent);
                alerterCreate.enableClickAnimation(false);
                View layoutContainer = alerterCreate.getLayoutContainer();
                if (layoutContainer != null) {
                    TextView textView = (TextView) layoutContainer.findViewById(2131363429);
                    if (textView != null) {
                        textView.setText("✅️ " + mCurrentActivity.getString(R.string.video_success_banner_title));
                    }
                    TextView textView2 = (TextView) layoutContainer.findViewById(2131362166);
                    if (textView2 != null) {
                        textView2.setText(mCurrentActivity.getString(R.string.video_success_banner_subtitle));
                    }
                    ImageView imageView = (ImageView) layoutContainer.findViewById(2131362427);
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                }
                alerterCreate.enableSwipeToDismiss();
                alerterCreate.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.app.service.i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PushBannerPresenter.j(mCurrentActivity, jPushMessageBean, view);
                    }
                });
                alerterCreate.show();
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.video_success_banner_expose, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, jPushMessageBean.getExtras().getQuestionId())));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return Unit.INSTANCE;
    }

    public final void showVisualAnnotationBanner(@NotNull final VisualAnnotationBannerPayload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        final Activity mCurrentActivity = App.INSTANCE.getMCurrentActivity();
        if (mCurrentActivity != null) {
            try {
                Alerter alerterCreate = Alerter.Companion.create(mCurrentActivity, R.layout.layout_app_alert);
                alerterCreate.setBackgroundColorRes(R.color.transparent);
                alerterCreate.enableClickAnimation(false);
                View layoutContainer = alerterCreate.getLayoutContainer();
                if (layoutContainer != null) {
                    TextView textView = (TextView) layoutContainer.findViewById(2131363429);
                    if (textView != null) {
                        textView.setText("✅️ " + mCurrentActivity.getString(R.string.annotation_banner_title));
                    }
                    TextView textView2 = (TextView) layoutContainer.findViewById(2131362166);
                    if (textView2 != null) {
                        textView2.setText(mCurrentActivity.getString(R.string.annotation_banner_desc));
                    }
                    ImageView imageView = (ImageView) layoutContainer.findViewById(2131362427);
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                }
                alerterCreate.enableSwipeToDismiss();
                alerterCreate.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.app.service.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PushBannerPresenter.k(mCurrentActivity, payload, view);
                    }
                });
                alerterCreate.show();
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.annotation_success_banner_expose, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, payload.getQuestionId()), TuplesKt.to("answerId", payload.getAnswerId())}));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
