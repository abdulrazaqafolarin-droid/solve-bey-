package cn.jpush.android.u;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.ui.RoundedImageView;
import com.applovin.sdk.AppLovinEventTypes;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f398j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f399k;
    private ImageView l;
    private View m;
    private View n;
    private View o;
    private View p;
    private FrameLayout q;
    private RoundedImageView r;
    private RoundedImageView s;

    public d(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i2) {
        super(context, aVar, dVar, i2);
    }

    private void l() {
        this.r.setVisibility(8);
        GradientDrawable gradientDrawable = (GradientDrawable) this.o.getBackground();
        gradientDrawable.mutate();
        gradientDrawable.setCornerRadius(n.a(this.d, 15));
    }

    @Override // cn.jpush.android.u.e
    public void a() {
        this.r = (RoundedImageView) b(TtmlNode.TAG_IMAGE);
        this.l = (ImageView) b("img_bottom_close");
        this.f399k = (ImageView) b("img_top_close");
        this.s = (RoundedImageView) b("image_only");
        this.f398j = (TextView) b("btn_two");
        this.f397i = (TextView) b("btn_one");
        this.f396h = (TextView) b("text_content");
        this.f395g = (TextView) b("text_title");
        this.m = b("content_view");
        this.q = (FrameLayout) b("frame");
        this.n = b("margeview");
        this.o = b("bg_view");
        this.p = b("btn_parent_view");
        this.f396h.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.f396h.setMaxHeight(b(150));
    }

    @Override // cn.jpush.android.u.e
    public String b() {
        return "jpush_interstitial";
    }

    @Override // cn.jpush.android.u.b
    public void c() {
        if (((e) this).f != null) {
            ((e) this).f = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0112 A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:3:0x000b, B:6:0x004b, B:8:0x007b, B:19:0x0116, B:21:0x0123, B:24:0x012a, B:26:0x013c, B:28:0x0142, B:31:0x0149, B:33:0x015b, B:35:0x0162, B:37:0x0168, B:44:0x0175, B:46:0x018d, B:48:0x0193, B:50:0x0199, B:53:0x01a0, B:55:0x01ac, B:56:0x01c5, B:57:0x01c9, B:58:0x01d9, B:60:0x01e1, B:40:0x016e, B:45:0x0181, B:32:0x0154, B:25:0x0135, B:13:0x00a0, B:15:0x00cb, B:17:0x00d5, B:18:0x0112), top: B:64:0x000b }] */
    @Override // cn.jpush.android.u.b
    public void d() {
        int i2;
        JSONObject jSONObject;
        TextView textView;
        ImageView imageView;
        try {
            JSONObject jSONObject2 = new JSONObject(this.b.f356i);
            int iA = a(30);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.q.getLayoutParams();
            layoutParams.leftMargin = iA;
            layoutParams.rightMargin = iA;
            this.q.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f399k.getLayoutParams();
            layoutParams2.rightMargin = iA;
            this.f399k.setLayoutParams(layoutParams2);
            if (21 == this.e) {
                this.s.setVisibility(0);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
                layoutParams3.width = a(315);
                layoutParams3.height = b(292);
                this.s.setLayoutParams(layoutParams3);
                this.r.setRadius(45, 45, 45, 45);
                this.m.setVisibility(8);
                if (jSONObject2.has(TtmlNode.TAG_IMAGE)) {
                    a(this.s, jSONObject2.getString(TtmlNode.TAG_IMAGE), jSONObject2.optJSONObject("click"), 1, a(315), b(292));
                }
                i2 = 0;
            } else {
                this.s.setVisibility(8);
                this.m.setVisibility(0);
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.n.getLayoutParams();
                layoutParams4.leftMargin = a(22);
                layoutParams4.rightMargin = a(21);
                this.n.setLayoutParams(layoutParams4);
                if (jSONObject2.has(TtmlNode.TAG_IMAGE)) {
                    String strOptString = jSONObject2.optString(TtmlNode.TAG_IMAGE);
                    if (TextUtils.isEmpty(strOptString)) {
                        i2 = 0;
                        l();
                    } else {
                        this.r.setVisibility(0);
                        i2 = 0;
                        a(this.r, strOptString, jSONObject2.optJSONObject("click"), 1, a(22), a(22));
                        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.r.getLayoutParams();
                        layoutParams5.height = b(142);
                        layoutParams5.width = a(315);
                        this.r.setLayoutParams(layoutParams5);
                        this.r.setRadius(45, 45, 0, 0);
                    }
                } else {
                    i2 = 0;
                    l();
                }
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("interstitial");
            if (jSONObject3.has("title")) {
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("title");
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                this.f395g.setVisibility(i2);
                a(this.f395g, jSONObjectOptJSONObject, -1);
            } else {
                this.f395g.setVisibility(8);
            }
            if (jSONObject3.has(AppLovinEventTypes.USER_VIEWED_CONTENT)) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
                if (jSONObjectOptJSONObject2 == null) {
                    return;
                }
                this.f396h.setVisibility(i2);
                a(this.f396h, jSONObjectOptJSONObject2, -1);
            } else {
                this.f396h.setVisibility(8);
            }
            if (jSONObject3.has("close_location")) {
                int iOptInt = jSONObject3.optInt("close_location", 1);
                if (iOptInt == 1) {
                    imageView = this.l;
                } else {
                    imageView = iOptInt == 2 ? this.f399k : null;
                }
                if (imageView == null) {
                    return;
                }
                imageView.setVisibility(i2);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: cn.jpush.android.u.d.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        d.this.a(3, "", 2);
                    }
                });
            } else {
                this.l.setVisibility(8);
                this.f399k.setVisibility(8);
            }
            if (!jSONObject3.has("buttons")) {
                this.p.setVisibility(8);
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("buttons");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                this.p.setVisibility(i2);
                if (jSONArrayOptJSONArray.length() > 1) {
                    this.f397i.setVisibility(i2);
                    a(this.f397i, (JSONObject) jSONArrayOptJSONArray.get(i2), 4);
                    jSONObject = (JSONObject) jSONArrayOptJSONArray.get(1);
                    textView = this.f398j;
                } else {
                    this.f397i.setVisibility(8);
                    jSONObject = (JSONObject) jSONArrayOptJSONArray.get(i2);
                    textView = this.f398j;
                }
                a(textView, jSONObject, 5);
                return;
            }
            this.p.setVisibility(8);
        } catch (Throwable th) {
            Logger.d("BaseInAppWrapper", "interstitial bindDataToView throwable=" + th);
        }
    }
}
