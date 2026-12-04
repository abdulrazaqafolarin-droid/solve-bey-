package com.mathsolvenow.panda.ui.welcome.onboarding;

import android.content.Context;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OnboardingReviews.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingReviews;", "", "<init>", "()V", "forState", "", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingReviews$Review;", "context", "Landroid/content/Context;", "state", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;", "Review", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnboardingReviews {

    @NotNull
    public static final OnboardingReviews INSTANCE = new OnboardingReviews();

    /* JADX INFO: compiled from: OnboardingReviews.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010\u000e¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingReviews$Review;", "", "", "avatar", "", "author", "identity", CampaignEx.JSON_KEY_TITLE, TtmlNode.TAG_BODY, "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingReviews$Review;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getAvatar", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getAuthor", "c", "getIdentity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTitle", "e", "getBody", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Review {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int avatar;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String author;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String identity;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String body;

        public Review(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "author");
            Intrinsics.checkNotNullParameter(str2, "identity");
            Intrinsics.checkNotNullParameter(str3, CampaignEx.JSON_KEY_TITLE);
            Intrinsics.checkNotNullParameter(str4, TtmlNode.TAG_BODY);
            this.avatar = i;
            this.author = str;
            this.identity = str2;
            this.title = str3;
            this.body = str4;
        }

        public static /* synthetic */ Review copy$default(Review review, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = review.avatar;
            }
            if ((i2 & 2) != 0) {
                str = review.author;
            }
            String str5 = str;
            if ((i2 & 4) != 0) {
                str2 = review.identity;
            }
            String str6 = str2;
            if ((i2 & 8) != 0) {
                str3 = review.title;
            }
            String str7 = str3;
            if ((i2 & 16) != 0) {
                str4 = review.body;
            }
            return review.copy(i, str5, str6, str7, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getAvatar() {
            return this.avatar;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAuthor() {
            return this.author;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIdentity() {
            return this.identity;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        @NotNull
        public final Review copy(int avatar, @NotNull String author, @NotNull String identity, @NotNull String title, @NotNull String body) {
            Intrinsics.checkNotNullParameter(author, "author");
            Intrinsics.checkNotNullParameter(identity, "identity");
            Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
            Intrinsics.checkNotNullParameter(body, TtmlNode.TAG_BODY);
            return new Review(avatar, author, identity, title, body);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Review)) {
                return false;
            }
            Review review = (Review) other;
            return this.avatar == review.avatar && Intrinsics.areEqual(this.author, review.author) && Intrinsics.areEqual(this.identity, review.identity) && Intrinsics.areEqual(this.title, review.title) && Intrinsics.areEqual(this.body, review.body);
        }

        @NotNull
        public final String getAuthor() {
            return this.author;
        }

        public final int getAvatar() {
            return this.avatar;
        }

        @NotNull
        public final String getBody() {
            return this.body;
        }

        @NotNull
        public final String getIdentity() {
            return this.identity;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.avatar) * 31) + this.author.hashCode()) * 31) + this.identity.hashCode()) * 31) + this.title.hashCode()) * 31) + this.body.hashCode();
        }

        @NotNull
        public String toString() {
            return "Review(avatar=" + this.avatar + ", author=" + this.author + ", identity=" + this.identity + ", title=" + this.title + ", body=" + this.body + ")";
        }
    }

    @NotNull
    public final List<Review> forState(@NotNull Context context, @NotNull OnboardingState state) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        List listListOf = CollectionsKt.listOf(new Review[]{new Review(R.drawable.ob_avatar_futurecfo_amy, "@FutureCFO_Amy", "(Finance Major)", "Verifiable Financial Logic", "\"Finally, an app that handles balance sheets correctly! The steps are so clear I can verify every calculation.\""), new Review(R.drawable.ob_avatar_internlife_dan, "@InternLife_Dan", "(Economics)", "Cuts Study Time in Half", "\"Explains data trends instantly. It cuts my study time in half so I can juggle work and school.\""), new Review(R.drawable.ob_avatar_bizanalystsarah, "@BizAnalystSarah", "(MBA Candidate)", "Aced My Case Study", "\"Structured my SWOT analysis in seconds. It really made me sound professional in presentations.\"")});
        List listListOf2 = CollectionsKt.listOf(new Review[]{new Review(R.drawable.ob_avatar_medstudent_chloe, "@MedStudent_Chloe", "(Pre-Med)", "Instant Flashcards from PDFs", "\"Instantly turned my 50-page PDF into Flashcards. Hands down the best spaced-repetition tool ever.\""), new Review(R.drawable.ob_avatar_usmle_crusher, "@USMLE_Crusher", "(Residency Applicant)", "Aligned with USMLE Logic", "\"Aligns perfectly with USMLE logic and trusted sources. I'm fully confident using it for board prep.\""), new Review(R.drawable.ob_avatar_drtobe_james, "@DrToBe_James", "(Medical School)", "Clinical Context & Visuals", "\"Scanned the diagram and explained clinical correlations. Helped me visualize metabolic pathways.\"")});
        List listListOf3 = CollectionsKt.listOf(new Review[]{new Review(R.drawable.ob_avatar_smartcookie101, "@SmartCookie101", "(PhD Candidate)", "Transparent Logic & Sources", "\"Shows sources and step-by-step logic, not just answers. Essential for 100% accuracy.\""), new Review(R.drawable.ob_avatar_studywithjess, "StudyWithJess", "(Grad Student)", "Insane Scan Accuracy", "\"The scan accuracy is insane. It handles complex diagrams and messy handwriting perfectly.\""), new Review(R.drawable.ob_avatar_alex_straighta, "@Alex_StraightA", "(Student, NYU)", "Boosted my GPA significantly", "\"Went from failing to top of my class. It doesn't just give answers; it teaches me HOW to think.\"")});
        String string = context.getString(R.string.ob_social_proof_ep_user1_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.ob_social_proof_ep_user1_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(R.string.ob_social_proof_ep_user1_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = context.getString(R.string.ob_social_proof_ep_user1_content);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Review review = new Review(R.drawable.ob_avatar_studywithjess, string, string2, string3, string4);
        String string5 = context.getString(R.string.ob_social_proof_ep_user2_name);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = context.getString(R.string.ob_social_proof_ep_user2_subtitle);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        String string7 = context.getString(R.string.ob_social_proof_ep_user2_title);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String string8 = context.getString(R.string.ob_social_proof_ep_user2_content);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        Review review2 = new Review(R.drawable.ob_avatar_alex_straighta, string5, string6, string7, string8);
        String string9 = context.getString(R.string.ob_social_proof_ep_user3_name);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        String string10 = context.getString(R.string.ob_social_proof_ep_user3_subtitle);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        String string11 = context.getString(R.string.ob_social_proof_ep_user3_title);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        String string12 = context.getString(R.string.ob_social_proof_ep_user3_content);
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
        Review review3 = new Review(R.drawable.ob_avatar_smartcookie101, string9, string10, string11, string12);
        String string13 = context.getString(R.string.ob_social_proof_ep_user4_name);
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
        String string14 = context.getString(R.string.ob_social_proof_ep_user4_subtitle);
        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
        String string15 = context.getString(R.string.ob_social_proof_ep_user4_title);
        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
        String string16 = context.getString(R.string.ob_social_proof_ep_user4_content);
        Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
        Review review4 = new Review(R.drawable.ob_avatar_bizanalystsarah, string13, string14, string15, string16);
        String string17 = context.getString(R.string.ob_social_proof_ep_user5_name);
        Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
        String string18 = context.getString(R.string.ob_social_proof_ep_user5_subtitle);
        Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
        String string19 = context.getString(R.string.ob_social_proof_ep_user5_title);
        Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
        String string20 = context.getString(R.string.ob_social_proof_ep_user5_content);
        Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
        List<Review> listListOf4 = CollectionsKt.listOf(new Review[]{review, review2, review3, review4, new Review(R.drawable.ob_avatar_internlife_dan, string17, string18, string19, string20)});
        if (Intrinsics.areEqual(state.getGoal(), "exam_prep")) {
            return listListOf4;
        }
        String strCategory = state.category();
        if (Intrinsics.areEqual(strCategory, "business")) {
            return CollectionsKt.plus(listListOf, CollectionsKt.take(listListOf3, 2));
        }
        return Intrinsics.areEqual(strCategory, "medicine") ? CollectionsKt.plus(listListOf2, CollectionsKt.take(listListOf3, 2)) : CollectionsKt.plus(CollectionsKt.plus(listListOf3, CollectionsKt.take(listListOf, 1)), CollectionsKt.take(listListOf2, 1));
    }
}
