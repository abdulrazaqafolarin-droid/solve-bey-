package com.mathsolvenow.panda.app.ad.manager;

import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.BuildType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdUnitIds.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0003\b\u0095\u0001\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u001b\u0010\u000e\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0011\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u001b\u0010\u0014\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u001b\u0010\u0017\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u001b\u0010\u001a\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\rR\u001b\u0010\u001d\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001c\u0010\rR\u001b\u0010 \u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001f\u0010\rR\u001b\u0010#\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u000b\u001a\u0004\b\"\u0010\rR\u001b\u0010&\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u000b\u001a\u0004\b%\u0010\rR\u001b\u0010)\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u000b\u001a\u0004\b(\u0010\rR\u001b\u0010,\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b+\u0010\rR\u001b\u0010/\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u000b\u001a\u0004\b.\u0010\rR\u001b\u00102\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u000b\u001a\u0004\b1\u0010\rR\u001b\u00105\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u000b\u001a\u0004\b4\u0010\rR\u001b\u00108\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u000b\u001a\u0004\b7\u0010\rR\u001b\u0010;\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u000b\u001a\u0004\b:\u0010\rR\u001b\u0010>\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u000b\u001a\u0004\b=\u0010\rR\u001b\u0010A\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\u000b\u001a\u0004\b@\u0010\rR\u001b\u0010D\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u000b\u001a\u0004\bC\u0010\rR\u001b\u0010G\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\u000b\u001a\u0004\bF\u0010\rR\u001b\u0010J\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u000b\u001a\u0004\bI\u0010\rR\u001b\u0010M\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\u000b\u001a\u0004\bL\u0010\rR\u001b\u0010P\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\u000b\u001a\u0004\bO\u0010\rR\u001b\u0010S\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010\u000b\u001a\u0004\bR\u0010\rR\u001b\u0010V\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010\u000b\u001a\u0004\bU\u0010\rR\u001b\u0010Y\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010\u000b\u001a\u0004\bX\u0010\rR\u001b\u0010\\\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010\u000b\u001a\u0004\b[\u0010\rR\u001b\u0010_\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b]\u0010\u000b\u001a\u0004\b^\u0010\rR\u001b\u0010b\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u0010\u000b\u001a\u0004\ba\u0010\rR\u001b\u0010e\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bc\u0010\u000b\u001a\u0004\bd\u0010\rR\u001b\u0010h\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bf\u0010\u000b\u001a\u0004\bg\u0010\rR\u001b\u0010k\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bi\u0010\u000b\u001a\u0004\bj\u0010\rR\u001b\u0010n\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bl\u0010\u000b\u001a\u0004\bm\u0010\rR\u001b\u0010q\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bo\u0010\u000b\u001a\u0004\bp\u0010\rR\u001b\u0010t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\br\u0010\u000b\u001a\u0004\bs\u0010\rR\u001b\u0010w\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bu\u0010\u000b\u001a\u0004\bv\u0010\rR\u001b\u0010z\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bx\u0010\u000b\u001a\u0004\by\u0010\rR\u001b\u0010}\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b{\u0010\u000b\u001a\u0004\b|\u0010\rR\u001c\u0010\u0080\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b~\u0010\u000b\u001a\u0004\b\u007f\u0010\rR\u001e\u0010\u0083\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\u000b\u001a\u0005\b\u0082\u0001\u0010\rR\u001e\u0010\u0086\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u000b\u001a\u0005\b\u0085\u0001\u0010\rR\u001e\u0010\u0089\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\u000b\u001a\u0005\b\u0088\u0001\u0010\rR\u001e\u0010\u008c\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u000b\u001a\u0005\b\u008b\u0001\u0010\rR\u001e\u0010\u008f\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\u000b\u001a\u0005\b\u008e\u0001\u0010\rR\u001e\u0010\u0092\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010\u000b\u001a\u0005\b\u0091\u0001\u0010\rR\u001e\u0010\u0095\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010\u000b\u001a\u0005\b\u0094\u0001\u0010\rR\u001e\u0010\u0098\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010\u000b\u001a\u0005\b\u0097\u0001\u0010\r¨\u0006\u0099\u0001"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/manager/AdUnitIds;", "", "<init>", "()V", "", "INTERSTITIAL_DEBUG", "Ljava/lang/String;", "APP_OPEN_DEBUG", "REWARDED_DEBUG", "NATIVE_DEBUG", "a", "Lkotlin/Lazy;", "getCOLD_START_OPEN_ID", "()Ljava/lang/String;", "COLD_START_OPEN_ID", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getCOLD_START_INTERSTITIAL_ID", "COLD_START_INTERSTITIAL_ID", "c", "getAPP_OPEN_ID", "APP_OPEN_ID", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getREWARDED_AD_ID", "REWARDED_AD_ID", "e", "getINTERSTITIALS_APP_OPEN_AD_ID", "INTERSTITIALS_APP_OPEN_AD_ID", "f", "getINTERSTITIALS_APP_OPEN_AD_ID_V2", "INTERSTITIALS_APP_OPEN_AD_ID_V2", "g", "getINTERSTITIALS_HISTORY_AD_ID", "INTERSTITIALS_HISTORY_AD_ID", "h", "getNATIVE_HISTORY_AD_ID", "NATIVE_HISTORY_AD_ID", "i", "getINTERSTITIALS_FOLLOWUP_AD_ID", "INTERSTITIALS_FOLLOWUP_AD_ID", "j", "getINTERSTITIALS_AD_ID", "INTERSTITIALS_AD_ID", CampaignEx.JSON_KEY_AD_K, "getOCR_A1", "OCR_A1", "l", "getOCR_A2", "OCR_A2", "m", "getOCR_A3", "OCR_A3", "n", "getOCR_A4", "OCR_A4", "o", "getOCR_A5", "OCR_A5", TtmlNode.TAG_P, "getOCR_B1", "OCR_B1", CampaignEx.JSON_KEY_AD_Q, "getOCR_B2", "OCR_B2", CampaignEx.JSON_KEY_AD_R, "getOCR_C1", "OCR_C1", "s", "getOCR_C2", "OCR_C2", "t", "getOCR_C3", "OCR_C3", "u", "getOCR_D1", "OCR_D1", "v", "getOCR_D2", "OCR_D2", "w", "getOCR_E1", "OCR_E1", "x", "getOCR_E2", "OCR_E2", "y", "getOCR_E3", "OCR_E3", "z", "getOCR_F1", "OCR_F1", "A", "getOCR_F2", "OCR_F2", "B", "getSA_HSInt_J1", "SA_HSInt_J1", "C", "getSA_HSInt_J3", "SA_HSInt_J3", "D", "getSA_HSInt_J5", "SA_HSInt_J5", "E", "getSA_HSInt_K1", "SA_HSInt_K1", "F", "getSA_HSInt_K2", "SA_HSInt_K2", "G", "getSA_HSInt_L1", "SA_HSInt_L1", "H", "getSA_HSInt_L3", "SA_HSInt_L3", "I", "getSA_HSInt_L5", "SA_HSInt_L5", "J", "getSA_HSInt_G1", "SA_HSInt_G1", "K", "getSA_HSInt_G2", "SA_HSInt_G2", "L", "getSA_AnswerInt_A1", "SA_AnswerInt_A1", "M", "getSA_AnswerInt_A3", "SA_AnswerInt_A3", "N", "getSA_AnswerInt_A5", "SA_AnswerInt_A5", "O", "getSA_AnswerInt_B1", "SA_AnswerInt_B1", "P", "getSA_AnswerInt_B2", "SA_AnswerInt_B2", "Q", "getSA_AnswerInt_C1", "SA_AnswerInt_C1", "R", "getSA_AnswerInt_C3", "SA_AnswerInt_C3", "S", "getSA_AnswerInt_C5", "SA_AnswerInt_C5", "T", "getSA_Int_Answer", "SA_Int_Answer", "U", "getSA_Int_Answer2", "SA_Int_Answer2", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdUnitIds {

    @NotNull
    public static final String APP_OPEN_DEBUG = "ca-app-pub-3940256099942544/9257395921";

    @NotNull
    public static final String INTERSTITIAL_DEBUG = "ca-app-pub-3940256099942544/1033173712";

    @NotNull
    public static final String NATIVE_DEBUG = "ca-app-pub-3940256099942544/2247696110";

    @NotNull
    public static final String REWARDED_DEBUG = "ca-app-pub-3940256099942544/5224354917";

    @NotNull
    public static final AdUnitIds INSTANCE = new AdUnitIds();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy COLD_START_OPEN_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.f
        public final Object invoke() {
            return AdUnitIds.X();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy COLD_START_INTERSTITIAL_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.h
        public final Object invoke() {
            return AdUnitIds.W();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy APP_OPEN_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.t
        public final Object invoke() {
            return AdUnitIds.V();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy REWARDED_AD_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.f0
        public final Object invoke() {
            return AdUnitIds.v0();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Lazy INTERSTITIALS_APP_OPEN_AD_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.o0
        public final Object invoke() {
            return AdUnitIds.a0();
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Lazy INTERSTITIALS_APP_OPEN_AD_ID_V2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.p0
        public final Object invoke() {
            return AdUnitIds.Z();
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Lazy INTERSTITIALS_HISTORY_AD_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.q0
        public final Object invoke() {
            return AdUnitIds.c0();
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Lazy NATIVE_HISTORY_AD_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.r0
        public final Object invoke() {
            return AdUnitIds.d0();
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Lazy INTERSTITIALS_FOLLOWUP_AD_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.s0
        public final Object invoke() {
            return AdUnitIds.b0();
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Lazy INTERSTITIALS_AD_ID = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.t0
        public final Object invoke() {
            return AdUnitIds.Y();
        }
    });

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_A1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.q
        public final Object invoke() {
            return AdUnitIds.e0();
        }
    });

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_A2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.b0
        public final Object invoke() {
            return AdUnitIds.f0();
        }
    });

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_A3 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.m0
        public final Object invoke() {
            return AdUnitIds.g0();
        }
    });

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_A4 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.u0
        public final Object invoke() {
            return AdUnitIds.h0();
        }
    });

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_A5 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.v0
        public final Object invoke() {
            return AdUnitIds.i0();
        }
    });

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_B1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.w0
        public final Object invoke() {
            return AdUnitIds.j0();
        }
    });

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_B2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.x0
        public final Object invoke() {
            return AdUnitIds.k0();
        }
    });

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_C1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.y0
        public final Object invoke() {
            return AdUnitIds.l0();
        }
    });

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_C2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.z0
        public final Object invoke() {
            return AdUnitIds.m0();
        }
    });

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_C3 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.g
        public final Object invoke() {
            return AdUnitIds.n0();
        }
    });

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_D1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.i
        public final Object invoke() {
            return AdUnitIds.o0();
        }
    });

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_D2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.j
        public final Object invoke() {
            return AdUnitIds.p0();
        }
    });

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_E1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.k
        public final Object invoke() {
            return AdUnitIds.q0();
        }
    });

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_E2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.l
        public final Object invoke() {
            return AdUnitIds.r0();
        }
    });

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_E3 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.m
        public final Object invoke() {
            return AdUnitIds.s0();
        }
    });

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_F1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.n
        public final Object invoke() {
            return AdUnitIds.t0();
        }
    });

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final Lazy OCR_F2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.o
        public final Object invoke() {
            return AdUnitIds.u0();
        }
    });

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_HSInt_J1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.p
        public final Object invoke() {
            return AdUnitIds.G0();
        }
    });

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_HSInt_J3 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.r
        public final Object invoke() {
            return AdUnitIds.H0();
        }
    });

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_HSInt_J5 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.s
        public final Object invoke() {
            return AdUnitIds.I0();
        }
    });

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_HSInt_K1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.u
        public final Object invoke() {
            return AdUnitIds.J0();
        }
    });

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_HSInt_K2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.v
        public final Object invoke() {
            return AdUnitIds.K0();
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_HSInt_L1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.w
        public final Object invoke() {
            return AdUnitIds.L0();
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_HSInt_L3 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.x
        public final Object invoke() {
            return AdUnitIds.M0();
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_HSInt_L5 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.y
        public final Object invoke() {
            return AdUnitIds.N0();
        }
    });

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_HSInt_G1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.z
        public final Object invoke() {
            return AdUnitIds.E0();
        }
    });

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_HSInt_G2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.a0
        public final Object invoke() {
            return AdUnitIds.F0();
        }
    });

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_AnswerInt_A1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.c0
        public final Object invoke() {
            return AdUnitIds.w0();
        }
    });

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_AnswerInt_A3 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.d0
        public final Object invoke() {
            return AdUnitIds.x0();
        }
    });

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_AnswerInt_A5 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.e0
        public final Object invoke() {
            return AdUnitIds.y0();
        }
    });

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_AnswerInt_B1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.g0
        public final Object invoke() {
            return AdUnitIds.z0();
        }
    });

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_AnswerInt_B2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.h0
        public final Object invoke() {
            return AdUnitIds.A0();
        }
    });

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_AnswerInt_C1 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.i0
        public final Object invoke() {
            return AdUnitIds.B0();
        }
    });

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_AnswerInt_C3 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.j0
        public final Object invoke() {
            return AdUnitIds.C0();
        }
    });

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_AnswerInt_C5 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.k0
        public final Object invoke() {
            return AdUnitIds.D0();
        }
    });

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_Int_Answer = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.l0
        public final Object invoke() {
            return AdUnitIds.P0();
        }
    });

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    public static final Lazy SA_Int_Answer2 = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.ad.manager.n0
        public final Object invoke() {
            return AdUnitIds.O0();
        }
    });

    public static final String A0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/5679452997" : "ca-app-pub-3940256099942544/1033173712_SA_AnswerInt_B2";
    }

    public static final String B0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/5134843309" : "ca-app-pub-3940256099942544/1033173712_SA_AnswerInt_C1";
    }

    public static final String C0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/4924774520" : "ca-app-pub-3940256099942544/1033173712_SA_AnswerInt_C3";
    }

    public static final String D0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/3021500062" : "ca-app-pub-3940256099942544/1033173712_SA_AnswerInt_C5";
    }

    public static final String E0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/5235194588" : "ca-app-pub-3940256099942544/1033173712_SA_HSInt_G1";
    }

    public static final String F0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/9215744140" : "ca-app-pub-3940256099942544/1033173712_SA_HSInt_G2";
    }

    public static final String G0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/4227889775" : "ca-app-pub-3940256099942544/1033173712_SA_HSInt_J1";
    }

    public static final String H0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/3451770825" : "ca-app-pub-3940256099942544/1033173712_SA_HSInt_J3";
    }

    public static final String I0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/2573803426" : "ca-app-pub-3940256099942544/1033173712_SA_HSInt_J5";
    }

    public static final String J0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/7092181674" : "ca-app-pub-3940256099942544/1033173712_SA_HSInt_K1";
    }

    public static final String K0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/8289164530" : "ca-app-pub-3940256099942544/1033173712_SA_HSInt_K2";
    }

    public static final String L0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/9358703629" : "ca-app-pub-3940256099942544/1033173712_SA_HSInt_L1";
    }

    public static final String M0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/9073022342" : "ca-app-pub-3940256099942544/1033173712_SA_HSInt_L3";
    }

    public static final String N0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/6446859008" : "ca-app-pub-3940256099942544/1033173712_SA_HSInt_L5";
    }

    public static final String O0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/9395336724" : INTERSTITIAL_DEBUG;
    }

    public static final String P0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/3144788990" : INTERSTITIAL_DEBUG;
    }

    public static final String V() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/3495426216" : APP_OPEN_DEBUG;
    }

    public static final String W() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/1360874977" : INTERSTITIAL_DEBUG;
    }

    public static final String X() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/5982646266" : APP_OPEN_DEBUG;
    }

    public static final String Y() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/6955587322" : INTERSTITIAL_DEBUG;
    }

    public static final String Z() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/4974629693" : INTERSTITIAL_DEBUG;
    }

    public static final String a0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/9291565497" : INTERSTITIAL_DEBUG;
    }

    public static final String b0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/4997399827" : INTERSTITIAL_DEBUG;
    }

    public static final String c0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/6919992212" : INTERSTITIAL_DEBUG;
    }

    public static final String d0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/5342707736" : NATIVE_DEBUG;
    }

    public static final String e0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/4956200166" : "ca-app-pub-3940256099942544/1033173712_A1";
    }

    public static final String f0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/7390791813" : "ca-app-pub-3940256099942544/1033173712_A2";
    }

    public static final String g0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/3587278170" : "ca-app-pub-3940256099942544/1033173712_A3";
    }

    public static final String h0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/2733028369" : "ca-app-pub-3940256099942544/1033173712_A4";
    }

    public static final String i0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/2541456676" : "ca-app-pub-3940256099942544/1033173712_A5";
    }

    public static final String j0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/4708788157" : "ca-app-pub-3940256099942544/1033173712_B1";
    }

    public static final String k0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/3395706480" : "ca-app-pub-3940256099942544/1033173712_B2";
    }

    public static final String l0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/9983782678" : "ca-app-pub-3940256099942544/1033173712_C1";
    }

    public static final String m0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/1507909742" : "ca-app-pub-3940256099942544/1033173712_C2";
    }

    public static final String n0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/2760948526" : "ca-app-pub-3940256099942544/1033173712_C3";
    }

    public static final String o0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/2409927874" : "ca-app-pub-3940256099942544/1033173712_D1";
    }

    public static final String p0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/7606414230" : "ca-app-pub-3940256099942544/1033173712_D2";
    }

    public static final String q0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/4899362674" : "ca-app-pub-3940256099942544/1033173712_E1";
    }

    public static final String r0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/9960117665" : "ca-app-pub-3940256099942544/1033173712_E2";
    }

    public static final String s0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/8046709699" : "ca-app-pub-3940256099942544/1033173712_E3";
    }

    public static final String t0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/7685308114" : "ca-app-pub-3940256099942544/1033173712_F1";
    }

    public static final String u0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/2139776891" : "ca-app-pub-3940256099942544/1033173712_F2";
    }

    public static final String v0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/3348101536" : REWARDED_DEBUG;
    }

    public static final String w0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/5302364260" : "ca-app-pub-3940256099942544/1033173712_SA_AnswerInt_A1";
    }

    public static final String x0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/3775344386" : "ca-app-pub-3940256099942544/1033173712_SA_AnswerInt_A3";
    }

    public static final String y0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/2023279017" : "ca-app-pub-3940256099942544/1033173712_SA_AnswerInt_A5";
    }

    public static final String z0() {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return (appConstantInfo.getBuildType() == BuildType.RELEASE || appConstantInfo.getBuildType() == BuildType.ONLINE) ? "ca-app-pub-5844091167132219/2185246337" : "ca-app-pub-3940256099942544/1033173712_SA_AnswerInt_B1";
    }

    @NotNull
    public final String getAPP_OPEN_ID() {
        return (String) APP_OPEN_ID.getValue();
    }

    @NotNull
    public final String getCOLD_START_INTERSTITIAL_ID() {
        return (String) COLD_START_INTERSTITIAL_ID.getValue();
    }

    @NotNull
    public final String getCOLD_START_OPEN_ID() {
        return (String) COLD_START_OPEN_ID.getValue();
    }

    @NotNull
    public final String getINTERSTITIALS_AD_ID() {
        return (String) INTERSTITIALS_AD_ID.getValue();
    }

    @NotNull
    public final String getINTERSTITIALS_APP_OPEN_AD_ID() {
        return (String) INTERSTITIALS_APP_OPEN_AD_ID.getValue();
    }

    @NotNull
    public final String getINTERSTITIALS_APP_OPEN_AD_ID_V2() {
        return (String) INTERSTITIALS_APP_OPEN_AD_ID_V2.getValue();
    }

    @NotNull
    public final String getINTERSTITIALS_FOLLOWUP_AD_ID() {
        return (String) INTERSTITIALS_FOLLOWUP_AD_ID.getValue();
    }

    @NotNull
    public final String getINTERSTITIALS_HISTORY_AD_ID() {
        return (String) INTERSTITIALS_HISTORY_AD_ID.getValue();
    }

    @NotNull
    public final String getNATIVE_HISTORY_AD_ID() {
        return (String) NATIVE_HISTORY_AD_ID.getValue();
    }

    @NotNull
    public final String getOCR_A1() {
        return (String) OCR_A1.getValue();
    }

    @NotNull
    public final String getOCR_A2() {
        return (String) OCR_A2.getValue();
    }

    @NotNull
    public final String getOCR_A3() {
        return (String) OCR_A3.getValue();
    }

    @NotNull
    public final String getOCR_A4() {
        return (String) OCR_A4.getValue();
    }

    @NotNull
    public final String getOCR_A5() {
        return (String) OCR_A5.getValue();
    }

    @NotNull
    public final String getOCR_B1() {
        return (String) OCR_B1.getValue();
    }

    @NotNull
    public final String getOCR_B2() {
        return (String) OCR_B2.getValue();
    }

    @NotNull
    public final String getOCR_C1() {
        return (String) OCR_C1.getValue();
    }

    @NotNull
    public final String getOCR_C2() {
        return (String) OCR_C2.getValue();
    }

    @NotNull
    public final String getOCR_C3() {
        return (String) OCR_C3.getValue();
    }

    @NotNull
    public final String getOCR_D1() {
        return (String) OCR_D1.getValue();
    }

    @NotNull
    public final String getOCR_D2() {
        return (String) OCR_D2.getValue();
    }

    @NotNull
    public final String getOCR_E1() {
        return (String) OCR_E1.getValue();
    }

    @NotNull
    public final String getOCR_E2() {
        return (String) OCR_E2.getValue();
    }

    @NotNull
    public final String getOCR_E3() {
        return (String) OCR_E3.getValue();
    }

    @NotNull
    public final String getOCR_F1() {
        return (String) OCR_F1.getValue();
    }

    @NotNull
    public final String getOCR_F2() {
        return (String) OCR_F2.getValue();
    }

    @NotNull
    public final String getREWARDED_AD_ID() {
        return (String) REWARDED_AD_ID.getValue();
    }

    @NotNull
    public final String getSA_AnswerInt_A1() {
        return (String) SA_AnswerInt_A1.getValue();
    }

    @NotNull
    public final String getSA_AnswerInt_A3() {
        return (String) SA_AnswerInt_A3.getValue();
    }

    @NotNull
    public final String getSA_AnswerInt_A5() {
        return (String) SA_AnswerInt_A5.getValue();
    }

    @NotNull
    public final String getSA_AnswerInt_B1() {
        return (String) SA_AnswerInt_B1.getValue();
    }

    @NotNull
    public final String getSA_AnswerInt_B2() {
        return (String) SA_AnswerInt_B2.getValue();
    }

    @NotNull
    public final String getSA_AnswerInt_C1() {
        return (String) SA_AnswerInt_C1.getValue();
    }

    @NotNull
    public final String getSA_AnswerInt_C3() {
        return (String) SA_AnswerInt_C3.getValue();
    }

    @NotNull
    public final String getSA_AnswerInt_C5() {
        return (String) SA_AnswerInt_C5.getValue();
    }

    @NotNull
    public final String getSA_HSInt_G1() {
        return (String) SA_HSInt_G1.getValue();
    }

    @NotNull
    public final String getSA_HSInt_G2() {
        return (String) SA_HSInt_G2.getValue();
    }

    @NotNull
    public final String getSA_HSInt_J1() {
        return (String) SA_HSInt_J1.getValue();
    }

    @NotNull
    public final String getSA_HSInt_J3() {
        return (String) SA_HSInt_J3.getValue();
    }

    @NotNull
    public final String getSA_HSInt_J5() {
        return (String) SA_HSInt_J5.getValue();
    }

    @NotNull
    public final String getSA_HSInt_K1() {
        return (String) SA_HSInt_K1.getValue();
    }

    @NotNull
    public final String getSA_HSInt_K2() {
        return (String) SA_HSInt_K2.getValue();
    }

    @NotNull
    public final String getSA_HSInt_L1() {
        return (String) SA_HSInt_L1.getValue();
    }

    @NotNull
    public final String getSA_HSInt_L3() {
        return (String) SA_HSInt_L3.getValue();
    }

    @NotNull
    public final String getSA_HSInt_L5() {
        return (String) SA_HSInt_L5.getValue();
    }

    @NotNull
    public final String getSA_Int_Answer() {
        return (String) SA_Int_Answer.getValue();
    }

    @NotNull
    public final String getSA_Int_Answer2() {
        return (String) SA_Int_Answer2.getValue();
    }
}
