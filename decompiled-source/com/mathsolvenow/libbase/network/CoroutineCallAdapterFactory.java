package com.mathsolvenow.libbase.network;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.CallAdapter;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: CoroutineCallAdapterFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0003\u000e\u000f\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0002¢\u0006\u0002\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/libbase/network/CoroutineCallAdapterFactory;", "Lretrofit2/CallAdapter$Factory;", "<init>", "()V", "get", "Lretrofit2/CallAdapter;", "returnType", "Ljava/lang/reflect/Type;", "annotations", "", "", "retrofit", "Lretrofit2/Retrofit;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/CallAdapter;", "Companion", "BodyCallAdapter", "ResponseCallAdapter", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoroutineCallAdapterFactory extends CallAdapter.Factory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CoroutineCallAdapterFactory.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/libbase/network/CoroutineCallAdapterFactory$BodyCallAdapter;", "T", "Lretrofit2/CallAdapter;", "Lkotlinx/coroutines/Deferred;", "responseType", "Ljava/lang/reflect/Type;", "<init>", "(Ljava/lang/reflect/Type;)V", "adapt", "call", "Lretrofit2/Call;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BodyCallAdapter<T> implements CallAdapter<T, Deferred<? extends T>> {

        @NotNull
        private final Type responseType;

        public BodyCallAdapter(@NotNull Type type) {
            Intrinsics.checkNotNullParameter(type, "responseType");
            this.responseType = type;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit adapt$lambda$0(CompletableDeferred completableDeferred, Call call, Throwable th) {
            if (completableDeferred.isCancelled()) {
                call.cancel();
            }
            return Unit.INSTANCE;
        }

        @NotNull
        /* JADX INFO: renamed from: responseType, reason: from getter */
        public Type getResponseType() {
            return this.responseType;
        }

        @NotNull
        public Deferred<T> adapt(@NotNull final Call<T> call) {
            Intrinsics.checkNotNullParameter(call, "call");
            final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
            completableDeferredCompletableDeferred$default.invokeOnCompletion(new Function1() { // from class: com.mathsolvenow.libbase.network.c
                public final Object invoke(Object obj) {
                    return CoroutineCallAdapterFactory.BodyCallAdapter.adapt$lambda$0(completableDeferredCompletableDeferred$default, call, (Throwable) obj);
                }
            });
            call.enqueue(new Callback<T>() { // from class: com.mathsolvenow.libbase.network.CoroutineCallAdapterFactory$BodyCallAdapter$adapt$2
                public void onFailure(Call<T> call2, Throwable t) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(t, "t");
                    completableDeferredCompletableDeferred$default.completeExceptionally(t);
                }

                public void onResponse(Call<T> call2, Response<T> response) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (!response.isSuccessful()) {
                        completableDeferredCompletableDeferred$default.completeExceptionally(new HttpException(response));
                        return;
                    }
                    CompletableDeferred<T> completableDeferred = completableDeferredCompletableDeferred$default;
                    Object objBody = response.body();
                    Intrinsics.checkNotNull(objBody);
                    completableDeferred.complete(objBody);
                }
            });
            return completableDeferredCompletableDeferred$default;
        }
    }

    /* JADX INFO: compiled from: CoroutineCallAdapterFactory.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/libbase/network/CoroutineCallAdapterFactory$Companion;", "", "<init>", "()V", "invoke", "Lcom/mathsolvenow/libbase/network/CoroutineCallAdapterFactory;", "create", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        public final CoroutineCallAdapterFactory create() {
            return new CoroutineCallAdapterFactory(null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CoroutineCallAdapterFactory.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u001a\u0012\u0004\u0012\u0002H\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u00030\u0002B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0005\u001a\u00020\u0006H\u0016J\"\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/libbase/network/CoroutineCallAdapterFactory$ResponseCallAdapter;", "T", "Lretrofit2/CallAdapter;", "Lkotlinx/coroutines/Deferred;", "Lretrofit2/Response;", "responseType", "Ljava/lang/reflect/Type;", "<init>", "(Ljava/lang/reflect/Type;)V", "adapt", "call", "Lretrofit2/Call;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ResponseCallAdapter<T> implements CallAdapter<T, Deferred<? extends Response<T>>> {

        @NotNull
        private final Type responseType;

        public ResponseCallAdapter(@NotNull Type type) {
            Intrinsics.checkNotNullParameter(type, "responseType");
            this.responseType = type;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit adapt$lambda$0(CompletableDeferred completableDeferred, Call call, Throwable th) {
            if (completableDeferred.isCancelled()) {
                call.cancel();
            }
            return Unit.INSTANCE;
        }

        @NotNull
        /* JADX INFO: renamed from: responseType, reason: from getter */
        public Type getResponseType() {
            return this.responseType;
        }

        @NotNull
        public Deferred<Response<T>> adapt(@NotNull final Call<T> call) {
            Intrinsics.checkNotNullParameter(call, "call");
            final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
            completableDeferredCompletableDeferred$default.invokeOnCompletion(new Function1() { // from class: com.mathsolvenow.libbase.network.d
                public final Object invoke(Object obj) {
                    return CoroutineCallAdapterFactory.ResponseCallAdapter.adapt$lambda$0(completableDeferredCompletableDeferred$default, call, (Throwable) obj);
                }
            });
            call.enqueue(new Callback<T>() { // from class: com.mathsolvenow.libbase.network.CoroutineCallAdapterFactory$ResponseCallAdapter$adapt$2
                public void onFailure(Call<T> call2, Throwable t) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(t, "t");
                    completableDeferredCompletableDeferred$default.completeExceptionally(t);
                }

                public void onResponse(Call<T> call2, Response<T> response) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    completableDeferredCompletableDeferred$default.complete(response);
                }
            });
            return completableDeferredCompletableDeferred$default;
        }
    }

    public /* synthetic */ CoroutineCallAdapterFactory(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final CoroutineCallAdapterFactory create() {
        return INSTANCE.create();
    }

    @Nullable
    public CallAdapter<?, ?> get(@NotNull Type returnType, @NotNull Annotation[] annotations, @NotNull Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        if (!Intrinsics.areEqual(Deferred.class, CallAdapter.Factory.getRawType(returnType))) {
            return null;
        }
        if (!(returnType instanceof ParameterizedType)) {
            throw new IllegalStateException("Deferred return type must be parameterized as Deferred<Foo> or Deferred<out Foo>");
        }
        Type parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) returnType);
        if (!Intrinsics.areEqual(CallAdapter.Factory.getRawType(parameterUpperBound), Response.class)) {
            Intrinsics.checkNotNull(parameterUpperBound);
            return new BodyCallAdapter(parameterUpperBound);
        }
        if (!(parameterUpperBound instanceof ParameterizedType)) {
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<out Foo>");
        }
        Type parameterUpperBound2 = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
        Intrinsics.checkNotNullExpressionValue(parameterUpperBound2, "getParameterUpperBound(...)");
        return new ResponseCallAdapter(parameterUpperBound2);
    }

    private CoroutineCallAdapterFactory() {
    }
}
