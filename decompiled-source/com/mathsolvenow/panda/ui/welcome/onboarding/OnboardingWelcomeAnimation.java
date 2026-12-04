package com.mathsolvenow.panda.ui.welcome.onboarding;

import android.animation.ObjectAnimator;
import android.graphics.Matrix;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ViewOnboardingLogoRowBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OnboardingWelcomeAnimation.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0010R\u00020\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation;", "", "", "Lcom/mathsolvenow/panda/databinding/ViewOnboardingLogoRowBinding;", "rows", "<init>", "(Ljava/util/List;)V", "", CampaignEx.JSON_NATIVE_VIDEO_RESUME, "()V", CampaignEx.JSON_NATIVE_VIDEO_PAUSE, "dispose", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation$Motion;", "a", "Ljava/util/List;", "specs", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation$Track;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "tracks", "", "c", "Z", "playing", "Motion", "Track", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnboardingWelcomeAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingWelcomeAnimation.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1563#2:81\n1634#2,3:82\n1869#2,2:85\n1869#2,2:87\n1869#2,2:89\n*S KotlinDebug\n*F\n+ 1 OnboardingWelcomeAnimation.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation\n*L\n17#1:81\n17#1:82,3\n63#1:85,2\n72#1:87,2\n77#1:89,2\n*E\n"})
public final class OnboardingWelcomeAnimation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<Motion> specs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Track> tracks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean playing;

    /* JADX INFO: compiled from: OnboardingWelcomeAnimation.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation$Motion;", "", "", "image", "", "distance", "", "duration", "", "rightward", "<init>", "(IFJZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "()F", "J", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "()Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Motion {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int image;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final float distance;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean rightward;

        public Motion(int i, float f, long j, boolean z) {
            this.image = i;
            this.distance = f;
            this.duration = j;
            this.rightward = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final float getDistance() {
            return this.distance;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getRightward() {
            return this.rightward;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Motion)) {
                return false;
            }
            Motion motion = (Motion) other;
            return this.image == motion.image && Float.compare(this.distance, motion.distance) == 0 && this.duration == motion.duration && this.rightward == motion.rightward;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.image) * 31) + Float.hashCode(this.distance)) * 31) + Long.hashCode(this.duration)) * 31) + Boolean.hashCode(this.rightward);
        }

        @NotNull
        public String toString() {
            return "Motion(image=" + this.image + ", distance=" + this.distance + ", duration=" + this.duration + ", rightward=" + this.rightward + ")";
        }
    }

    /* JADX INFO: compiled from: OnboardingWelcomeAnimation.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation$Track;", "", "Lcom/mathsolvenow/panda/databinding/ViewOnboardingLogoRowBinding;", "binding", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation$Motion;", "motion", "<init>", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation;Lcom/mathsolvenow/panda/databinding/ViewOnboardingLogoRowBinding;Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation$Motion;)V", "", "f", "()V", "a", "Lcom/mathsolvenow/panda/databinding/ViewOnboardingLogoRowBinding;", "c", "()Lcom/mathsolvenow/panda/databinding/ViewOnboardingLogoRowBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation$Motion;", "getMotion", "()Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation$Motion;", "Landroid/animation/ObjectAnimator;", "Landroid/animation/ObjectAnimator;", "()Landroid/animation/ObjectAnimator;", "setAnimator", "(Landroid/animation/ObjectAnimator;)V", "animator", "Landroid/view/View$OnLayoutChangeListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/view/View$OnLayoutChangeListener;", "()Landroid/view/View$OnLayoutChangeListener;", "listener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOnboardingWelcomeAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingWelcomeAnimation.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation$Track\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
    public final class Track {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ViewOnboardingLogoRowBinding binding;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Motion motion;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public ObjectAnimator animator;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final View.OnLayoutChangeListener listener;
        public final /* synthetic */ OnboardingWelcomeAnimation e;

        public Track(@NotNull OnboardingWelcomeAnimation onboardingWelcomeAnimation, @NotNull ViewOnboardingLogoRowBinding viewOnboardingLogoRowBinding, Motion motion) {
            Intrinsics.checkNotNullParameter(viewOnboardingLogoRowBinding, "binding");
            Intrinsics.checkNotNullParameter(motion, "motion");
            this.e = onboardingWelcomeAnimation;
            this.binding = viewOnboardingLogoRowBinding;
            this.motion = motion;
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.b0
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    OnboardingWelcomeAnimation.Track.e(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
                }
            };
            this.listener = onLayoutChangeListener;
            viewOnboardingLogoRowBinding.strip.setImageResource(motion.getImage());
            viewOnboardingLogoRowBinding.viewport.addOnLayoutChangeListener(onLayoutChangeListener);
        }

        public static final void e(Track track, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                return;
            }
            track.f();
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final ObjectAnimator getAnimator() {
            return this.animator;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ViewOnboardingLogoRowBinding getBinding() {
            return this.binding;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final View.OnLayoutChangeListener getListener() {
            return this.listener;
        }

        public final void f() {
            if (this.binding.viewport.getWidth() == 0) {
                return;
            }
            ObjectAnimator objectAnimator = this.animator;
            float animatedFraction = objectAnimator != null ? objectAnimator.getAnimatedFraction() : 0.0f;
            ObjectAnimator objectAnimator2 = this.animator;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            float width = this.binding.viewport.getWidth() / 1572.0f;
            AppCompatImageView appCompatImageView = this.binding.strip;
            Matrix matrix = new Matrix();
            matrix.setScale(width, width);
            appCompatImageView.setImageMatrix(matrix);
            AppCompatImageView appCompatImageView2 = this.binding.strip;
            ViewGroup.LayoutParams layoutParams = appCompatImageView2.getLayoutParams();
            layoutParams.width = (int) Math.ceil(this.binding.strip.getDrawable().getIntrinsicWidth() * width);
            appCompatImageView2.setLayoutParams(layoutParams);
            float distance = (this.motion.getDistance() * this.binding.viewport.getWidth()) / 393.0f;
            float f = this.motion.getRightward() ? -distance : 0.0f;
            float f2 = this.motion.getRightward() ? 0.0f : -distance;
            this.binding.strip.setTranslationX(((f2 - f) * animatedFraction) + f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.binding.strip, (Property<AppCompatImageView, Float>) View.TRANSLATION_X, f, f2);
            OnboardingWelcomeAnimation onboardingWelcomeAnimation = this.e;
            objectAnimatorOfFloat.setDuration(this.motion.getDuration());
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setCurrentPlayTime((long) (this.motion.getDuration() * animatedFraction));
            if (onboardingWelcomeAnimation.playing) {
                objectAnimatorOfFloat.start();
            }
            this.animator = objectAnimatorOfFloat;
        }
    }

    public OnboardingWelcomeAnimation(@NotNull List<ViewOnboardingLogoRowBinding> list) {
        Intrinsics.checkNotNullParameter(list, "rows");
        List<Motion> listListOf = CollectionsKt.listOf(new Motion[]{new Motion(R.drawable.ob_logo_row_1, 630.0f, 10000L, false), new Motion(R.drawable.ob_logo_row_2, 694.375f, 10000L, true), new Motion(R.drawable.ob_logo_row_3, 1134.0f, 18000L, false)});
        this.specs = listListOf;
        List<Pair> listZip = CollectionsKt.zip(list, listListOf);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZip, 10));
        for (Pair pair : listZip) {
            arrayList.add(new Track(this, (ViewOnboardingLogoRowBinding) pair.component1(), (Motion) pair.component2()));
        }
        this.tracks = arrayList;
    }

    public final void dispose() {
        for (Track track : this.tracks) {
            ObjectAnimator animator = track.getAnimator();
            if (animator != null) {
                animator.cancel();
            }
            track.getBinding().viewport.removeOnLayoutChangeListener(track.getListener());
        }
    }

    public final void pause() {
        this.playing = false;
        Iterator<T> it = this.tracks.iterator();
        while (it.hasNext()) {
            ObjectAnimator animator = ((Track) it.next()).getAnimator();
            if (animator != null) {
                animator.pause();
            }
        }
    }

    public final void resume() {
        this.playing = true;
        Iterator<T> it = this.tracks.iterator();
        while (it.hasNext()) {
            ObjectAnimator animator = ((Track) it.next()).getAnimator();
            if (animator != null) {
                if (animator.isPaused()) {
                    animator.resume();
                } else if (!animator.isStarted()) {
                    animator.start();
                }
            }
        }
    }
}
