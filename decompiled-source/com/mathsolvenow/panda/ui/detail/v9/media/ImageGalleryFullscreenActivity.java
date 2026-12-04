package com.mathsolvenow.panda.ui.detail.v9.media;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.Glide;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.databinding.ActivityImageGalleryFullscreenBinding;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImageGalleryFullscreenActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ;2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J-\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 R)\u0010(\u001a\u0010\u0012\f\u0012\n #*\u0004\u0018\u00010\"0\"0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010,\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010+R\u001b\u0010/\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b.\u0010+R\u0016\u00101\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010\u001fR\u0016\u00104\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityImageGalleryFullscreenBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "onResume", "onDestroy", "P", "", "feedback", "O", "(I)V", "Q", "M", "L", "", RewardPlus.NAME, "", "", "extra", "J", "(Ljava/lang/String;Ljava/util/Map;)V", "Landroid/net/Uri;", "uri", "", "I", "(Landroid/net/Uri;)Z", "", "Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryItem;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "A", "()Ljava/util/List;", "images", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "B", "()Ljava/lang/String;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "c", "z", "answerId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "currentIndex", "e", "Z", "hasLoggedFeedbackExpose", "f", "waitingSourceReturn", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "g", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "pageChangeCallback", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageGalleryFullscreenActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageGalleryFullscreenActivity.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,228:1\n1#2:229\n29#3:230\n*S KotlinDebug\n*F\n+ 1 ImageGalleryFullscreenActivity.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenActivity\n*L\n181#1:230\n*E\n"})
public final class ImageGalleryFullscreenActivity extends BaseActivity<ImageGalleryFullscreenViewModel, ActivityImageGalleryFullscreenBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy images = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.g
        public final Object invoke() {
            return ImageGalleryFullscreenActivity.C(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy questionId = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.h
        public final Object invoke() {
            return ImageGalleryFullscreenActivity.N(this.a);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy answerId = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.i
        public final Object invoke() {
            return ImageGalleryFullscreenActivity.y(this.a);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int currentIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean hasLoggedFeedbackExpose;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean waitingSourceReturn;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public ViewPager2.OnPageChangeCallback pageChangeCallback;

    /* JADX INFO: compiled from: ImageGalleryFullscreenActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenActivity$Companion;", "", "<init>", "()V", "EXTRA_IMAGES", "", "EXTRA_INDEX", "EXTRA_QUESTION_ID", "EXTRA_ANSWER_ID", "start", "", "context", "Landroid/content/Context;", "images", "", "Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryItem;", "index", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context, @NotNull List<ImageGalleryItem> images, int index, @NotNull String questionId, @NotNull String answerId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            if (images.isEmpty()) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) ImageGalleryFullscreenActivity.class);
            intent.putParcelableArrayListExtra("images", new ArrayList<>(images));
            intent.putExtra("index", RangesKt.coerceIn(index, 0, CollectionsKt.getLastIndex(images)));
            intent.putExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
            intent.putExtra("answerId", answerId);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List C(ImageGalleryFullscreenActivity imageGalleryFullscreenActivity) {
        Collection parcelableArrayListExtra = imageGalleryFullscreenActivity.getIntent().getParcelableArrayListExtra("images");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = CollectionsKt.emptyList();
        }
        return CollectionsKt.toMutableList(parcelableArrayListExtra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void D(ImageGalleryFullscreenActivity imageGalleryFullscreenActivity, View view) {
        K(imageGalleryFullscreenActivity, FirebaseEvent.visuals_viewer_close, null, 2, null);
        imageGalleryFullscreenActivity.finish();
    }

    public static final void E(ImageGalleryFullscreenActivity imageGalleryFullscreenActivity, View view) {
        imageGalleryFullscreenActivity.M();
    }

    public static final void F(ImageGalleryFullscreenActivity imageGalleryFullscreenActivity, View view) {
        imageGalleryFullscreenActivity.O(1);
    }

    public static final void G(ImageGalleryFullscreenActivity imageGalleryFullscreenActivity, View view) {
        imageGalleryFullscreenActivity.O(0);
    }

    public static final Unit H(ImageGalleryFullscreenActivity imageGalleryFullscreenActivity, ImageGalleryItem imageGalleryItem, int i) {
        Intrinsics.checkNotNullParameter(imageGalleryItem, "item");
        imageGalleryFullscreenActivity.J(FirebaseEvent.visuals_big_img_load_fail, MapsKt.mapOf(new Pair[]{TuplesKt.to("imageUrl", imageGalleryItem.getImageUrl()), TuplesKt.to("imageIndex", Integer.valueOf(i))}));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void K(ImageGalleryFullscreenActivity imageGalleryFullscreenActivity, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        imageGalleryFullscreenActivity.J(str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String N(ImageGalleryFullscreenActivity imageGalleryFullscreenActivity) {
        String stringExtra = imageGalleryFullscreenActivity.getIntent().getStringExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String y(ImageGalleryFullscreenActivity imageGalleryFullscreenActivity) {
        String stringExtra = imageGalleryFullscreenActivity.getIntent().getStringExtra("answerId");
        return stringExtra == null ? "" : stringExtra;
    }

    public final List<ImageGalleryItem> A() {
        return (List) this.images.getValue();
    }

    public final String B() {
        return (String) this.questionId.getValue();
    }

    public final boolean I(Uri uri) {
        return Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https");
    }

    public final void J(String name, Map<String, ? extends Object> extra) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!StringsKt.isBlank(B())) {
            linkedHashMap.put(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, B());
        }
        if (!StringsKt.isBlank(z())) {
            linkedHashMap.put("answerId", z());
        }
        linkedHashMap.putAll(extra);
        FirebaseLogger.INSTANCE.logEvent(name, linkedHashMap);
    }

    public final void L() {
        if (this.hasLoggedFeedbackExpose) {
            return;
        }
        this.hasLoggedFeedbackExpose = true;
        K(this, FirebaseEvent.visuals_feedback_expose, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        Object obj;
        Object obj2;
        ImageGalleryItem imageGalleryItem = (ImageGalleryItem) CollectionsKt.getOrNull(A(), this.currentIndex);
        if (imageGalleryItem == null || StringsKt.isBlank(imageGalleryItem.getLink())) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Uri.parse(imageGalleryItem.getLink()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Uri uri = (Uri) obj;
        if (uri != null && I(uri)) {
            K(this, FirebaseEvent.visuals_source_link_click, null, 2, null);
            this.waitingSourceReturn = true;
            try {
                startActivity(new Intent("android.intent.action.VIEW", uri));
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.exceptionOrNull-impl(obj2) != null) {
                this.waitingSourceReturn = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int feedback) {
        ImageGalleryItem imageGalleryItem = (ImageGalleryItem) CollectionsKt.getOrNull(A(), this.currentIndex);
        if (imageGalleryItem != null && imageGalleryItem.getFeedback() == -1) {
            A().set(this.currentIndex, imageGalleryItem.copy((3071 & 1) != 0 ? imageGalleryItem.imageUrl : null, (3071 & 2) != 0 ? imageGalleryItem.imageWidth : 0, (3071 & 4) != 0 ? imageGalleryItem.imageHeight : 0, (3071 & 8) != 0 ? imageGalleryItem.thumbnailUrl : null, (3071 & 16) != 0 ? imageGalleryItem.thumbnailWidth : 0, (3071 & 32) != 0 ? imageGalleryItem.thumbnailHeight : 0, (3071 & 64) != 0 ? imageGalleryItem.describe : null, (3071 & 128) != 0 ? imageGalleryItem.source : null, (3071 & 256) != 0 ? imageGalleryItem.domain : null, (3071 & 512) != 0 ? imageGalleryItem.link : null, (3071 & 1024) != 0 ? imageGalleryItem.feedback : feedback, (3071 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? imageGalleryItem.originalIndex : 0));
            Q(feedback);
            ((ImageGalleryFullscreenViewModel) getMViewModel()).updateImageFeedback(B(), imageGalleryItem.getOriginalIndex(), feedback);
            K(this, feedback == 1 ? FirebaseEvent.visuals_positive_feedback_click : FirebaseEvent.visuals_negative_feedback_click, null, 2, null);
            ToastUtils.showShort(R.string.thanks_for_your_feedback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P() {
        ImageGalleryItem imageGalleryItem = (ImageGalleryItem) CollectionsKt.getOrNull(A(), this.currentIndex);
        if (imageGalleryItem == null) {
            return;
        }
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).pageLabel.setText((this.currentIndex + 1) + "/" + A().size());
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).descriptionText.setText(imageGalleryItem.getDescribe());
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).descriptionText.setVisibility(StringsKt.isBlank(imageGalleryItem.getDescribe()) ? 8 : 0);
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).domainLabel.setText(imageGalleryItem.getDomain());
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).domainContainer.setVisibility(StringsKt.isBlank(imageGalleryItem.getDomain()) ? 8 : 0);
        if (!StringsKt.isBlank(imageGalleryItem.getDomain())) {
            Glide.with(((ActivityImageGalleryFullscreenBinding) getMDatabind()).domainLogo).load("https://www.google.com/s2/favicons?domain=" + imageGalleryItem.getDomain() + "&sz=32").into(((ActivityImageGalleryFullscreenBinding) getMDatabind()).domainLogo);
        }
        Q(imageGalleryItem.getFeedback());
        L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q(int feedback) {
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).likeButton.setImageResource(feedback == 1 ? R.mipmap.thumb_up_2_fill_dark : R.mipmap.thumb_up_2_line_dark);
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).dislikeButton.setImageResource(feedback == 0 ? R.mipmap.thumb_down_fill_dark : R.mipmap.thumb_down_line_dark);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        if (A().isEmpty()) {
            finish();
            return;
        }
        EdgeToEdgeExtKt.hideSystemBars(this);
        this.currentIndex = RangesKt.coerceIn(getIntent().getIntExtra("index", 0), 0, CollectionsKt.getLastIndex(A()));
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageGalleryFullscreenActivity.D(this.a, view);
            }
        });
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).domainContainer.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageGalleryFullscreenActivity.E(this.a, view);
            }
        });
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).likeContainer.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageGalleryFullscreenActivity.F(this.a, view);
            }
        });
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).dislikeContainer.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageGalleryFullscreenActivity.G(this.a, view);
            }
        });
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).imagePager.setAdapter(new ImageGalleryFullscreenAdapter(A(), new Function2() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.n
            public final Object invoke(Object obj, Object obj2) {
                return ImageGalleryFullscreenActivity.H(this.a, (ImageGalleryItem) obj, ((Integer) obj2).intValue());
            }
        }));
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).imagePager.setCurrentItem(this.currentIndex, false);
        ViewPager2.OnPageChangeCallback onPageChangeCallback = new ViewPager2.OnPageChangeCallback() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.ImageGalleryFullscreenActivity.initView.6
            public void onPageSelected(int position) {
                if (position != ImageGalleryFullscreenActivity.this.currentIndex) {
                    ImageGalleryFullscreenActivity.this.currentIndex = position;
                    ImageGalleryFullscreenActivity.K(ImageGalleryFullscreenActivity.this, FirebaseEvent.visuals_viewer_swipe, null, 2, null);
                    ImageGalleryFullscreenActivity.this.P();
                }
            }
        };
        this.pageChangeCallback = onPageChangeCallback;
        ((ActivityImageGalleryFullscreenBinding) getMDatabind()).imagePager.registerOnPageChangeCallback(onPageChangeCallback);
        P();
        K(this, FirebaseEvent.visuals_viewer_open, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity
    public void onDestroy() {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.pageChangeCallback;
        if (onPageChangeCallback != null) {
            ((ActivityImageGalleryFullscreenBinding) getMDatabind()).imagePager.unregisterOnPageChangeCallback(onPageChangeCallback);
        }
        this.pageChangeCallback = null;
        super.onDestroy();
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.waitingSourceReturn) {
            this.waitingSourceReturn = false;
            K(this, FirebaseEvent.visuals_source_link_returned, null, 2, null);
        }
    }

    public final String z() {
        return (String) this.answerId.getValue();
    }
}
