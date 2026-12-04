package com.mathsolvenow.panda.user.provider;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IUserInfoProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\bH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/user/provider/IUserInfoProvider;", "", "getUserId", "", "getUserName", "getEmail", "getCountryCode", "isSignedIn", "", "isAnonymous", "getRole", "", "getLoginType", "getBalance", "isValidUser", "getUserIdentity", "getGrade", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IUserInfoProvider {
    @NotNull
    String getBalance();

    @NotNull
    String getCountryCode();

    @NotNull
    String getEmail();

    @NotNull
    String getGrade();

    @NotNull
    String getLoginType();

    int getRole();

    @NotNull
    String getUserId();

    @NotNull
    String getUserIdentity();

    @NotNull
    String getUserName();

    boolean isAnonymous();

    boolean isSignedIn();

    boolean isValidUser();
}
