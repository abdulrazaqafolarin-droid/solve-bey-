package cn.jpush.android.u;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.ad.h;
import cn.jpush.android.ad.n;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class e extends b {
    protected View f;

    public e(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i2) {
        super(context, aVar, dVar, i2);
    }

    private void d(int i2) {
        long j2;
        if (i2 == 1) {
            j2 = 4000;
        } else if (i2 == 2) {
            j2 = 4011;
        } else if (i2 == 3) {
            j2 = 4012;
        } else if (i2 != 4) {
            j2 = i2 != 5 ? -1L : 4013L;
        } else {
            j2 = 4014;
        }
        a(j2);
    }

    private int e(int i2) {
        if (i2 != 2) {
            return i2 != 3 ? 17 : 5;
        }
        return 3;
    }

    public View a(String str) {
        int identifier = this.d.getResources().getIdentifier(str, TtmlNode.TAG_LAYOUT, this.d.getPackageName());
        if (identifier <= 0) {
            throw new IllegalArgumentException("\"" + str + ".xml\" not found,please check res-layout file!!");
        }
        View viewInflate = LayoutInflater.from(this.d).inflate(identifier, (ViewGroup) null);
        if (viewInflate != null) {
            return viewInflate;
        }
        throw new IllegalArgumentException("\"" + str + ".xml\" not found,please check res-layout file!!");
    }

    public abstract void a();

    public final <T extends View> T b(String str) {
        int identifier = this.d.getResources().getIdentifier(str, TtmlNode.ATTR_ID, this.d.getPackageName());
        if (identifier <= 0) {
            throw new IllegalArgumentException("view id=\"" + str + "\" not found, check layout.xml or not confused keep it");
        }
        T t = (T) this.f.findViewById(identifier);
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("view id=\"" + str + "\" not found, check layout.xml or not confused keep it");
    }

    public abstract String b();

    @Override // cn.jpush.android.u.b
    public boolean f() {
        long j2;
        try {
            this.f = a(b());
            try {
                a();
                return true;
            } catch (Throwable th) {
                Logger.ke("BaseInAppWrapper", "findViewByName throwable =" + th.getMessage());
                j2 = 3014;
                a(j2);
                return false;
            }
        } catch (Throwable th2) {
            Logger.ke("BaseInAppWrapper", "inflateLayout throwable " + th2.getMessage());
            j2 = 3013;
        }
    }

    public void a(int i2, String str, int i3) {
        if (i2 == 1 || i2 == 2) {
            cn.jpush.android.k.a.a(this.d, this.b);
            a(i2, h.a().a(this.d, -1, str, (String) null, (String) null));
        }
        cn.jpush.android.x.b.a(this.d, JPushInterface.ACTION_IN_APP_MSG_CLICK, this.b, (Intent) null, str);
        b.a aVar = this.a;
        if (aVar != null) {
            aVar.a(this.d, e(), this.b);
        }
        d(i3);
    }

    @Override // cn.jpush.android.u.b
    public View e() {
        return this.f;
    }

    private void a(int i2, boolean z) {
        long j2;
        if (i2 == 1) {
            j2 = z ? 4004L : 4003L;
        } else if (i2 != 2) {
            j2 = -1;
        } else {
            j2 = z ? 4002L : 4001L;
        }
        a(j2);
    }

    private void a(long j2) {
        Logger.d("BaseInAppWrapper", "report code=" + j2);
        if (j2 > 0) {
            cn.jpush.android.helper.c.a(this.d, this.b.d, j2, 4);
        }
    }

    public void a(ImageView imageView, String str, JSONObject jSONObject, final int i2, int i3, int i4) {
        try {
            if (!TextUtils.isEmpty(str)) {
                imageView.setImageBitmap(cn.jpush.android.ad.f.a(str, i3, i4));
            }
            if (jSONObject != null) {
                final int iOptInt = jSONObject.optInt("type");
                final String strOptString = jSONObject.optString("action");
                imageView.setOnClickListener(new View.OnClickListener() { // from class: cn.jpush.android.u.e.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        e.this.a(iOptInt, strOptString, i2);
                    }
                });
            }
        } catch (Throwable th) {
            Logger.d("BaseInAppWrapper", "native updateImage throwable=" + th);
        }
    }

    public void a(TextView textView) {
        String string = textView.getText().toString();
        int iB = n.b(string);
        if (iB <= 1) {
            this.a.a(this.d, this.f, this.b);
            return;
        }
        textView.setText(string.replace("" + iB, "" + (iB - 1)));
    }

    public void a(TextView textView, JSONObject jSONObject, final int i2) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        try {
            String strOptString = jSONObject.optString(TtmlNode.RUBY_TEXT);
            if (jSONObject.has("duration")) {
                textView.setText((jSONObject.optInt("duration") / 1000) + CmcdData.Factory.STREAMING_FORMAT_SS + strOptString);
            } else {
                textView.setText(strOptString);
            }
            if (jSONObject.has(TtmlNode.TAG_STYLE) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(TtmlNode.TAG_STYLE)) != null && jSONArrayOptJSONArray.length() == 4) {
                if (jSONArrayOptJSONArray.optInt(0) == 1) {
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int iOptInt = jSONArrayOptJSONArray.optInt(1);
                if (iOptInt > 0) {
                    textView.setTextSize(iOptInt);
                }
                int iOptInt2 = jSONArrayOptJSONArray.optInt(2);
                if (iOptInt2 > 0) {
                    textView.setGravity(e(iOptInt2));
                }
                String strOptString2 = jSONArrayOptJSONArray.optString(3);
                if (!TextUtils.isEmpty(strOptString2) && strOptString2.startsWith("#")) {
                    textView.setTextColor(Color.parseColor(strOptString2));
                }
            }
            if (jSONObject.has("click") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("click")) != null) {
                final int iOptInt3 = jSONObjectOptJSONObject.optInt("type");
                final String strOptString3 = jSONObjectOptJSONObject.optString("action");
                textView.setOnClickListener(new View.OnClickListener() { // from class: cn.jpush.android.u.e.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        e.this.a(iOptInt3, strOptString3, i2);
                    }
                });
            }
            if (jSONObject.has("bg_color")) {
                String strOptString4 = jSONObject.optString("bg_color");
                if (TextUtils.isEmpty(strOptString4) || !strOptString4.startsWith("#")) {
                    return;
                }
                ((GradientDrawable) textView.getBackground()).setColor(Color.parseColor(strOptString4));
            }
        } catch (Throwable th) {
            Logger.d("BaseInAppWrapper", "native updateTextView throwable=" + th);
        }
    }

    @Override // cn.jpush.android.u.b
    public void g() {
    }
}
