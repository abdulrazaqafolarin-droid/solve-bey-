package com.alibaba.android.alpha;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class Project extends Task implements OnProjectExecuteListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Task f625k;
    public AnchorTask l;
    public List<OnProjectExecuteListener> m;
    public ExecuteMonitor n;
    public OnGetMonitorRecordCallback o;

    public static class AnchorTask extends Task {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f626k;
        public OnProjectExecuteListener l;

        public AnchorTask(boolean z, String str) {
            super(str);
            this.f626k = z;
        }

        public void m(OnProjectExecuteListener onProjectExecuteListener) {
            this.l = onProjectExecuteListener;
        }

        @Override // com.alibaba.android.alpha.Task
        public void run() {
            OnProjectExecuteListener onProjectExecuteListener = this.l;
            if (onProjectExecuteListener != null) {
                if (this.f626k) {
                    onProjectExecuteListener.onProjectStart();
                } else {
                    onProjectExecuteListener.onProjectFinish();
                }
            }
        }
    }

    public static class InnerOnTaskFinishListener implements Task.OnTaskFinishListener {
        public Project a;

        public InnerOnTaskFinishListener(Project project) {
            this.a = project;
        }

        @Override // com.alibaba.android.alpha.Task.OnTaskFinishListener
        public void onTaskFinish(String str) {
            this.a.onTaskFinish(str);
        }
    }

    public Project() {
        super("AlphaProject");
        this.m = new ArrayList();
    }

    public void addOnProjectExecuteListener(OnProjectExecuteListener onProjectExecuteListener) {
        this.m.add(onProjectExecuteListener);
    }

    @Override // com.alibaba.android.alpha.Task
    public void addOnTaskFinishListener(final Task.OnTaskFinishListener onTaskFinishListener) {
        this.l.addOnTaskFinishListener(new Task.OnTaskFinishListener() { // from class: com.alibaba.android.alpha.Project.1
            @Override // com.alibaba.android.alpha.Task.OnTaskFinishListener
            public void onTaskFinish(String str) {
                onTaskFinishListener.onTaskFinish(Project.this.mName);
            }
        });
    }

    @Override // com.alibaba.android.alpha.Task
    public synchronized void d(Task task) {
        this.l.d(task);
    }

    @Override // com.alibaba.android.alpha.Task
    public void g() {
        super.g();
        this.m.clear();
    }

    @Override // com.alibaba.android.alpha.Task
    public int getCurrentState() {
        if (this.f625k.getCurrentState() == 0) {
            return 0;
        }
        return this.l.getCurrentState() == 2 ? 2 : 1;
    }

    @Override // com.alibaba.android.alpha.Task
    public boolean isFinished() {
        return getCurrentState() == 2;
    }

    @Override // com.alibaba.android.alpha.Task
    public boolean isRunning() {
        return getCurrentState() == 1;
    }

    public void m(AnchorTask anchorTask) {
        this.l = anchorTask;
    }

    public void n(ExecuteMonitor executeMonitor) {
        this.n = executeMonitor;
    }

    public void o(Task task) {
        this.f625k = task;
    }

    @Override // com.alibaba.android.alpha.OnProjectExecuteListener
    public void onProjectFinish() {
        this.n.e();
        recordTime(this.n.c());
        List<OnProjectExecuteListener> list = this.m;
        if (list != null && !list.isEmpty()) {
            Iterator<OnProjectExecuteListener> it = this.m.iterator();
            while (it.hasNext()) {
                it.next().onProjectFinish();
            }
        }
        OnGetMonitorRecordCallback onGetMonitorRecordCallback = this.o;
        if (onGetMonitorRecordCallback != null) {
            onGetMonitorRecordCallback.onGetProjectExecuteTime(this.n.c());
            this.o.onGetTaskExecuteRecord(this.n.a());
        }
    }

    @Override // com.alibaba.android.alpha.OnProjectExecuteListener
    public void onProjectStart() {
        this.n.f();
        List<OnProjectExecuteListener> list = this.m;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<OnProjectExecuteListener> it = this.m.iterator();
        while (it.hasNext()) {
            it.next().onProjectStart();
        }
    }

    @Override // com.alibaba.android.alpha.OnProjectExecuteListener
    public void onTaskFinish(String str) {
        List<OnProjectExecuteListener> list = this.m;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<OnProjectExecuteListener> it = this.m.iterator();
        while (it.hasNext()) {
            it.next().onTaskFinish(str);
        }
    }

    public void setOnGetMonitorRecordCallback(OnGetMonitorRecordCallback onGetMonitorRecordCallback) {
        this.o = onGetMonitorRecordCallback;
    }

    @Override // com.alibaba.android.alpha.Task
    public void start() {
        this.f625k.start();
    }

    public Project(String str) {
        super(str);
        this.m = new ArrayList();
    }

    public static class Builder {
        public Task a;
        public boolean b;
        public AnchorTask c;
        public AnchorTask d;
        public Project e;
        public ExecuteMonitor f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TaskFactory f627g;

        public Builder() {
            b();
        }

        public final void a() {
            Task task;
            if (this.b || (task = this.a) == null) {
                return;
            }
            this.d.d(task);
        }

        public Builder add(String str) {
            TaskFactory taskFactory = this.f627g;
            if (taskFactory == null) {
                throw new IllegalAccessError("You should set a ITaskCreator with withTaskCreator(), and then you can call add() and after() with task name.");
            }
            add(taskFactory.getTask(str));
            return this;
        }

        public Builder after(String str) {
            TaskFactory taskFactory = this.f627g;
            if (taskFactory == null) {
                throw new IllegalAccessError("You should set a ITaskCreator with withTaskCreator(), and then you can call add() and after() with task name.");
            }
            after(taskFactory.getTask(str));
            return this;
        }

        public final void b() {
            this.a = null;
            this.b = true;
            this.e = new Project();
            AnchorTask anchorTask = new AnchorTask(false, "==AlphaDefaultFinishTask==");
            this.c = anchorTask;
            anchorTask.m(this.e);
            AnchorTask anchorTask2 = new AnchorTask(true, "==AlphaDefaultStartTask==");
            this.d = anchorTask2;
            anchorTask2.m(this.e);
            this.e.o(this.d);
            this.e.m(this.c);
            ExecuteMonitor executeMonitor = new ExecuteMonitor();
            this.f = executeMonitor;
            this.e.n(executeMonitor);
        }

        public Project create() {
            a();
            Project project = this.e;
            b();
            return project;
        }

        public Builder setOnGetMonitorRecordCallback(OnGetMonitorRecordCallback onGetMonitorRecordCallback) {
            this.e.setOnGetMonitorRecordCallback(onGetMonitorRecordCallback);
            return this;
        }

        public Builder setOnProjectExecuteListener(OnProjectExecuteListener onProjectExecuteListener) {
            this.e.addOnProjectExecuteListener(onProjectExecuteListener);
            return this;
        }

        public Builder setProjectName(String str) {
            this.e.j(str);
            return this;
        }

        public Builder withTaskCreator(ITaskCreator iTaskCreator) {
            this.f627g = new TaskFactory(iTaskCreator);
            return this;
        }

        public Builder add(Task task) {
            a();
            this.a = task;
            task.i(this.f);
            this.b = false;
            this.a.addOnTaskFinishListener(new InnerOnTaskFinishListener(this.e));
            this.a.d(this.c);
            return this;
        }

        public Builder after(String... strArr) {
            if (this.f627g != null) {
                Task[] taskArr = new Task[strArr.length];
                int length = strArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    taskArr[i2] = this.f627g.getTask(strArr[i2]);
                }
                after(taskArr);
                return this;
            }
            throw new IllegalAccessError("You should set a ITaskCreator with withTaskCreator(), and then you can call add() and after() with task name.");
        }

        public Builder after(Task task) {
            task.d(this.a);
            this.c.h(task);
            this.b = true;
            return this;
        }

        public Builder after(Task... taskArr) {
            for (Task task : taskArr) {
                task.d(this.a);
                this.c.h(task);
            }
            this.b = true;
            return this;
        }
    }

    @Override // com.alibaba.android.alpha.Task
    public void run() {
    }
}
