package androidx.camera.video.internal.compat.quirk;

import android.media.MediaFormat;
import android.os.Build;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Quirk;
import androidx.media3.common.MimeTypes;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public class MediaCodecInfoReportIncorrectInfoQuirk implements Quirk {
    public static final List<String> INCORRECT_FHD_PROFILE_MODEL_LIST = Arrays.asList("lg-k430", "redmi note 4", "m2003j15sc", "m2004j19c", "rmx3231", "v2117", "sm-a032f", "moto g(20)", "sm-a035m", "v2204", "23078pnd5g", "pht110", "23053rn02l", "rmx3710", "rmx3511", "v2207", "moto e20");

    public static class MediaFormatResolver {
        private final MediaFormat mMediaFormat;

        public MediaFormatResolver(@NonNull MediaFormat mediaFormat) {
            this.mMediaFormat = mediaFormat;
        }

        @Nullable
        private String getMime() {
            return this.mMediaFormat.getString("mime");
        }

        public boolean isAvc() {
            return MimeTypes.VIDEO_H264.equalsIgnoreCase(getMime());
        }

        public boolean isMpeg4() {
            return MimeTypes.VIDEO_MP4V.equalsIgnoreCase(getMime());
        }

        public boolean isSize(int i, int i2) {
            return this.mMediaFormat.getInteger("width") == i && this.mMediaFormat.getInteger("height") == i2;
        }

        public boolean isVideo() {
            String mime = getMime();
            return mime != null && mime.contains("video/");
        }
    }

    @NonNull
    public static Set<Size> getExtraSupportedSizes() {
        return isFHDProblematicDevice() ? Collections.singleton(new Size(1920, 1080)) : Collections.emptySet();
    }

    private static boolean isFHDProblematicDevice() {
        return INCORRECT_FHD_PROFILE_MODEL_LIST.contains(Build.MODEL.toLowerCase(Locale.US));
    }

    private static boolean isHuaweiMate9() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isMotoC() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isNokia1() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isPositivoTwist2Pro() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isRedmiNote8Pro() {
        return "Redmi".equalsIgnoreCase(Build.BRAND) && "Redmi Note 8 Pro".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isX230() {
        return "LGE".equalsIgnoreCase(Build.BRAND) && "LG-X230".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isX650() {
        return "infinix".equalsIgnoreCase(Build.BRAND) && "infinix x650".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean load() {
        return isNokia1() || isMotoC() || isX650() || isX230() || isHuaweiMate9() || isRedmiNote8Pro() || isPositivoTwist2Pro() || isFHDProblematicDevice();
    }

    public boolean isUnSupportMediaCodecInfo(@NonNull MediaFormat mediaFormat) {
        MediaFormatResolver mediaFormatResolver = new MediaFormatResolver(mediaFormat);
        if (isNokia1() || isMotoC() || isX650() || isX230() || isPositivoTwist2Pro()) {
            return mediaFormatResolver.isMpeg4();
        }
        if (isHuaweiMate9() || isRedmiNote8Pro()) {
            return mediaFormatResolver.isVideo() && mediaFormatResolver.isSize(3840, 2160);
        }
        if (isFHDProblematicDevice()) {
            return mediaFormatResolver.isAvc() && mediaFormatResolver.isSize(1920, 1080);
        }
        return false;
    }
}
