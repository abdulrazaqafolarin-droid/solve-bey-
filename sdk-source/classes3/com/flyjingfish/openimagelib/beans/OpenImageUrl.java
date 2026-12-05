package com.flyjingfish.openimagelib.beans;

import com.flyjingfish.openimagelib.enums.MediaType;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface OpenImageUrl extends Serializable {
    String getCoverImageUrl();

    String getImageUrl();

    MediaType getType();

    String getVideoUrl();
}
