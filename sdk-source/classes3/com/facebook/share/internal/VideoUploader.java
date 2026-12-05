package com.facebook.share.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.PAGErrorCode;
import com.facebook.AccessToken;
import com.facebook.AccessTokenTracker;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.facebook.internal.WorkQueue;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.share.Sharer;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class VideoUploader {
    public static boolean a;
    public static Handler b;
    public static WorkQueue c = new WorkQueue(8);
    public static Set<UploadContext> d = new HashSet();
    public static AccessTokenTracker e;

    public static class FinishUploadWorkItem extends UploadWorkItemBase {
        public static final Set<Integer> d = new HashSet<Integer>() { // from class: com.facebook.share.internal.VideoUploader.FinishUploadWorkItem.1
            {
                add(1363011);
            }
        };

        public FinishUploadWorkItem(UploadContext uploadContext, int i) {
            super(uploadContext, i);
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public void c(int i) {
            VideoUploader.l(this.a, i);
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public Bundle e() {
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.a.f331p;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            bundle.putString("upload_phase", "finish");
            bundle.putString("upload_session_id", this.a.i);
            Utility.putNonEmptyString(bundle, "title", this.a.b);
            Utility.putNonEmptyString(bundle, "description", this.a.c);
            Utility.putNonEmptyString(bundle, "ref", this.a.d);
            return bundle;
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public Set<Integer> f() {
            return d;
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public void g(FacebookException facebookException) {
            VideoUploader.q(facebookException, "Video '%s' failed to finish uploading", this.a.j);
            b(facebookException);
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public void h(JSONObject jSONObject) throws JSONException {
            if (jSONObject.getBoolean(GraphResponse.SUCCESS_KEY)) {
                i(null, this.a.j);
            } else {
                g(new FacebookException("Unexpected error in server response"));
            }
        }
    }

    public static class StartUploadWorkItem extends UploadWorkItemBase {
        public static final Set<Integer> d = new HashSet<Integer>() { // from class: com.facebook.share.internal.VideoUploader.StartUploadWorkItem.1
            {
                add(6000);
            }
        };

        public StartUploadWorkItem(UploadContext uploadContext, int i) {
            super(uploadContext, i);
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public void c(int i) {
            VideoUploader.m(this.a, i);
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public Bundle e() {
            Bundle bundle = new Bundle();
            bundle.putString("upload_phase", "start");
            bundle.putLong("file_size", this.a.f327l);
            return bundle;
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public Set<Integer> f() {
            return d;
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public void g(FacebookException facebookException) {
            VideoUploader.q(facebookException, "Error starting video upload", new Object[0]);
            b(facebookException);
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public void h(JSONObject jSONObject) throws JSONException {
            this.a.i = jSONObject.getString("upload_session_id");
            this.a.j = jSONObject.getString("video_id");
            String string = jSONObject.getString("start_offset");
            String string2 = jSONObject.getString("end_offset");
            if (this.a.h != null) {
                long j = Long.parseLong(string);
                UploadContext uploadContext = this.a;
                uploadContext.h.onProgress(j, uploadContext.f327l);
            }
            VideoUploader.k(this.a, string, string2, 0);
        }
    }

    public static class TransferChunkWorkItem extends UploadWorkItemBase {
        public static final Set<Integer> f = new HashSet<Integer>() { // from class: com.facebook.share.internal.VideoUploader.TransferChunkWorkItem.1
            {
                add(1363019);
                add(1363021);
                add(1363030);
                add(1363033);
                add(1363041);
            }
        };
        public String d;
        public String e;

        public TransferChunkWorkItem(UploadContext uploadContext, String str, String str2, int i) {
            super(uploadContext, i);
            this.d = str;
            this.e = str2;
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public void c(int i) {
            VideoUploader.k(this.a, this.d, this.e, i);
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public Bundle e() throws IOException {
            Bundle bundle = new Bundle();
            bundle.putString("upload_phase", "transfer");
            bundle.putString("upload_session_id", this.a.i);
            bundle.putString("start_offset", this.d);
            byte[] bArrN = VideoUploader.n(this.a, this.d, this.e);
            if (bArrN == null) {
                throw new FacebookException("Error reading video");
            }
            bundle.putByteArray("video_file_chunk", bArrN);
            return bundle;
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public Set<Integer> f() {
            return f;
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public void g(FacebookException facebookException) {
            VideoUploader.q(facebookException, "Error uploading video '%s'", this.a.j);
            b(facebookException);
        }

        @Override // com.facebook.share.internal.VideoUploader.UploadWorkItemBase
        public void h(JSONObject jSONObject) throws JSONException {
            String string = jSONObject.getString("start_offset");
            String string2 = jSONObject.getString("end_offset");
            if (this.a.h != null) {
                long j = Long.parseLong(string);
                UploadContext uploadContext = this.a;
                uploadContext.h.onProgress(j, uploadContext.f327l);
            }
            if (Utility.areObjectsEqual(string, string2)) {
                VideoUploader.l(this.a, 0);
            } else {
                VideoUploader.k(this.a, string, string2, 0);
            }
        }
    }

    public static class UploadContext {
        public final Uri a;
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final AccessToken f;
        public final FacebookCallback<Sharer.Result> g;
        public final GraphRequest.OnProgressCallback h;
        public String i;
        public String j;
        public InputStream k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f327l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f328m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f329n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public WorkQueue.WorkItem f330o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Bundle f331p;

        public final void b() throws FileNotFoundException {
            try {
                if (Utility.isFileUri(this.a)) {
                    ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(new File(this.a.getPath()), 268435456);
                    this.f327l = parcelFileDescriptorOpen.getStatSize();
                    this.k = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorOpen);
                } else {
                    if (!Utility.isContentUri(this.a)) {
                        throw new FacebookException("Uri must be a content:// or file:// uri");
                    }
                    this.f327l = Utility.getContentSize(this.a);
                    this.k = FacebookSdk.getApplicationContext().getContentResolver().openInputStream(this.a);
                }
            } catch (FileNotFoundException e) {
                Utility.closeQuietly(this.k);
                throw e;
            }
        }

        public UploadContext(ShareVideoContent shareVideoContent, String str, FacebookCallback<Sharer.Result> facebookCallback, GraphRequest.OnProgressCallback onProgressCallback) {
            this.f328m = AppEventsConstants.EVENT_PARAM_VALUE_NO;
            this.f = AccessToken.getCurrentAccessToken();
            this.a = shareVideoContent.getVideo().getLocalUrl();
            this.b = shareVideoContent.getContentTitle();
            this.c = shareVideoContent.getContentDescription();
            this.d = shareVideoContent.getRef();
            this.e = str;
            this.g = facebookCallback;
            this.h = onProgressCallback;
            this.f331p = shareVideoContent.getVideo().getParameters();
            if (!Utility.isNullOrEmpty(shareVideoContent.getPeopleIds())) {
                this.f331p.putString("tags", TextUtils.join(", ", shareVideoContent.getPeopleIds()));
            }
            if (!Utility.isNullOrEmpty(shareVideoContent.getPlaceId())) {
                this.f331p.putString("place", shareVideoContent.getPlaceId());
            }
            if (Utility.isNullOrEmpty(shareVideoContent.getRef())) {
                return;
            }
            this.f331p.putString("ref", shareVideoContent.getRef());
        }
    }

    public static abstract class UploadWorkItemBase implements Runnable {
        public UploadContext a;
        public int b;
        public GraphResponse c;

        public UploadWorkItemBase(UploadContext uploadContext, int i) {
            this.a = uploadContext;
            this.b = i;
        }

        public final boolean a(int i) {
            if (this.b >= 2 || !f().contains(Integer.valueOf(i))) {
                return false;
            }
            VideoUploader.o().postDelayed(new Runnable() { // from class: com.facebook.share.internal.VideoUploader.UploadWorkItemBase.1
                @Override // java.lang.Runnable
                public void run() {
                    if (CrashShieldHandler.isObjectCrashing(this)) {
                        return;
                    }
                    try {
                        UploadWorkItemBase uploadWorkItemBase = UploadWorkItemBase.this;
                        uploadWorkItemBase.c(uploadWorkItemBase.b + 1);
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, this);
                    }
                }
            }, ((int) Math.pow(3.0d, this.b)) * PAGErrorCode.LOAD_FACTORY_NULL_CODE);
            return true;
        }

        public void b(FacebookException facebookException) {
            i(facebookException, null);
        }

        public abstract void c(int i);

        public void d(Bundle bundle) {
            UploadContext uploadContext = this.a;
            GraphResponse graphResponseExecuteAndWait = new GraphRequest(uploadContext.f, String.format(Locale.ROOT, "%s/videos", uploadContext.e), bundle, HttpMethod.POST, null).executeAndWait();
            this.c = graphResponseExecuteAndWait;
            if (graphResponseExecuteAndWait == null) {
                g(new FacebookException("Unexpected error in server response"));
                return;
            }
            FacebookRequestError error = graphResponseExecuteAndWait.getError();
            JSONObject graphObject = this.c.getGraphObject();
            if (error != null) {
                if (a(error.getSubErrorCode())) {
                    return;
                }
                g(new FacebookGraphResponseException(this.c, "Video upload failed"));
            } else {
                if (graphObject == null) {
                    g(new FacebookException("Unexpected error in server response"));
                    return;
                }
                try {
                    h(graphObject);
                } catch (JSONException e) {
                    b(new FacebookException("Unexpected error in server response", e));
                }
            }
        }

        public abstract Bundle e() throws Exception;

        public abstract Set<Integer> f();

        public abstract void g(FacebookException facebookException);

        public abstract void h(JSONObject jSONObject) throws JSONException;

        public void i(final FacebookException facebookException, final String str) {
            VideoUploader.o().post(new Runnable() { // from class: com.facebook.share.internal.VideoUploader.UploadWorkItemBase.2
                @Override // java.lang.Runnable
                public void run() {
                    if (CrashShieldHandler.isObjectCrashing(this)) {
                        return;
                    }
                    try {
                        UploadWorkItemBase uploadWorkItemBase = UploadWorkItemBase.this;
                        VideoUploader.p(uploadWorkItemBase.a, facebookException, uploadWorkItemBase.c, str);
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, this);
                    }
                }
            });
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CrashShieldHandler.isObjectCrashing(this)) {
                return;
            }
            try {
                if (this.a.f329n) {
                    b(null);
                    return;
                }
                try {
                    try {
                        d(e());
                    } catch (Exception e) {
                        b(new FacebookException("Video upload failed", e));
                    }
                } catch (FacebookException e2) {
                    b(e2);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public static synchronized void i() {
        Iterator<UploadContext> it = d.iterator();
        while (it.hasNext()) {
            it.next().f329n = true;
        }
    }

    public static synchronized void j(UploadContext uploadContext, Runnable runnable) {
        uploadContext.f330o = c.addActiveWorkItem(runnable);
    }

    public static void k(UploadContext uploadContext, String str, String str2, int i) {
        j(uploadContext, new TransferChunkWorkItem(uploadContext, str, str2, i));
    }

    public static void l(UploadContext uploadContext, int i) {
        j(uploadContext, new FinishUploadWorkItem(uploadContext, i));
    }

    public static void m(UploadContext uploadContext, int i) {
        j(uploadContext, new StartUploadWorkItem(uploadContext, i));
    }

    public static byte[] n(UploadContext uploadContext, String str, String str2) throws IOException {
        int i;
        if (!Utility.areObjectsEqual(str, uploadContext.f328m)) {
            q(null, "Error reading video chunk. Expected chunk '%s'. Requested chunk '%s'.", uploadContext.f328m, str);
            return null;
        }
        int i2 = (int) (Long.parseLong(str2) - Long.parseLong(str));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Math.min(Utility.DEFAULT_STREAM_BUFFER_SIZE, i2)];
        do {
            i = uploadContext.k.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
                i2 -= i;
                if (i2 == 0) {
                }
            }
            uploadContext.f328m = str2;
            return byteArrayOutputStream.toByteArray();
        } while (i2 >= 0);
        q(null, "Error reading video chunk. Expected buffer length - '%d'. Actual - '%d'.", Integer.valueOf(i2 + i), Integer.valueOf(i));
        return null;
    }

    public static synchronized Handler o() {
        try {
            if (b == null) {
                b = new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public static void p(UploadContext uploadContext, FacebookException facebookException, GraphResponse graphResponse, String str) {
        s(uploadContext);
        Utility.closeQuietly(uploadContext.k);
        FacebookCallback<Sharer.Result> facebookCallback = uploadContext.g;
        if (facebookCallback != null) {
            if (facebookException != null) {
                ShareInternalUtility.invokeOnErrorCallback(facebookCallback, facebookException);
            } else if (uploadContext.f329n) {
                ShareInternalUtility.invokeOnCancelCallback(facebookCallback);
            } else {
                ShareInternalUtility.invokeOnSuccessCallback(facebookCallback, str);
            }
        }
        if (uploadContext.h != null) {
            if (graphResponse != null) {
                try {
                    if (graphResponse.getGraphObject() != null) {
                        graphResponse.getGraphObject().put("video_id", str);
                    }
                } catch (JSONException unused) {
                }
            }
            uploadContext.h.onCompleted(graphResponse);
        }
    }

    public static void q(Exception exc, String str, Object... objArr) {
        Log.e("VideoUploader", String.format(Locale.ROOT, str, objArr), exc);
    }

    public static void r() {
        e = new AccessTokenTracker() { // from class: com.facebook.share.internal.VideoUploader.1
            @Override // com.facebook.AccessTokenTracker
            public void onCurrentAccessTokenChanged(AccessToken accessToken, AccessToken accessToken2) {
                if (accessToken == null) {
                    return;
                }
                if (accessToken2 == null || !Utility.areObjectsEqual(accessToken2.getUserId(), accessToken.getUserId())) {
                    VideoUploader.i();
                }
            }
        };
    }

    public static synchronized void s(UploadContext uploadContext) {
        d.remove(uploadContext);
    }

    public static synchronized void t(ShareVideoContent shareVideoContent, String str, FacebookCallback<Sharer.Result> facebookCallback, GraphRequest.OnProgressCallback onProgressCallback) throws FileNotFoundException {
        try {
            if (!a) {
                r();
                a = true;
            }
            Validate.notNull(shareVideoContent, "videoContent");
            Validate.notNull(str, "graphNode");
            ShareVideo video = shareVideoContent.getVideo();
            Validate.notNull(video, "videoContent.video");
            Validate.notNull(video.getLocalUrl(), "videoContent.video.localUrl");
            UploadContext uploadContext = new UploadContext(shareVideoContent, str, facebookCallback, onProgressCallback);
            uploadContext.b();
            d.add(uploadContext);
            m(uploadContext, 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void uploadAsync(ShareVideoContent shareVideoContent, String str, FacebookCallback<Sharer.Result> facebookCallback) throws FileNotFoundException {
        t(shareVideoContent, str, facebookCallback, null);
    }

    public static synchronized void uploadAsyncWithProgressCallback(ShareVideoContent shareVideoContent, GraphRequest.OnProgressCallback onProgressCallback) throws FileNotFoundException {
        t(shareVideoContent, TournamentShareDialogURIBuilder.me, null, onProgressCallback);
    }

    public static synchronized void uploadAsyncWithProgressCallback(ShareVideoContent shareVideoContent, String str, GraphRequest.OnProgressCallback onProgressCallback) throws FileNotFoundException {
        t(shareVideoContent, str, null, onProgressCallback);
    }
}
