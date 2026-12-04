package com.mathsolvenow.panda.ui.detail.v9.media;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.TeXViewV4;
import com.mathsolvenow.panda.databinding.ActivityVisualAnnotationFullscreenBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: VisualAnnotationFullscreenActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenActivity$renderAnnotationSteps$1", f = "VisualAnnotationFullscreenActivity.kt", i = {}, l = {395}, m = "invokeSuspend", n = {}, s = {})
public final class VisualAnnotationFullscreenActivity$renderAnnotationSteps$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VisualAnnotationFullscreenActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualAnnotationFullscreenActivity$renderAnnotationSteps$1(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity, Continuation<? super VisualAnnotationFullscreenActivity$renderAnnotationSteps$1> continuation) {
        super(2, continuation);
        this.this$0 = visualAnnotationFullscreenActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VisualAnnotationFullscreenActivity$renderAnnotationSteps$1(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VisualAnnotationFullscreenViewModel visualAnnotationFullscreenViewModel = (VisualAnnotationFullscreenViewModel) this.this$0.getMViewModel();
            String strN = this.this$0.N();
            boolean zIsDarkMode = AppearanceManager.INSTANCE.isDarkMode(this.this$0);
            String language = LanguageUtil.INSTANCE.getLanguage();
            int i2 = this.this$0.getResources().getDisplayMetrics().widthPixels;
            String str = this.this$0.com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenActivity.RESULT_SELECTED_ANNOTATION_ID java.lang.String;
            this.label = 1;
            obj = visualAnnotationFullscreenViewModel.buildAnnotationSolveContent(strN, zIsDarkMode, language, i2, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            return Unit.INSTANCE;
        }
        if (jSONObject != null) {
            ((ActivityVisualAnnotationFullscreenBinding) this.this$0.getMDatabind()).annotationWebContainer.setVisibility(0);
            TeXViewV4.renderCompatHistorySolveContent$default(((ActivityVisualAnnotationFullscreenBinding) this.this$0.getMDatabind()).annotationWebView, jSONObject, false, 2, null);
            return Unit.INSTANCE;
        }
        LogUtils.INSTANCE.debugInfo("VisualAnnotation", "Visual Annotation steps content empty: answerId=" + this.this$0.N());
        ((ActivityVisualAnnotationFullscreenBinding) this.this$0.getMDatabind()).annotationWebContainer.setVisibility(8);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
