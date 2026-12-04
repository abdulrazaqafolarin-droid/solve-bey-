package com.mathsolvenow.panda.ui.examprep;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.base.BaseVbActivity;
import com.mathsolvenow.panda.databinding.ActivityExamPrepBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseVbActivity;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityExamPrepBinding;", "<init>", "()V", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepActivity.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final class ExamPrepActivity extends BaseVbActivity<BaseViewModel, ActivityExamPrepBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ExamPrepActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepActivity$Companion;", "", "<init>", "()V", "start", "", "context", "Landroid/content/Context;", "epId", "", "route", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExamPrepActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepActivity.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void start$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            companion.start(context, str);
        }

        public final void start(@NotNull Context context, @Nullable String epId) {
            ExamPrepRoute examPrepRouteCreate;
            Intrinsics.checkNotNullParameter(context, "context");
            if (epId == null || (examPrepRouteCreate = ExamPrepRoute.INSTANCE.plan(new ExamPrepLocation(epId, null, null, null, null, null, null, null, 254, null))) == null) {
                examPrepRouteCreate = ExamPrepRoute.INSTANCE.create();
            }
            start(context, examPrepRouteCreate);
        }

        public Companion() {
        }

        public final void start(@NotNull Context context, @NotNull ExamPrepRoute route) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(route, "route");
            context.startActivity(new Intent(context, (Class<?>) ExamPrepActivity.class).putExtras(route.bundle()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        ActivityExamPrepBinding activityExamPrepBinding = (ActivityExamPrepBinding) getMViewBind();
        if (savedInstanceState == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            int id = activityExamPrepBinding.epHost.getId();
            ExamPrepFragment examPrepFragment = new ExamPrepFragment();
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            examPrepFragment.setArguments(new Bundle(extras));
            Unit unit = Unit.INSTANCE;
            fragmentTransactionBeginTransaction.replace(id, examPrepFragment).commit();
        }
    }
}
