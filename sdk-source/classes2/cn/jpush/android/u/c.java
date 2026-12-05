package cn.jpush.android.u;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.helper.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f394j;

    public c(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i2) {
        super(context, aVar, dVar, i2);
    }

    @Override // cn.jpush.android.u.e
    public void a() {
        this.f392h = (ImageView) b(TtmlNode.TAG_IMAGE);
        this.f393i = (TextView) b("btn_countdown");
        this.f391g = (ImageView) b("image_close");
        this.f394j = b("countdown_container");
    }

    @Override // cn.jpush.android.u.e
    public String b() {
        return "jpush_full";
    }

    @Override // cn.jpush.android.u.b
    public void d() {
        View view;
        View.OnClickListener onClickListener;
        try {
            JSONObject jSONObject = new JSONObject(this.b.f356i);
            if (31 == this.e) {
                this.f391g.setVisibility(0);
                this.f393i.setVisibility(8);
                view = this.f391g;
                onClickListener = new View.OnClickListener() { // from class: cn.jpush.android.u.c.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        c.this.a(3, (String) null, 2);
                    }
                };
            } else {
                this.f391g.setVisibility(8);
                this.f393i.setVisibility(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f394j.getLayoutParams();
                layoutParams.width = a(140);
                this.f394j.setLayoutParams(layoutParams);
                a(this.f393i, jSONObject.getJSONObject("full"), 3);
                view = this.f393i;
                onClickListener = new View.OnClickListener() { // from class: cn.jpush.android.u.c.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        c.this.a(3, (String) null, 3);
                    }
                };
            }
            view.setOnClickListener(onClickListener);
            String string = jSONObject.getString(TtmlNode.TAG_IMAGE);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("click");
            DisplayMetrics displayMetrics = this.d.getResources().getDisplayMetrics();
            a(this.f392h, string, jSONObjectOptJSONObject, 1, displayMetrics.widthPixels, displayMetrics.heightPixels);
        } catch (Throwable th) {
            Logger.d("BaseInAppWrapper", "full bindDataToView throwable=" + th);
        }
    }

    @Override // cn.jpush.android.u.e, cn.jpush.android.u.b
    public void g() {
        a(this.f393i);
    }

    @Override // cn.jpush.android.u.b
    public void c() {
    }
}
