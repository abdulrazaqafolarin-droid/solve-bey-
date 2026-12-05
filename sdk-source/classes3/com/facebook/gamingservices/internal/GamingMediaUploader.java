package com.facebook.gamingservices.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.GraphRequestAsyncTask;
import com.facebook.HttpMethod;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.AutoHandleExceptions;
import com.facebook.share.internal.ShareConstants;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GamingMediaUploader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u0011J5\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/facebook/gamingservices/internal/GamingMediaUploader;", "", "<init>", "()V", "", ShareConstants.FEED_CAPTION_PARAM, "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/os/Bundle;", NativeProtocol.WEB_DIALOG_PARAMS, "Lcom/facebook/GraphRequest$Callback;", "callback", "Lcom/facebook/GraphRequestAsyncTask;", "uploadToGamingServices", "(Ljava/lang/String;Landroid/graphics/Bitmap;Landroid/os/Bundle;Lcom/facebook/GraphRequest$Callback;)Lcom/facebook/GraphRequestAsyncTask;", "Ljava/io/File;", "imageFile", "(Ljava/lang/String;Ljava/io/File;Landroid/os/Bundle;Lcom/facebook/GraphRequest$Callback;)Lcom/facebook/GraphRequestAsyncTask;", "Landroid/net/Uri;", "imageUri", "(Ljava/lang/String;Landroid/net/Uri;Landroid/os/Bundle;Lcom/facebook/GraphRequest$Callback;)Lcom/facebook/GraphRequestAsyncTask;", "facebook-gamingservices_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AutoHandleExceptions
public final class GamingMediaUploader {

    @NotNull
    public static final GamingMediaUploader INSTANCE = new GamingMediaUploader();

    @JvmStatic
    @NotNull
    public static final GraphRequestAsyncTask uploadToGamingServices(@Nullable String caption, @NotNull Bitmap imageBitmap, @Nullable Bundle params, @Nullable GraphRequest.Callback callback) {
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        return GraphRequest.INSTANCE.newUploadPhotoRequest(AccessToken.INSTANCE.getCurrentAccessToken(), "me/photos", imageBitmap, caption, params, callback).executeAsync();
    }

    @JvmStatic
    @NotNull
    public static final GraphRequestAsyncTask uploadToGamingServices(@Nullable String caption, @NotNull File imageFile, @Nullable Bundle params, @Nullable GraphRequest.Callback callback) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(imageFile, "imageFile");
        return GraphRequest.INSTANCE.newUploadPhotoRequest(AccessToken.INSTANCE.getCurrentAccessToken(), "me/photos", imageFile, caption, params, callback).executeAsync();
    }

    @JvmStatic
    @NotNull
    public static final GraphRequestAsyncTask uploadToGamingServices(@Nullable String caption, @NotNull Uri imageUri, @Nullable Bundle params, @Nullable GraphRequest.Callback callback) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        if (!Utility.isFileUri(imageUri) && !Utility.isContentUri(imageUri)) {
            Bundle bundle = new Bundle();
            if (params != null) {
                bundle.putAll(params);
            }
            bundle.putString("url", imageUri.toString());
            if (caption != null && caption.length() != 0) {
                bundle.putString(ShareConstants.FEED_CAPTION_PARAM, caption);
            }
            return new GraphRequest(AccessToken.INSTANCE.getCurrentAccessToken(), "me/photos", bundle, HttpMethod.POST, callback, null, 32, null).executeAsync();
        }
        return GraphRequest.INSTANCE.newUploadPhotoRequest(AccessToken.INSTANCE.getCurrentAccessToken(), "me/photos", imageUri, caption, params, callback).executeAsync();
    }
}
