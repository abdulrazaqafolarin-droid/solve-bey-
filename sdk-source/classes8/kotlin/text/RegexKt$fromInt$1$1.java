package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class RegexKt$fromInt$1$1 implements Function1<Enum<Object>, Boolean> {
    public final /* synthetic */ int a;

    public RegexKt$fromInt$1$1(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Boolean invoke(Enum<Object> r3) {
        FlagEnum flagEnum = (FlagEnum) r3;
        return Boolean.valueOf((this.a & flagEnum.getMask()) == flagEnum.getValue());
    }
}
