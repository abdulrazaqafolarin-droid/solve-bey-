package com.alibaba.android.alpha;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class TaskFactory {
    public Map<String, Task> a = new HashMap();
    public ITaskCreator b;

    public TaskFactory(ITaskCreator iTaskCreator) {
        this.b = iTaskCreator;
    }

    public synchronized Task getTask(String str) {
        Task task = this.a.get(str);
        if (task != null) {
            return task;
        }
        Task taskCreateTask = this.b.createTask(str);
        if (taskCreateTask == null) {
            throw new IllegalArgumentException("Create task fail, there is no task corresponding to the task name. Make sure you have create a task instance in TaskCreator.");
        }
        this.a.put(str, taskCreateTask);
        return taskCreateTask;
    }
}
