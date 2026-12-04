package com.mathsolvenow.panda.user.provider;

import com.mathsolvenow.panda.data.model.bean.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UserInfoDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\tJ\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\tJ\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\tJ\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\tR\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/user/provider/UserInfoDelegate;", "Lcom/mathsolvenow/panda/user/provider/IUserInfoProvider;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "userInfoFlow", "<init>", "(Lkotlinx/coroutines/flow/StateFlow;)V", "", "getUserId", "()Ljava/lang/String;", "getUserName", "getEmail", "getCountryCode", "", "isSignedIn", "()Z", "isAnonymous", "", "getRole", "()I", "getLoginType", "getBalance", "isValidUser", "getUserIdentity", "getGrade", "a", "Lkotlinx/coroutines/flow/StateFlow;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserInfoDelegate implements IUserInfoProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<UserInfo> userInfoFlow;

    public UserInfoDelegate(@NotNull StateFlow<UserInfo> stateFlow) {
        Intrinsics.checkNotNullParameter(stateFlow, "userInfoFlow");
        this.userInfoFlow = stateFlow;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    @NotNull
    public String getBalance() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        String balance = userInfo != null ? userInfo.getBalance() : null;
        return balance == null ? "" : balance;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    @NotNull
    public String getCountryCode() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        String countryCode = userInfo != null ? userInfo.getCountryCode() : null;
        return countryCode == null ? "" : countryCode;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    @NotNull
    public String getEmail() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        String email = userInfo != null ? userInfo.getEmail() : null;
        return email == null ? "" : email;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    @NotNull
    public String getGrade() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        String grade = userInfo != null ? userInfo.getGrade() : null;
        return grade == null ? "" : grade;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    @NotNull
    public String getLoginType() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        String loginType = userInfo != null ? userInfo.getLoginType() : null;
        return loginType == null ? "" : loginType;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    public int getRole() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        if (userInfo != null) {
            return userInfo.getRole();
        }
        return 0;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    @NotNull
    public String getUserId() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        String userID = userInfo != null ? userInfo.getUserID() : null;
        return userID == null ? "" : userID;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    @NotNull
    public String getUserIdentity() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        String identity = userInfo != null ? userInfo.getIdentity() : null;
        return identity == null ? "" : identity;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    @NotNull
    public String getUserName() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        String userName = userInfo != null ? userInfo.getUserName() : null;
        return userName == null ? "" : userName;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    public boolean isAnonymous() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        if (userInfo != null) {
            return userInfo.isAnonymous();
        }
        return false;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    public boolean isSignedIn() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        return userInfo != null && userInfo.isSignedIn() == 1;
    }

    @Override // com.mathsolvenow.panda.user.provider.IUserInfoProvider
    public boolean isValidUser() {
        UserInfo userInfo = (UserInfo) this.userInfoFlow.getValue();
        return (userInfo == null || userInfo.isSignedIn() != 1 || userInfo.isAnonymous()) ? false : true;
    }
}
