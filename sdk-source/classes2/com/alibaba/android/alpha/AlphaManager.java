package com.alibaba.android.alpha;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AlphaManager {
    public static final int ALL_PROCESS_MODE = 3;
    public static final int MAIN_PROCESS_MODE = 1;
    public static final int SECONDARY_PROCESS_MODE = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static AlphaManager f620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static byte[] f621j = new byte[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static byte[] f622k = new byte[0];
    public static byte[] l = new byte[0];
    public Task a;
    public Context c;
    public SparseArray<Task> b = new SparseArray<>();
    public volatile boolean d = false;
    public OnProjectExecuteListener e = new ProjectExecuteListener();
    public List<String> f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ListMultiMap<String, Task> f623g = new ListMultiMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<Task> f624h = new ArrayList();

    public AlphaManager(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context is null. ");
        }
        this.c = context;
    }

    public static synchronized AlphaManager getInstance(Context context) {
        try {
            if (f620i == null) {
                f620i = new AlphaManager(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f620i;
    }

    public void addProject(Task task) {
        addProject(task, 3);
    }

    public void addProjectsViaFile(String str) throws Throwable {
        addProjectsViaFile(new File(str));
    }

    public void executeAfterStartup(Task task) {
        executeAfterStartup(task, 3);
    }

    public void executeAfterTask(Task task, String str) {
        executeAfterTask(task, str, 3);
    }

    public boolean isStartupFinished() {
        return this.d;
    }

    public final void k(Project project) {
        project.addOnTaskFinishListener(new Task.OnTaskFinishListener() { // from class: com.alibaba.android.alpha.AlphaManager.1
            @Override // com.alibaba.android.alpha.Task.OnTaskFinishListener
            public void onTaskFinish(String str) {
                AlphaManager.this.d = true;
                AlphaManager.this.o();
                AlphaManager.this.p();
            }
        });
        project.addOnProjectExecuteListener(this.e);
    }

    public final void l(Task task) {
        synchronized (f621j) {
            this.f624h.add(task);
        }
    }

    public final void m() {
        AlphaUtils.sort(this.f624h);
        Iterator<Task> it = this.f624h.iterator();
        while (it.hasNext()) {
            it.next().start();
        }
        this.f624h.clear();
    }

    public final void n(String str) {
        List<Task> list = this.f623g.get(str);
        AlphaUtils.sort(list);
        Iterator<Task> it = list.iterator();
        while (it.hasNext()) {
            it.next().start();
        }
        this.f623g.remove(str);
    }

    public final void o() {
        this.a = null;
        this.b.clear();
    }

    public final void p() {
        synchronized (l) {
            l.notifyAll();
        }
    }

    public void start() {
        Project project;
        Task task = this.a;
        if (task != null) {
            project = (Project) task;
        } else if (AlphaUtils.isInMainProcess(this.c) && this.b.indexOfKey(1) >= 0) {
            project = (Project) this.b.get(1);
        } else if (AlphaUtils.isInMainProcess(this.c) || this.b.indexOfKey(2) < 0) {
            project = this.b.indexOfKey(3) >= 0 ? (Project) this.b.get(3) : null;
        } else {
            project = (Project) this.b.get(2);
        }
        if (project == null) {
            AlphaLog.e(AlphaLog.GLOBAL_TAG, "No startup project for current process.");
        } else {
            k(project);
            project.start();
        }
    }

    public void waitUntilFinish() {
        synchronized (l) {
            while (!this.d) {
                try {
                    l.wait();
                } catch (InterruptedException e) {
                    AlphaLog.w(e);
                }
            }
        }
    }

    public void addProject(Task task, String str) {
        if (AlphaUtils.isMatchProcess(this.c, str)) {
            this.a = task;
        }
    }

    public void executeAfterStartup(Task task, int i2) {
        executeAfterStartup(task, i2, 0);
    }

    public void executeAfterTask(Task task, String str, int i2, int i3) {
        if (AlphaUtils.isMatchMode(this.c, i2)) {
            synchronized (f622k) {
                try {
                    if (isStartupFinished() || this.f.contains(str)) {
                        task.start();
                    } else {
                        task.setExecutePriority(i3);
                        this.f623g.put(str, task);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void addProjectsViaFile(File file) throws Throwable {
        if (file.exists()) {
            FileInputStream fileInputStream = null;
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        addProjectsViaFile(fileInputStream2);
                        AlphaUtils.closeSafely(fileInputStream2);
                    } catch (IOException e) {
                        e = e;
                        throw new RuntimeException(e);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        AlphaUtils.closeSafely(fileInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } else {
            throw new RuntimeException("Alpha config file " + file + " is not exist!");
        }
    }

    public void executeAfterStartup(Task task, int i2, int i3) {
        if (AlphaUtils.isMatchMode(this.c, i2)) {
            if (isStartupFinished()) {
                task.start();
            } else {
                task.setExecutePriority(i3);
                l(task);
            }
        }
    }

    public void addProject(Task task, int i2) {
        if (task == null) {
            throw new IllegalArgumentException("project is null");
        }
        if (i2 >= 1 && i2 <= 3) {
            if (AlphaUtils.isMatchMode(this.c, i2)) {
                this.b.put(i2, task);
            }
        } else {
            throw new IllegalArgumentException("No such mode: " + i2);
        }
    }

    public boolean waitUntilFinish(long j2) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (l) {
            jCurrentTimeMillis = 0;
            while (!this.d && jCurrentTimeMillis < j2) {
                try {
                    l.wait(j2);
                } catch (InterruptedException e) {
                    AlphaLog.w(e);
                }
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            }
        }
        return jCurrentTimeMillis > j2;
    }

    public void executeAfterStartup(Task task, String str, int i2) {
        if (AlphaUtils.isMatchProcess(this.c, str)) {
            if (isStartupFinished()) {
                task.start();
            } else {
                task.setExecutePriority(i2);
                l(task);
            }
        }
    }

    public void executeAfterTask(Task task, String str, int i2) {
        executeAfterTask(task, str, i2, 0);
    }

    public void addProjectsViaFile(InputStream inputStream) {
        List<ConfigParser.ProjectInfo> listB = new ConfigParser().b(inputStream);
        if (listB != null) {
            for (ConfigParser.ProjectInfo projectInfo : listB) {
                if (TextUtils.isEmpty(projectInfo.processName)) {
                    addProject(projectInfo.project, projectInfo.mode);
                } else {
                    addProject(projectInfo.project, projectInfo.processName);
                }
            }
            return;
        }
        throw new RuntimeException("Parse alpha config file fail.");
    }

    public void executeAfterTask(Task task, String str, String str2, int i2) {
        if (AlphaUtils.isMatchProcess(this.c, str2)) {
            synchronized (f622k) {
                try {
                    if (!isStartupFinished() && !this.f.contains(str)) {
                        task.setExecutePriority(i2);
                        this.f623g.put(str, task);
                    } else {
                        task.start();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void executeAfterStartup(Task task, String str) {
        executeAfterStartup(task, str, 0);
    }

    public void executeAfterTask(Task task, String str, String str2) {
        executeAfterTask(task, str, str2, 0);
    }

    public class ProjectExecuteListener implements OnProjectExecuteListener {
        public ProjectExecuteListener() {
        }

        @Override // com.alibaba.android.alpha.OnProjectExecuteListener
        public void onProjectFinish() {
            synchronized (AlphaManager.f621j) {
                try {
                    if (!AlphaManager.this.f624h.isEmpty()) {
                        AlphaManager.this.m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (AlphaManager.f622k) {
                AlphaManager.this.f.clear();
            }
        }

        @Override // com.alibaba.android.alpha.OnProjectExecuteListener
        public void onTaskFinish(String str) {
            synchronized (AlphaManager.f622k) {
                try {
                    AlphaManager.this.f.add(str);
                    if (AlphaManager.this.f623g.containsKey(str)) {
                        AlphaManager.this.n(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.alibaba.android.alpha.OnProjectExecuteListener
        public void onProjectStart() {
        }
    }
}
