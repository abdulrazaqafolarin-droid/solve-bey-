package com.bytedance.sdk.component.csi.fou.bob.oq;

import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bytedance.sdk.component.csi.fou.bob.rhi;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rjo;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.csi.fou.bob.oq.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0036kq {
        void kq();

        void kq(Drawable drawable);

        void kq(byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(byte[] bArr, rhi rhiVar, InterfaceC0036kq interfaceC0036kq) {
        FileOutputStream fileOutputStream = null;
        try {
            boolean zRjo = rhiVar.rjo();
            File fileKq = rjo.kq(rhiVar.kq(), zRjo, zRjo ? "P_GIF_MUTIL_CACHE/" : "/P_GIF_CACHE/", "P_U_GIF_FILE");
            FileOutputStream fileOutputStream2 = new FileOutputStream(fileKq);
            try {
                fileOutputStream2.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT < 28) {
                    if (interfaceC0036kq != null) {
                        interfaceC0036kq.kq(bArr);
                    }
                    try {
                        fileOutputStream2.close();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileKq));
                if (interfaceC0036kq != null) {
                    interfaceC0036kq.kq(drawableDecodeDrawable);
                }
                try {
                    fileOutputStream2.close();
                } catch (Throwable unused2) {
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                try {
                    fax.kq("PAGGifDefaultDecoder", "Gif  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    if (interfaceC0036kq != null) {
                        interfaceC0036kq.kq();
                    }
                } catch (Throwable th2) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void kq(byte[] bArr, rhi rhiVar, InterfaceC0036kq interfaceC0036kq) {
        if (Build.VERSION.SDK_INT <= 30) {
            kq(bArr, interfaceC0036kq, rhiVar);
        } else {
            kq(bArr, interfaceC0036kq);
        }
    }

    public void kq(byte[] bArr, InterfaceC0036kq interfaceC0036kq) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT < 28) {
            if (interfaceC0036kq != null) {
                interfaceC0036kq.kq(bArr);
                return;
            }
            return;
        }
        try {
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
            if (interfaceC0036kq != null) {
                interfaceC0036kq.kq(drawableDecodeDrawable);
            }
        } catch (Throwable th) {
            fax.bob("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0036kq != null) {
                interfaceC0036kq.kq();
            }
        }
    }

    private void kq(final byte[] bArr, final InterfaceC0036kq interfaceC0036kq, final rhi rhiVar) {
        try {
            rhiVar.syt().submit(new Runnable() { // from class: com.bytedance.sdk.component.csi.fou.bob.oq.kq.1
                @Override // java.lang.Runnable
                public void run() {
                    kq.this.oq(bArr, rhiVar, interfaceC0036kq);
                }
            });
        } catch (Throwable th) {
            fax.bob("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0036kq != null) {
                interfaceC0036kq.kq();
            }
        }
    }
}
