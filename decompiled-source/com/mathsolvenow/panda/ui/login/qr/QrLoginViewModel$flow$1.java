package com.mathsolvenow.panda.ui.login.qr;

import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GetTokenResult;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.app.auth.AuthManager;
import com.mathsolvenow.panda.app.auth.IAuthCallback;
import com.mathsolvenow.panda.app.manager.LoginMethod;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.ui.login.LoginViewModelKt;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: compiled from: QrLoginViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\b\u0010\tJ \u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\u000f\u0010\tR\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0004R\u001a\u0010\u0017\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"com/mathsolvenow/panda/ui/login/qr/QrLoginViewModel$flow$1", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginGateway;", "", "canSignIn", "()Z", "", "id", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginReply;", "exchange", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BidResponsed.KEY_TOKEN, "email", "", "signIn", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acknowledge", "a", "Z", "isLoggedIn", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getCurrentEmail", "()Ljava/lang/String;", "currentEmail", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQrLoginViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QrLoginViewModel.kt\ncom/mathsolvenow/panda/ui/login/qr/QrLoginViewModel$flow$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1#2:117\n1563#3:118\n1634#3,3:119\n295#3,2:122\n*S KotlinDebug\n*F\n+ 1 QrLoginViewModel.kt\ncom/mathsolvenow/panda/ui/login/qr/QrLoginViewModel$flow$1\n*L\n48#1:118\n48#1:119,3\n48#1:122,2\n*E\n"})
public final class QrLoginViewModel$flow$1 implements QrLoginGateway {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean isLoggedIn;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String currentEmail;
    public final /* synthetic */ QrLoginViewModel c;

    public QrLoginViewModel$flow$1(QrLoginViewModel qrLoginViewModel) {
        this.c = qrLoginViewModel;
        this.isLoggedIn = qrLoginViewModel.startingLoggedIn;
        UserInfo userInfoData = UserManager.INSTANCE.getUserInfoData();
        String email = userInfoData != null ? userInfoData.getEmail() : null;
        this.currentEmail = email == null ? "" : email;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mathsolvenow.panda.ui.login.qr.QrLoginGateway
    public Object acknowledge(String str, Continuation<? super Unit> continuation) throws Throwable {
        QrLoginViewModel$flow$1$acknowledge$1 qrLoginViewModel$flow$1$acknowledge$1;
        QrLoginViewModel$flow$1 qrLoginViewModel$flow$1;
        if (continuation instanceof QrLoginViewModel$flow$1$acknowledge$1) {
            qrLoginViewModel$flow$1$acknowledge$1 = (QrLoginViewModel$flow$1$acknowledge$1) continuation;
            int i = qrLoginViewModel$flow$1$acknowledge$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                qrLoginViewModel$flow$1$acknowledge$1.label = i - Integer.MIN_VALUE;
            } else {
                qrLoginViewModel$flow$1$acknowledge$1 = new QrLoginViewModel$flow$1$acknowledge$1(this, continuation);
            }
        } else {
            qrLoginViewModel$flow$1$acknowledge$1 = new QrLoginViewModel$flow$1$acknowledge$1(this, continuation);
        }
        Object objAcknowledge = qrLoginViewModel$flow$1$acknowledge$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = qrLoginViewModel$flow$1$acknowledge$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAcknowledge);
            this.c.b();
            try {
                QrLoginApi api = QrLoginApiFactory.INSTANCE.getApi();
                qrLoginViewModel$flow$1$acknowledge$1.L$0 = this;
                qrLoginViewModel$flow$1$acknowledge$1.label = 1;
                objAcknowledge = api.acknowledge(str, qrLoginViewModel$flow$1$acknowledge$1);
                if (objAcknowledge == coroutine_suspended) {
                    return coroutine_suspended;
                }
                qrLoginViewModel$flow$1 = this;
            } catch (Throwable th) {
                th = th;
                qrLoginViewModel$flow$1 = this;
                qrLoginViewModel$flow$1.c.b();
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qrLoginViewModel$flow$1 = (QrLoginViewModel$flow$1) qrLoginViewModel$flow$1$acknowledge$1.L$0;
            try {
                ResultKt.throwOnFailure(objAcknowledge);
            } catch (Throwable th2) {
                th = th2;
                qrLoginViewModel$flow$1.c.b();
                throw th;
            }
        }
        qrLoginViewModel$flow$1.c.b();
        return Unit.INSTANCE;
    }

    @Override // com.mathsolvenow.panda.ui.login.qr.QrLoginGateway
    public boolean canSignIn() {
        FirebaseUser currentUser = LoginViewModelKt.getFirebaseAuth().getCurrentUser();
        if (Intrinsics.areEqual(currentUser != null ? currentUser.getUid() : null, this.c.startingUid)) {
            UserManager userManager = UserManager.INSTANCE;
            UserInfo userInfoData = userManager.getUserInfoData();
            if (Intrinsics.areEqual(userInfoData != null ? userInfoData.getUserID() : null, this.c.startingLocalUid) && userManager.isRealLoggedIn() == this.c.startingLoggedIn && (!this.c.startingLoggedIn || Intrinsics.areEqual(this.c.startingUid, this.c.startingLocalUid))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b5 A[PHI: r9
  0x00b5: PHI (r9v17 java.lang.Object) = (r9v11 java.lang.Object), (r9v1 java.lang.Object) binds: [B:47:0x00b2, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.mathsolvenow.panda.ui.login.qr.QrLoginGateway
    public Object exchange(String str, Continuation<? super QrLoginReply> continuation) {
        QrLoginViewModel$flow$1$exchange$1 qrLoginViewModel$flow$1$exchange$1;
        QrLoginViewModel$flow$1 qrLoginViewModel$flow$1;
        String str2;
        Task idToken;
        String token;
        if (continuation instanceof QrLoginViewModel$flow$1$exchange$1) {
            qrLoginViewModel$flow$1$exchange$1 = (QrLoginViewModel$flow$1$exchange$1) continuation;
            int i = qrLoginViewModel$flow$1$exchange$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                qrLoginViewModel$flow$1$exchange$1.label = i - Integer.MIN_VALUE;
            } else {
                qrLoginViewModel$flow$1$exchange$1 = new QrLoginViewModel$flow$1$exchange$1(this, continuation);
            }
        } else {
            qrLoginViewModel$flow$1$exchange$1 = new QrLoginViewModel$flow$1$exchange$1(this, continuation);
        }
        QrLoginViewModel$flow$1$exchange$1 qrLoginViewModel$flow$1$exchange$2 = qrLoginViewModel$flow$1$exchange$1;
        Object objAwait = qrLoginViewModel$flow$1$exchange$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = qrLoginViewModel$flow$1$exchange$2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) qrLoginViewModel$flow$1$exchange$2.L$1;
                qrLoginViewModel$flow$1 = (QrLoginViewModel$flow$1) qrLoginViewModel$flow$1$exchange$2.L$0;
                ResultKt.throwOnFailure(objAwait);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            return objAwait;
        }
        ResultKt.throwOnFailure(objAwait);
        if (this.c.startingLoggedIn) {
            FirebaseUser currentUser = LoginViewModelKt.getFirebaseAuth().getCurrentUser();
            if (currentUser != null && (idToken = currentUser.getIdToken(false)) != null) {
                qrLoginViewModel$flow$1$exchange$2.L$0 = this;
                qrLoginViewModel$flow$1$exchange$2.L$1 = str;
                qrLoginViewModel$flow$1$exchange$2.label = 1;
                objAwait = TasksKt.await(idToken, qrLoginViewModel$flow$1$exchange$2);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                qrLoginViewModel$flow$1 = this;
            }
            throw new QrLoginSessionChanged();
        }
        qrLoginViewModel$flow$1 = this;
        str2 = "";
        if (qrLoginViewModel$flow$1.canSignIn()) {
            throw new QrLoginSessionChanged();
        }
        QrLoginApi api = QrLoginApiFactory.INSTANCE.getApi();
        String str3 = qrLoginViewModel$flow$1.c.startingLocalUid;
        String str4 = str3 != null ? str3 : "";
        qrLoginViewModel$flow$1$exchange$2.L$0 = null;
        qrLoginViewModel$flow$1$exchange$2.L$1 = null;
        qrLoginViewModel$flow$1$exchange$2.label = 2;
        objAwait = api.exchange(str4, BuildConfig.VERSION_NAME, str2, str, qrLoginViewModel$flow$1$exchange$2);
        if (objAwait == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objAwait;
        GetTokenResult getTokenResult = (GetTokenResult) objAwait;
        if (getTokenResult != null && (token = getTokenResult.getToken()) != null) {
            if (StringsKt.isBlank(token)) {
                token = null;
            }
            if (token != null) {
                str2 = token;
                if (qrLoginViewModel$flow$1.canSignIn()) {
                    throw new QrLoginSessionChanged();
                }
                QrLoginApi api2 = QrLoginApiFactory.INSTANCE.getApi();
                String str5 = qrLoginViewModel$flow$1.c.startingLocalUid;
                if (str5 != null) {
                }
                qrLoginViewModel$flow$1$exchange$2.L$0 = null;
                qrLoginViewModel$flow$1$exchange$2.L$1 = null;
                qrLoginViewModel$flow$1$exchange$2.label = 2;
                objAwait = api2.exchange(str4, BuildConfig.VERSION_NAME, str2, str, qrLoginViewModel$flow$1$exchange$2);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAwait;
            }
        }
        throw new QrLoginSessionChanged();
    }

    @Override // com.mathsolvenow.panda.ui.login.qr.QrLoginGateway
    public String getCurrentEmail() {
        return this.currentEmail;
    }

    @Override // com.mathsolvenow.panda.ui.login.qr.QrLoginGateway
    /* JADX INFO: renamed from: isLoggedIn, reason: from getter */
    public boolean getIsLoggedIn() {
        return this.isLoggedIn;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.mathsolvenow.panda.ui.login.qr.QrLoginGateway
    public Object signIn(String str, String str2, Continuation<? super Unit> continuation) throws Exception {
        QrLoginViewModel$flow$1$signIn$1 qrLoginViewModel$flow$1$signIn$1;
        QrLoginViewModel$flow$1 qrLoginViewModel$flow$1;
        String str3;
        IAuthCallback iAuthCallback;
        Object next;
        String str4;
        if (continuation instanceof QrLoginViewModel$flow$1$signIn$1) {
            qrLoginViewModel$flow$1$signIn$1 = (QrLoginViewModel$flow$1$signIn$1) continuation;
            int i = qrLoginViewModel$flow$1$signIn$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                qrLoginViewModel$flow$1$signIn$1.label = i - Integer.MIN_VALUE;
            } else {
                qrLoginViewModel$flow$1$signIn$1 = new QrLoginViewModel$flow$1$signIn$1(this, continuation);
            }
        } else {
            qrLoginViewModel$flow$1$signIn$1 = new QrLoginViewModel$flow$1$signIn$1(this, continuation);
        }
        Object objAwait = qrLoginViewModel$flow$1$signIn$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = qrLoginViewModel$flow$1$signIn$1.label;
        int i3 = 1;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                if (!canSignIn()) {
                    throw new QrLoginSessionChanged();
                }
                Task taskSignInWithCustomToken = LoginViewModelKt.getFirebaseAuth().signInWithCustomToken(str);
                Intrinsics.checkNotNullExpressionValue(taskSignInWithCustomToken, "signInWithCustomToken(...)");
                qrLoginViewModel$flow$1$signIn$1.L$0 = this;
                qrLoginViewModel$flow$1$signIn$1.L$1 = str2;
                qrLoginViewModel$flow$1$signIn$1.label = 1;
                objAwait = TasksKt.await(taskSignInWithCustomToken, qrLoginViewModel$flow$1$signIn$1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                qrLoginViewModel$flow$1 = this;
                str3 = str2;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) qrLoginViewModel$flow$1$signIn$1.L$1;
                qrLoginViewModel$flow$1 = (QrLoginViewModel$flow$1) qrLoginViewModel$flow$1$signIn$1.L$0;
                ResultKt.throwOnFailure(objAwait);
            }
            FirebaseUser user = ((AuthResult) objAwait).getUser();
            if (user == null) {
                throw new IllegalStateException("empty_auth_result");
            }
            if (user.isAnonymous()) {
                throw new IllegalStateException("Check failed.");
            }
            List providerData = user.getProviderData();
            Intrinsics.checkNotNullExpressionValue(providerData, "getProviderData(...)");
            List list = providerData;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((com.google.firebase.auth.UserInfo) it.next()).getProviderId());
            }
            Iterator it2 = arrayList.iterator();
            do {
                iAuthCallback = null;
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!CollectionsKt.listOf(new String[]{"google.com", "apple.com", "facebook.com", "password"}).contains((String) next));
            String str5 = (String) next;
            if (str5 != null) {
                switch (str5.hashCode()) {
                    case -2095271699:
                        str4 = !str5.equals("apple.com") ? "custom" : "apple";
                        break;
                    case -1536293812:
                        if (str5.equals("google.com")) {
                            str4 = "google";
                        }
                        break;
                    case -364826023:
                        if (str5.equals("facebook.com")) {
                            str4 = "facebook";
                        }
                        break;
                    case 1216985755:
                        if (str5.equals("password")) {
                            str4 = "email";
                        }
                        break;
                    default:
                        break;
                }
            }
            UserManager userManager = UserManager.INSTANCE;
            QrLoginViewModel qrLoginViewModel = qrLoginViewModel$flow$1.c;
            synchronized (userManager) {
                try {
                    FirebaseUser currentUser = LoginViewModelKt.getFirebaseAuth().getCurrentUser();
                    if (Intrinsics.areEqual(currentUser != null ? currentUser.getUid() : null, user.getUid())) {
                        UserInfo userInfoData = userManager.getUserInfoData();
                        if (Intrinsics.areEqual(userInfoData != null ? userInfoData.getUserID() : null, qrLoginViewModel.startingLocalUid) && userManager.isRealLoggedIn() == qrLoginViewModel.startingLoggedIn) {
                            AuthManager authManager = new AuthManager(iAuthCallback, i3, iAuthCallback);
                            Pair pair = TuplesKt.to("isSigned", Boxing.boxInt(1));
                            Pair pair2 = TuplesKt.to("isAnonymous", Boxing.boxBoolean(false));
                            Pair pair3 = TuplesKt.to("userID", user.getUid());
                            String displayName = user.getDisplayName();
                            if (displayName == null) {
                                displayName = "";
                            }
                            Pair pair4 = TuplesKt.to("userName", displayName);
                            String email = user.getEmail();
                            if (email != null) {
                                str3 = email;
                            }
                            AuthManager.handleSignInSuccess$default(authManager, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("email", str3), TuplesKt.to("loginType", str4), TuplesKt.to("method", LoginMethod.qrcode.getMethod()), TuplesKt.to("role", Boxing.boxInt(0))}), null, 2, null);
                            qrLoginViewModel.confirmedUid = user.getUid();
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                    throw new QrLoginSessionChanged();
                } catch (Throwable th) {
                    throw th;
                }
            }
            qrLoginViewModel$flow$1.c.b();
            return Unit.INSTANCE;
        } catch (Exception e) {
            AuthManager.INSTANCE.logLoginFailure(LoginMethod.qrcode.getMethod(), e instanceof QrLoginSessionChanged ? "session_changed" : "credential_exchange_failed");
            throw e;
        }
    }
}
