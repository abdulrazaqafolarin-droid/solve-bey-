package com.alibaba.android.alpha;

import android.text.TextUtils;
import android.util.Xml;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class ConfigParser {

    public static class ProjectInfo {
        public int mode;
        public String processName;
        public Task project;

        public ProjectInfo(Task task, int i2, String str) {
            this.project = task;
            this.mode = i2;
            this.processName = str;
        }
    }

    public static class TaskBundle {
        public List<TaskInfo> a;
        public int b;
        public String c;

        public TaskBundle(int i2, String str, List<TaskInfo> list) {
            new ArrayList();
            this.b = i2;
            this.c = str;
            this.a = list;
        }
    }

    public static class TaskInfo {
        public String a;
        public String b;
        public List<String> c = new ArrayList();
        public int d = 0;
        public int e = 0;

        public TaskInfo(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public void a(List<String> list) {
            this.c.addAll(list);
        }

        public String toString() {
            return "TaskInfo id: " + this.a;
        }
    }

    public final ProjectInfo a(TaskBundle taskBundle) {
        Task task;
        InstantiationException e;
        IllegalAccessException e2;
        ClassNotFoundException e3;
        List<TaskInfo> list = taskBundle.a;
        HashMap map = new HashMap();
        for (TaskInfo taskInfo : list) {
            try {
                task = (Task) Class.forName(taskInfo.b).newInstance();
                try {
                    task.j(taskInfo.a);
                    int i2 = taskInfo.d;
                    if (i2 != 0) {
                        task.k(i2);
                    }
                    int i3 = taskInfo.e;
                    if (i3 != 0) {
                        task.setExecutePriority(i3);
                    }
                } catch (ClassNotFoundException e4) {
                    e3 = e4;
                    AlphaLog.w(e3);
                } catch (IllegalAccessException e5) {
                    e2 = e5;
                    AlphaLog.w(e2);
                } catch (InstantiationException e6) {
                    e = e6;
                    AlphaLog.w(e);
                }
            } catch (ClassNotFoundException e7) {
                task = null;
                e3 = e7;
            } catch (IllegalAccessException e8) {
                task = null;
                e2 = e8;
            } catch (InstantiationException e9) {
                task = null;
                e = e9;
            }
            if (task == null) {
                throw new RuntimeException("Can not reflect Task: " + taskInfo.b);
            }
            map.put(taskInfo.a, task);
        }
        Project.Builder builder = new Project.Builder();
        for (TaskInfo taskInfo2 : list) {
            builder.add((Task) map.get(taskInfo2.a));
            List<String> list2 = taskInfo2.c;
            if (!list2.isEmpty()) {
                for (String str : list2) {
                    Task task2 = (Task) map.get(str);
                    if (task2 == null) {
                        throw new RuntimeException("No such task: " + str);
                    }
                    builder.after(task2);
                }
            }
        }
        return new ProjectInfo(builder.create(), taskBundle.b, taskBundle.c);
    }

    public List<ProjectInfo> b(InputStream inputStream) {
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(inputStream, null);
            xmlPullParserNewPullParser.nextTag();
            List<TaskBundle> listF = f(xmlPullParserNewPullParser);
            ArrayList arrayList = new ArrayList();
            Iterator<TaskBundle> it = listF.iterator();
            while (it.hasNext()) {
                arrayList.add(a(it.next()));
            }
            return arrayList;
        } catch (FileNotFoundException e) {
            AlphaLog.w(e);
            return null;
        } catch (IOException e2) {
            AlphaLog.w(e2);
            return null;
        } catch (XmlPullParserException e3) {
            AlphaLog.w(e3);
            return null;
        }
    }

    public final List<String> c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Arrays.asList(TextUtils.split(str.replace(" ", ""), ","));
    }

    public final int d(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "mode");
        if ("allProcess".equals(attributeValue)) {
            return 3;
        }
        if ("mainProcess".equals(attributeValue)) {
            return 1;
        }
        return "secondaryProcess".equals(attributeValue) ? 2 : 3;
    }

    public final TaskBundle e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "project");
        ArrayList arrayList = new ArrayList();
        int iD = d(xmlPullParser);
        String attributeValue = xmlPullParser.getAttributeValue(null, "process");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("task".equals(xmlPullParser.getName())) {
                    arrayList.add(g(xmlPullParser));
                } else {
                    h(xmlPullParser);
                }
            }
        }
        return new TaskBundle(iD, attributeValue, arrayList);
    }

    public final List<TaskBundle> f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        xmlPullParser.require(2, null, "projects");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("project".equals(xmlPullParser.getName())) {
                    arrayList.add(e(xmlPullParser));
                } else {
                    h(xmlPullParser);
                }
            }
        }
        return arrayList;
    }

    public final TaskInfo g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "task");
        String attributeValue = xmlPullParser.getAttributeValue(null, "name");
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "class");
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "predecessor");
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "threadPriority");
        String attributeValue5 = xmlPullParser.getAttributeValue(null, "executePriority");
        if (TextUtils.isEmpty(attributeValue)) {
            throw new RuntimeException("Task name is not set.");
        }
        if (TextUtils.isEmpty(attributeValue2)) {
            throw new RuntimeException("The path of task : " + attributeValue + " is not set.");
        }
        TaskInfo taskInfo = new TaskInfo(attributeValue, attributeValue2);
        if (!TextUtils.isEmpty(attributeValue3)) {
            taskInfo.a(c(attributeValue3));
        }
        if (!TextUtils.isEmpty(attributeValue4)) {
            taskInfo.d = Integer.parseInt(attributeValue4);
        }
        if (!TextUtils.isEmpty(attributeValue5)) {
            taskInfo.e = Integer.parseInt(attributeValue5);
        }
        xmlPullParser.nextTag();
        xmlPullParser.require(3, null, "task");
        return taskInfo;
    }

    public final void h(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i2 = 1;
        while (i2 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }
}
