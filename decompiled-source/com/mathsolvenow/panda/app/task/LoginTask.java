package com.mathsolvenow.panda.app.task;

import com.alibaba.android.alpha.Task;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.auth.AuthManager;
import com.mathsolvenow.panda.user.manager.UserManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: LoginTask.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/app/task/LoginTask;", "Lcom/alibaba/android/alpha/Task;", "<init>", "()V", "run", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoginTask extends Task {
    public LoginTask() {
        super("login");
    }

    public void run() {
        LogUtils.INSTANCE.debugInfo("user模块", "LoginTask 初始化调用匿名登录" + UserManager.INSTANCE.getUserInfo());
        new AuthManager(null, 1, null).signInAnonymously();
    }
}
