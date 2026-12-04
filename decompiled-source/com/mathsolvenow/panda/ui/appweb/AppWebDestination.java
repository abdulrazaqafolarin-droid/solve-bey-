package com.mathsolvenow.panda.ui.appweb;

import androidx.annotation.StringRes;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.gate.StudyAccessGate;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'MINI_GAMES' uses external variables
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
/* JADX INFO: compiled from: AppWebDestination.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\"BE\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0011\u0010\u001e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000fR\u0011\u0010 \u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b!\u0010\u0013j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebDestination;", "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "titleRes", "", "gateKey", "isWriting", "", "defaultEntry", "requiresSubscription", "injectsAppData", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ZLjava/lang/String;ZZ)V", "getPath", "()Ljava/lang/String;", "getTitleRes", "()I", "getGateKey", "()Z", "getDefaultEntry", "getRequiresSubscription", "getInjectsAppData", "MINI_GAMES", "WRITING_HUMANIZER", "WRITING_DETECTOR", "TUTOR", "LINK", "paywallFrom", "getPaywallFrom", "container", "getContainer", "supportsNativePayment", "getSupportsNativePayment", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppWebDestination {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final AppWebDestination LINK = new AppWebDestination("LINK", 4, "", 2131951666, "web_link", false, "", false, false);
    public static final AppWebDestination MINI_GAMES;
    public static final AppWebDestination TUTOR;
    public static final AppWebDestination WRITING_DETECTOR;
    public static final AppWebDestination WRITING_HUMANIZER;
    public static final /* synthetic */ AppWebDestination[] a;
    public static final /* synthetic */ EnumEntries b;

    @NotNull
    private final String defaultEntry;

    @NotNull
    private final String gateKey;
    private final boolean injectsAppData;
    private final boolean isWriting;

    @NotNull
    private final String path;
    private final boolean requiresSubscription;
    private final int titleRes;

    /* JADX INFO: compiled from: AppWebDestination.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebDestination$Companion;", "", "<init>", "()V", "fromName", "Lcom/mathsolvenow/panda/ui/appweb/AppWebDestination;", RewardPlus.NAME, "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppWebDestination.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebDestination.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebDestination$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,63:1\n1310#2,2:64\n*S KotlinDebug\n*F\n+ 1 AppWebDestination.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebDestination$Companion\n*L\n60#1:64,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final AppWebDestination fromName(@Nullable String name) {
            for (AppWebDestination appWebDestination : AppWebDestination.values()) {
                if (Intrinsics.areEqual(appWebDestination.name(), name)) {
                    return appWebDestination;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    static {
        boolean z = false;
        MINI_GAMES = new AppWebDestination("MINI_GAMES", 0, "mini-games/home", R.string.app_web_title_mini_games, "mini_games", false, "", false, z, 64, null);
        int i = 64;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z2 = false;
        boolean z3 = false;
        WRITING_HUMANIZER = new AppWebDestination("WRITING_HUMANIZER", 1, "home/ai-humanizer", R.string.app_web_title_writing, "writing_humanizer", true, "ai_humanizer", z2, z3, i, defaultConstructorMarker);
        WRITING_DETECTOR = new AppWebDestination("WRITING_DETECTOR", 2, "home/ai-detector", R.string.app_web_title_writing, "writing_detector", true, "ai_detector", z, false, 64, null);
        TUTOR = new AppWebDestination("TUTOR", 3, "home/app/whiteboard-tutor", R.string.aitutor, "remote_tutor", false, "", z2, z3, i, defaultConstructorMarker);
        AppWebDestination[] appWebDestinationArrD = d();
        a = appWebDestinationArrD;
        b = EnumEntriesKt.enumEntries(appWebDestinationArrD);
        INSTANCE = new Companion(null);
    }

    public AppWebDestination(String str, @StringRes int i, String str2, int i2, String str3, boolean z, String str4, boolean z2, boolean z3) {
        super(str, i);
        this.path = str2;
        this.titleRes = i2;
        this.gateKey = str3;
        this.isWriting = z;
        this.defaultEntry = str4;
        this.requiresSubscription = z2;
        this.injectsAppData = z3;
    }

    public static final /* synthetic */ AppWebDestination[] d() {
        return new AppWebDestination[]{MINI_GAMES, WRITING_HUMANIZER, WRITING_DETECTOR, TUTOR, LINK};
    }

    @NotNull
    public static EnumEntries<AppWebDestination> getEntries() {
        return b;
    }

    public static AppWebDestination valueOf(String str) {
        return (AppWebDestination) Enum.valueOf(AppWebDestination.class, str);
    }

    public static AppWebDestination[] values() {
        return (AppWebDestination[]) a.clone();
    }

    @NotNull
    public final String getContainer() {
        if (this.isWriting) {
            return "writing";
        }
        if (this == TUTOR) {
            return "tutor";
        }
        return this == MINI_GAMES ? "mini_games" : "";
    }

    @NotNull
    public final String getDefaultEntry() {
        return this.defaultEntry;
    }

    @NotNull
    public final String getGateKey() {
        return this.gateKey;
    }

    public final boolean getInjectsAppData() {
        return this.injectsAppData;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @NotNull
    public final String getPaywallFrom() {
        return StudyAccessGate.PAYWALL_FROM_PREFIX + this.gateKey + "_web";
    }

    public final boolean getRequiresSubscription() {
        return this.requiresSubscription;
    }

    public final boolean getSupportsNativePayment() {
        return this.isWriting || this == TUTOR;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    /* JADX INFO: renamed from: isWriting, reason: from getter */
    public final boolean getIsWriting() {
        return this.isWriting;
    }

    public /* synthetic */ AppWebDestination(String str, int i, String str2, int i2, String str3, boolean z, String str4, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, i2, str3, z, str4, z2, (i3 & 64) != 0 ? true : z3);
    }
}
