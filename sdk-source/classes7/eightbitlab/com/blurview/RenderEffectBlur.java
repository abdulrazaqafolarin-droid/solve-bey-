package eightbitlab.com.blurview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.compose.ui.graphics.layer.c0;
import androidx.compose.ui.graphics.layer.h0;
import androidx.compose.ui.graphics.layer.k;
import androidx.compose.ui.graphics.layer.s;
import androidx.compose.ui.graphics.layer.u;
import androidx.compose.ui.graphics.layer.v;
import androidx.compose.ui.graphics.layer.w;
import androidx.compose.ui.graphics.u0;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@RequiresApi(31)
public class RenderEffectBlur implements BlurAlgorithm {
    public int b;
    public int c;
    public Context e;

    @Nullable
    public BlurAlgorithm fallbackAlgorithm;
    public final RenderNode a = u.a("BlurViewNode");
    public float d = 1.0f;

    public void a(@NonNull Context context) {
        this.e = context;
    }

    @Override // eightbitlab.com.blurview.BlurAlgorithm
    public Bitmap blur(@NonNull Bitmap bitmap, float f) {
        this.d = f;
        if (bitmap.getHeight() != this.b || bitmap.getWidth() != this.c) {
            this.b = bitmap.getHeight();
            int width = bitmap.getWidth();
            this.c = width;
            c0.a(this.a, 0, 0, width, this.b);
        }
        v.a(this.a).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        w.a(this.a);
        h0.a(this.a, u0.a(f, f, Shader.TileMode.MIRROR));
        return bitmap;
    }

    @Override // eightbitlab.com.blurview.BlurAlgorithm
    public boolean canModifyBitmap() {
        return true;
    }

    @Override // eightbitlab.com.blurview.BlurAlgorithm
    public void destroy() {
        k.a(this.a);
        BlurAlgorithm blurAlgorithm = this.fallbackAlgorithm;
        if (blurAlgorithm != null) {
            blurAlgorithm.destroy();
        }
    }

    @Override // eightbitlab.com.blurview.BlurAlgorithm
    @NonNull
    public Bitmap.Config getSupportedBitmapConfig() {
        return Bitmap.Config.ARGB_8888;
    }

    @Override // eightbitlab.com.blurview.BlurAlgorithm
    public void render(@NonNull Canvas canvas, @NonNull Bitmap bitmap) {
        if (canvas.isHardwareAccelerated()) {
            s.a(canvas, this.a);
            return;
        }
        if (this.fallbackAlgorithm == null) {
            this.fallbackAlgorithm = new RenderScriptBlur(this.e);
        }
        this.fallbackAlgorithm.blur(bitmap, this.d);
        this.fallbackAlgorithm.render(canvas, bitmap);
    }

    @Override // eightbitlab.com.blurview.BlurAlgorithm
    public float scaleFactor() {
        return 6.0f;
    }
}
