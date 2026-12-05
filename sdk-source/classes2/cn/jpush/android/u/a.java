package cn.jpush.android.u;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.ui.RoundedImageView;
import com.applovin.sdk.AppLovinEventTypes;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RoundedImageView f387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RoundedImageView f388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f390k;
    private View l;
    private View m;

    public a(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i2) {
        super(context, aVar, dVar, i2);
    }

    @Override // cn.jpush.android.u.e
    public void a() {
        this.f386g = b("banner_content");
        this.f387h = (RoundedImageView) b("image_only");
        this.f389j = (TextView) b("text_content");
        this.f390k = (TextView) b("text_title");
        this.f388i = (RoundedImageView) b("image_small");
        this.l = b("banner");
        this.m = b("bg_view");
    }

    @Override // cn.jpush.android.u.e
    public String b() {
        return "jpush_banner";
    }

    @Override // cn.jpush.android.u.b
    public void d() {
        RoundedImageView roundedImageView;
        try {
            JSONObject jSONObject = new JSONObject(this.b.f356i);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("click");
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l.getLayoutParams();
            layoutParams.leftMargin = a(14);
            layoutParams.width = a(345);
            layoutParams.rightMargin = a(14);
            if (jSONObjectOptJSONObject != null) {
                final int iOptInt = jSONObjectOptJSONObject.optInt("type");
                final String strOptString = jSONObjectOptJSONObject.optString("action");
                ((e) this).f.setOnClickListener(new View.OnClickListener() { // from class: cn.jpush.android.u.a.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        a.this.a(iOptInt, strOptString, 1);
                    }
                });
            }
            if (11 == this.e) {
                layoutParams.height = b(92);
                this.l.setLayoutParams(layoutParams);
                this.m.setVisibility(8);
                this.f387h.setVisibility(0);
                String string = jSONObject.getString(TtmlNode.TAG_IMAGE);
                this.f387h.setRadius(45, 45, 45, 45);
                a(this.f387h, string, null, -1, -1, -1);
                return;
            }
            this.m.setVisibility(0);
            this.f387h.setVisibility(8);
            this.l.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f386g.getLayoutParams();
            layoutParams2.leftMargin = a(17);
            layoutParams2.rightMargin = a(19);
            layoutParams2.topMargin = b(15);
            layoutParams2.bottomMargin = b(12);
            this.f386g.setLayoutParams(layoutParams2);
            JSONObject jSONObject2 = jSONObject.getJSONObject("banner");
            try {
                if (jSONObject2.has("small_image")) {
                    String strOptString2 = jSONObject2.optString("small_image");
                    if (TextUtils.isEmpty(strOptString2)) {
                        roundedImageView = this.f388i;
                    } else {
                        this.f388i.setVisibility(0);
                        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f388i.getLayoutParams();
                        layoutParams3.width = a(42);
                        layoutParams3.height = a(42);
                        this.f388i.setLayoutParams(layoutParams3);
                        this.f388i.setRadius(0, 0, 0, 0);
                        a(this.f388i, strOptString2, null, -1, -1, -1);
                    }
                    a(this.f390k, jSONObject2.getJSONObject("title"), -1);
                    a(this.f389j, jSONObject2.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT), -1);
                }
                roundedImageView = this.f388i;
                roundedImageView.setVisibility(8);
                a(this.f390k, jSONObject2.getJSONObject("title"), -1);
                a(this.f389j, jSONObject2.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT), -1);
            } catch (Throwable th) {
                Logger.d("BaseInAppWrapper", "banner bindDataToView throwable=" + th);
            }
        } catch (Throwable th2) {
            Logger.d("BaseInAppWrapper", "banner bindDataToView throwable=" + th2);
        }
    }

    @Override // cn.jpush.android.u.b
    public void c() {
    }
}
