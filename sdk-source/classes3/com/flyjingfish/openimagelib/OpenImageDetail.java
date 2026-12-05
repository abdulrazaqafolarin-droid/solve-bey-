package com.flyjingfish.openimagelib;

import com.flyjingfish.openimagelib.beans.OpenImageUrl;
import com.flyjingfish.openimagelib.enums.MediaType;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class OpenImageDetail implements OpenImageUrl {
    public int dataPosition;
    private long id;
    public OpenImageUrl openImageUrl;
    public int srcHeight;
    public int srcWidth;
    public int viewPosition;

    public static OpenImageDetail g() {
        OpenImageDetail openImageDetail = new OpenImageDetail();
        openImageDetail.id = ImageLoadUtils.z().L();
        return openImageDetail;
    }

    public long d() {
        return this.id;
    }

    @Override // com.flyjingfish.openimagelib.beans.OpenImageUrl
    public String getCoverImageUrl() {
        return this.openImageUrl.getCoverImageUrl();
    }

    @Override // com.flyjingfish.openimagelib.beans.OpenImageUrl
    public String getImageUrl() {
        return this.openImageUrl.getImageUrl();
    }

    @Override // com.flyjingfish.openimagelib.beans.OpenImageUrl
    public MediaType getType() {
        return this.openImageUrl.getType();
    }

    @Override // com.flyjingfish.openimagelib.beans.OpenImageUrl
    public String getVideoUrl() {
        return this.openImageUrl.getVideoUrl();
    }
}
