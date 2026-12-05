package com.facebook.messenger;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MessengerThreadParams.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001\u0019B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/facebook/messenger/MessengerThreadParams;", "", "Lcom/facebook/messenger/MessengerThreadParams$Origin;", "origin", "", "threadToken", "metadata", "", "participants", "<init>", "(Lcom/facebook/messenger/MessengerThreadParams$Origin;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "a", "Lcom/facebook/messenger/MessengerThreadParams$Origin;", "getOrigin", "()Lcom/facebook/messenger/MessengerThreadParams$Origin;", "b", "Ljava/lang/String;", "getThreadToken", "()Ljava/lang/String;", "c", "getMetadata", "d", "Ljava/util/List;", "getParticipants", "()Ljava/util/List;", "Origin", "facebook-messenger_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MessengerThreadParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Origin origin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String threadToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String metadata;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<String> participants;

    /* JADX INFO: compiled from: MessengerThreadParams.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/facebook/messenger/MessengerThreadParams$Origin;", "", "(Ljava/lang/String;I)V", "REPLY_FLOW", "COMPOSE_FLOW", "UNKNOWN", "facebook-messenger_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum Origin {
        REPLY_FLOW,
        COMPOSE_FLOW,
        UNKNOWN;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Origin[] valuesCustom() {
            Origin[] originArrValuesCustom = values();
            return (Origin[]) Arrays.copyOf(originArrValuesCustom, originArrValuesCustom.length);
        }
    }

    public MessengerThreadParams(@NotNull Origin origin, @NotNull String str, @NotNull String str2, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(str, "threadToken");
        Intrinsics.checkNotNullParameter(str2, "metadata");
        Intrinsics.checkNotNullParameter(list, "participants");
        this.origin = origin;
        this.threadToken = str;
        this.metadata = str2;
        this.participants = list;
    }

    @NotNull
    public final String getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final Origin getOrigin() {
        return this.origin;
    }

    @NotNull
    public final List<String> getParticipants() {
        return this.participants;
    }

    @NotNull
    public final String getThreadToken() {
        return this.threadToken;
    }
}
