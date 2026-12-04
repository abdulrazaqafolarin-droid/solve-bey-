package com.mathsolvenow.panda.ui.login;

import android.util.Log;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FacebookAuthProvider;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.GoogleAuthProvider;
import com.mathsolvenow.panda.app.auth.AuthManager;
import com.mathsolvenow.panda.app.manager.LoginMethod;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LoginViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.login.LoginViewModel$authLogin$1", f = "LoginViewModel.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
public final class LoginViewModel$authLogin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $authType;
    final /* synthetic */ String $token;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LoginViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$authLogin$1(String str, String str2, LoginViewModel loginViewModel, Continuation<? super LoginViewModel$authLogin$1> continuation) {
        super(2, continuation);
        this.$authType = str;
        this.$token = str2;
        this.this$0 = loginViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoginViewModel$authLogin$1 loginViewModel$authLogin$1 = new LoginViewModel$authLogin$1(this.$authType, this.$token, this.this$0, continuation);
        loginViewModel$authLogin$1.L$0 = obj;
        return loginViewModel$authLogin$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String simpleName;
        String str;
        LoginViewModel loginViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                str = this.$authType;
                String str2 = this.$token;
                LoginViewModel loginViewModel2 = this.this$0;
                Result.Companion companion = Result.Companion;
                AuthCredential credential = Intrinsics.areEqual(str, LoginMethod.google.getMethod()) ? GoogleAuthProvider.getCredential(str2, (String) null) : FacebookAuthProvider.getCredential(str2);
                Intrinsics.checkNotNull(credential);
                this.L$0 = str;
                this.L$1 = loginViewModel2;
                this.label = 1;
                obj = loginViewModel2.linkWithCredential(str, credential, (12 & 4) != 0 ? "" : null, (12 & 8) != 0 ? "" : null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                loginViewModel = loginViewModel2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                loginViewModel = (LoginViewModel) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            loginViewModel.g((AuthResult) obj, str);
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
        String str3 = this.$authType;
        LoginViewModel loginViewModel3 = this.this$0;
        Throwable th2 = Result.exceptionOrNull-impl(obj2);
        if (th2 != null) {
            FirebaseAuthException firebaseAuthException = th2 instanceof FirebaseAuthException ? (FirebaseAuthException) th2 : null;
            if (firebaseAuthException == null || (simpleName = firebaseAuthException.getErrorCode()) == null) {
                simpleName = th2.getClass().getSimpleName();
            }
            Log.w("LoginViewModel", "authLogin failed: type=" + str3 + ", code=" + simpleName, th2);
            AuthManager.INSTANCE.logLoginFailure(str3, simpleName);
            loginViewModel3.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(false));
            loginViewModel3.getLoginResult().postValue(Boxing.boxBoolean(false));
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
