package com.mathsolvenow.panda.user.manager;

import com.mathsolvenow.panda.data.model.bean.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/user/manager/UserEvent;", "", "<init>", "()V", "LoginSuccess", "LoginSyncSuccess", "AnonymousLoginSuccess", "AnonymousSyncLoginSuccess", "LoginFailure", "LogoutSuccess", "Lcom/mathsolvenow/panda/user/manager/UserEvent$AnonymousLoginSuccess;", "Lcom/mathsolvenow/panda/user/manager/UserEvent$AnonymousSyncLoginSuccess;", "Lcom/mathsolvenow/panda/user/manager/UserEvent$LoginFailure;", "Lcom/mathsolvenow/panda/user/manager/UserEvent$LoginSuccess;", "Lcom/mathsolvenow/panda/user/manager/UserEvent$LoginSyncSuccess;", "Lcom/mathsolvenow/panda/user/manager/UserEvent$LogoutSuccess;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class UserEvent {

    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/user/manager/UserEvent$AnonymousLoginSuccess;", "Lcom/mathsolvenow/panda/user/manager/UserEvent;", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "userInfo", "<init>", "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;)V", "component1", "()Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "copy", "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;)Lcom/mathsolvenow/panda/user/manager/UserEvent$AnonymousLoginSuccess;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "getUserInfo", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AnonymousLoginSuccess extends UserEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final UserInfo userInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousLoginSuccess(@NotNull UserInfo userInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            this.userInfo = userInfo;
        }

        public static /* synthetic */ AnonymousLoginSuccess copy$default(AnonymousLoginSuccess anonymousLoginSuccess, UserInfo userInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                userInfo = anonymousLoginSuccess.userInfo;
            }
            return anonymousLoginSuccess.copy(userInfo);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UserInfo getUserInfo() {
            return this.userInfo;
        }

        @NotNull
        public final AnonymousLoginSuccess copy(@NotNull UserInfo userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            return new AnonymousLoginSuccess(userInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AnonymousLoginSuccess) && Intrinsics.areEqual(this.userInfo, ((AnonymousLoginSuccess) other).userInfo);
        }

        @NotNull
        public final UserInfo getUserInfo() {
            return this.userInfo;
        }

        public int hashCode() {
            return this.userInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnonymousLoginSuccess(userInfo=" + this.userInfo + ")";
        }
    }

    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/user/manager/UserEvent$AnonymousSyncLoginSuccess;", "Lcom/mathsolvenow/panda/user/manager/UserEvent;", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "userInfo", "<init>", "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;)V", "component1", "()Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "copy", "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;)Lcom/mathsolvenow/panda/user/manager/UserEvent$AnonymousSyncLoginSuccess;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "getUserInfo", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AnonymousSyncLoginSuccess extends UserEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final UserInfo userInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousSyncLoginSuccess(@NotNull UserInfo userInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            this.userInfo = userInfo;
        }

        public static /* synthetic */ AnonymousSyncLoginSuccess copy$default(AnonymousSyncLoginSuccess anonymousSyncLoginSuccess, UserInfo userInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                userInfo = anonymousSyncLoginSuccess.userInfo;
            }
            return anonymousSyncLoginSuccess.copy(userInfo);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UserInfo getUserInfo() {
            return this.userInfo;
        }

        @NotNull
        public final AnonymousSyncLoginSuccess copy(@NotNull UserInfo userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            return new AnonymousSyncLoginSuccess(userInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AnonymousSyncLoginSuccess) && Intrinsics.areEqual(this.userInfo, ((AnonymousSyncLoginSuccess) other).userInfo);
        }

        @NotNull
        public final UserInfo getUserInfo() {
            return this.userInfo;
        }

        public int hashCode() {
            return this.userInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnonymousSyncLoginSuccess(userInfo=" + this.userInfo + ")";
        }
    }

    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/user/manager/UserEvent$LoginFailure;", "Lcom/mathsolvenow/panda/user/manager/UserEvent;", "", "error", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/user/manager/UserEvent$LoginFailure;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getError", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LoginFailure extends UserEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoginFailure(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "error");
            this.error = str;
        }

        public static /* synthetic */ LoginFailure copy$default(LoginFailure loginFailure, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loginFailure.error;
            }
            return loginFailure.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        @NotNull
        public final LoginFailure copy(@NotNull String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new LoginFailure(error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoginFailure) && Intrinsics.areEqual(this.error, ((LoginFailure) other).error);
        }

        @NotNull
        public final String getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoginFailure(error=" + this.error + ")";
        }
    }

    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/user/manager/UserEvent$LoginSuccess;", "Lcom/mathsolvenow/panda/user/manager/UserEvent;", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "userInfo", "<init>", "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;)V", "component1", "()Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "copy", "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;)Lcom/mathsolvenow/panda/user/manager/UserEvent$LoginSuccess;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "getUserInfo", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LoginSuccess extends UserEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final UserInfo userInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoginSuccess(@NotNull UserInfo userInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            this.userInfo = userInfo;
        }

        public static /* synthetic */ LoginSuccess copy$default(LoginSuccess loginSuccess, UserInfo userInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                userInfo = loginSuccess.userInfo;
            }
            return loginSuccess.copy(userInfo);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UserInfo getUserInfo() {
            return this.userInfo;
        }

        @NotNull
        public final LoginSuccess copy(@NotNull UserInfo userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            return new LoginSuccess(userInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoginSuccess) && Intrinsics.areEqual(this.userInfo, ((LoginSuccess) other).userInfo);
        }

        @NotNull
        public final UserInfo getUserInfo() {
            return this.userInfo;
        }

        public int hashCode() {
            return this.userInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoginSuccess(userInfo=" + this.userInfo + ")";
        }
    }

    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/user/manager/UserEvent$LoginSyncSuccess;", "Lcom/mathsolvenow/panda/user/manager/UserEvent;", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "userInfo", "<init>", "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;)V", "component1", "()Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "copy", "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;)Lcom/mathsolvenow/panda/user/manager/UserEvent$LoginSyncSuccess;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "getUserInfo", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LoginSyncSuccess extends UserEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final UserInfo userInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoginSyncSuccess(@NotNull UserInfo userInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            this.userInfo = userInfo;
        }

        public static /* synthetic */ LoginSyncSuccess copy$default(LoginSyncSuccess loginSyncSuccess, UserInfo userInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                userInfo = loginSyncSuccess.userInfo;
            }
            return loginSyncSuccess.copy(userInfo);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UserInfo getUserInfo() {
            return this.userInfo;
        }

        @NotNull
        public final LoginSyncSuccess copy(@NotNull UserInfo userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            return new LoginSyncSuccess(userInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoginSyncSuccess) && Intrinsics.areEqual(this.userInfo, ((LoginSyncSuccess) other).userInfo);
        }

        @NotNull
        public final UserInfo getUserInfo() {
            return this.userInfo;
        }

        public int hashCode() {
            return this.userInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoginSyncSuccess(userInfo=" + this.userInfo + ")";
        }
    }

    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/user/manager/UserEvent$LogoutSuccess;", "Lcom/mathsolvenow/panda/user/manager/UserEvent;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LogoutSuccess extends UserEvent {

        @NotNull
        public static final LogoutSuccess INSTANCE = new LogoutSuccess();

        public LogoutSuccess() {
            super(null);
        }
    }

    public /* synthetic */ UserEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public UserEvent() {
    }
}
