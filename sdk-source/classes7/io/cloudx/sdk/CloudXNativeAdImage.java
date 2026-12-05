package io.cloudx.sdk;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXNativeAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/CloudXNativeAdImage;", "", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/graphics/drawable/Drawable;Landroid/net/Uri;)V", "a", "Landroid/graphics/drawable/Drawable;", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "b", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXNativeAdImage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final Drawable drawable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final Uri uri;

    /* JADX WARN: Multi-variable type inference failed */
    public CloudXNativeAdImage() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final Drawable getDrawable() {
        return this.drawable;
    }

    @Nullable
    public final Uri getUri() {
        return this.uri;
    }

    public CloudXNativeAdImage(@Nullable Drawable drawable, @Nullable Uri uri) {
        this.drawable = drawable;
        this.uri = uri;
    }

    public /* synthetic */ CloudXNativeAdImage(Drawable drawable, Uri uri, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : drawable, (i & 2) != 0 ? null : uri);
    }
}
