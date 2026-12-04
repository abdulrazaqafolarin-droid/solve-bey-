package com.mathsolvenow.panda.ui.studyset;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.DialogStudySetSourcesBinding;
import com.mathsolvenow.panda.databinding.ItemStudySetSourceBinding;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import com.mathsolvenow.panda.ui.main.home.HomeBottomSheet;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetSourceSheet.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetSourceSheet;", "Lcom/mathsolvenow/panda/ui/main/home/HomeBottomSheet;", "Lcom/mathsolvenow/panda/databinding/DialogStudySetSourcesBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "inflateBinding", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/mathsolvenow/panda/databinding/DialogStudySetSourcesBinding;", "Landroid/content/DialogInterface;", "dialog", "", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "state", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "chosen", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetSourceSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetSourceSheet.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetSourceSheet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,78:1\n1869#2:79\n1870#2:82\n256#3,2:80\n*S KotlinDebug\n*F\n+ 1 StudySetSourceSheet.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetSourceSheet\n*L\n58#1:79\n58#1:82\n61#1:80,2\n*E\n"})
public final class StudySetSourceSheet extends HomeBottomSheet<DialogStudySetSourcesBinding> {

    @NotNull
    public static final String CANCELLED = "studySetCreateCancelled";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String RESULT = "studySetCreateSource";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean chosen;

    /* JADX INFO: compiled from: StudySetSourceSheet.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetSourceSheet$Companion;", "", "<init>", "()V", "CANCELLED", "", "RESULT", "TAG", "show", "", "manager", "Landroidx/fragment/app/FragmentManager;", "uid", "entrance", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStudySetSourceSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetSourceSheet.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetSourceSheet$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1#2:79\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void show(@NotNull FragmentManager manager, @NotNull String uid, @NotNull String entrance) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(entrance, "entrance");
            if (manager.isStateSaved() || manager.findFragmentByTag("studySetSourceSheet") != null) {
                return;
            }
            StudySetSourceSheet studySetSourceSheet = new StudySetSourceSheet();
            Bundle bundle = new Bundle();
            bundle.putString("uid", uid);
            bundle.putString("entrance", entrance);
            studySetSourceSheet.setArguments(bundle);
            studySetSourceSheet.show(manager, "studySetSourceSheet");
        }

        public Companion() {
        }
    }

    public static final void g(String str, StudySetSourceSheet studySetSourceSheet, String str2, String str3, View view) {
        if (!AppWebSessions.INSTANCE.isCurrentUser(str)) {
            studySetSourceSheet.dismiss();
            return;
        }
        if (studySetSourceSheet.chosen) {
            return;
        }
        studySetSourceSheet.chosen = true;
        new StudySetCreationAnalytics(null, 1, null).sourceChosen(str2);
        FragmentManager parentFragmentManager = studySetSourceSheet.getParentFragmentManager();
        Bundle bundle = new Bundle();
        bundle.putString("uid", str);
        bundle.putString("entrance", str3);
        bundle.putString("source", str2);
        Unit unit = Unit.INSTANCE;
        parentFragmentManager.setFragmentResult(RESULT, bundle);
        studySetSourceSheet.dismiss();
    }

    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.chosen) {
            getParentFragmentManager().setFragmentResult(CANCELLED, Bundle.EMPTY);
        }
        super/*androidx.fragment.app.DialogFragment*/.onCancel(dialog);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle state) {
        final String string;
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        final String string2 = arguments != null ? arguments.getString("uid") : null;
        if (string2 == null) {
            string2 = "";
        }
        if (!AppWebSessions.INSTANCE.isCurrentUser(string2)) {
            dismiss();
            return;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("entrance")) == null) {
            string = "guide";
        }
        getBinding().title.setText(Intrinsics.areEqual(string, "flashcards") ? R.string.ss_create_flashcards : Intrinsics.areEqual(string, "quiz") ? R.string.ss_create_quiz : R.string.ss_create_guide);
        for (Triple triple : CollectionsKt.listOf(new Triple[]{new Triple("files", Integer.valueOf(R.drawable.ss_create_file), Integer.valueOf(R.string.ss_create_files)), new Triple("photos", Integer.valueOf(R.drawable.ss_create_camera), Integer.valueOf(R.string.ss_create_camera_photos)), new Triple("drive", Integer.valueOf(R.drawable.ss_create_drive), Integer.valueOf(R.string.ss_create_drive))})) {
            final String str = (String) triple.component1();
            int iIntValue = ((Number) triple.component2()).intValue();
            int iIntValue2 = ((Number) triple.component3()).intValue();
            int i = 0;
            ItemStudySetSourceBinding itemStudySetSourceBindingInflate = ItemStudySetSourceBinding.inflate(getLayoutInflater(), getBinding().sources, false);
            Intrinsics.checkNotNullExpressionValue(itemStudySetSourceBindingInflate, "inflate(...)");
            itemStudySetSourceBindingInflate.icon.setImageResource(iIntValue);
            itemStudySetSourceBindingInflate.title.setText(iIntValue2);
            AppCompatTextView appCompatTextView = itemStudySetSourceBindingInflate.subtitle;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "subtitle");
            if (!Intrinsics.areEqual(str, "files")) {
                i = 8;
            }
            appCompatTextView.setVisibility(i);
            itemStudySetSourceBindingInflate.subtitle.setText(R.string.ss_create_formats);
            itemStudySetSourceBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.d2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StudySetSourceSheet.g(string2, this, str, string, view2);
                }
            });
            getBinding().sources.addView(itemStudySetSourceBindingInflate.getRoot());
        }
    }

    @Override // com.mathsolvenow.panda.ui.main.home.HomeBottomSheet
    @NotNull
    public DialogStudySetSourcesBinding inflateBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogStudySetSourcesBinding dialogStudySetSourcesBindingInflate = DialogStudySetSourcesBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogStudySetSourcesBindingInflate, "inflate(...)");
        return dialogStudySetSourcesBindingInflate;
    }
}
