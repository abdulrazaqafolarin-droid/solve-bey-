package com.facebook.gamingservices;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class GamingImageUploader {
    public Context a;

    public GamingImageUploader(Context context) {
        this.a = context;
    }

    public void uploadToMediaLibrary(String str, Bitmap bitmap, boolean z2) {
        uploadToMediaLibrary(str, bitmap, z2, (GraphRequest.Callback) null);
    }

    public void uploadToMediaLibrary(String str, Bitmap bitmap, boolean z2, GraphRequest.Callback callback) {
        GraphRequest.newUploadPhotoRequest(AccessToken.getCurrentAccessToken(), "me/photos", bitmap, str, (Bundle) null, z2 ? new OpenGamingMediaDialog(this.a, callback) : callback).executeAsync();
    }

    public void uploadToMediaLibrary(String str, File file, boolean z2) throws FileNotFoundException {
        uploadToMediaLibrary(str, file, z2, (GraphRequest.Callback) null);
    }

    public void uploadToMediaLibrary(String str, File file, boolean z2, GraphRequest.Callback callback) throws FileNotFoundException {
        GraphRequest.newUploadPhotoRequest(AccessToken.getCurrentAccessToken(), "me/photos", file, str, (Bundle) null, z2 ? new OpenGamingMediaDialog(this.a, callback) : callback).executeAsync();
    }

    public void uploadToMediaLibrary(String str, Uri uri, boolean z2) throws FileNotFoundException {
        uploadToMediaLibrary(str, uri, z2, (GraphRequest.Callback) null);
    }

    public void uploadToMediaLibrary(String str, Uri uri, boolean z2, GraphRequest.Callback callback) throws FileNotFoundException {
        GraphRequest.newUploadPhotoRequest(AccessToken.getCurrentAccessToken(), "me/photos", uri, str, (Bundle) null, z2 ? new OpenGamingMediaDialog(this.a, callback) : callback).executeAsync();
    }
}
