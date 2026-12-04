package com.mathsolvenow.panda.ui.studyset;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.FileProvider;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.gson.JsonArray;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetMaterialPicker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\b\b\u0002\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0018058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107¨\u0006;"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetMaterialPicker;", "", "Landroidx/activity/ComponentActivity;", "activity", "Lkotlin/Function0;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetNativeOperations;", "operations", "", "current", "<init>", "(Landroidx/activity/ComponentActivity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "id", "source", "", "pick", "(Ljava/lang/String;Ljava/lang/String;)V", "cancel", "(Ljava/lang/String;)V", "cancelCurrent", "()V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Ljava/io/File;", "file", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "j", "(Ljava/io/File;)Landroid/net/Uri;", "action", "h", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "", "uris", "respond", "e", "(Ljava/util/List;Z)V", "a", "Landroidx/activity/ComponentActivity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", V9EventType.Command.PENDING, "Z", "cancelled", "f", "Ljava/io/File;", "photo", "Lkotlinx/coroutines/Job;", "g", "Lkotlinx/coroutines/Job;", "registration", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "Landroidx/activity/result/ActivityResultLauncher;", "documents", "i", "camera", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetMaterialPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetMaterialPicker.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetMaterialPicker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1#2:103\n1563#3:104\n1634#3,3:105\n*S KotlinDebug\n*F\n+ 1 StudySetMaterialPicker.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetMaterialPicker\n*L\n29#1:104\n29#1:105,3\n*E\n"})
public final class StudySetMaterialPicker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ComponentActivity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<StudySetNativeOperations> operations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> current;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public String pending;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean cancelled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public File photo;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Job registration;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> documents;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Uri> camera;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetMaterialPicker$pick$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetMaterialPicker.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/mathsolvenow/panda/ui/studyset/StudySetMaterialPicker$pick$1", "Lcom/hjq/permissions/OnPermissionCallback;", "onGranted", "", "permissions", "", "", "allGranted", "", "onDenied", "doNotAskAgain", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStudySetMaterialPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetMaterialPicker.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetMaterialPicker$pick$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
    public static final class AnonymousClass1 implements OnPermissionCallback {
        public final /* synthetic */ String b;

        public AnonymousClass1(String str) {
            this.b = str;
        }

        public static final Unit b(StudySetMaterialPicker studySetMaterialPicker) {
            File file = new File(studySetMaterialPicker.activity.getCacheDir(), "ep_camera");
            file.mkdirs();
            Unit unit = Unit.INSTANCE;
            studySetMaterialPicker.photo = File.createTempFile("StudySet-", ".jpg", file);
            ActivityResultLauncher activityResultLauncher = studySetMaterialPicker.camera;
            File file2 = studySetMaterialPicker.photo;
            if (file2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Uri uriJ = studySetMaterialPicker.j(file2);
            Intrinsics.checkNotNullExpressionValue(uriJ, "access$uri(...)");
            activityResultLauncher.launch(uriJ);
            return Unit.INSTANCE;
        }

        public void onDenied(List<String> permissions, boolean doNotAskAgain) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (Intrinsics.areEqual(StudySetMaterialPicker.this.pending, this.b)) {
                StudySetNativeOperations studySetNativeOperations = (StudySetNativeOperations) StudySetMaterialPicker.this.operations.invoke();
                if (studySetNativeOperations != null) {
                    studySetNativeOperations.failure(this.b, "PERMISSION_DENIED");
                }
                StudySetMaterialPicker.this.e(CollectionsKt.emptyList(), false);
            }
        }

        public void onGranted(List<String> permissions, boolean allGranted) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (!allGranted || !Intrinsics.areEqual(StudySetMaterialPicker.this.pending, this.b) || StudySetMaterialPicker.this.cancelled || !((Boolean) StudySetMaterialPicker.this.current.invoke()).booleanValue()) {
                StudySetMaterialPicker.f(StudySetMaterialPicker.this, CollectionsKt.emptyList(), false, 2, null);
            } else {
                final StudySetMaterialPicker studySetMaterialPicker = StudySetMaterialPicker.this;
                studySetMaterialPicker.h(this.b, new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.s1
                    public final Object invoke() {
                        return StudySetMaterialPicker.AnonymousClass1.b(studySetMaterialPicker);
                    }
                });
            }
        }
    }

    public StudySetMaterialPicker(@NotNull ComponentActivity componentActivity, @NotNull Function0<StudySetNativeOperations> function0, @NotNull Function0<Boolean> function1) {
        Intrinsics.checkNotNullParameter(componentActivity, "activity");
        Intrinsics.checkNotNullParameter(function0, "operations");
        Intrinsics.checkNotNullParameter(function1, "current");
        this.activity = componentActivity;
        this.operations = function0;
        this.current = function1;
        this.documents = componentActivity.registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.studyset.q1
            public final void onActivityResult(Object obj) {
                StudySetMaterialPicker.g(this.a, (ActivityResult) obj);
            }
        });
        this.camera = componentActivity.registerForActivityResult(new ActivityResultContracts.TakePicture(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.studyset.r1
            public final void onActivityResult(Object obj) {
                StudySetMaterialPicker.d(this.a, ((Boolean) obj).booleanValue());
            }
        });
    }

    public static final void d(StudySetMaterialPicker studySetMaterialPicker, boolean z) {
        List listEmptyList;
        if (z) {
            File file = studySetMaterialPicker.photo;
            listEmptyList = CollectionsKt.listOfNotNull(file != null ? studySetMaterialPicker.j(file) : null);
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        f(studySetMaterialPicker, listEmptyList, false, 2, null);
    }

    public static /* synthetic */ void f(StudySetMaterialPicker studySetMaterialPicker, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        studySetMaterialPicker.e(list, z);
    }

    public static final void g(StudySetMaterialPicker studySetMaterialPicker, ActivityResult activityResult) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(activityResult, "result");
        Intent data = activityResult.getData();
        if (activityResult.getResultCode() != -1 || data == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ClipData clipData = data.getClipData();
            if (clipData != null) {
                IntRange intRangeUntil = RangesKt.until(0, clipData.getItemCount());
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                IntIterator it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(clipData.getItemAt(it.nextInt()).getUri());
                }
            } else {
                listEmptyList = CollectionsKt.listOfNotNull(data.getData());
            }
        }
        f(studySetMaterialPicker, listEmptyList, false, 2, null);
    }

    public static final Unit i(StudySetMaterialPicker studySetMaterialPicker, String str) {
        ActivityResultLauncher<Intent> activityResultLauncher = studySetMaterialPicker.documents;
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(Intrinsics.areEqual(str, "photos") ? "image/*" : "*/*");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", Intrinsics.areEqual(str, "photos"));
        intent.addFlags(1);
        if (!Intrinsics.areEqual(str, "photos")) {
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/octet-stream", "application/zip"});
        }
        activityResultLauncher.launch(intent);
        return Unit.INSTANCE;
    }

    public final void cancel(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(this.pending, id)) {
            this.cancelled = true;
            Job job = this.registration;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    public final void cancelCurrent() {
        String str = this.pending;
        if (str != null) {
            cancel(str);
        }
    }

    public final void close() {
        this.cancelled = true;
        Job job = this.registration;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        File file = this.photo;
        if (file != null) {
            file.delete();
        }
        this.photo = null;
        this.pending = null;
    }

    public final void e(List<? extends Uri> uris, boolean respond) {
        StudySetNativeOperations studySetNativeOperations;
        String str = this.pending;
        if (str == null) {
            return;
        }
        if (!this.cancelled && ((Boolean) this.current.invoke()).booleanValue() && !uris.isEmpty()) {
            StudySetNativeOperations studySetNativeOperations2 = (StudySetNativeOperations) this.operations.invoke();
            if (studySetNativeOperations2 == null) {
                return;
            }
            this.registration = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.activity), (CoroutineContext) null, (CoroutineStart) null, new StudySetMaterialPicker$complete$1(studySetNativeOperations2, uris, this, str, null), 3, (Object) null);
            return;
        }
        if (respond && !this.cancelled && ((Boolean) this.current.invoke()).booleanValue() && (studySetNativeOperations = (StudySetNativeOperations) this.operations.invoke()) != null) {
            studySetNativeOperations.result(str, new JsonArray());
        }
        this.pending = null;
        File file = this.photo;
        if (file != null) {
            file.delete();
        }
        this.photo = null;
    }

    public final void h(String id, Function0<Unit> action) {
        try {
            AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("StudySet 选择返回");
            action.invoke();
        } catch (Exception unused) {
            AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
            StudySetNativeOperations studySetNativeOperations = (StudySetNativeOperations) this.operations.invoke();
            if (studySetNativeOperations != null) {
                studySetNativeOperations.failure(id, "SOURCE_UNAVAILABLE");
            }
            this.pending = null;
        }
    }

    public final Uri j(File file) {
        ComponentActivity componentActivity = this.activity;
        return FileProvider.getUriForFile(componentActivity, componentActivity.getPackageName() + ".epfiles", file);
    }

    public final void pick(@NotNull String id, @NotNull final String source) {
        Object obj;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        StudySetNativeOperations studySetNativeOperations = (StudySetNativeOperations) this.operations.invoke();
        if (studySetNativeOperations == null) {
            return;
        }
        if (!((Boolean) this.current.invoke()).booleanValue() || this.pending != null) {
            studySetNativeOperations.failure(id, "BUSY");
            return;
        }
        if (!SetsKt.setOf(new String[]{"files", "drive", "photos", "camera"}).contains(source)) {
            studySetNativeOperations.failure(id, "INVALID_SOURCE");
            return;
        }
        this.pending = id;
        this.cancelled = false;
        if (Intrinsics.areEqual(source, "camera")) {
            XXPermissions.with(this.activity).permission(new String[]{"android.permission.CAMERA"}).request(new AnonymousClass1(id));
            return;
        }
        if (Intrinsics.areEqual(source, "drive")) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(this.activity.getPackageManager().getPackageInfo("com.google.android.apps.docs", 0));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                studySetNativeOperations.failure(id, "DRIVE_UNAVAILABLE");
                this.pending = null;
                return;
            }
        }
        h(id, new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.p1
            public final Object invoke() {
                return StudySetMaterialPicker.i(this.a, source);
            }
        });
    }
}
