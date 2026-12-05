package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: InstallReferrerKt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"installReferrer", "Lgatewayprotocol/v1/InitializationRequestOuterClass$InstallReferrer;", "block", "Lkotlin/Function1;", "Lgatewayprotocol/v1/InstallReferrerKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeinstallReferrer", "copy", "unity-ads_defaultRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstallReferrerKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstallReferrerKt.kt\ngatewayprotocol/v1/InstallReferrerKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
public final class InstallReferrerKtKt {
    @JvmName(name = "-initializeinstallReferrer")
    @NotNull
    /* JADX INFO: renamed from: -initializeinstallReferrer, reason: not valid java name */
    public static final InitializationRequestOuterClass.InstallReferrer m250initializeinstallReferrer(@NotNull Function1<? super InstallReferrerKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        InstallReferrerKt.Dsl.Companion companion = InstallReferrerKt.Dsl.INSTANCE;
        InitializationRequestOuterClass.InstallReferrer.Builder builderNewBuilder = InitializationRequestOuterClass.InstallReferrer.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        InstallReferrerKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    @NotNull
    public static final InitializationRequestOuterClass.InstallReferrer copy(@NotNull InitializationRequestOuterClass.InstallReferrer installReferrer, @NotNull Function1<? super InstallReferrerKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(installReferrer, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        InstallReferrerKt.Dsl.Companion companion = InstallReferrerKt.Dsl.INSTANCE;
        GeneratedMessageLite.Builder builder = installReferrer.toBuilder();
        Intrinsics.checkNotNullExpressionValue(builder, "this.toBuilder()");
        InstallReferrerKt.Dsl dsl_create = companion._create((InitializationRequestOuterClass.InstallReferrer.Builder) builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
