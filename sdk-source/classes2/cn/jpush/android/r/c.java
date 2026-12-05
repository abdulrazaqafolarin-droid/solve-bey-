package cn.jpush.android.r;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.webkit.ProxyConfig;
import cn.jpush.android.ad.f;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    public static cn.jpush.android.d.d a(Context context, cn.jpush.android.d.d dVar) {
        String str;
        boolean z;
        try {
            String strD = dVar.bi;
            if (TextUtils.isEmpty(strD)) {
                strD = cn.jpush.android.ad.b.d(dVar.bj);
            }
            String str2 = strD;
            String str3 = dVar.d;
            LinkedHashMap<String, cn.jpush.android.t.b> linkedHashMapA = a(context);
            cn.jpush.android.t.b bVar = linkedHashMapA.get(str2);
            String str4 = "";
            if (bVar != null) {
                str = bVar.b;
                if (cn.jpush.android.ad.d.a(str)) {
                    dVar.be = "file://" + str;
                    bVar.c = System.currentTimeMillis();
                    Logger.d("InAppTplHelper", "use cache template, templateId: " + str2 + ", webPagePath: " + str + ", totalTemplateCount: " + linkedHashMapA.values().size() + ", update template file time: " + new File(str).setLastModified(bVar.c));
                } else {
                    linkedHashMapA.remove(str2);
                    Logger.d("InAppTplHelper", "local config has template path, but the template file is not exist, will download again.");
                    str = "";
                }
                a(context, linkedHashMapA);
            } else {
                str = "";
            }
            String str5 = dVar.bj;
            if (TextUtils.isEmpty(str)) {
                Logger.d("InAppTplHelper", "no local template cache, start download template, url: " + str5);
                if (TextUtils.isEmpty(str5)) {
                    Logger.w("InAppTplHelper", "template url is Empty! Give up to download!");
                    z = false;
                } else {
                    String strA = cn.jpush.android.w.b.a(context, str5, "inapp_tpl", 5, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                    boolean zIsEmpty = TextUtils.isEmpty(strA);
                    str4 = zIsEmpty ? "" : strA;
                    z = !zIsEmpty;
                }
                if (!z) {
                    Logger.w("InAppTplHelper", "NOTE: failed to download html page. Give up this.");
                    return null;
                }
                String str6 = cn.jpush.android.ad.d.a(context, "h5_tpls", 20) + str2 + ".html";
                Logger.d("InAppTplHelper", "download template success, will save to local of path: " + str6);
                if (cn.jpush.android.ad.d.b(str6, str4)) {
                    dVar.be = "file://" + str6;
                    Logger.d("InAppTplHelper", "cache h5 template to local success, templateId: " + str2 + ", path: " + dVar.be);
                    linkedHashMapA.put(str2, cn.jpush.android.t.b.a(str2, str6, System.currentTimeMillis()));
                    a(context, linkedHashMapA);
                } else {
                    dVar.be = dVar.bj;
                }
            }
            if (dVar.bn.size() > 0) {
                Logger.d("InAppTplHelper", "template has image resource, start download image to local, images: " + dVar.bn.toString());
                ArrayList<String> arrayListA = a(dVar.bn, context, str5.substring(0, str5.lastIndexOf("/") + 1), str3);
                if (arrayListA == null) {
                    Logger.w("InAppTplHelper", "Load notify in-app message image resources failed, give up this in app!");
                    return null;
                }
                Logger.d("InAppTplHelper", "Load notify in-app message image succeed, webView will open cache!");
                String str7 = dVar.bl;
                try {
                    JSONObject jSONObject = new JSONObject(str7);
                    int i2 = 0;
                    while (i2 < arrayListA.size()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("in_pic_path");
                        int i3 = i2 + 1;
                        sb.append(i3);
                        jSONObject.put(sb.toString(), arrayListA.get(i2));
                        i2 = i3;
                    }
                    dVar.bl = jSONObject.toString();
                    Logger.d("InAppTplHelper", "http image resources replace local path, new templateData: " + dVar.bl);
                } catch (Throwable th) {
                    dVar.bl = str7;
                    Logger.w("InAppTplHelper", "replace template picture resource error, " + th.getMessage());
                }
            } else {
                Logger.d("InAppTplHelper", "template no image resource.");
            }
        } catch (Throwable unused) {
        }
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x0113  */
    public static cn.jpush.android.d.d b(Context context, cn.jpush.android.d.d dVar) {
        boolean z;
        boolean z2;
        try {
            JSONObject jSONObject = new JSONObject(dVar.f356i);
            if (jSONObject.has(TtmlNode.TAG_IMAGE)) {
                String strOptString = jSONObject.optString(TtmlNode.TAG_IMAGE);
                if (TextUtils.isEmpty(strOptString)) {
                    z = false;
                } else {
                    Logger.d("InAppTplHelper", "handleImage path: " + strOptString);
                    if (!strOptString.startsWith(ProxyConfig.MATCH_HTTP)) {
                        z = false;
                    } else if (cn.jpush.android.ad.b.a(strOptString, true)) {
                        String strA = a(context, strOptString, dVar.d);
                        Logger.d("InAppTplHelper", "handleImage downImage: " + strA);
                        if (TextUtils.isEmpty(strA)) {
                            b(context, strOptString, dVar.d);
                            return null;
                        }
                        jSONObject.put(TtmlNode.TAG_IMAGE, strA);
                        z = true;
                    } else {
                        if (10 != dVar.bt) {
                            Logger.d("InAppTplHelper", "handleImage path  is not image so delete cache message");
                            cn.jpush.android.helper.c.a(context, dVar.d, 3008L, 4);
                            cn.jpush.android.p.b.a().c(dVar.d);
                            return null;
                        }
                        z = false;
                    }
                }
            } else {
                z = false;
            }
            if (10 == dVar.bt && jSONObject.has("banner")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("banner");
                if (jSONObject2.has("small_image")) {
                    String strOptString2 = jSONObject2.optString("small_image");
                    if (TextUtils.isEmpty(strOptString2)) {
                        z2 = z;
                    } else {
                        Logger.d("InAppTplHelper", "handleImage small path: " + strOptString2);
                        if (!strOptString2.startsWith(ProxyConfig.MATCH_HTTP)) {
                            z2 = z;
                        } else {
                            if (!cn.jpush.android.ad.b.a(strOptString2, true)) {
                                cn.jpush.android.helper.c.a(context, dVar.d, 3008L, 4);
                                Logger.d("InAppTplHelper", "handleImage small  path  is not image so delete cache message");
                                cn.jpush.android.p.b.a().c(dVar.d);
                                return null;
                            }
                            String strA2 = a(context, strOptString2, dVar.d);
                            Logger.d("InAppTplHelper", "handleImage  small downImage: " + strA2);
                            if (TextUtils.isEmpty(strA2)) {
                                b(context, strOptString2, dVar.d);
                                return null;
                            }
                            jSONObject2.put("small_image", strA2);
                            z2 = true;
                        }
                    }
                } else {
                    z2 = z;
                }
            } else {
                z2 = z;
            }
            if (z2) {
                dVar.f356i = jSONObject.toString();
            }
        } catch (Throwable th) {
            Logger.w("InAppTplHelper", "load  image resource failed, " + th.getMessage());
        }
        return dVar;
    }

    private static String a(Context context, String str, String str2) {
        try {
            byte[] bArrA = cn.jpush.android.w.b.a(context, str, "inapp_image", 3, 3145728, true);
            if (bArrA == null) {
                Logger.w("InAppTplHelper", "download image resource failed, path: " + str);
                return null;
            }
            try {
                Logger.d("InAppTplHelper", "download image resource success, path: " + str);
                String strA = (str.startsWith(JPushConstants.HTTP_PRE) || str.startsWith(JPushConstants.HTTPS_PRE)) ? cn.jpush.android.ad.d.a(str, true) : str;
                StringBuilder sb = new StringBuilder();
                sb.append(cn.jpush.android.ad.d.a(context, "j_in_app_" + str2, 0, true));
                sb.append(strA);
                String string = sb.toString();
                boolean zA = cn.jpush.android.ad.d.a(string, bArrA);
                if (!zA) {
                    Logger.v("InAppTplHelper", "Succeed to load image - " + string + ", cache local status: " + zA);
                    return null;
                }
                Logger.d("InAppTplHelper", "download image resource cache to local success, path: " + string);
                Logger.d("InAppTplHelper", "download image resource cache to local success, Uri.fromFile: " + Uri.fromFile(new File(strA)));
                f.a(string, str);
                return string;
            } catch (Throwable th) {
                Logger.ww("InAppTplHelper", "Write storage error,  create img file fail.", th);
                return null;
            }
        } catch (Throwable th2) {
            Logger.w("InAppTplHelper", "load h5 template image resource failed, " + th2.getMessage());
            return null;
        }
    }

    private static void b(Context context, String str, String str2) {
        Logger.d("InAppTplHelper", "handleImage   downImage is null ");
        String strA = cn.jpush.android.w.b.a(str);
        Logger.d("InAppTplHelper", "handleImage   downImage is null,errorCode= " + strA);
        if (!TextUtils.isEmpty(strA)) {
            Logger.d("InAppTplHelper", "downImage fail by network,so save it,wait network change good to show ");
            cn.jpush.android.w.b.b(str);
        } else {
            Logger.d("InAppTplHelper", "downImage fail by other reason，so delete message");
            cn.jpush.android.helper.c.a(context, str2, 3008L, 4);
            cn.jpush.android.p.b.a().c(str2);
        }
    }

    private static ArrayList<String> a(ArrayList<String> arrayList, Context context, String str, String str2) {
        return a(arrayList, context, str, str2, true);
    }

    private static ArrayList<String> a(ArrayList<String> arrayList, Context context, String str, String str2, boolean z) {
        String str3;
        ArrayList<String> arrayList2 = new ArrayList<>();
        Logger.v("InAppTplHelper", "action:loadH5TemplateImageResources - urlPrefix:" + str);
        boolean z2 = false;
        try {
            boolean z3 = true;
            if (cn.jpush.android.ad.b.c(str) && context != null && arrayList.size() > 0 && !TextUtils.isEmpty(str2)) {
                for (String strA : arrayList) {
                    String str4 = (TextUtils.isEmpty(strA) || strA.startsWith(JPushConstants.HTTP_PRE) || strA.startsWith(JPushConstants.HTTPS_PRE)) ? strA : str + strA;
                    if (cn.jpush.android.ad.b.a(str4, false)) {
                        byte[] bArrA = cn.jpush.android.w.b.a(context, str4, "h5_tpl", 3, ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                        if (bArrA != null) {
                            try {
                                Logger.d("InAppTplHelper", "download image resource success, path: " + strA);
                                if (strA.startsWith(JPushConstants.HTTP_PRE) || strA.startsWith(JPushConstants.HTTPS_PRE)) {
                                    strA = cn.jpush.android.ad.d.a(strA, false);
                                }
                                String str5 = cn.jpush.android.ad.d.a(context, "h5_noti_imgs", 0, z) + strA;
                                boolean zA = cn.jpush.android.ad.d.a(str5, bArrA);
                                if (zA) {
                                    arrayList2.add(str5);
                                    Logger.d("InAppTplHelper", "download image resource cache to local success, path: " + str5);
                                }
                                Logger.v("InAppTplHelper", "Succeed to load image - " + str5 + ", cache local status: " + zA);
                            } catch (Throwable th) {
                                Logger.ww("InAppTplHelper", "Write storage error,  create img file fail.", th);
                                z3 = false;
                            }
                        } else {
                            str3 = "download image resource failed, path: " + str4;
                        }
                    } else {
                        str3 = "image url " + str4 + " is not image url";
                    }
                    Logger.w("InAppTplHelper", str3);
                    z3 = false;
                }
                Logger.i("InAppTplHelper", "template image resource download completed. local image list: " + arrayList2.toString());
            }
            z2 = z3;
        } catch (Throwable th2) {
            Logger.w("InAppTplHelper", "load h5 template image resource failed, " + th2.getMessage());
        }
        if (z2) {
            return arrayList2;
        }
        return null;
    }

    private static LinkedHashMap<String, cn.jpush.android.t.b> a(Context context) {
        LinkedHashMap<String, cn.jpush.android.t.b> linkedHashMap = new LinkedHashMap<>();
        if (context == null) {
            Logger.w("InAppTplHelper", "readTemplateConfig context is null");
            return linkedHashMap;
        }
        try {
            File fileA = cn.jpush.android.ad.d.a(context, "tpl.cache");
            if (fileA != null && fileA.exists()) {
                String strC = cn.jpush.android.ad.d.c(fileA);
                if (!TextUtils.isEmpty(strC)) {
                    JSONObject jSONObject = new JSONObject(strC);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        cn.jpush.android.t.b bVarA = cn.jpush.android.t.b.a(jSONObject.getJSONObject(itKeys.next()));
                        if (bVarA != null) {
                            linkedHashMap.put(bVarA.a, bVarA);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            try {
                Logger.w("InAppTplHelper", "readTemplateConfig failed, " + th.getMessage());
            } finally {
                n.a((Closeable) null);
            }
        }
        return linkedHashMap;
    }

    public static LinkedHashMap<String, cn.jpush.android.t.b> a(LinkedHashMap<String, cn.jpush.android.t.b> linkedHashMap) {
        LinkedHashMap<String, cn.jpush.android.t.b> linkedHashMap2 = new LinkedHashMap<>();
        try {
            ArrayList<Map.Entry> arrayList = new ArrayList(linkedHashMap.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<String, cn.jpush.android.t.b>>() { // from class: cn.jpush.android.r.c.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(Map.Entry<String, cn.jpush.android.t.b> entry, Map.Entry<String, cn.jpush.android.t.b> entry2) {
                    if (entry2.getValue().c > entry.getValue().c) {
                        return 1;
                    }
                    return entry2.getValue().c < entry.getValue().c ? -1 : 0;
                }
            });
            for (Map.Entry entry : arrayList) {
                linkedHashMap2.put((String) entry.getKey(), (cn.jpush.android.t.b) entry.getValue());
            }
        } catch (Throwable th) {
            Logger.w("InAppTplHelper", "sortHashMap failed, " + th.getMessage());
        }
        return linkedHashMap2;
    }

    private static void a(Context context, LinkedHashMap<String, cn.jpush.android.t.b> linkedHashMap) {
        try {
            File fileA = cn.jpush.android.ad.d.a(context, "tpl.cache");
            if (fileA == null) {
                Logger.w("InAppTplHelper", "saveTemplateConfig file is null");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (linkedHashMap.size() > 20) {
                linkedHashMap = a(linkedHashMap);
            }
            int i2 = 0;
            for (Map.Entry<String, cn.jpush.android.t.b> entry : linkedHashMap.entrySet()) {
                cn.jpush.android.t.b value = entry.getValue();
                if (i2 < 20) {
                    jSONObject.put(entry.getKey(), value.a());
                } else {
                    String str = value.b;
                    File file = new File(str);
                    if (file.exists() && file.isFile()) {
                        file.delete();
                        Logger.d("InAppTplHelper", "exceed max template cache count, delete old template file: " + str + ", maxCacheCount: 20");
                    }
                }
                i2++;
            }
            Logger.d("InAppTplHelper", "[saveTemplateConfig] template config info: " + jSONObject.toString() + ", templateSize: " + linkedHashMap.values().size());
            cn.jpush.android.ad.d.a(fileA.getAbsolutePath(), jSONObject.toString());
        } catch (Throwable th) {
            Logger.w("InAppTplHelper", "saveTemplateConfig failed, " + th.getMessage());
        }
    }
}
