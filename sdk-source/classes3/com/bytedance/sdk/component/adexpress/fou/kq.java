package com.bytedance.sdk.component.adexpress.fou;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.compose.ui.graphics.layer.c0;
import androidx.compose.ui.graphics.layer.h0;
import androidx.compose.ui.graphics.layer.k;
import androidx.compose.ui.graphics.layer.u;
import androidx.compose.ui.graphics.layer.v;
import androidx.compose.ui.graphics.layer.w;
import androidx.compose.ui.graphics.u0;
import java.lang.reflect.Array;
import l.b;
import l.c;
import l.d;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static Bitmap kq(Context context, Bitmap bitmap, int i) {
        try {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * 0.2f), Math.round(bitmap.getHeight() * 0.2f), false);
            if (com.bytedance.sdk.component.adexpress.fou.fou() == 0) {
                return oq(context, bitmapCreateScaledBitmap, i);
            }
            return com.bytedance.sdk.component.adexpress.fou.fou() == 1 ? kq(bitmapCreateScaledBitmap, i) : oq(bitmapCreateScaledBitmap, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x007d A[DONT_GENERATE, DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x007f A[Catch: all -> 0x0083, DONT_GENERATE, TryCatch #2 {all -> 0x0083, blocks: (B:41:0x0073, B:44:0x007f, B:48:0x0087, B:50:0x008c, B:52:0x0091), top: B:76:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0087 A[Catch: all -> 0x0083, DONT_GENERATE, TryCatch #2 {all -> 0x0083, blocks: (B:41:0x0073, B:44:0x007f, B:48:0x0087, B:50:0x008c, B:52:0x0091), top: B:76:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x008c A[Catch: all -> 0x0083, DONT_GENERATE, TryCatch #2 {all -> 0x0083, blocks: (B:41:0x0073, B:44:0x007f, B:48:0x0087, B:50:0x008c, B:52:0x0091), top: B:76:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0091 A[Catch: all -> 0x0083, DONT_GENERATE, TRY_LEAVE, TryCatch #2 {all -> 0x0083, blocks: (B:41:0x0073, B:44:0x007f, B:48:0x0087, B:50:0x008c, B:52:0x0091), top: B:76:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.renderscript.BaseObj] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.renderscript.BaseObj, android.renderscript.ScriptIntrinsicBlur] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.renderscript.Allocation] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.renderscript.Allocation] */
    public static Bitmap oq(Context context, Bitmap bitmap, int i) {
        RenderScript renderScriptCreate;
        Allocation allocationCreateFromBitmap;
        ?? Create;
        ?? CreateFromBitmap;
        com.bytedance.sdk.component.adexpress.kq.kq.bob bobVarBob;
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
            renderScriptCreate = RenderScript.create(context);
            if (renderScriptCreate == null) {
                try {
                    if (com.bytedance.sdk.component.adexpress.kq.kq.kq.kq().bob() != null && renderScriptCreate != null) {
                        RenderScript.releaseAllContexts();
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                return null;
            }
            try {
                Create = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                try {
                    allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
                    try {
                        CreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                        try {
                            Create.setRadius(i);
                            Create.setInput(allocationCreateFromBitmap);
                            Create.forEach(CreateFromBitmap);
                            CreateFromBitmap.copyTo(bitmapCreateBitmap);
                            try {
                                if (com.bytedance.sdk.component.adexpress.kq.kq.kq.kq().bob() != null) {
                                    RenderScript.releaseAllContexts();
                                    if (allocationCreateFromBitmap != null) {
                                        allocationCreateFromBitmap.destroy();
                                    }
                                    CreateFromBitmap.destroy();
                                    Create.destroy();
                                }
                            } catch (Throwable th2) {
                                th2.getMessage();
                            }
                            return bitmapCreateBitmap;
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                th.getMessage();
                                try {
                                    if (bobVarBob != null) {
                                        return null;
                                    }
                                    if (Create != 0) {
                                        return null;
                                    }
                                    return null;
                                } catch (Throwable th4) {
                                    return null;
                                }
                            } finally {
                                try {
                                    if (com.bytedance.sdk.component.adexpress.kq.kq.kq.kq().bob() != null) {
                                        if (renderScriptCreate != null) {
                                            RenderScript.releaseAllContexts();
                                        }
                                        if (allocationCreateFromBitmap != null) {
                                            allocationCreateFromBitmap.destroy();
                                        }
                                        if (CreateFromBitmap != 0) {
                                            CreateFromBitmap.destroy();
                                        }
                                        if (Create != 0) {
                                            Create.destroy();
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th5.getMessage();
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        CreateFromBitmap = 0;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    allocationCreateFromBitmap = null;
                    CreateFromBitmap = 0;
                }
            } catch (Throwable th8) {
                th = th8;
                allocationCreateFromBitmap = null;
                Create = allocationCreateFromBitmap;
                CreateFromBitmap = Create;
                th.getMessage();
                if (bobVarBob != null) {
                    return null;
                }
                if (Create != 0) {
                    return null;
                }
                return null;
            }
        } catch (Throwable th9) {
            th = th9;
            renderScriptCreate = null;
            allocationCreateFromBitmap = null;
        }
    }

    public static Bitmap kq(Bitmap bitmap, int i) {
        int i2 = i;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i3 = width * height;
            int[] iArr = new int[i3];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            int i4 = width - 1;
            int i5 = height - 1;
            int i6 = i2 + i2;
            int i7 = i6 + 1;
            int i8 = (i6 + 2) >> 1;
            int i9 = i8 * i8;
            int[] iArr2 = new int[Math.max(width, height)];
            int i10 = i9 * 256;
            int[] iArr3 = new int[i10];
            int[] iArr4 = new int[i3];
            int[] iArr5 = new int[i3];
            int[] iArr6 = new int[i3];
            for (int i11 = 0; i11 < i10; i11++) {
                iArr3[i11] = i11 / i9;
            }
            int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7, 3);
            int i12 = i2 + 1;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (i13 < height) {
                int i16 = -i2;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                while (i16 <= i2) {
                    int i26 = i5;
                    int i27 = height;
                    int i28 = iArr[i14 + Math.min(i4, Math.max(i16, 0))];
                    int[] iArr8 = iArr7[i16 + i2];
                    iArr8[0] = (i28 & 16711680) >> 16;
                    iArr8[1] = (i28 & 65280) >> 8;
                    iArr8[2] = i28 & 255;
                    int iAbs = i12 - Math.abs(i16);
                    int i29 = iArr8[0];
                    i17 += i29 * iAbs;
                    int i30 = iArr8[1];
                    i18 += i30 * iAbs;
                    int i31 = iArr8[2];
                    i19 += iAbs * i31;
                    if (i16 <= 0) {
                        i21 += i29;
                        i23 += i30;
                        i25 += i31;
                    } else {
                        i20 += i29;
                        i22 += i30;
                        i24 += i31;
                    }
                    i16++;
                    height = i27;
                    i5 = i26;
                }
                int i32 = i5;
                int i33 = height;
                int i34 = i2;
                int i35 = 0;
                while (i35 < width) {
                    iArr4[i14] = iArr3[i17];
                    iArr5[i14] = iArr3[i18];
                    iArr6[i14] = iArr3[i19];
                    int[] iArr9 = iArr7[((i34 - i2) + i7) % i7];
                    int i36 = i17 - i21;
                    int i37 = i18 - i23;
                    int i38 = i19 - i25;
                    int i39 = i21 - iArr9[0];
                    int i40 = i23 - iArr9[1];
                    int i41 = i25 - iArr9[2];
                    if (i13 == 0) {
                        iArr2[i35] = Math.min(i35 + i2 + 1, i4);
                    }
                    int i42 = iArr[i15 + iArr2[i35]];
                    int i43 = (i42 & 16711680) >> 16;
                    iArr9[0] = i43;
                    int i44 = (i42 & 65280) >> 8;
                    iArr9[1] = i44;
                    int i45 = i42 & 255;
                    iArr9[2] = i45;
                    int i46 = i20 + i43;
                    int i47 = i22 + i44;
                    int i48 = i24 + i45;
                    i34 = (i34 + 1) % i7;
                    int[] iArr10 = iArr7[i34 % i7];
                    i17 = i36 + i46;
                    i18 = i37 + i47;
                    i19 = i38 + i48;
                    int i49 = iArr10[0];
                    i20 = i46 - i49;
                    int i50 = iArr10[1];
                    i22 = i47 - i50;
                    int i51 = iArr10[2];
                    i24 = i48 - i51;
                    i21 = i39 + i49;
                    i23 = i40 + i50;
                    i25 = i41 + i51;
                    i14++;
                    i35++;
                    iArr3 = iArr3;
                }
                i15 += width;
                i13++;
                height = i33;
                i5 = i32;
            }
            int i52 = i5;
            int i53 = height;
            int[] iArr11 = iArr3;
            int i54 = 0;
            while (i54 < width) {
                int i55 = -i2;
                int i56 = i55 * width;
                int i57 = 0;
                int i58 = 0;
                int i59 = 0;
                int i60 = 0;
                int i61 = 0;
                int i62 = 0;
                int i63 = 0;
                int i64 = 0;
                int i65 = 0;
                while (i55 <= i2) {
                    int[] iArr12 = iArr7[i55 + i2];
                    int[] iArr13 = iArr2;
                    int iMax = Math.max(0, i56) + i54;
                    int iAbs2 = i12 - Math.abs(i55);
                    int i66 = iArr4[iMax];
                    i57 += i66 * iAbs2;
                    i58 += iArr5[iMax] * iAbs2;
                    i59 += iArr6[iMax] * iAbs2;
                    iArr12[0] = i66;
                    int i67 = iArr5[iMax];
                    iArr12[1] = i67;
                    int i68 = iArr6[iMax];
                    iArr12[2] = i68;
                    if (i55 <= 0) {
                        i61 += i66;
                        i63 += i67;
                        i65 += i68;
                    } else {
                        i60 += i66;
                        i62 += i67;
                        i64 += i68;
                    }
                    int i69 = i52;
                    if (i55 < i69) {
                        i56 += width;
                    }
                    i55++;
                    i52 = i69;
                    iArr2 = iArr13;
                }
                int[] iArr14 = iArr2;
                int i70 = i52;
                int i71 = i2;
                int i72 = i54;
                int i73 = i53;
                int i74 = 0;
                while (i74 < i73) {
                    iArr[i72] = (iArr[i72] & (-16777216)) | (iArr11[i57] << 16) | (iArr11[i58] << 8) | iArr11[i59];
                    int[] iArr15 = iArr7[((i71 - i2) + i7) % i7];
                    int i75 = i57 - i61;
                    int i76 = i58 - i63;
                    int i77 = i59 - i65;
                    int i78 = i61 - iArr15[0];
                    int i79 = i63 - iArr15[1];
                    int i80 = i65 - iArr15[2];
                    if (i54 == 0) {
                        iArr14[i74] = Math.min(i74 + i12, i70) * width;
                    }
                    int i81 = iArr14[i74] + i54;
                    int i82 = iArr4[i81];
                    iArr15[0] = i82;
                    int i83 = iArr5[i81];
                    iArr15[1] = i83;
                    int i84 = iArr6[i81];
                    iArr15[2] = i84;
                    int i85 = i60 + i82;
                    int i86 = i62 + i83;
                    int i87 = i64 + i84;
                    i57 = i75 + i85;
                    i58 = i76 + i86;
                    i59 = i77 + i87;
                    i71 = (i71 + 1) % i7;
                    int[] iArr16 = iArr7[i71];
                    int i88 = iArr16[0];
                    i60 = i85 - i88;
                    int i89 = iArr16[1];
                    i62 = i86 - i89;
                    int i90 = iArr16[2];
                    i64 = i87 - i90;
                    i61 = i78 + i88;
                    i63 = i79 + i89;
                    i65 = i80 + i90;
                    i72 += width;
                    i74++;
                    i2 = i;
                }
                i54++;
                i2 = i;
                i53 = i73;
                i52 = i70;
                iArr2 = iArr14;
            }
            bitmap.setPixels(iArr, 0, width, 0, 0, width, i53);
            return bitmap;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static Bitmap oq(Bitmap bitmap, int i) {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                ImageReader imageReaderNewInstance = ImageReader.newInstance(bitmap.getWidth(), bitmap.getHeight(), 1, 1, 768L);
                c.a();
                RenderNode renderNodeA = u.a("BlurEffect");
                d.a();
                HardwareRenderer hardwareRendererA = b.a();
                hardwareRendererA.setSurface(imageReaderNewInstance.getSurface());
                hardwareRendererA.setContentRoot(renderNodeA);
                c0.a(renderNodeA, 0, 0, imageReaderNewInstance.getWidth(), imageReaderNewInstance.getHeight());
                float f = i;
                h0.a(renderNodeA, u0.a(f, f, Shader.TileMode.MIRROR));
                v.a(renderNodeA).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                w.a(renderNodeA);
                hardwareRendererA.createRenderRequest().setWaitForPresent(true).syncAndDraw();
                Image imageAcquireNextImage = imageReaderNewInstance.acquireNextImage();
                HardwareBuffer hardwareBuffer = imageAcquireNextImage.getHardwareBuffer();
                Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, null);
                hardwareBuffer.close();
                imageAcquireNextImage.close();
                imageReaderNewInstance.close();
                k.a(renderNodeA);
                hardwareRendererA.destroy();
                return bitmapWrapHardwareBuffer;
            }
            return kq(bitmap, i);
        } catch (Throwable th) {
            th.getMessage();
            return kq(bitmap, i);
        }
    }
}
