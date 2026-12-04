package com.mathsolvenow.panda.ui.main.home;

import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecentLearningIllustration.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR&\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearningIllustration;", "", "<init>", "()V", "", "examCode", CampaignEx.JSON_KEY_TITLE, "", "resource", "(Ljava/lang/String;Ljava/lang/String;)I", "", "Lkotlin/Pair;", "Lkotlin/text/Regex;", "a", "Ljava/util/List;", "rules", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecentLearningIllustration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentLearningIllustration.kt\ncom/mathsolvenow/panda/ui/main/home/RecentLearningIllustration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n295#2,2:39\n*S KotlinDebug\n*F\n+ 1 RecentLearningIllustration.kt\ncom/mathsolvenow/panda/ui/main/home/RecentLearningIllustration\n*L\n35#1:39,2\n*E\n"})
public final class RecentLearningIllustration {

    @NotNull
    public static final RecentLearningIllustration INSTANCE = new RecentLearningIllustration();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final List<Pair<Regex, Integer>> rules;

    static {
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        Pair pair = TuplesKt.to(new Regex("art.history", regexOption), Integer.valueOf(R.drawable.ep_course_art_history));
        Pair pair2 = TuplesKt.to(new Regex("european.history", regexOption), Integer.valueOf(R.drawable.ep_course_european_history));
        Pair pair3 = TuplesKt.to(new Regex("african.american", regexOption), Integer.valueOf(R.drawable.ep_course_african_american_studies));
        Pair pair4 = TuplesKt.to(new Regex("business|economics", regexOption), Integer.valueOf(R.drawable.ep_course_business_economics));
        Regex regex = new Regex("calculus|statistics|mathematik", regexOption);
        Integer numValueOf = Integer.valueOf(R.drawable.ep_course_math_physics);
        Pair pair5 = TuplesKt.to(regex, numValueOf);
        Regex regex2 = new Regex("biology", regexOption);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ep_course_biology_psychology);
        Pair pair6 = TuplesKt.to(regex2, numValueOf2);
        Pair pair7 = TuplesKt.to(new Regex("chemistry", regexOption), Integer.valueOf(R.drawable.ep_course_chemistry));
        Pair pair8 = TuplesKt.to(new Regex("chinese", regexOption), Integer.valueOf(R.drawable.ep_course_chinese_language));
        Pair pair9 = TuplesKt.to(new Regex("government|politics", regexOption), Integer.valueOf(R.drawable.ep_course_government_politics));
        Pair pair10 = TuplesKt.to(new Regex("computer.science", regexOption), Integer.valueOf(R.drawable.ep_course_computer_science));
        Pair pair11 = TuplesKt.to(new Regex("cybersecurity", regexOption), Integer.valueOf(R.drawable.ep_course_cybersecurity));
        Regex regex3 = new Regex("english", regexOption);
        Integer numValueOf3 = Integer.valueOf(R.drawable.ep_course_language_literature);
        rules = CollectionsKt.listOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, TuplesKt.to(regex3, numValueOf3), TuplesKt.to(new Regex("environmental", regexOption), Integer.valueOf(R.drawable.ep_course_environmental_science)), TuplesKt.to(new Regex("french", regexOption), Integer.valueOf(R.drawable.ep_course_french_language)), TuplesKt.to(new Regex("german", regexOption), Integer.valueOf(R.drawable.ep_course_german_language)), TuplesKt.to(new Regex("human.geography", regexOption), Integer.valueOf(R.drawable.ep_course_human_geography)), TuplesKt.to(new Regex("history", regexOption), Integer.valueOf(R.drawable.ep_course_history_research)), TuplesKt.to(new Regex("art|drawing|music", regexOption), Integer.valueOf(R.drawable.ep_course_art_and_design)), TuplesKt.to(new Regex("physics", regexOption), numValueOf), TuplesKt.to(new Regex("psychology", regexOption), numValueOf2), TuplesKt.to(new Regex("language|literature|latin|spanish|italian|japanese", regexOption), numValueOf3)});
    }

    public final int resource(@Nullable String examCode, @NotNull String title) {
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        String upperCase = (examCode == null ? "" : examCode).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (Intrinsics.areEqual(upperCase, "SAT")) {
            return R.drawable.ep_course_sat;
        }
        Object obj = null;
        if (StringsKt.startsWith$default(upperCase, "SAT_", false, 2, (Object) null) || StringsKt.startsWith$default(upperCase, "SAT-", false, 2, (Object) null)) {
            return R.drawable.ep_course_sat;
        }
        if (Intrinsics.areEqual(upperCase, "ACT") || StringsKt.startsWith$default(upperCase, "ACT_", false, 2, (Object) null) || StringsKt.startsWith$default(upperCase, "ACT-", false, 2, (Object) null)) {
            return R.drawable.ep_course_act;
        }
        if (examCode == null) {
            examCode = "";
        }
        String strReplace = new Regex("[_-]").replace(examCode + " " + title, " ");
        for (Object obj2 : rules) {
            if (((Regex) ((Pair) obj2).getFirst()).containsMatchIn(strReplace)) {
                obj = obj2;
                break;
            }
        }
        Pair pair = (Pair) obj;
        return pair != null ? ((Number) pair.getSecond()).intValue() : R.drawable.ep_course_history_research;
    }
}
