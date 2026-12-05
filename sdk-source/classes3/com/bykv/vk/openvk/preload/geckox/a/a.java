package com.bykv.vk.openvk.preload.geckox.a;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.SystemClock;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import com.facebook.internal.AnalyticsEvents;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AbandonChannelClenUtils.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class a {
    private List<String> a;
    private int b = 1;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbandonChannelClenUtils.java */
    public static class C0008a {
        String a;
        String b;
        int c;
        long d;
        File e;

        public C0008a(String str, String str2, int i, long j, File file) {
            this.a = str;
            this.b = str2;
            this.c = i;
            this.d = j;
            this.e = file;
        }
    }

    public a(List<String> list) {
        this.a = list;
    }

    public static void a(final Context context, Map<String, ComponentModel.b> map, File file, com.bykv.vk.openvk.preload.geckox.d.a aVar) {
        final ArrayList arrayList;
        ComponentModel.b value;
        List<ComponentModel.a> list;
        Iterator<Map.Entry<String, ComponentModel.b>> it;
        Iterator<ComponentModel.a> it2;
        File file2;
        List<Long> listB;
        File file3;
        List<Long> listB2;
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            arrayList = new ArrayList();
            Iterator<Map.Entry<String, ComponentModel.b>> it3 = map.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry<String, ComponentModel.b> next = it3.next();
                String key = next.getKey();
                File file4 = new File(file, key);
                if (file4.isDirectory() && (value = next.getValue()) != null && (list = value.a) != null && !list.isEmpty()) {
                    List<ComponentModel.a> list2 = value.a;
                    HashSet hashSet = new HashSet();
                    Iterator<ComponentModel.a> it4 = list2.iterator();
                    while (it4.hasNext()) {
                        ComponentModel.a next2 = it4.next();
                        String str = next2.a;
                        if (!hashSet.contains(str)) {
                            hashSet.add(str);
                            int i = next2.b;
                            List<Long> list3 = next2.c;
                            File file5 = new File(file4, str);
                            String str2 = "--pending-delete";
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        File file6 = new File(file4, str);
                                        File file7 = new File(file4, str + "--pending-delete");
                                        file6.renameTo(file7);
                                        arrayList.add(new C0008a(key, str, i, 0L, file7));
                                    }
                                } else if (list3 != null && (listB2 = g.b(file5)) != null && !listB2.isEmpty()) {
                                    for (Long l2 : listB2) {
                                        if (list3.get(0).longValue() > l2.longValue()) {
                                            File file8 = new File(file5, l2 + str2);
                                            new File(file5, String.valueOf(l2)).renameTo(file8);
                                            arrayList.add(new C0008a(key, str, i, l2.longValue(), file8));
                                        }
                                        it3 = it3;
                                        file5 = file5;
                                        str2 = str2;
                                        list3 = list3;
                                        file4 = file4;
                                        it4 = it4;
                                    }
                                }
                                it = it3;
                                it2 = it4;
                                file2 = file4;
                            } else {
                                it = it3;
                                it2 = it4;
                                File file9 = file5;
                                file2 = file4;
                                if (list3 != null && (listB = g.b(file9)) != null && !listB.isEmpty()) {
                                    Iterator<Long> it5 = listB.iterator();
                                    while (it5.hasNext()) {
                                        Long next3 = it5.next();
                                        if (list3.contains(next3)) {
                                            File file10 = file9;
                                            File file11 = new File(file10, next3 + "--pending-delete");
                                            new File(file10, String.valueOf(next3)).renameTo(file11);
                                            file3 = file10;
                                            arrayList.add(new C0008a(key, str, i, next3.longValue(), file11));
                                        } else {
                                            file3 = file9;
                                        }
                                        it5 = it5;
                                        file9 = file3;
                                    }
                                }
                            }
                            it3 = it;
                            file4 = file2;
                            it4 = it2;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            arrayList = null;
        }
        if (arrayList == null) {
            return;
        }
        com.bykv.vk.openvk.preload.geckox.utils.c.a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Context context2 = context;
                    List<C0008a> list4 = arrayList;
                    if (list4 != null && !list4.isEmpty()) {
                        for (C0008a c0008a : list4) {
                            File file12 = c0008a.e;
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            boolean zA = com.bykv.vk.openvk.preload.geckox.utils.b.a(file12);
                            long jUptimeMillis2 = SystemClock.uptimeMillis();
                            if (zA) {
                                b.a(context2).a(c0008a.a, c0008a.b, c0008a.c, 200, c0008a.d, 0, null, jUptimeMillis2 - jUptimeMillis);
                            } else {
                                b.a(context2).a(c0008a.a, c0008a.b, c0008a.c, 201, c0008a.d, 601, "delete failed", jUptimeMillis2 - jUptimeMillis);
                            }
                        }
                    }
                } catch (Exception e2) {
                    GeckoLogger.w("clean-channel", "", e2);
                }
            }
        });
    }

    public static List<StatisticModel.PackageStatisticModel> a(Context context) {
        return b.a(context).a();
    }

    public static void a(com.bykv.vk.openvk.preload.geckox.b bVar) {
        if (bVar.c()) {
            Common common = new Common(bVar.k(), bVar.o(), bVar.r(), com.bykv.vk.openvk.preload.geckox.utils.a.b(bVar.a()), e.a(bVar.a()), bVar.l(), bVar.m());
            StatisticModel statisticModel = new StatisticModel();
            statisticModel.common = common;
            statisticModel.packages.addAll(b.a(bVar.a()).a());
            if (statisticModel.packages.isEmpty()) {
                return;
            }
            String str = "https://" + bVar.j() + "/gecko/server/packages/stats";
            try {
                Response responseDoPost = bVar.i().doPost(str, statisticModel.toJson());
                if (responseDoPost.code == 200) {
                    if (new JSONObject(responseDoPost.body).getInt(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_STATUS) != 0) {
                        throw new RuntimeException("upload failed");
                    }
                } else {
                    throw new NetworkErrorException("net work get failed, code: " + responseDoPost.code + ", url:" + str);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public final String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.a != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.a.size(); i++) {
                    jSONArray.put(this.a.get(i));
                }
                jSONObject.put("gecko_accesskey", jSONArray);
            }
            jSONObject.put("os", 0);
            jSONObject.put("msg_type", this.b);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
