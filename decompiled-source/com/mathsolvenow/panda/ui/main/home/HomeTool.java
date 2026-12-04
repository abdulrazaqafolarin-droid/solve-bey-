package com.mathsolvenow.panda.ui.main.home;

import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadService;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: NewHomeFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B5\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0013\u0010\rj\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/HomeTool;", "", "", CampaignEx.JSON_KEY_TITLE, RewardPlus.ICON, "", "eventName", "background", DownloadService.KEY_FOREGROUND, "<init>", "(Ljava/lang/String;IIILjava/lang/String;II)V", "I", CampaignEx.JSON_KEY_AD_K, "()I", "j", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "g", "i", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class HomeTool {
    public static final HomeTool a;
    public static final HomeTool c;
    public static final /* synthetic */ HomeTool[] f;
    public static final /* synthetic */ EnumEntries g;
    private final int background;

    @NotNull
    private final String eventName;
    private final int foreground;
    private final int icon;
    private final int title;
    public static final HomeTool b = new HomeTool("QUIZ", 1, R.string.new_home_quiz, R.drawable.new_home_tool_quiz, "quiz", 0, 0, 24, null);
    public static final HomeTool d = new HomeTool("EXAM_PREP", 3, R.string.new_home_exam_prep, R.drawable.new_home_ep_glyph, "exam_prep", R.color.new_home_yellow, R.color.new_home_yellow_text);
    public static final HomeTool e = new HomeTool("MINI_GAMES", 4, R.string.new_home_mini_games, R.drawable.new_home_tool_mini_game, "mini_games", R.color.new_home_orange, R.color.new_home_orange_text);

    static {
        int i = 0;
        a = new HomeTool("FLASHCARDS", 0, R.string.new_home_flashcards, R.drawable.new_home_tool_flashcards, "flashcards", 0, i, 24, null);
        c = new HomeTool("STUDY_GUIDE", 2, R.string.new_home_study_guide, R.drawable.new_home_tool_study_guide, "study_guide", i, 0, 24, null);
        HomeTool[] homeToolArrD = d();
        f = homeToolArrD;
        g = EnumEntriesKt.enumEntries(homeToolArrD);
    }

    public HomeTool(String str, int i, int i2, int i3, String str2, int i4, int i5) {
        super(str, i);
        this.title = i2;
        this.icon = i3;
        this.eventName = str2;
        this.background = i4;
        this.foreground = i5;
    }

    public static final /* synthetic */ HomeTool[] d() {
        return new HomeTool[]{a, b, c, d, e};
    }

    public static HomeTool valueOf(String str) {
        return (HomeTool) Enum.valueOf(HomeTool.class, str);
    }

    public static HomeTool[] values() {
        return (HomeTool[]) f.clone();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getBackground() {
        return this.background;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getForeground() {
        return this.foreground;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getTitle() {
        return this.title;
    }

    public /* synthetic */ HomeTool(String str, int i, int i2, int i3, String str2, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, str2, (i6 & 8) != 0 ? 2131100571 : i4, (i6 & 16) != 0 ? 2131100572 : i5);
    }
}
