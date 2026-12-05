package com.unity3d.services.ads.gmascar.utils;

import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IScarAdFormatProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/unity3d/services/ads/gmascar/utils/IScarAdFormatProvider;", "", "buildAdFormatList", "", "Lcom/unity3d/scar/adapter/common/scarads/UnityAdFormat;", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface IScarAdFormatProvider {
    @NotNull
    List<UnityAdFormat> buildAdFormatList();
}
