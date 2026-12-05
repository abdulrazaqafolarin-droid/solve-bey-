package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DebugSettingsKt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"debugSettings", "Lgatewayprotocol/v1/NativeConfigurationOuterClass$DebugSettings;", "block", "Lkotlin/Function1;", "Lgatewayprotocol/v1/DebugSettingsKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializedebugSettings", "copy", "unity-ads_defaultRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDebugSettingsKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugSettingsKt.kt\ngatewayprotocol/v1/DebugSettingsKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class DebugSettingsKtKt {
    @JvmName(name = "-initializedebugSettings")
    @NotNull
    /* JADX INFO: renamed from: -initializedebugSettings, reason: not valid java name */
    public static final NativeConfigurationOuterClass.DebugSettings m230initializedebugSettings(@NotNull Function1<? super DebugSettingsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        DebugSettingsKt.Dsl.Companion companion = DebugSettingsKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.DebugSettings.Builder builderNewBuilder = NativeConfigurationOuterClass.DebugSettings.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        DebugSettingsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    @NotNull
    public static final NativeConfigurationOuterClass.DebugSettings copy(@NotNull NativeConfigurationOuterClass.DebugSettings debugSettings, @NotNull Function1<? super DebugSettingsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(debugSettings, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        DebugSettingsKt.Dsl.Companion companion = DebugSettingsKt.Dsl.INSTANCE;
        GeneratedMessageLite.Builder builder = debugSettings.toBuilder();
        Intrinsics.checkNotNullExpressionValue(builder, "this.toBuilder()");
        DebugSettingsKt.Dsl dsl_create = companion._create((NativeConfigurationOuterClass.DebugSettings.Builder) builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
