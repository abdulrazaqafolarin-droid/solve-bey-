package io.cloudx.sdk.internal.ads.banner;

import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXAdViewListener;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXAdKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BannerManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1", f = "BannerManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class BannerManager$observeBannerEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BannerAdapterDelegate $banner;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BannerManager this$0;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: BannerManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$1", f = "BannerManager.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBannerManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,222:1\n17#2:223\n19#2:227\n46#3:224\n51#3:226\n105#4:225\n*S KotlinDebug\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$1\n*L\n168#1:223\n168#1:227\n168#1:224\n168#1:226\n168#1:225\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BannerAdapterDelegate $banner;
        int label;
        final /* synthetic */ BannerManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BannerAdapterDelegate bannerAdapterDelegate, BannerManager bannerManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$banner = bannerAdapterDelegate;
            this.this$0 = bannerManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$banner, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final SharedFlow<BannerAdapterDelegateEvent> event = this.$banner.getEvent();
                Flow<BannerAdapterDelegateEvent> flow = new Flow<BannerAdapterDelegateEvent>() { // from class: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$1$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$1\n*L\n1#1,49:1\n18#2:50\n19#2:52\n168#3:51\n*E\n"})
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$1$invokeSuspend$$inlined$filter$1$2", f = "BannerManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= IntCompanionObject.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.a = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.a;
                                if (Intrinsics.areEqual((BannerAdapterDelegateEvent) obj, BannerAdapterDelegateEvent.Impression.INSTANCE)) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    public Object collect(FlowCollector flowCollector, Continuation continuation) {
                        Object objCollect = event.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final BannerManager bannerManager = this.this$0;
                final BannerAdapterDelegate bannerAdapterDelegate = this.$banner;
                FlowCollector flowCollector = new FlowCollector() { // from class: io.cloudx.sdk.internal.ads.banner.BannerManager.observeBannerEvents.1.1.2
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(BannerAdapterDelegateEvent bannerAdapterDelegateEvent, Continuation<? super Unit> continuation) {
                        CloudXLogger.DefaultImpls.i$default(bannerManager.logger, "Banner impression", null, 2, null);
                        CloudXAdRevenueListener revenueListener = bannerManager.getRevenueListener();
                        if (revenueListener != null) {
                            revenueListener.onAdRevenuePaid(CXAdKt.toDto(bannerAdapterDelegate));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: BannerManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$2", f = "BannerManager.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBannerManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,222:1\n17#2:223\n19#2:227\n46#3:224\n51#3:226\n105#4:225\n*S KotlinDebug\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$2\n*L\n174#1:223\n174#1:227\n174#1:224\n174#1:226\n174#1:225\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BannerAdapterDelegate $banner;
        int label;
        final /* synthetic */ BannerManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BannerAdapterDelegate bannerAdapterDelegate, BannerManager bannerManager, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$banner = bannerAdapterDelegate;
            this.this$0 = bannerManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$banner, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final SharedFlow<BannerAdapterDelegateEvent> event = this.$banner.getEvent();
                Flow<BannerAdapterDelegateEvent> flow = new Flow<BannerAdapterDelegateEvent>() { // from class: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$2$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$2\n*L\n1#1,49:1\n18#2:50\n19#2:52\n174#3:51\n*E\n"})
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$2$invokeSuspend$$inlined$filter$1$2", f = "BannerManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= IntCompanionObject.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.a = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.a;
                                if (Intrinsics.areEqual((BannerAdapterDelegateEvent) obj, BannerAdapterDelegateEvent.Click.INSTANCE)) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    public Object collect(FlowCollector flowCollector, Continuation continuation) {
                        Object objCollect = event.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final BannerManager bannerManager = this.this$0;
                final BannerAdapterDelegate bannerAdapterDelegate = this.$banner;
                FlowCollector flowCollector = new FlowCollector() { // from class: io.cloudx.sdk.internal.ads.banner.BannerManager.observeBannerEvents.1.2.2
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(BannerAdapterDelegateEvent bannerAdapterDelegateEvent, Continuation<? super Unit> continuation) {
                        CloudXLogger.DefaultImpls.i$default(bannerManager.logger, "Banner clicked by user", null, 2, null);
                        CloudXAdViewListener listener = bannerManager.getListener();
                        if (listener != null) {
                            listener.onAdClicked(CXAdKt.toDto(bannerAdapterDelegate));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: BannerManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$3", f = "BannerManager.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBannerManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$3\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,222:1\n17#2:223\n19#2:227\n46#3:224\n51#3:226\n105#4:225\n*S KotlinDebug\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$3\n*L\n180#1:223\n180#1:227\n180#1:224\n180#1:226\n180#1:225\n*E\n"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BannerAdapterDelegate $banner;
        int label;
        final /* synthetic */ BannerManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(BannerAdapterDelegate bannerAdapterDelegate, BannerManager bannerManager, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$banner = bannerAdapterDelegate;
            this.this$0 = bannerManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$banner, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final SharedFlow<BannerAdapterDelegateEvent> event = this.$banner.getEvent();
                Flow<BannerAdapterDelegateEvent> flow = new Flow<BannerAdapterDelegateEvent>() { // from class: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$3$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$3$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$3\n*L\n1#1,49:1\n18#2:50\n19#2:52\n180#3:51\n*E\n"})
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$3$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$3$invokeSuspend$$inlined$filter$1$2", f = "BannerManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= IntCompanionObject.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.a = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.a;
                                if (Intrinsics.areEqual((BannerAdapterDelegateEvent) obj, BannerAdapterDelegateEvent.Expanded.INSTANCE)) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    public Object collect(FlowCollector flowCollector, Continuation continuation) {
                        Object objCollect = event.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final BannerManager bannerManager = this.this$0;
                final BannerAdapterDelegate bannerAdapterDelegate = this.$banner;
                FlowCollector flowCollector = new FlowCollector() { // from class: io.cloudx.sdk.internal.ads.banner.BannerManager.observeBannerEvents.1.3.2
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(BannerAdapterDelegateEvent bannerAdapterDelegateEvent, Continuation<? super Unit> continuation) {
                        CloudXLogger.DefaultImpls.i$default(bannerManager.logger, "Banner expanded", null, 2, null);
                        CloudXAdViewListener listener = bannerManager.getListener();
                        if (listener != null) {
                            listener.onAdExpanded(CXAdKt.toDto(bannerAdapterDelegate));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: BannerManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$4", f = "BannerManager.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBannerManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$4\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,222:1\n17#2:223\n19#2:227\n46#3:224\n51#3:226\n105#4:225\n*S KotlinDebug\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$4\n*L\n186#1:223\n186#1:227\n186#1:224\n186#1:226\n186#1:225\n*E\n"})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BannerAdapterDelegate $banner;
        int label;
        final /* synthetic */ BannerManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(BannerAdapterDelegate bannerAdapterDelegate, BannerManager bannerManager, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$banner = bannerAdapterDelegate;
            this.this$0 = bannerManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$banner, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final SharedFlow<BannerAdapterDelegateEvent> event = this.$banner.getEvent();
                Flow<BannerAdapterDelegateEvent> flow = new Flow<BannerAdapterDelegateEvent>() { // from class: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$4$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$4$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$4\n*L\n1#1,49:1\n18#2:50\n19#2:52\n186#3:51\n*E\n"})
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$4$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$4$invokeSuspend$$inlined$filter$1$2", f = "BannerManager.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= IntCompanionObject.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.a = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.a;
                                if (Intrinsics.areEqual((BannerAdapterDelegateEvent) obj, BannerAdapterDelegateEvent.Collapsed.INSTANCE)) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    public Object collect(FlowCollector flowCollector, Continuation continuation) {
                        Object objCollect = event.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final BannerManager bannerManager = this.this$0;
                final BannerAdapterDelegate bannerAdapterDelegate = this.$banner;
                FlowCollector flowCollector = new FlowCollector() { // from class: io.cloudx.sdk.internal.ads.banner.BannerManager.observeBannerEvents.1.4.2
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(BannerAdapterDelegateEvent bannerAdapterDelegateEvent, Continuation<? super Unit> continuation) {
                        CloudXLogger.DefaultImpls.i$default(bannerManager.logger, "Banner collapsed", null, 2, null);
                        CloudXAdViewListener listener = bannerManager.getListener();
                        if (listener != null) {
                            listener.onAdCollapsed(CXAdKt.toDto(bannerAdapterDelegate));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: BannerManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$5", f = "BannerManager.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBannerManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$observeBannerEvents$1$5\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n1#2:223\n*E\n"})
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BannerAdapterDelegate $banner;
        int label;
        final /* synthetic */ BannerManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(BannerAdapterDelegate bannerAdapterDelegate, BannerManager bannerManager, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$banner = bannerAdapterDelegate;
            this.this$0 = bannerManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$banner, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BannerManager bannerManager;
            CloudXAdViewListener listener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<CloudXError> lastErrorEvent = this.$banner.getLastErrorEvent();
                BannerManager$observeBannerEvents$1$5$error$1 bannerManager$observeBannerEvents$1$5$error$1 = new BannerManager$observeBannerEvents$1$5$error$1(null);
                this.label = 1;
                obj = FlowKt.first(lastErrorEvent, bannerManager$observeBannerEvents$1$5$error$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CloudXError cloudXError = (CloudXError) obj;
            CloudXLogger.DefaultImpls.w$default(this.this$0.logger, "Banner error detected: " + cloudXError + " - restarting refresh cycle", null, 2, null);
            if (cloudXError != null && (listener = (bannerManager = this.this$0).getListener()) != null) {
                listener.onAdLoadFailed(bannerManager.com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID java.lang.String, cloudXError);
            }
            this.this$0.adLoader.clearAuctionDedup();
            this.this$0.a();
            this.this$0.f();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerManager$observeBannerEvents$1(BannerAdapterDelegate bannerAdapterDelegate, BannerManager bannerManager, Continuation<? super BannerManager$observeBannerEvents$1> continuation) {
        super(2, continuation);
        this.$banner = bannerAdapterDelegate;
        this.this$0 = bannerManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BannerManager$observeBannerEvents$1 bannerManager$observeBannerEvents$1 = new BannerManager$observeBannerEvents$1(this.$banner, this.this$0, continuation);
        bannerManager$observeBannerEvents$1.L$0 = obj;
        return bannerManager$observeBannerEvents$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this.$banner, this.this$0, null), 3, (Object) null);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(this.$banner, this.this$0, null), 3, (Object) null);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(this.$banner, this.this$0, null), 3, (Object) null);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(this.$banner, this.this$0, null), 3, (Object) null);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass5(this.$banner, this.this$0, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BannerManager$observeBannerEvents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
