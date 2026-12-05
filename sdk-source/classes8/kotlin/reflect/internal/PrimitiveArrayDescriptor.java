package kotlin.reflect.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.descriptors.SerialDescriptor;
import kotlin.reflect.json.internal.TreeJsonEncoderKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CollectionDescriptors.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lkotlinx/serialization/internal/PrimitiveArrayDescriptor;", "Lkotlinx/serialization/internal/ListLikeDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", TreeJsonEncoderKt.PRIMITIVE_TAG, "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "c", "Ljava/lang/String;", "getSerialName", "()Ljava/lang/String;", "serialName", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PrimitiveArrayDescriptor extends ListLikeDescriptor {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String serialName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimitiveArrayDescriptor(@NotNull SerialDescriptor serialDescriptor) {
        super(serialDescriptor, null);
        Intrinsics.checkNotNullParameter(serialDescriptor, TreeJsonEncoderKt.PRIMITIVE_TAG);
        this.serialName = serialDescriptor.getSerialName() + "Array";
    }

    @Override // kotlin.reflect.descriptors.SerialDescriptor
    @NotNull
    public String getSerialName() {
        return this.serialName;
    }
}
