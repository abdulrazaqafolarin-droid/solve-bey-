package com.vungle.ads.internal.protos;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class Sdk {

    /* JADX INFO: renamed from: com.vungle.ads.internal.protos.Sdk$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class MetricBatch extends GeneratedMessageLite<MetricBatch, Builder> implements MetricBatchOrBuilder {
        private static final MetricBatch DEFAULT_INSTANCE;
        public static final int METRICS_FIELD_NUMBER = 1;
        private static volatile Parser<MetricBatch> PARSER;
        private Internal.ProtobufList<SDKMetric> metrics_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<MetricBatch, Builder> implements MetricBatchOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder addAllMetrics(Iterable<? extends SDKMetric> iterable) {
                copyOnWrite();
                ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).addAllMetrics(iterable);
                return this;
            }

            public Builder addMetrics(SDKMetric sDKMetric) {
                copyOnWrite();
                ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).addMetrics(sDKMetric);
                return this;
            }

            public Builder clearMetrics() {
                copyOnWrite();
                ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).clearMetrics();
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
            public SDKMetric getMetrics(int i) {
                return ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).getMetrics(i);
            }

            @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
            public int getMetricsCount() {
                return ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).getMetricsCount();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
            public List<SDKMetric> getMetricsList() {
                return Collections.unmodifiableList(((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).getMetricsList());
            }

            public Builder removeMetrics(int i) {
                copyOnWrite();
                ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).removeMetrics(i);
                return this;
            }

            public Builder setMetrics(int i, SDKMetric sDKMetric) {
                copyOnWrite();
                ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).setMetrics(i, sDKMetric);
                return this;
            }

            private Builder() {
                super(MetricBatch.DEFAULT_INSTANCE);
            }

            public Builder addMetrics(int i, SDKMetric sDKMetric) {
                copyOnWrite();
                ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).addMetrics(i, sDKMetric);
                return this;
            }

            public Builder setMetrics(int i, SDKMetric.Builder builder) {
                copyOnWrite();
                ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).setMetrics(i, (SDKMetric) builder.build());
                return this;
            }

            public Builder addMetrics(SDKMetric.Builder builder) {
                copyOnWrite();
                ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).addMetrics((SDKMetric) builder.build());
                return this;
            }

            public Builder addMetrics(int i, SDKMetric.Builder builder) {
                copyOnWrite();
                ((MetricBatch) ((GeneratedMessageLite.Builder) this).instance).addMetrics(i, (SDKMetric) builder.build());
                return this;
            }
        }

        static {
            MetricBatch metricBatch = new MetricBatch();
            DEFAULT_INSTANCE = metricBatch;
            GeneratedMessageLite.registerDefaultInstance(MetricBatch.class, metricBatch);
        }

        private MetricBatch() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMetrics(Iterable<? extends SDKMetric> iterable) {
            ensureMetricsIsMutable();
            AbstractMessageLite.addAll(iterable, this.metrics_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMetrics(SDKMetric sDKMetric) {
            sDKMetric.getClass();
            ensureMetricsIsMutable();
            this.metrics_.add(sDKMetric);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMetrics() {
            this.metrics_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureMetricsIsMutable() {
            Internal.ProtobufList<SDKMetric> protobufList = this.metrics_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.metrics_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static MetricBatch getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static MetricBatch parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MetricBatch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MetricBatch> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMetrics(int i) {
            ensureMetricsIsMutable();
            this.metrics_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMetrics(int i, SDKMetric sDKMetric) {
            sDKMetric.getClass();
            ensureMetricsIsMutable();
            this.metrics_.set(i, sDKMetric);
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new MetricBatch();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"metrics_", SDKMetric.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (MetricBatch.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
        public SDKMetric getMetrics(int i) {
            return (SDKMetric) this.metrics_.get(i);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
        public int getMetricsCount() {
            return this.metrics_.size();
        }

        @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
        public List<SDKMetric> getMetricsList() {
            return this.metrics_;
        }

        public SDKMetricOrBuilder getMetricsOrBuilder(int i) {
            return (SDKMetricOrBuilder) this.metrics_.get(i);
        }

        public List<? extends SDKMetricOrBuilder> getMetricsOrBuilderList() {
            return this.metrics_;
        }

        public static Builder newBuilder(MetricBatch metricBatch) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(metricBatch);
        }

        public static MetricBatch parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MetricBatch parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MetricBatch parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMetrics(int i, SDKMetric sDKMetric) {
            sDKMetric.getClass();
            ensureMetricsIsMutable();
            this.metrics_.add(i, sDKMetric);
        }

        public static MetricBatch parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MetricBatch parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MetricBatch parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MetricBatch parseFrom(InputStream inputStream) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MetricBatch parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MetricBatch parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MetricBatch parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface MetricBatchOrBuilder extends MessageLiteOrBuilder {
        SDKMetric getMetrics(int i);

        int getMetricsCount();

        List<SDKMetric> getMetricsList();
    }

    public static final class SDKError extends GeneratedMessageLite<SDKError, Builder> implements SDKErrorOrBuilder {
        public static final int ADAPTERADFORMAT_FIELD_NUMBER = 26;
        public static final int ADLOADTYPE_FIELD_NUMBER = 25;
        public static final int ADSOURCE_FIELD_NUMBER = 16;
        public static final int ADSTATE_FIELD_NUMBER = 23;
        public static final int APPSTATE_FIELD_NUMBER = 17;
        public static final int AT_FIELD_NUMBER = 1;
        public static final int CONNECTIONTYPEDETAILANDROID_FIELD_NUMBER = 101;
        public static final int CONNECTIONTYPEDETAIL_FIELD_NUMBER = 10;
        public static final int CONNECTIONTYPE_FIELD_NUMBER = 9;
        public static final int CREATIVEID_FIELD_NUMBER = 12;
        private static final SDKError DEFAULT_INSTANCE;
        public static final int EVENTID_FIELD_NUMBER = 4;
        public static final int EXPERIMENTS_FIELD_NUMBER = 24;
        public static final int ISADOENABLED_FIELD_NUMBER = 20;
        public static final int ISADPODDING_FIELD_NUMBER = 22;
        public static final int ISHBPLACEMENT_FIELD_NUMBER = 14;
        public static final int ISLOWDATAMODEENABLED_FIELD_NUMBER = 201;
        public static final int ISPARTIALDOWNLOADENABLED_FIELD_NUMBER = 21;
        public static final int MAKE_FIELD_NUMBER = 5;
        public static final int MEDIATIONNAME_FIELD_NUMBER = 18;
        public static final int MESSAGE_FIELD_NUMBER = 3;
        public static final int MODEL_FIELD_NUMBER = 6;
        public static final int OSVERSION_FIELD_NUMBER = 8;
        public static final int OS_FIELD_NUMBER = 7;
        private static volatile Parser<SDKError> PARSER = null;
        public static final int PLACEMENTREFERENCEID_FIELD_NUMBER = 11;
        public static final int PLACEMENTTYPE_FIELD_NUMBER = 15;
        public static final int REASON_FIELD_NUMBER = 2;
        public static final int SESSIONID_FIELD_NUMBER = 13;
        public static final int VMVERSION_FIELD_NUMBER = 19;
        private long adLoadType_;
        private long appState_;
        private long at_;
        private boolean isAdPodding_;
        private boolean isAdoEnabled_;
        private long isHbPlacement_;
        private boolean isLowDataModeEnabled_;
        private boolean isPartialDownloadEnabled_;
        private int reason_;
        private String message_ = "";
        private String eventId_ = "";
        private String make_ = "";
        private String model_ = "";
        private String os_ = "";
        private String osVersion_ = "";
        private String connectionType_ = "";
        private String connectionTypeDetail_ = "";
        private String placementReferenceId_ = "";
        private String creativeId_ = "";
        private String sessionId_ = "";
        private String placementType_ = "";
        private String adSource_ = "";
        private String mediationName_ = "";
        private String vmVersion_ = "";
        private String adState_ = "";
        private String experiments_ = "";
        private String adapterAdFormat_ = "";
        private String connectionTypeDetailAndroid_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<SDKError, Builder> implements SDKErrorOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearAdLoadType() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearAdLoadType();
                return this;
            }

            public Builder clearAdSource() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearAdSource();
                return this;
            }

            public Builder clearAdState() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearAdState();
                return this;
            }

            public Builder clearAdapterAdFormat() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearAdapterAdFormat();
                return this;
            }

            public Builder clearAppState() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearAppState();
                return this;
            }

            public Builder clearAt() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearAt();
                return this;
            }

            public Builder clearConnectionType() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearConnectionType();
                return this;
            }

            public Builder clearConnectionTypeDetail() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearConnectionTypeDetail();
                return this;
            }

            public Builder clearConnectionTypeDetailAndroid() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearConnectionTypeDetailAndroid();
                return this;
            }

            public Builder clearCreativeId() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearCreativeId();
                return this;
            }

            public Builder clearEventId() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearEventId();
                return this;
            }

            public Builder clearExperiments() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearExperiments();
                return this;
            }

            public Builder clearIsAdPodding() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearIsAdPodding();
                return this;
            }

            public Builder clearIsAdoEnabled() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearIsAdoEnabled();
                return this;
            }

            public Builder clearIsHbPlacement() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearIsHbPlacement();
                return this;
            }

            public Builder clearIsLowDataModeEnabled() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearIsLowDataModeEnabled();
                return this;
            }

            public Builder clearIsPartialDownloadEnabled() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearIsPartialDownloadEnabled();
                return this;
            }

            public Builder clearMake() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearMake();
                return this;
            }

            public Builder clearMediationName() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearMediationName();
                return this;
            }

            public Builder clearMessage() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearMessage();
                return this;
            }

            public Builder clearModel() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearModel();
                return this;
            }

            public Builder clearOs() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearOs();
                return this;
            }

            public Builder clearOsVersion() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearOsVersion();
                return this;
            }

            public Builder clearPlacementReferenceId() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearPlacementReferenceId();
                return this;
            }

            public Builder clearPlacementType() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearPlacementType();
                return this;
            }

            public Builder clearReason() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearReason();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearSessionId();
                return this;
            }

            public Builder clearVmVersion() {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).clearVmVersion();
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getAdLoadType() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getAdLoadType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getAdSource() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getAdSource();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getAdSourceBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getAdSourceBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getAdState() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getAdState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getAdStateBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getAdStateBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getAdapterAdFormat() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getAdapterAdFormat();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getAdapterAdFormatBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getAdapterAdFormatBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getAppState() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getAppState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getAt() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getAt();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getConnectionType() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getConnectionType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getConnectionTypeBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getConnectionTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getConnectionTypeDetail() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getConnectionTypeDetail();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getConnectionTypeDetailAndroid() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getConnectionTypeDetailAndroid();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getConnectionTypeDetailAndroidBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getConnectionTypeDetailAndroidBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getConnectionTypeDetailBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getConnectionTypeDetailBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getCreativeId() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getCreativeId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getCreativeIdBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getCreativeIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getEventId() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getEventId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getEventIdBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getEventIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getExperiments() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getExperiments();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getExperimentsBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getExperimentsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsAdPodding() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getIsAdPodding();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsAdoEnabled() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getIsAdoEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getIsHbPlacement() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getIsHbPlacement();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsLowDataModeEnabled() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getIsLowDataModeEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsPartialDownloadEnabled() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getIsPartialDownloadEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getMake() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getMake();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getMakeBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getMakeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getMediationName() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getMediationName();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getMediationNameBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getMediationNameBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getMessage() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getMessage();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getMessageBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getMessageBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getModel() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getModel();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getModelBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getModelBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getOs() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getOs();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getOsBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getOsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getOsVersion() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getOsVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getOsVersionBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getOsVersionBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getPlacementReferenceId() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getPlacementReferenceId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getPlacementReferenceIdBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getPlacementReferenceIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getPlacementType() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getPlacementType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getPlacementTypeBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getPlacementTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public Reason getReason() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getReason();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public int getReasonValue() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getReasonValue();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getSessionId() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getSessionId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getSessionIdBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getSessionIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getVmVersion() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getVmVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getVmVersionBytes() {
                return ((SDKError) ((GeneratedMessageLite.Builder) this).instance).getVmVersionBytes();
            }

            public Builder setAdLoadType(long j) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setAdLoadType(j);
                return this;
            }

            public Builder setAdSource(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setAdSource(str);
                return this;
            }

            public Builder setAdSourceBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setAdSourceBytes(byteString);
                return this;
            }

            public Builder setAdState(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setAdState(str);
                return this;
            }

            public Builder setAdStateBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setAdStateBytes(byteString);
                return this;
            }

            public Builder setAdapterAdFormat(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setAdapterAdFormat(str);
                return this;
            }

            public Builder setAdapterAdFormatBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setAdapterAdFormatBytes(byteString);
                return this;
            }

            public Builder setAppState(long j) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setAppState(j);
                return this;
            }

            public Builder setAt(long j) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setAt(j);
                return this;
            }

            public Builder setConnectionType(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setConnectionType(str);
                return this;
            }

            public Builder setConnectionTypeBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setConnectionTypeBytes(byteString);
                return this;
            }

            public Builder setConnectionTypeDetail(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setConnectionTypeDetail(str);
                return this;
            }

            public Builder setConnectionTypeDetailAndroid(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setConnectionTypeDetailAndroid(str);
                return this;
            }

            public Builder setConnectionTypeDetailAndroidBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setConnectionTypeDetailAndroidBytes(byteString);
                return this;
            }

            public Builder setConnectionTypeDetailBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setConnectionTypeDetailBytes(byteString);
                return this;
            }

            public Builder setCreativeId(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setCreativeId(str);
                return this;
            }

            public Builder setCreativeIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setCreativeIdBytes(byteString);
                return this;
            }

            public Builder setEventId(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setEventId(str);
                return this;
            }

            public Builder setEventIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setEventIdBytes(byteString);
                return this;
            }

            public Builder setExperiments(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setExperiments(str);
                return this;
            }

            public Builder setExperimentsBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setExperimentsBytes(byteString);
                return this;
            }

            public Builder setIsAdPodding(boolean z) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setIsAdPodding(z);
                return this;
            }

            public Builder setIsAdoEnabled(boolean z) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setIsAdoEnabled(z);
                return this;
            }

            public Builder setIsHbPlacement(long j) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setIsHbPlacement(j);
                return this;
            }

            public Builder setIsLowDataModeEnabled(boolean z) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setIsLowDataModeEnabled(z);
                return this;
            }

            public Builder setIsPartialDownloadEnabled(boolean z) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setIsPartialDownloadEnabled(z);
                return this;
            }

            public Builder setMake(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setMake(str);
                return this;
            }

            public Builder setMakeBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setMakeBytes(byteString);
                return this;
            }

            public Builder setMediationName(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setMediationName(str);
                return this;
            }

            public Builder setMediationNameBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setMediationNameBytes(byteString);
                return this;
            }

            public Builder setMessage(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setMessage(str);
                return this;
            }

            public Builder setMessageBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setMessageBytes(byteString);
                return this;
            }

            public Builder setModel(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setModel(str);
                return this;
            }

            public Builder setModelBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setModelBytes(byteString);
                return this;
            }

            public Builder setOs(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setOs(str);
                return this;
            }

            public Builder setOsBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setOsBytes(byteString);
                return this;
            }

            public Builder setOsVersion(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setOsVersion(str);
                return this;
            }

            public Builder setOsVersionBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setOsVersionBytes(byteString);
                return this;
            }

            public Builder setPlacementReferenceId(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setPlacementReferenceId(str);
                return this;
            }

            public Builder setPlacementReferenceIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setPlacementReferenceIdBytes(byteString);
                return this;
            }

            public Builder setPlacementType(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setPlacementType(str);
                return this;
            }

            public Builder setPlacementTypeBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setPlacementTypeBytes(byteString);
                return this;
            }

            public Builder setReason(Reason reason) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setReason(reason);
                return this;
            }

            public Builder setReasonValue(int i) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setReasonValue(i);
                return this;
            }

            public Builder setSessionId(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setSessionId(str);
                return this;
            }

            public Builder setSessionIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setSessionIdBytes(byteString);
                return this;
            }

            public Builder setVmVersion(String str) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setVmVersion(str);
                return this;
            }

            public Builder setVmVersionBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKError) ((GeneratedMessageLite.Builder) this).instance).setVmVersionBytes(byteString);
                return this;
            }

            private Builder() {
                super(SDKError.DEFAULT_INSTANCE);
            }
        }

        public enum Reason implements Internal.EnumLite {
            UNKNOWN_ERROR(0),
            INVALID_APP_ID(2),
            CURRENTLY_INITIALIZING(3),
            ALREADY_INITIALIZED(4),
            SDK_NOT_INITIALIZED(6),
            USER_AGENT_ERROR(7),
            API_REQUEST_ERROR(101),
            API_RESPONSE_DATA_ERROR(102),
            API_RESPONSE_DECODE_ERROR(103),
            API_FAILED_STATUS_CODE(104),
            INVALID_TEMPLATE_URL(105),
            INVALID_REQUEST_BUILDER_ERROR(106),
            TEMPLATE_UNZIP_ERROR(109),
            INVALID_CTA_URL(110),
            INVALID_ASSET_URL(111),
            ASSET_REQUEST_ERROR(112),
            ASSET_RESPONSE_DATA_ERROR(113),
            ASSET_WRITE_ERROR(114),
            INVALID_INDEX_URL(115),
            GZIP_ENCODE_ERROR(116),
            ASSET_FAILED_STATUS_CODE(117),
            PROTOBUF_SERIALIZATION_ERROR(118),
            JSON_ENCODE_ERROR(119),
            TPAT_ERROR(121),
            INVALID_ADS_ENDPOINT(122),
            INVALID_RI_ENDPOINT(123),
            INVALID_LOG_ERROR_ENDPOINT(124),
            INVALID_METRICS_ENDPOINT(125),
            ASSET_FAILED_INSUFFICIENT_SPACE(126),
            ASSET_FAILED_MAX_SPACE_EXCEEDED(ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE),
            INVALID_TPAT_KEY(INVALID_TPAT_KEY_VALUE),
            EMPTY_TPAT_ERROR(EMPTY_TPAT_ERROR_VALUE),
            MRAID_DOWNLOAD_JS_ERROR(MRAID_DOWNLOAD_JS_ERROR_VALUE),
            MRAID_JS_WRITE_FAILED(MRAID_JS_WRITE_FAILED_VALUE),
            OMSDK_DOWNLOAD_JS_ERROR(OMSDK_DOWNLOAD_JS_ERROR_VALUE),
            OMSDK_JS_WRITE_FAILED(OMSDK_JS_WRITE_FAILED_VALUE),
            STORE_REGION_CODE_ERROR(STORE_REGION_CODE_ERROR_VALUE),
            INVALID_CONFIG_RESPONSE(INVALID_CONFIG_RESPONSE_VALUE),
            PRIVACY_URL_ERROR(PRIVACY_URL_ERROR_VALUE),
            TPAT_RETRY_FAILED(TPAT_RETRY_FAILED_VALUE),
            CONFIG_REFRESH_FAILED(CONFIG_REFRESH_FAILED_VALUE),
            INVALID_EVENT_ID_ERROR(200),
            INVALID_PLACEMENT_ID(201),
            AD_CONSUMED(AD_CONSUMED_VALUE),
            AD_IS_LOADING(AD_IS_LOADING_VALUE),
            AD_ALREADY_LOADED(AD_ALREADY_LOADED_VALUE),
            AD_IS_PLAYING(AD_IS_PLAYING_VALUE),
            AD_ALREADY_FAILED(AD_ALREADY_FAILED_VALUE),
            PLACEMENT_AD_TYPE_MISMATCH(PLACEMENT_AD_TYPE_MISMATCH_VALUE),
            INVALID_BID_PAYLOAD(INVALID_BID_PAYLOAD_VALUE),
            INVALID_JSON_BID_PAYLOAD(INVALID_JSON_BID_PAYLOAD_VALUE),
            AD_NOT_LOADED(AD_NOT_LOADED_VALUE),
            PLACEMENT_SLEEP(PLACEMENT_SLEEP_VALUE),
            INVALID_ADUNIT_BID_PAYLOAD(INVALID_ADUNIT_BID_PAYLOAD_VALUE),
            INVALID_GZIP_BID_PAYLOAD(INVALID_GZIP_BID_PAYLOAD_VALUE),
            AD_RESPONSE_EMPTY(AD_RESPONSE_EMPTY_VALUE),
            AD_RESPONSE_INVALID_TEMPLATE_TYPE(AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE),
            AD_RESPONSE_TIMED_OUT(AD_RESPONSE_TIMED_OUT_VALUE),
            MRAID_JS_DOES_NOT_EXIST(MRAID_JS_DOES_NOT_EXIST_VALUE),
            MRAID_JS_COPY_FAILED(MRAID_JS_COPY_FAILED_VALUE),
            AD_RESPONSE_RETRY_AFTER(AD_RESPONSE_RETRY_AFTER_VALUE),
            AD_LOAD_FAIL_RETRY_AFTER(AD_LOAD_FAIL_RETRY_AFTER_VALUE),
            INVALID_WATERFALL_PLACEMENT_ID(INVALID_WATERFALL_PLACEMENT_ID_VALUE),
            STALE_CACHED_RESPONSE(STALE_CACHED_RESPONSE_VALUE),
            AD_LOAD_FAIL_EMPTY_BID_PAYLOAD(AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE),
            AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH(AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE),
            PRIVACY_ICON_FALLBACK_ERROR(PRIVACY_ICON_FALLBACK_ERROR_VALUE),
            INVALID_CSB_DATA(INVALID_CSB_DATA_VALUE),
            MRAID_ERROR(MRAID_ERROR_VALUE),
            INVALID_IFA_STATUS(INVALID_IFA_STATUS_VALUE),
            AD_EXPIRED(AD_EXPIRED_VALUE),
            MRAID_BRIDGE_ERROR(MRAID_BRIDGE_ERROR_VALUE),
            AD_EXPIRED_ON_PLAY(AD_EXPIRED_ON_PLAY_VALUE),
            AD_WIN_NOTIFICATION_ERROR(AD_WIN_NOTIFICATION_ERROR_VALUE),
            ASSET_FAILED_TO_DELETE(ASSET_FAILED_TO_DELETE_VALUE),
            AD_HTML_FAILED_TO_LOAD(AD_HTML_FAILED_TO_LOAD_VALUE),
            MRAID_JS_CALL_EMPTY(MRAID_JS_CALL_EMPTY_VALUE),
            DEEPLINK_OPEN_FAILED(DEEPLINK_OPEN_FAILED_VALUE),
            EVALUATE_JAVASCRIPT_FAILED(EVALUATE_JAVASCRIPT_FAILED_VALUE),
            LINK_COMMAND_OPEN_FAILED(LINK_COMMAND_OPEN_FAILED_VALUE),
            JSON_PARAMS_ENCODE_ERROR(JSON_PARAMS_ENCODE_ERROR_VALUE),
            GENERATE_JSON_DATA_ERROR(GENERATE_JSON_DATA_ERROR_VALUE),
            AD_CLOSED_TEMPLATE_ERROR(AD_CLOSED_TEMPLATE_ERROR_VALUE),
            AD_CLOSED_MISSING_HEARTBEAT(AD_CLOSED_MISSING_HEARTBEAT_VALUE),
            SILENT_MODE_MONITOR_ERROR(SILENT_MODE_MONITOR_ERROR_VALUE),
            WEBVIEW_ERROR(WEBVIEW_ERROR_VALUE),
            BLACK_SCREEN_DETECTION_ERROR(BLACK_SCREEN_DETECTION_ERROR_VALUE),
            CONCURRENT_PLAYBACK_UNSUPPORTED(400),
            BANNER_VIEW_INVALID_SIZE(500),
            NATIVE_ASSET_ERROR(NATIVE_ASSET_ERROR_VALUE),
            NATIVE_VIDEO_PLAYBACK_ERROR(NATIVE_VIDEO_PLAYBACK_ERROR_VALUE),
            WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE(2000),
            WEB_VIEW_FAILED_NAVIGATION(2001),
            STORE_KIT_LOAD_ERROR(2002),
            OMSDK_COPY_ERROR(2003),
            STORE_OVERLAY_LOAD_ERROR(2004),
            REACHABILITY_INITIALIZATION_FAILED(2005),
            UNKNOWN_RADIO_ACCESS_TECHNOLOGY(2006),
            STORE_KIT_PRESENTATION_ERROR(2007),
            STORE_OVERLAY_PRESENTATION_ERROR(2008),
            INVALID_PLAY_PARAMETER(2009),
            STORE_OVERLAY_DISMISSAL_ERROR(2010),
            PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION(2011),
            APP_IMPRESSION_CREATION_FAILED(2012),
            HANDLE_TAP_FAILED(2013),
            OUT_OF_MEMORY(3001),
            INLINE_INSTALL_ERROR(3002),
            VUNGLE_OIT_CREATION_ERROR(VUNGLE_OIT_CREATION_ERROR_VALUE),
            MEDIATION_ERROR(5000),
            AD_NO_FILL(10001),
            AD_LOAD_TOO_FREQUENTLY(AD_LOAD_TOO_FREQUENTLY_VALUE),
            AD_SERVER_ERROR(AD_SERVER_ERROR_VALUE),
            AD_PUBLISHER_MISMATCH(AD_PUBLISHER_MISMATCH_VALUE),
            AD_INTERNAL_INTEGRATION_ERROR(AD_INTERNAL_INTEGRATION_ERROR_VALUE),
            CONFIG_NOT_FOUND_ERROR(CONFIG_NOT_FOUND_ERROR_VALUE),
            UNRECOGNIZED(-1);

            public static final int AD_ALREADY_FAILED_VALUE = 206;
            public static final int AD_ALREADY_LOADED_VALUE = 204;

            @Deprecated
            public static final int AD_CLOSED_MISSING_HEARTBEAT_VALUE = 318;
            public static final int AD_CLOSED_TEMPLATE_ERROR_VALUE = 317;
            public static final int AD_CONSUMED_VALUE = 202;
            public static final int AD_EXPIRED_ON_PLAY_VALUE = 307;
            public static final int AD_EXPIRED_VALUE = 304;
            public static final int AD_HTML_FAILED_TO_LOAD_VALUE = 310;
            public static final int AD_INTERNAL_INTEGRATION_ERROR_VALUE = 30002;
            public static final int AD_IS_LOADING_VALUE = 203;
            public static final int AD_IS_PLAYING_VALUE = 205;
            public static final int AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE = 224;
            public static final int AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE = 225;
            public static final int AD_LOAD_FAIL_RETRY_AFTER_VALUE = 221;
            public static final int AD_LOAD_TOO_FREQUENTLY_VALUE = 10002;
            public static final int AD_NOT_LOADED_VALUE = 210;
            public static final int AD_NO_FILL_VALUE = 10001;
            public static final int AD_PUBLISHER_MISMATCH_VALUE = 30001;
            public static final int AD_RESPONSE_EMPTY_VALUE = 215;
            public static final int AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE = 216;
            public static final int AD_RESPONSE_RETRY_AFTER_VALUE = 220;
            public static final int AD_RESPONSE_TIMED_OUT_VALUE = 217;
            public static final int AD_SERVER_ERROR_VALUE = 20001;

            @Deprecated
            public static final int AD_WIN_NOTIFICATION_ERROR_VALUE = 308;

            @Deprecated
            public static final int ALREADY_INITIALIZED_VALUE = 4;
            public static final int API_FAILED_STATUS_CODE_VALUE = 104;
            public static final int API_REQUEST_ERROR_VALUE = 101;
            public static final int API_RESPONSE_DATA_ERROR_VALUE = 102;
            public static final int API_RESPONSE_DECODE_ERROR_VALUE = 103;
            public static final int APP_IMPRESSION_CREATION_FAILED_VALUE = 2012;
            public static final int ASSET_FAILED_INSUFFICIENT_SPACE_VALUE = 126;

            @Deprecated
            public static final int ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE = 127;

            @Deprecated
            public static final int ASSET_FAILED_STATUS_CODE_VALUE = 117;
            public static final int ASSET_FAILED_TO_DELETE_VALUE = 309;
            public static final int ASSET_REQUEST_ERROR_VALUE = 112;

            @Deprecated
            public static final int ASSET_RESPONSE_DATA_ERROR_VALUE = 113;
            public static final int ASSET_WRITE_ERROR_VALUE = 114;
            public static final int BANNER_VIEW_INVALID_SIZE_VALUE = 500;
            public static final int BLACK_SCREEN_DETECTION_ERROR_VALUE = 321;
            public static final int CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE = 400;
            public static final int CONFIG_NOT_FOUND_ERROR_VALUE = 30003;
            public static final int CONFIG_REFRESH_FAILED_VALUE = 138;

            @Deprecated
            public static final int CURRENTLY_INITIALIZING_VALUE = 3;
            public static final int DEEPLINK_OPEN_FAILED_VALUE = 312;
            public static final int EMPTY_TPAT_ERROR_VALUE = 129;
            public static final int EVALUATE_JAVASCRIPT_FAILED_VALUE = 313;
            public static final int GENERATE_JSON_DATA_ERROR_VALUE = 316;
            public static final int GZIP_ENCODE_ERROR_VALUE = 116;
            public static final int HANDLE_TAP_FAILED_VALUE = 2013;
            public static final int INLINE_INSTALL_ERROR_VALUE = 3002;
            public static final int INVALID_ADS_ENDPOINT_VALUE = 122;
            public static final int INVALID_ADUNIT_BID_PAYLOAD_VALUE = 213;
            public static final int INVALID_APP_ID_VALUE = 2;
            public static final int INVALID_ASSET_URL_VALUE = 111;
            public static final int INVALID_BID_PAYLOAD_VALUE = 208;
            public static final int INVALID_CONFIG_RESPONSE_VALUE = 135;
            public static final int INVALID_CSB_DATA_VALUE = 227;
            public static final int INVALID_CTA_URL_VALUE = 110;
            public static final int INVALID_EVENT_ID_ERROR_VALUE = 200;
            public static final int INVALID_GZIP_BID_PAYLOAD_VALUE = 214;
            public static final int INVALID_IFA_STATUS_VALUE = 302;
            public static final int INVALID_INDEX_URL_VALUE = 115;
            public static final int INVALID_JSON_BID_PAYLOAD_VALUE = 209;
            public static final int INVALID_LOG_ERROR_ENDPOINT_VALUE = 124;
            public static final int INVALID_METRICS_ENDPOINT_VALUE = 125;
            public static final int INVALID_PLACEMENT_ID_VALUE = 201;
            public static final int INVALID_PLAY_PARAMETER_VALUE = 2009;
            public static final int INVALID_REQUEST_BUILDER_ERROR_VALUE = 106;
            public static final int INVALID_RI_ENDPOINT_VALUE = 123;
            public static final int INVALID_TEMPLATE_URL_VALUE = 105;
            public static final int INVALID_TPAT_KEY_VALUE = 128;

            @Deprecated
            public static final int INVALID_WATERFALL_PLACEMENT_ID_VALUE = 222;
            public static final int JSON_ENCODE_ERROR_VALUE = 119;
            public static final int JSON_PARAMS_ENCODE_ERROR_VALUE = 315;
            public static final int LINK_COMMAND_OPEN_FAILED_VALUE = 314;
            public static final int MEDIATION_ERROR_VALUE = 5000;
            public static final int MRAID_BRIDGE_ERROR_VALUE = 305;
            public static final int MRAID_DOWNLOAD_JS_ERROR_VALUE = 130;
            public static final int MRAID_ERROR_VALUE = 301;
            public static final int MRAID_JS_CALL_EMPTY_VALUE = 311;
            public static final int MRAID_JS_COPY_FAILED_VALUE = 219;
            public static final int MRAID_JS_DOES_NOT_EXIST_VALUE = 218;
            public static final int MRAID_JS_WRITE_FAILED_VALUE = 131;
            public static final int NATIVE_ASSET_ERROR_VALUE = 600;
            public static final int NATIVE_VIDEO_PLAYBACK_ERROR_VALUE = 601;
            public static final int OMSDK_COPY_ERROR_VALUE = 2003;
            public static final int OMSDK_DOWNLOAD_JS_ERROR_VALUE = 132;
            public static final int OMSDK_JS_WRITE_FAILED_VALUE = 133;
            public static final int OUT_OF_MEMORY_VALUE = 3001;
            public static final int PLACEMENT_AD_TYPE_MISMATCH_VALUE = 207;
            public static final int PLACEMENT_SLEEP_VALUE = 212;
            public static final int PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION_VALUE = 2011;
            public static final int PRIVACY_ICON_FALLBACK_ERROR_VALUE = 226;
            public static final int PRIVACY_URL_ERROR_VALUE = 136;
            public static final int PROTOBUF_SERIALIZATION_ERROR_VALUE = 118;
            public static final int REACHABILITY_INITIALIZATION_FAILED_VALUE = 2005;
            public static final int SDK_NOT_INITIALIZED_VALUE = 6;
            public static final int SILENT_MODE_MONITOR_ERROR_VALUE = 319;
            public static final int STALE_CACHED_RESPONSE_VALUE = 223;
            public static final int STORE_KIT_LOAD_ERROR_VALUE = 2002;
            public static final int STORE_KIT_PRESENTATION_ERROR_VALUE = 2007;
            public static final int STORE_OVERLAY_DISMISSAL_ERROR_VALUE = 2010;
            public static final int STORE_OVERLAY_LOAD_ERROR_VALUE = 2004;
            public static final int STORE_OVERLAY_PRESENTATION_ERROR_VALUE = 2008;
            public static final int STORE_REGION_CODE_ERROR_VALUE = 134;
            public static final int TEMPLATE_UNZIP_ERROR_VALUE = 109;
            public static final int TPAT_ERROR_VALUE = 121;
            public static final int TPAT_RETRY_FAILED_VALUE = 137;
            public static final int UNKNOWN_ERROR_VALUE = 0;
            public static final int UNKNOWN_RADIO_ACCESS_TECHNOLOGY_VALUE = 2006;
            public static final int USER_AGENT_ERROR_VALUE = 7;
            public static final int VUNGLE_OIT_CREATION_ERROR_VALUE = 4000;
            public static final int WEBVIEW_ERROR_VALUE = 320;
            public static final int WEB_VIEW_FAILED_NAVIGATION_VALUE = 2001;
            public static final int WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE_VALUE = 2000;
            private static final Internal.EnumLiteMap<Reason> internalValueMap = new Internal.EnumLiteMap<Reason>() { // from class: com.vungle.ads.internal.protos.Sdk.SDKError.Reason.1
                public Reason findValueByNumber(int i) {
                    return Reason.forNumber(i);
                }
            };
            private final int value;

            public static final class ReasonVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new ReasonVerifier();

                private ReasonVerifier() {
                }

                public boolean isInRange(int i) {
                    return Reason.forNumber(i) != null;
                }
            }

            Reason(int i) {
                this.value = i;
            }

            public static Reason forNumber(int i) {
                if (i != 0) {
                    if (i == 2) {
                        return INVALID_APP_ID;
                    }
                    if (i == 3) {
                        return CURRENTLY_INITIALIZING;
                    }
                    if (i == 4) {
                        return ALREADY_INITIALIZED;
                    }
                    if (i == 6) {
                        return SDK_NOT_INITIALIZED;
                    }
                    if (i == 7) {
                        return USER_AGENT_ERROR;
                    }
                    if (i == 301) {
                        return MRAID_ERROR;
                    }
                    if (i == 302) {
                        return INVALID_IFA_STATUS;
                    }
                    if (i == 304) {
                        return AD_EXPIRED;
                    }
                    if (i == 305) {
                        return MRAID_BRIDGE_ERROR;
                    }
                    switch (i) {
                        case 0:
                            break;
                        case 121:
                            return TPAT_ERROR;
                        case 122:
                            return INVALID_ADS_ENDPOINT;
                        case 123:
                            return INVALID_RI_ENDPOINT;
                        case 124:
                            return INVALID_LOG_ERROR_ENDPOINT;
                        case 125:
                            return INVALID_METRICS_ENDPOINT;
                        case 126:
                            return ASSET_FAILED_INSUFFICIENT_SPACE;
                        case ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE:
                            return ASSET_FAILED_MAX_SPACE_EXCEEDED;
                        case INVALID_TPAT_KEY_VALUE:
                            return INVALID_TPAT_KEY;
                        case EMPTY_TPAT_ERROR_VALUE:
                            return EMPTY_TPAT_ERROR;
                        case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                            return MRAID_DOWNLOAD_JS_ERROR;
                        case MRAID_JS_WRITE_FAILED_VALUE:
                            return MRAID_JS_WRITE_FAILED;
                        case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                            return OMSDK_DOWNLOAD_JS_ERROR;
                        case OMSDK_JS_WRITE_FAILED_VALUE:
                            return OMSDK_JS_WRITE_FAILED;
                        case STORE_REGION_CODE_ERROR_VALUE:
                            return STORE_REGION_CODE_ERROR;
                        case INVALID_CONFIG_RESPONSE_VALUE:
                            return INVALID_CONFIG_RESPONSE;
                        case PRIVACY_URL_ERROR_VALUE:
                            return PRIVACY_URL_ERROR;
                        case TPAT_RETRY_FAILED_VALUE:
                            return TPAT_RETRY_FAILED;
                        case CONFIG_REFRESH_FAILED_VALUE:
                            return CONFIG_REFRESH_FAILED;
                        case 400:
                            return CONCURRENT_PLAYBACK_UNSUPPORTED;
                        case 500:
                            return BANNER_VIEW_INVALID_SIZE;
                        case NATIVE_ASSET_ERROR_VALUE:
                            return NATIVE_ASSET_ERROR;
                        case NATIVE_VIDEO_PLAYBACK_ERROR_VALUE:
                            return NATIVE_VIDEO_PLAYBACK_ERROR;
                        case 2000:
                            return WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE;
                        case 2001:
                            return WEB_VIEW_FAILED_NAVIGATION;
                        case 2002:
                            return STORE_KIT_LOAD_ERROR;
                        case 2003:
                            return OMSDK_COPY_ERROR;
                        case 2004:
                            return STORE_OVERLAY_LOAD_ERROR;
                        case 2005:
                            return REACHABILITY_INITIALIZATION_FAILED;
                        case 2006:
                            return UNKNOWN_RADIO_ACCESS_TECHNOLOGY;
                        case 2007:
                            return STORE_KIT_PRESENTATION_ERROR;
                        case 2008:
                            return STORE_OVERLAY_PRESENTATION_ERROR;
                        case 2009:
                            return INVALID_PLAY_PARAMETER;
                        case 2010:
                            return STORE_OVERLAY_DISMISSAL_ERROR;
                        case 2011:
                            return PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION;
                        case 2012:
                            return APP_IMPRESSION_CREATION_FAILED;
                        case 2013:
                            return HANDLE_TAP_FAILED;
                        case 3001:
                            return OUT_OF_MEMORY;
                        case 3002:
                            return INLINE_INSTALL_ERROR;
                        case VUNGLE_OIT_CREATION_ERROR_VALUE:
                            return VUNGLE_OIT_CREATION_ERROR;
                        case 5000:
                            return MEDIATION_ERROR;
                        case 10001:
                            return AD_NO_FILL;
                        case AD_LOAD_TOO_FREQUENTLY_VALUE:
                            return AD_LOAD_TOO_FREQUENTLY;
                        case AD_SERVER_ERROR_VALUE:
                            return AD_SERVER_ERROR;
                        case AD_PUBLISHER_MISMATCH_VALUE:
                            return AD_PUBLISHER_MISMATCH;
                        case AD_INTERNAL_INTEGRATION_ERROR_VALUE:
                            return AD_INTERNAL_INTEGRATION_ERROR;
                        case CONFIG_NOT_FOUND_ERROR_VALUE:
                            return CONFIG_NOT_FOUND_ERROR;
                        default:
                            switch (i) {
                                case 101:
                                    return API_REQUEST_ERROR;
                                case 102:
                                    return API_RESPONSE_DATA_ERROR;
                                case 103:
                                    return API_RESPONSE_DECODE_ERROR;
                                case 104:
                                    return API_FAILED_STATUS_CODE;
                                case 105:
                                    return INVALID_TEMPLATE_URL;
                                case 106:
                                    return INVALID_REQUEST_BUILDER_ERROR;
                                default:
                                    switch (i) {
                                        case 109:
                                            return TEMPLATE_UNZIP_ERROR;
                                        case 110:
                                            return INVALID_CTA_URL;
                                        case 111:
                                            return INVALID_ASSET_URL;
                                        case 112:
                                            return ASSET_REQUEST_ERROR;
                                        case 113:
                                            return ASSET_RESPONSE_DATA_ERROR;
                                        case 114:
                                            return ASSET_WRITE_ERROR;
                                        case 115:
                                            return INVALID_INDEX_URL;
                                        case 116:
                                            return GZIP_ENCODE_ERROR;
                                        case 117:
                                            return ASSET_FAILED_STATUS_CODE;
                                        case 118:
                                            return PROTOBUF_SERIALIZATION_ERROR;
                                        case 119:
                                            return JSON_ENCODE_ERROR;
                                        default:
                                            switch (i) {
                                                case 200:
                                                    return INVALID_EVENT_ID_ERROR;
                                                case 201:
                                                    return INVALID_PLACEMENT_ID;
                                                case AD_CONSUMED_VALUE:
                                                    return AD_CONSUMED;
                                                case AD_IS_LOADING_VALUE:
                                                    return AD_IS_LOADING;
                                                case AD_ALREADY_LOADED_VALUE:
                                                    return AD_ALREADY_LOADED;
                                                case AD_IS_PLAYING_VALUE:
                                                    return AD_IS_PLAYING;
                                                case AD_ALREADY_FAILED_VALUE:
                                                    return AD_ALREADY_FAILED;
                                                case PLACEMENT_AD_TYPE_MISMATCH_VALUE:
                                                    return PLACEMENT_AD_TYPE_MISMATCH;
                                                case INVALID_BID_PAYLOAD_VALUE:
                                                    return INVALID_BID_PAYLOAD;
                                                case INVALID_JSON_BID_PAYLOAD_VALUE:
                                                    return INVALID_JSON_BID_PAYLOAD;
                                                case AD_NOT_LOADED_VALUE:
                                                    return AD_NOT_LOADED;
                                                default:
                                                    switch (i) {
                                                        case PLACEMENT_SLEEP_VALUE:
                                                            return PLACEMENT_SLEEP;
                                                        case INVALID_ADUNIT_BID_PAYLOAD_VALUE:
                                                            return INVALID_ADUNIT_BID_PAYLOAD;
                                                        case INVALID_GZIP_BID_PAYLOAD_VALUE:
                                                            return INVALID_GZIP_BID_PAYLOAD;
                                                        case AD_RESPONSE_EMPTY_VALUE:
                                                            return AD_RESPONSE_EMPTY;
                                                        case AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE:
                                                            return AD_RESPONSE_INVALID_TEMPLATE_TYPE;
                                                        case AD_RESPONSE_TIMED_OUT_VALUE:
                                                            return AD_RESPONSE_TIMED_OUT;
                                                        case MRAID_JS_DOES_NOT_EXIST_VALUE:
                                                            return MRAID_JS_DOES_NOT_EXIST;
                                                        case MRAID_JS_COPY_FAILED_VALUE:
                                                            return MRAID_JS_COPY_FAILED;
                                                        case AD_RESPONSE_RETRY_AFTER_VALUE:
                                                            return AD_RESPONSE_RETRY_AFTER;
                                                        case AD_LOAD_FAIL_RETRY_AFTER_VALUE:
                                                            return AD_LOAD_FAIL_RETRY_AFTER;
                                                        case INVALID_WATERFALL_PLACEMENT_ID_VALUE:
                                                            return INVALID_WATERFALL_PLACEMENT_ID;
                                                        case STALE_CACHED_RESPONSE_VALUE:
                                                            return STALE_CACHED_RESPONSE;
                                                        case AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE:
                                                            return AD_LOAD_FAIL_EMPTY_BID_PAYLOAD;
                                                        case AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE:
                                                            return AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH;
                                                        case PRIVACY_ICON_FALLBACK_ERROR_VALUE:
                                                            return PRIVACY_ICON_FALLBACK_ERROR;
                                                        case INVALID_CSB_DATA_VALUE:
                                                            return INVALID_CSB_DATA;
                                                        default:
                                                            switch (i) {
                                                                case AD_EXPIRED_ON_PLAY_VALUE:
                                                                    return AD_EXPIRED_ON_PLAY;
                                                                case AD_WIN_NOTIFICATION_ERROR_VALUE:
                                                                    return AD_WIN_NOTIFICATION_ERROR;
                                                                case ASSET_FAILED_TO_DELETE_VALUE:
                                                                    return ASSET_FAILED_TO_DELETE;
                                                                case AD_HTML_FAILED_TO_LOAD_VALUE:
                                                                    return AD_HTML_FAILED_TO_LOAD;
                                                                case MRAID_JS_CALL_EMPTY_VALUE:
                                                                    return MRAID_JS_CALL_EMPTY;
                                                                case DEEPLINK_OPEN_FAILED_VALUE:
                                                                    return DEEPLINK_OPEN_FAILED;
                                                                case EVALUATE_JAVASCRIPT_FAILED_VALUE:
                                                                    return EVALUATE_JAVASCRIPT_FAILED;
                                                                case LINK_COMMAND_OPEN_FAILED_VALUE:
                                                                    return LINK_COMMAND_OPEN_FAILED;
                                                                case JSON_PARAMS_ENCODE_ERROR_VALUE:
                                                                    return JSON_PARAMS_ENCODE_ERROR;
                                                                case GENERATE_JSON_DATA_ERROR_VALUE:
                                                                    return GENERATE_JSON_DATA_ERROR;
                                                                case AD_CLOSED_TEMPLATE_ERROR_VALUE:
                                                                    return AD_CLOSED_TEMPLATE_ERROR;
                                                                case AD_CLOSED_MISSING_HEARTBEAT_VALUE:
                                                                    return AD_CLOSED_MISSING_HEARTBEAT;
                                                                case SILENT_MODE_MONITOR_ERROR_VALUE:
                                                                    return SILENT_MODE_MONITOR_ERROR;
                                                                case WEBVIEW_ERROR_VALUE:
                                                                    return WEBVIEW_ERROR;
                                                                case BLACK_SCREEN_DETECTION_ERROR_VALUE:
                                                                    return BLACK_SCREEN_DETECTION_ERROR;
                                                                default:
                                                                    return null;
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
                }
                return UNKNOWN_ERROR;
            }

            public static Internal.EnumLiteMap<Reason> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return ReasonVerifier.INSTANCE;
            }

            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static Reason valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            SDKError sDKError = new SDKError();
            DEFAULT_INSTANCE = sDKError;
            GeneratedMessageLite.registerDefaultInstance(SDKError.class, sDKError);
        }

        private SDKError() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdLoadType() {
            this.adLoadType_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdSource() {
            this.adSource_ = getDefaultInstance().getAdSource();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdState() {
            this.adState_ = getDefaultInstance().getAdState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdapterAdFormat() {
            this.adapterAdFormat_ = getDefaultInstance().getAdapterAdFormat();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppState() {
            this.appState_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAt() {
            this.at_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectionType() {
            this.connectionType_ = getDefaultInstance().getConnectionType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectionTypeDetail() {
            this.connectionTypeDetail_ = getDefaultInstance().getConnectionTypeDetail();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectionTypeDetailAndroid() {
            this.connectionTypeDetailAndroid_ = getDefaultInstance().getConnectionTypeDetailAndroid();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCreativeId() {
            this.creativeId_ = getDefaultInstance().getCreativeId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventId() {
            this.eventId_ = getDefaultInstance().getEventId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExperiments() {
            this.experiments_ = getDefaultInstance().getExperiments();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAdPodding() {
            this.isAdPodding_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAdoEnabled() {
            this.isAdoEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsHbPlacement() {
            this.isHbPlacement_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsLowDataModeEnabled() {
            this.isLowDataModeEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsPartialDownloadEnabled() {
            this.isPartialDownloadEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMake() {
            this.make_ = getDefaultInstance().getMake();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMediationName() {
            this.mediationName_ = getDefaultInstance().getMediationName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessage() {
            this.message_ = getDefaultInstance().getMessage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModel() {
            this.model_ = getDefaultInstance().getModel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOs() {
            this.os_ = getDefaultInstance().getOs();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOsVersion() {
            this.osVersion_ = getDefaultInstance().getOsVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlacementReferenceId() {
            this.placementReferenceId_ = getDefaultInstance().getPlacementReferenceId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlacementType() {
            this.placementType_ = getDefaultInstance().getPlacementType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReason() {
            this.reason_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVmVersion() {
            this.vmVersion_ = getDefaultInstance().getVmVersion();
        }

        public static SDKError getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKError parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKError parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SDKError> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdLoadType(long j) {
            this.adLoadType_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdSource(String str) {
            str.getClass();
            this.adSource_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdSourceBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.adSource_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdState(String str) {
            str.getClass();
            this.adState_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdStateBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.adState_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdapterAdFormat(String str) {
            str.getClass();
            this.adapterAdFormat_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdapterAdFormatBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.adapterAdFormat_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppState(long j) {
            this.appState_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAt(long j) {
            this.at_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionType(String str) {
            str.getClass();
            this.connectionType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.connectionType_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetail(String str) {
            str.getClass();
            this.connectionTypeDetail_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetailAndroid(String str) {
            str.getClass();
            this.connectionTypeDetailAndroid_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetailAndroidBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.connectionTypeDetailAndroid_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetailBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.connectionTypeDetail_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreativeId(String str) {
            str.getClass();
            this.creativeId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreativeIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.creativeId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventId(String str) {
            str.getClass();
            this.eventId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.eventId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExperiments(String str) {
            str.getClass();
            this.experiments_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExperimentsBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.experiments_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAdPodding(boolean z) {
            this.isAdPodding_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAdoEnabled(boolean z) {
            this.isAdoEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsHbPlacement(long j) {
            this.isHbPlacement_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsLowDataModeEnabled(boolean z) {
            this.isLowDataModeEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsPartialDownloadEnabled(boolean z) {
            this.isPartialDownloadEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMake(String str) {
            str.getClass();
            this.make_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMakeBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.make_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMediationName(String str) {
            str.getClass();
            this.mediationName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMediationNameBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.mediationName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessage(String str) {
            str.getClass();
            this.message_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.message_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModel(String str) {
            str.getClass();
            this.model_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModelBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.model_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOs(String str) {
            str.getClass();
            this.os_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.os_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsVersion(String str) {
            str.getClass();
            this.osVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsVersionBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.osVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementReferenceId(String str) {
            str.getClass();
            this.placementReferenceId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementReferenceIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.placementReferenceId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementType(String str) {
            str.getClass();
            this.placementType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementTypeBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.placementType_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReason(Reason reason) {
            this.reason_ = reason.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReasonValue(int i) {
            this.reason_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sessionId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVmVersion(String str) {
            str.getClass();
            this.vmVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVmVersionBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.vmVersion_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SDKError();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u001c\u0000\u0000\u0001É\u001c\u0000\u0000\u0000\u0001\u0002\u0002\f\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\rȈ\u000e\u0002\u000fȈ\u0010Ȉ\u0011\u0002\u0012Ȉ\u0013Ȉ\u0014\u0007\u0015\u0007\u0016\u0007\u0017Ȉ\u0018Ȉ\u0019\u0002\u001aȈeȈÉ\u0007", new Object[]{"at_", "reason_", "message_", "eventId_", "make_", "model_", "os_", "osVersion_", "connectionType_", "connectionTypeDetail_", "placementReferenceId_", "creativeId_", "sessionId_", "isHbPlacement_", "placementType_", "adSource_", "appState_", "mediationName_", "vmVersion_", "isAdoEnabled_", "isPartialDownloadEnabled_", "isAdPodding_", "adState_", "experiments_", "adLoadType_", "adapterAdFormat_", "connectionTypeDetailAndroid_", "isLowDataModeEnabled_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SDKError.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getAdLoadType() {
            return this.adLoadType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getAdSource() {
            return this.adSource_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getAdSourceBytes() {
            return ByteString.copyFromUtf8(this.adSource_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getAdState() {
            return this.adState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getAdStateBytes() {
            return ByteString.copyFromUtf8(this.adState_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getAdapterAdFormat() {
            return this.adapterAdFormat_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getAdapterAdFormatBytes() {
            return ByteString.copyFromUtf8(this.adapterAdFormat_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getAppState() {
            return this.appState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getAt() {
            return this.at_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getConnectionType() {
            return this.connectionType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getConnectionTypeBytes() {
            return ByteString.copyFromUtf8(this.connectionType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getConnectionTypeDetail() {
            return this.connectionTypeDetail_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getConnectionTypeDetailAndroid() {
            return this.connectionTypeDetailAndroid_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getConnectionTypeDetailAndroidBytes() {
            return ByteString.copyFromUtf8(this.connectionTypeDetailAndroid_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getConnectionTypeDetailBytes() {
            return ByteString.copyFromUtf8(this.connectionTypeDetail_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getCreativeId() {
            return this.creativeId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getCreativeIdBytes() {
            return ByteString.copyFromUtf8(this.creativeId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getEventId() {
            return this.eventId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getEventIdBytes() {
            return ByteString.copyFromUtf8(this.eventId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getExperiments() {
            return this.experiments_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getExperimentsBytes() {
            return ByteString.copyFromUtf8(this.experiments_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsAdPodding() {
            return this.isAdPodding_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsAdoEnabled() {
            return this.isAdoEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getIsHbPlacement() {
            return this.isHbPlacement_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsLowDataModeEnabled() {
            return this.isLowDataModeEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsPartialDownloadEnabled() {
            return this.isPartialDownloadEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getMake() {
            return this.make_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getMakeBytes() {
            return ByteString.copyFromUtf8(this.make_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getMediationName() {
            return this.mediationName_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getMediationNameBytes() {
            return ByteString.copyFromUtf8(this.mediationName_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getMessage() {
            return this.message_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getMessageBytes() {
            return ByteString.copyFromUtf8(this.message_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getModel() {
            return this.model_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getModelBytes() {
            return ByteString.copyFromUtf8(this.model_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getOs() {
            return this.os_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getOsBytes() {
            return ByteString.copyFromUtf8(this.os_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getOsVersion() {
            return this.osVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getOsVersionBytes() {
            return ByteString.copyFromUtf8(this.osVersion_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getPlacementReferenceId() {
            return this.placementReferenceId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getPlacementReferenceIdBytes() {
            return ByteString.copyFromUtf8(this.placementReferenceId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getPlacementType() {
            return this.placementType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getPlacementTypeBytes() {
            return ByteString.copyFromUtf8(this.placementType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public Reason getReason() {
            Reason reasonForNumber = Reason.forNumber(this.reason_);
            return reasonForNumber == null ? Reason.UNRECOGNIZED : reasonForNumber;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public int getReasonValue() {
            return this.reason_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getVmVersion() {
            return this.vmVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getVmVersionBytes() {
            return ByteString.copyFromUtf8(this.vmVersion_);
        }

        public static Builder newBuilder(SDKError sDKError) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(sDKError);
        }

        public static SDKError parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKError parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SDKError parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SDKError parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SDKError parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKError parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SDKError parseFrom(InputStream inputStream) throws IOException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKError parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKError parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SDKError parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class SDKErrorBatch extends GeneratedMessageLite<SDKErrorBatch, Builder> implements SDKErrorBatchOrBuilder {
        private static final SDKErrorBatch DEFAULT_INSTANCE;
        public static final int ERRORS_FIELD_NUMBER = 1;
        private static volatile Parser<SDKErrorBatch> PARSER;
        private Internal.ProtobufList<SDKError> errors_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<SDKErrorBatch, Builder> implements SDKErrorBatchOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder addAllErrors(Iterable<? extends SDKError> iterable) {
                copyOnWrite();
                ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).addAllErrors(iterable);
                return this;
            }

            public Builder addErrors(SDKError sDKError) {
                copyOnWrite();
                ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).addErrors(sDKError);
                return this;
            }

            public Builder clearErrors() {
                copyOnWrite();
                ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).clearErrors();
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
            public SDKError getErrors(int i) {
                return ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).getErrors(i);
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
            public int getErrorsCount() {
                return ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).getErrorsCount();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
            public List<SDKError> getErrorsList() {
                return Collections.unmodifiableList(((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).getErrorsList());
            }

            public Builder removeErrors(int i) {
                copyOnWrite();
                ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).removeErrors(i);
                return this;
            }

            public Builder setErrors(int i, SDKError sDKError) {
                copyOnWrite();
                ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).setErrors(i, sDKError);
                return this;
            }

            private Builder() {
                super(SDKErrorBatch.DEFAULT_INSTANCE);
            }

            public Builder addErrors(int i, SDKError sDKError) {
                copyOnWrite();
                ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).addErrors(i, sDKError);
                return this;
            }

            public Builder setErrors(int i, SDKError.Builder builder) {
                copyOnWrite();
                ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).setErrors(i, (SDKError) builder.build());
                return this;
            }

            public Builder addErrors(SDKError.Builder builder) {
                copyOnWrite();
                ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).addErrors((SDKError) builder.build());
                return this;
            }

            public Builder addErrors(int i, SDKError.Builder builder) {
                copyOnWrite();
                ((SDKErrorBatch) ((GeneratedMessageLite.Builder) this).instance).addErrors(i, (SDKError) builder.build());
                return this;
            }
        }

        static {
            SDKErrorBatch sDKErrorBatch = new SDKErrorBatch();
            DEFAULT_INSTANCE = sDKErrorBatch;
            GeneratedMessageLite.registerDefaultInstance(SDKErrorBatch.class, sDKErrorBatch);
        }

        private SDKErrorBatch() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllErrors(Iterable<? extends SDKError> iterable) {
            ensureErrorsIsMutable();
            AbstractMessageLite.addAll(iterable, this.errors_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addErrors(SDKError sDKError) {
            sDKError.getClass();
            ensureErrorsIsMutable();
            this.errors_.add(sDKError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearErrors() {
            this.errors_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureErrorsIsMutable() {
            Internal.ProtobufList<SDKError> protobufList = this.errors_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.errors_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static SDKErrorBatch getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKErrorBatch parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKErrorBatch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SDKErrorBatch> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeErrors(int i) {
            ensureErrorsIsMutable();
            this.errors_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrors(int i, SDKError sDKError) {
            sDKError.getClass();
            ensureErrorsIsMutable();
            this.errors_.set(i, sDKError);
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SDKErrorBatch();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"errors_", SDKError.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SDKErrorBatch.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
        public SDKError getErrors(int i) {
            return (SDKError) this.errors_.get(i);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
        public int getErrorsCount() {
            return this.errors_.size();
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
        public List<SDKError> getErrorsList() {
            return this.errors_;
        }

        public SDKErrorOrBuilder getErrorsOrBuilder(int i) {
            return (SDKErrorOrBuilder) this.errors_.get(i);
        }

        public List<? extends SDKErrorOrBuilder> getErrorsOrBuilderList() {
            return this.errors_;
        }

        public static Builder newBuilder(SDKErrorBatch sDKErrorBatch) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(sDKErrorBatch);
        }

        public static SDKErrorBatch parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKErrorBatch parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SDKErrorBatch parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addErrors(int i, SDKError sDKError) {
            sDKError.getClass();
            ensureErrorsIsMutable();
            this.errors_.add(i, sDKError);
        }

        public static SDKErrorBatch parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SDKErrorBatch parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKErrorBatch parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SDKErrorBatch parseFrom(InputStream inputStream) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKErrorBatch parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKErrorBatch parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SDKErrorBatch parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface SDKErrorBatchOrBuilder extends MessageLiteOrBuilder {
        SDKError getErrors(int i);

        int getErrorsCount();

        List<SDKError> getErrorsList();
    }

    public interface SDKErrorOrBuilder extends MessageLiteOrBuilder {
        long getAdLoadType();

        String getAdSource();

        ByteString getAdSourceBytes();

        String getAdState();

        ByteString getAdStateBytes();

        String getAdapterAdFormat();

        ByteString getAdapterAdFormatBytes();

        long getAppState();

        long getAt();

        String getConnectionType();

        ByteString getConnectionTypeBytes();

        String getConnectionTypeDetail();

        String getConnectionTypeDetailAndroid();

        ByteString getConnectionTypeDetailAndroidBytes();

        ByteString getConnectionTypeDetailBytes();

        String getCreativeId();

        ByteString getCreativeIdBytes();

        String getEventId();

        ByteString getEventIdBytes();

        String getExperiments();

        ByteString getExperimentsBytes();

        boolean getIsAdPodding();

        boolean getIsAdoEnabled();

        long getIsHbPlacement();

        boolean getIsLowDataModeEnabled();

        boolean getIsPartialDownloadEnabled();

        String getMake();

        ByteString getMakeBytes();

        String getMediationName();

        ByteString getMediationNameBytes();

        String getMessage();

        ByteString getMessageBytes();

        String getModel();

        ByteString getModelBytes();

        String getOs();

        ByteString getOsBytes();

        String getOsVersion();

        ByteString getOsVersionBytes();

        String getPlacementReferenceId();

        ByteString getPlacementReferenceIdBytes();

        String getPlacementType();

        ByteString getPlacementTypeBytes();

        SDKError.Reason getReason();

        int getReasonValue();

        String getSessionId();

        ByteString getSessionIdBytes();

        String getVmVersion();

        ByteString getVmVersionBytes();
    }

    public static final class SDKMetric extends GeneratedMessageLite<SDKMetric, Builder> implements SDKMetricOrBuilder {
        public static final int ADAPTERADFORMAT_FIELD_NUMBER = 26;
        public static final int ADLOADTYPE_FIELD_NUMBER = 25;
        public static final int ADSOURCE_FIELD_NUMBER = 16;
        public static final int ADSTATE_FIELD_NUMBER = 23;
        public static final int APPSTATE_FIELD_NUMBER = 18;
        public static final int CONNECTIONTYPEDETAIL_FIELD_NUMBER = 9;
        public static final int CONNECTIONTYPE_FIELD_NUMBER = 8;
        public static final int CREATIVEID_FIELD_NUMBER = 11;
        private static final SDKMetric DEFAULT_INSTANCE;
        public static final int EVENTID_FIELD_NUMBER = 12;
        public static final int EXPERIMENTS_FIELD_NUMBER = 24;
        public static final int ISADOENABLED_FIELD_NUMBER = 20;
        public static final int ISADPODDING_FIELD_NUMBER = 22;
        public static final int ISHBPLACEMENT_FIELD_NUMBER = 14;
        public static final int ISLOWDATAMODEENABLED_FIELD_NUMBER = 201;
        public static final int ISPARTIALDOWNLOADENABLED_FIELD_NUMBER = 21;
        public static final int MAKE_FIELD_NUMBER = 4;
        public static final int MEDIATIONNAME_FIELD_NUMBER = 17;
        public static final int META_FIELD_NUMBER = 3;
        public static final int MODEL_FIELD_NUMBER = 5;
        public static final int OSVERSION_FIELD_NUMBER = 7;
        public static final int OS_FIELD_NUMBER = 6;
        private static volatile Parser<SDKMetric> PARSER = null;
        public static final int PLACEMENTREFERENCEID_FIELD_NUMBER = 10;
        public static final int PLACEMENTTYPE_FIELD_NUMBER = 15;
        public static final int SESSIONID_FIELD_NUMBER = 13;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int VALUE_FIELD_NUMBER = 2;
        public static final int VMVERSION_FIELD_NUMBER = 19;
        private long adLoadType_;
        private long appState_;
        private boolean isAdPodding_;
        private boolean isAdoEnabled_;
        private long isHbPlacement_;
        private boolean isLowDataModeEnabled_;
        private boolean isPartialDownloadEnabled_;
        private int type_;
        private long value_;
        private String meta_ = "";
        private String make_ = "";
        private String model_ = "";
        private String os_ = "";
        private String osVersion_ = "";
        private String connectionType_ = "";
        private String connectionTypeDetail_ = "";
        private String placementReferenceId_ = "";
        private String creativeId_ = "";
        private String eventId_ = "";
        private String sessionId_ = "";
        private String placementType_ = "";
        private String adSource_ = "";
        private String mediationName_ = "";
        private String vmVersion_ = "";
        private String adState_ = "";
        private String experiments_ = "";
        private String adapterAdFormat_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<SDKMetric, Builder> implements SDKMetricOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearAdLoadType() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearAdLoadType();
                return this;
            }

            public Builder clearAdSource() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearAdSource();
                return this;
            }

            public Builder clearAdState() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearAdState();
                return this;
            }

            public Builder clearAdapterAdFormat() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearAdapterAdFormat();
                return this;
            }

            public Builder clearAppState() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearAppState();
                return this;
            }

            public Builder clearConnectionType() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearConnectionType();
                return this;
            }

            public Builder clearConnectionTypeDetail() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearConnectionTypeDetail();
                return this;
            }

            public Builder clearCreativeId() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearCreativeId();
                return this;
            }

            public Builder clearEventId() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearEventId();
                return this;
            }

            public Builder clearExperiments() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearExperiments();
                return this;
            }

            public Builder clearIsAdPodding() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearIsAdPodding();
                return this;
            }

            public Builder clearIsAdoEnabled() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearIsAdoEnabled();
                return this;
            }

            public Builder clearIsHbPlacement() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearIsHbPlacement();
                return this;
            }

            public Builder clearIsLowDataModeEnabled() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearIsLowDataModeEnabled();
                return this;
            }

            public Builder clearIsPartialDownloadEnabled() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearIsPartialDownloadEnabled();
                return this;
            }

            public Builder clearMake() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearMake();
                return this;
            }

            public Builder clearMediationName() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearMediationName();
                return this;
            }

            public Builder clearMeta() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearMeta();
                return this;
            }

            public Builder clearModel() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearModel();
                return this;
            }

            public Builder clearOs() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearOs();
                return this;
            }

            public Builder clearOsVersion() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearOsVersion();
                return this;
            }

            public Builder clearPlacementReferenceId() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearPlacementReferenceId();
                return this;
            }

            public Builder clearPlacementType() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearPlacementType();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearSessionId();
                return this;
            }

            public Builder clearType() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearType();
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearValue();
                return this;
            }

            public Builder clearVmVersion() {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).clearVmVersion();
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getAdLoadType() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getAdLoadType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getAdSource() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getAdSource();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getAdSourceBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getAdSourceBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getAdState() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getAdState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getAdStateBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getAdStateBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getAdapterAdFormat() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getAdapterAdFormat();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getAdapterAdFormatBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getAdapterAdFormatBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getAppState() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getAppState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getConnectionType() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getConnectionType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getConnectionTypeBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getConnectionTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getConnectionTypeDetail() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getConnectionTypeDetail();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getConnectionTypeDetailBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getConnectionTypeDetailBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getCreativeId() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getCreativeId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getCreativeIdBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getCreativeIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getEventId() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getEventId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getEventIdBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getEventIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getExperiments() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getExperiments();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getExperimentsBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getExperimentsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsAdPodding() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getIsAdPodding();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsAdoEnabled() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getIsAdoEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getIsHbPlacement() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getIsHbPlacement();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsLowDataModeEnabled() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getIsLowDataModeEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsPartialDownloadEnabled() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getIsPartialDownloadEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getMake() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getMake();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getMakeBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getMakeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getMediationName() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getMediationName();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getMediationNameBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getMediationNameBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getMeta() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getMeta();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getMetaBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getMetaBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getModel() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getModel();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getModelBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getModelBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getOs() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getOs();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getOsBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getOsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getOsVersion() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getOsVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getOsVersionBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getOsVersionBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getPlacementReferenceId() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getPlacementReferenceId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getPlacementReferenceIdBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getPlacementReferenceIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getPlacementType() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getPlacementType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getPlacementTypeBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getPlacementTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getSessionId() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getSessionId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getSessionIdBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getSessionIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public SDKMetricType getType() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public int getTypeValue() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getTypeValue();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getValue() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getValue();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getVmVersion() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getVmVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getVmVersionBytes() {
                return ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).getVmVersionBytes();
            }

            public Builder setAdLoadType(long j) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setAdLoadType(j);
                return this;
            }

            public Builder setAdSource(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setAdSource(str);
                return this;
            }

            public Builder setAdSourceBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setAdSourceBytes(byteString);
                return this;
            }

            public Builder setAdState(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setAdState(str);
                return this;
            }

            public Builder setAdStateBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setAdStateBytes(byteString);
                return this;
            }

            public Builder setAdapterAdFormat(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setAdapterAdFormat(str);
                return this;
            }

            public Builder setAdapterAdFormatBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setAdapterAdFormatBytes(byteString);
                return this;
            }

            public Builder setAppState(long j) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setAppState(j);
                return this;
            }

            public Builder setConnectionType(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setConnectionType(str);
                return this;
            }

            public Builder setConnectionTypeBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setConnectionTypeBytes(byteString);
                return this;
            }

            public Builder setConnectionTypeDetail(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setConnectionTypeDetail(str);
                return this;
            }

            public Builder setConnectionTypeDetailBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setConnectionTypeDetailBytes(byteString);
                return this;
            }

            public Builder setCreativeId(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setCreativeId(str);
                return this;
            }

            public Builder setCreativeIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setCreativeIdBytes(byteString);
                return this;
            }

            public Builder setEventId(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setEventId(str);
                return this;
            }

            public Builder setEventIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setEventIdBytes(byteString);
                return this;
            }

            public Builder setExperiments(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setExperiments(str);
                return this;
            }

            public Builder setExperimentsBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setExperimentsBytes(byteString);
                return this;
            }

            public Builder setIsAdPodding(boolean z) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setIsAdPodding(z);
                return this;
            }

            public Builder setIsAdoEnabled(boolean z) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setIsAdoEnabled(z);
                return this;
            }

            public Builder setIsHbPlacement(long j) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setIsHbPlacement(j);
                return this;
            }

            public Builder setIsLowDataModeEnabled(boolean z) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setIsLowDataModeEnabled(z);
                return this;
            }

            public Builder setIsPartialDownloadEnabled(boolean z) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setIsPartialDownloadEnabled(z);
                return this;
            }

            public Builder setMake(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setMake(str);
                return this;
            }

            public Builder setMakeBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setMakeBytes(byteString);
                return this;
            }

            public Builder setMediationName(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setMediationName(str);
                return this;
            }

            public Builder setMediationNameBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setMediationNameBytes(byteString);
                return this;
            }

            public Builder setMeta(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setMeta(str);
                return this;
            }

            public Builder setMetaBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setMetaBytes(byteString);
                return this;
            }

            public Builder setModel(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setModel(str);
                return this;
            }

            public Builder setModelBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setModelBytes(byteString);
                return this;
            }

            public Builder setOs(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setOs(str);
                return this;
            }

            public Builder setOsBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setOsBytes(byteString);
                return this;
            }

            public Builder setOsVersion(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setOsVersion(str);
                return this;
            }

            public Builder setOsVersionBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setOsVersionBytes(byteString);
                return this;
            }

            public Builder setPlacementReferenceId(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setPlacementReferenceId(str);
                return this;
            }

            public Builder setPlacementReferenceIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setPlacementReferenceIdBytes(byteString);
                return this;
            }

            public Builder setPlacementType(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setPlacementType(str);
                return this;
            }

            public Builder setPlacementTypeBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setPlacementTypeBytes(byteString);
                return this;
            }

            public Builder setSessionId(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setSessionId(str);
                return this;
            }

            public Builder setSessionIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setSessionIdBytes(byteString);
                return this;
            }

            public Builder setType(SDKMetricType sDKMetricType) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setType(sDKMetricType);
                return this;
            }

            public Builder setTypeValue(int i) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setTypeValue(i);
                return this;
            }

            public Builder setValue(long j) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setValue(j);
                return this;
            }

            public Builder setVmVersion(String str) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setVmVersion(str);
                return this;
            }

            public Builder setVmVersionBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKMetric) ((GeneratedMessageLite.Builder) this).instance).setVmVersionBytes(byteString);
                return this;
            }

            private Builder() {
                super(SDKMetric.DEFAULT_INSTANCE);
            }
        }

        public enum SDKMetricType implements Internal.EnumLite {
            UNKNOWN_METRIC_TYPE(0),
            AD_REQUEST_TO_RESPONSE_DURATION_MS(1),
            AD_RESPONSE_TO_SHOW_DURATION_MS(2),
            AD_SHOW_TO_DISPLAY_DURATION_MS(3),
            AD_DISPLAY_TO_CLICK_DURATION_MS(4),
            IOS_STORE_KIT_LOAD_TIME_MS(5),
            INIT_REQUEST_TO_RESPONSE_DURATION_MS(6),
            ASSET_DOWNLOAD_DURATION_MS(7),
            LOCAL_ASSETS_USED(8),
            REMOTE_ASSETS_USED(9),
            TEMPLATE_DOWNLOAD_DURATION_MS(10),
            AD_REQUEST_TO_CALLBACK_DURATION_MS(11),
            AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS(12),
            ASSET_FILE_SIZE(13),
            USER_AGENT_LOAD_DURATION_MS(14),
            TEMPLATE_ZIP_SIZE(15),
            CACHED_ASSETS_USED(16),
            LOAD_AD_API(17),
            TPAT_FIRED(18),
            TPAT_SUCCESS(19),
            WIN_NOTIF_FIRED(20),
            WIN_NOTIF_SUCCESS(21),
            AD_EXPIRED_BEFORE_PLAY(22),
            PLAY_AD_API(23),
            AD_LOAD_FAIL(24),
            VIEW_NOT_VISIBLE_ON_PLAY(25),
            MRAID_DOWNLOAD_JS_RETRY_SUCCESS(26),
            OMSDK_DOWNLOAD_JS_RETRY_SUCCESS(27),
            PRIVACY_URL_OPENED(28),
            NOTIFICATION_REDIRECT(29),
            AD_PLAY_RESET_ON_DEINIT(30),
            TEMPLATE_HTML_SIZE(31),
            CONFIG_LOADED_FROM_INIT(32),
            CONFIG_LOADED_FROM_AD_LOAD(33),
            CONFIG_LOADED_FROM_ADM_LOAD(34),
            AD_SHOW_TO_PRESENT_DURATION_MS(35),
            AD_SHOW_TO_FAIL_DURATION_MS(36),
            AD_PRESENT_TO_DISPLAY_DURATION_MS(37),
            BID_TOKEN_REQUESTED(38),
            BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS(39),
            BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS(40),
            AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS(41),
            AD_SHOW_TO_CLOSE_DURATION_MS(42),
            AD_LOAD_TO_CALLBACK_DURATION_MS(43),
            AD_LOAD_TO_CALLBACK_ADO_DURATION_MS(44),
            SDK_INIT_API(45),
            AD_START_EVENT(46),
            AD_CLICK_EVENT(47),
            AD_SHOW_TO_VALIDATION_DURATION_MS(48),
            AD_VALIDATION_TO_PRESENT_DURATION_MS(49),
            AD_LEAVE_APPLICATION(50),
            AD_REWARD_USER(51),
            AD_REQUIRED_DOWNLOAD_DURATION_MS(52),
            AD_OPTIONAL_DOWNLOAD_DURATION_MS(53),
            AD_BACKGROUND_BEFORE_IMPRESSION(54),
            AD_CLOSED_BEFORE_IMPRESSION(55),
            AD_VISIBILITY(56),
            INIT_TO_SUCCESS_CALLBACK_DURATION_MS(57),
            INIT_TO_FAIL_CALLBACK_DURATION_MS(58),
            AD_START_TO_BACKGROUND_DURATION_MS(59),
            ASSET_PARTIAL_DOWNLOAD_DURATION_MS(60),
            APP_BACKGROUND_DURING_AD_LOAD(61),
            DEPRECATED_API_USED(62),
            AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET(63),
            AD_PRELOAD_TO_READY_DURATION_MS(64),
            CONCURRENT_CACHED_WEBVIEW_COUNT(65),
            BLACK_SCREEN_IS_DETECTED(66),
            NATIVE_PLAY_ASSET_TYPE(67),
            NATIVE_VIDEO_PREPARE_DURATION_MS(68),
            NATIVE_AD_DISPLAY_DURATION(69),
            ASSET_DOWNLOAD_RETRY_STATUS(70),
            AD_VISIBLE_DURATION_MS(71),
            SKOVERLAY_PRESENTED_FOR_AD(2000),
            SAFARI_PRESENTED_FOR_AD(2001),
            STORE_KIT_PRESENTED_FOR_AD(2002),
            STORE_KIT_NOT_READY(2003),
            LAUNCH_STORE_KIT_REQUEST(2004),
            LAUNCH_SKOVERLAY_REQUEST(2005),
            LAUNCH_SAFARI_REQUEST(2006),
            IDFV_RESTRICTED(2007),
            NOTIFICATION_WAIT_FOR_CONNECTIVITY(2008),
            IDFV_VALUE_CHANGED(2009),
            AD_WILL_CLOSE(2010),
            APP_TERM_DURING_AD_BEFORE_IMPRESSION(2011),
            HANDLE_TAP_REQUEST(2012),
            HANDLE_TAP_SUCCESS(2013),
            HARDWARE_ACCELERATE_DISABLED(3001),
            BANNER_AUTO_REDIRECT(3002),
            BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL(BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL_VALUE),
            INLINE_INSTALL_STATUS(INLINE_INSTALL_STATUS_VALUE),
            UNRECOGNIZED(-1);

            public static final int AD_BACKGROUND_BEFORE_IMPRESSION_VALUE = 54;
            public static final int AD_CLICK_EVENT_VALUE = 47;
            public static final int AD_CLOSED_BEFORE_IMPRESSION_VALUE = 55;
            public static final int AD_DISPLAY_TO_CLICK_DURATION_MS_VALUE = 4;

            @Deprecated
            public static final int AD_EXPIRED_BEFORE_PLAY_VALUE = 22;
            public static final int AD_LEAVE_APPLICATION_VALUE = 50;
            public static final int AD_LOAD_FAIL_VALUE = 24;
            public static final int AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE = 44;
            public static final int AD_LOAD_TO_CALLBACK_DURATION_MS_VALUE = 43;
            public static final int AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE = 41;
            public static final int AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE = 53;
            public static final int AD_PLAY_RESET_ON_DEINIT_VALUE = 30;
            public static final int AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE = 63;
            public static final int AD_PRELOAD_TO_READY_DURATION_MS_VALUE = 64;
            public static final int AD_PRESENT_TO_DISPLAY_DURATION_MS_VALUE = 37;
            public static final int AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS_VALUE = 12;
            public static final int AD_REQUEST_TO_CALLBACK_DURATION_MS_VALUE = 11;
            public static final int AD_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 1;
            public static final int AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE = 52;
            public static final int AD_RESPONSE_TO_SHOW_DURATION_MS_VALUE = 2;
            public static final int AD_REWARD_USER_VALUE = 51;
            public static final int AD_SHOW_TO_CLOSE_DURATION_MS_VALUE = 42;
            public static final int AD_SHOW_TO_DISPLAY_DURATION_MS_VALUE = 3;
            public static final int AD_SHOW_TO_FAIL_DURATION_MS_VALUE = 36;

            @Deprecated
            public static final int AD_SHOW_TO_PRESENT_DURATION_MS_VALUE = 35;
            public static final int AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE = 48;
            public static final int AD_START_EVENT_VALUE = 46;
            public static final int AD_START_TO_BACKGROUND_DURATION_MS_VALUE = 59;
            public static final int AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE = 49;
            public static final int AD_VISIBILITY_VALUE = 56;
            public static final int AD_VISIBLE_DURATION_MS_VALUE = 71;
            public static final int AD_WILL_CLOSE_VALUE = 2010;
            public static final int APP_BACKGROUND_DURING_AD_LOAD_VALUE = 61;
            public static final int APP_TERM_DURING_AD_BEFORE_IMPRESSION_VALUE = 2011;
            public static final int ASSET_DOWNLOAD_DURATION_MS_VALUE = 7;
            public static final int ASSET_DOWNLOAD_RETRY_STATUS_VALUE = 70;
            public static final int ASSET_FILE_SIZE_VALUE = 13;
            public static final int ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE = 60;
            public static final int BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL_VALUE = 3003;
            public static final int BANNER_AUTO_REDIRECT_VALUE = 3002;
            public static final int BID_TOKEN_REQUESTED_VALUE = 38;
            public static final int BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE = 40;
            public static final int BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 39;
            public static final int BLACK_SCREEN_IS_DETECTED_VALUE = 66;
            public static final int CACHED_ASSETS_USED_VALUE = 16;
            public static final int CONCURRENT_CACHED_WEBVIEW_COUNT_VALUE = 65;
            public static final int CONFIG_LOADED_FROM_ADM_LOAD_VALUE = 34;
            public static final int CONFIG_LOADED_FROM_AD_LOAD_VALUE = 33;
            public static final int CONFIG_LOADED_FROM_INIT_VALUE = 32;
            public static final int DEPRECATED_API_USED_VALUE = 62;
            public static final int HANDLE_TAP_REQUEST_VALUE = 2012;
            public static final int HANDLE_TAP_SUCCESS_VALUE = 2013;
            public static final int HARDWARE_ACCELERATE_DISABLED_VALUE = 3001;
            public static final int IDFV_RESTRICTED_VALUE = 2007;
            public static final int IDFV_VALUE_CHANGED_VALUE = 2009;
            public static final int INIT_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 6;
            public static final int INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE = 58;
            public static final int INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE = 57;
            public static final int INLINE_INSTALL_STATUS_VALUE = 3004;
            public static final int IOS_STORE_KIT_LOAD_TIME_MS_VALUE = 5;
            public static final int LAUNCH_SAFARI_REQUEST_VALUE = 2006;
            public static final int LAUNCH_SKOVERLAY_REQUEST_VALUE = 2005;
            public static final int LAUNCH_STORE_KIT_REQUEST_VALUE = 2004;
            public static final int LOAD_AD_API_VALUE = 17;

            @Deprecated
            public static final int LOCAL_ASSETS_USED_VALUE = 8;
            public static final int MRAID_DOWNLOAD_JS_RETRY_SUCCESS_VALUE = 26;
            public static final int NATIVE_AD_DISPLAY_DURATION_VALUE = 69;
            public static final int NATIVE_PLAY_ASSET_TYPE_VALUE = 67;
            public static final int NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE = 68;
            public static final int NOTIFICATION_REDIRECT_VALUE = 29;
            public static final int NOTIFICATION_WAIT_FOR_CONNECTIVITY_VALUE = 2008;
            public static final int OMSDK_DOWNLOAD_JS_RETRY_SUCCESS_VALUE = 27;
            public static final int PLAY_AD_API_VALUE = 23;
            public static final int PRIVACY_URL_OPENED_VALUE = 28;

            @Deprecated
            public static final int REMOTE_ASSETS_USED_VALUE = 9;
            public static final int SAFARI_PRESENTED_FOR_AD_VALUE = 2001;
            public static final int SDK_INIT_API_VALUE = 45;
            public static final int SKOVERLAY_PRESENTED_FOR_AD_VALUE = 2000;
            public static final int STORE_KIT_NOT_READY_VALUE = 2003;
            public static final int STORE_KIT_PRESENTED_FOR_AD_VALUE = 2002;
            public static final int TEMPLATE_DOWNLOAD_DURATION_MS_VALUE = 10;
            public static final int TEMPLATE_HTML_SIZE_VALUE = 31;
            public static final int TEMPLATE_ZIP_SIZE_VALUE = 15;
            public static final int TPAT_FIRED_VALUE = 18;
            public static final int TPAT_SUCCESS_VALUE = 19;
            public static final int UNKNOWN_METRIC_TYPE_VALUE = 0;
            public static final int USER_AGENT_LOAD_DURATION_MS_VALUE = 14;

            @Deprecated
            public static final int VIEW_NOT_VISIBLE_ON_PLAY_VALUE = 25;
            public static final int WIN_NOTIF_FIRED_VALUE = 20;
            public static final int WIN_NOTIF_SUCCESS_VALUE = 21;
            private static final Internal.EnumLiteMap<SDKMetricType> internalValueMap = new Internal.EnumLiteMap<SDKMetricType>() { // from class: com.vungle.ads.internal.protos.Sdk.SDKMetric.SDKMetricType.1
                public SDKMetricType findValueByNumber(int i) {
                    return SDKMetricType.forNumber(i);
                }
            };
            private final int value;

            public static final class SDKMetricTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new SDKMetricTypeVerifier();

                private SDKMetricTypeVerifier() {
                }

                public boolean isInRange(int i) {
                    return SDKMetricType.forNumber(i) != null;
                }
            }

            SDKMetricType(int i) {
                this.value = i;
            }

            public static SDKMetricType forNumber(int i) {
                switch (i) {
                    case 0:
                        return UNKNOWN_METRIC_TYPE;
                    case 1:
                        return AD_REQUEST_TO_RESPONSE_DURATION_MS;
                    case 2:
                        return AD_RESPONSE_TO_SHOW_DURATION_MS;
                    case 3:
                        return AD_SHOW_TO_DISPLAY_DURATION_MS;
                    case 4:
                        return AD_DISPLAY_TO_CLICK_DURATION_MS;
                    case 5:
                        return IOS_STORE_KIT_LOAD_TIME_MS;
                    case 6:
                        return INIT_REQUEST_TO_RESPONSE_DURATION_MS;
                    case 7:
                        return ASSET_DOWNLOAD_DURATION_MS;
                    case 8:
                        return LOCAL_ASSETS_USED;
                    case 9:
                        return REMOTE_ASSETS_USED;
                    case 10:
                        return TEMPLATE_DOWNLOAD_DURATION_MS;
                    case 11:
                        return AD_REQUEST_TO_CALLBACK_DURATION_MS;
                    case 12:
                        return AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS;
                    case 13:
                        return ASSET_FILE_SIZE;
                    case 14:
                        return USER_AGENT_LOAD_DURATION_MS;
                    case 15:
                        return TEMPLATE_ZIP_SIZE;
                    case 16:
                        return CACHED_ASSETS_USED;
                    case 17:
                        return LOAD_AD_API;
                    case 18:
                        return TPAT_FIRED;
                    case 19:
                        return TPAT_SUCCESS;
                    case 20:
                        return WIN_NOTIF_FIRED;
                    case 21:
                        return WIN_NOTIF_SUCCESS;
                    case 22:
                        return AD_EXPIRED_BEFORE_PLAY;
                    case 23:
                        return PLAY_AD_API;
                    case 24:
                        return AD_LOAD_FAIL;
                    case 25:
                        return VIEW_NOT_VISIBLE_ON_PLAY;
                    case 26:
                        return MRAID_DOWNLOAD_JS_RETRY_SUCCESS;
                    case 27:
                        return OMSDK_DOWNLOAD_JS_RETRY_SUCCESS;
                    case 28:
                        return PRIVACY_URL_OPENED;
                    case 29:
                        return NOTIFICATION_REDIRECT;
                    case 30:
                        return AD_PLAY_RESET_ON_DEINIT;
                    case 31:
                        return TEMPLATE_HTML_SIZE;
                    case 32:
                        return CONFIG_LOADED_FROM_INIT;
                    case 33:
                        return CONFIG_LOADED_FROM_AD_LOAD;
                    case 34:
                        return CONFIG_LOADED_FROM_ADM_LOAD;
                    case 35:
                        return AD_SHOW_TO_PRESENT_DURATION_MS;
                    case 36:
                        return AD_SHOW_TO_FAIL_DURATION_MS;
                    case 37:
                        return AD_PRESENT_TO_DISPLAY_DURATION_MS;
                    case 38:
                        return BID_TOKEN_REQUESTED;
                    case 39:
                        return BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS;
                    case 40:
                        return BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS;
                    case 41:
                        return AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS;
                    case 42:
                        return AD_SHOW_TO_CLOSE_DURATION_MS;
                    case 43:
                        return AD_LOAD_TO_CALLBACK_DURATION_MS;
                    case 44:
                        return AD_LOAD_TO_CALLBACK_ADO_DURATION_MS;
                    case 45:
                        return SDK_INIT_API;
                    case 46:
                        return AD_START_EVENT;
                    case 47:
                        return AD_CLICK_EVENT;
                    case 48:
                        return AD_SHOW_TO_VALIDATION_DURATION_MS;
                    case 49:
                        return AD_VALIDATION_TO_PRESENT_DURATION_MS;
                    case 50:
                        return AD_LEAVE_APPLICATION;
                    case 51:
                        return AD_REWARD_USER;
                    case 52:
                        return AD_REQUIRED_DOWNLOAD_DURATION_MS;
                    case 53:
                        return AD_OPTIONAL_DOWNLOAD_DURATION_MS;
                    case 54:
                        return AD_BACKGROUND_BEFORE_IMPRESSION;
                    case 55:
                        return AD_CLOSED_BEFORE_IMPRESSION;
                    case 56:
                        return AD_VISIBILITY;
                    case 57:
                        return INIT_TO_SUCCESS_CALLBACK_DURATION_MS;
                    case 58:
                        return INIT_TO_FAIL_CALLBACK_DURATION_MS;
                    case 59:
                        return AD_START_TO_BACKGROUND_DURATION_MS;
                    case 60:
                        return ASSET_PARTIAL_DOWNLOAD_DURATION_MS;
                    case 61:
                        return APP_BACKGROUND_DURING_AD_LOAD;
                    case 62:
                        return DEPRECATED_API_USED;
                    case 63:
                        return AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET;
                    case 64:
                        return AD_PRELOAD_TO_READY_DURATION_MS;
                    case 65:
                        return CONCURRENT_CACHED_WEBVIEW_COUNT;
                    case 66:
                        return BLACK_SCREEN_IS_DETECTED;
                    case 67:
                        return NATIVE_PLAY_ASSET_TYPE;
                    case 68:
                        return NATIVE_VIDEO_PREPARE_DURATION_MS;
                    case 69:
                        return NATIVE_AD_DISPLAY_DURATION;
                    case 70:
                        return ASSET_DOWNLOAD_RETRY_STATUS;
                    case 71:
                        return AD_VISIBLE_DURATION_MS;
                    default:
                        switch (i) {
                            case 2000:
                                return SKOVERLAY_PRESENTED_FOR_AD;
                            case 2001:
                                return SAFARI_PRESENTED_FOR_AD;
                            case 2002:
                                return STORE_KIT_PRESENTED_FOR_AD;
                            case 2003:
                                return STORE_KIT_NOT_READY;
                            case 2004:
                                return LAUNCH_STORE_KIT_REQUEST;
                            case 2005:
                                return LAUNCH_SKOVERLAY_REQUEST;
                            case 2006:
                                return LAUNCH_SAFARI_REQUEST;
                            case 2007:
                                return IDFV_RESTRICTED;
                            case 2008:
                                return NOTIFICATION_WAIT_FOR_CONNECTIVITY;
                            case 2009:
                                return IDFV_VALUE_CHANGED;
                            case 2010:
                                return AD_WILL_CLOSE;
                            case 2011:
                                return APP_TERM_DURING_AD_BEFORE_IMPRESSION;
                            case 2012:
                                return HANDLE_TAP_REQUEST;
                            case 2013:
                                return HANDLE_TAP_SUCCESS;
                            default:
                                switch (i) {
                                    case 3001:
                                        return HARDWARE_ACCELERATE_DISABLED;
                                    case 3002:
                                        return BANNER_AUTO_REDIRECT;
                                    case BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL_VALUE:
                                        return BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL;
                                    case INLINE_INSTALL_STATUS_VALUE:
                                        return INLINE_INSTALL_STATUS;
                                    default:
                                        return null;
                                }
                        }
                }
            }

            public static Internal.EnumLiteMap<SDKMetricType> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return SDKMetricTypeVerifier.INSTANCE;
            }

            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static SDKMetricType valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            SDKMetric sDKMetric = new SDKMetric();
            DEFAULT_INSTANCE = sDKMetric;
            GeneratedMessageLite.registerDefaultInstance(SDKMetric.class, sDKMetric);
        }

        private SDKMetric() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdLoadType() {
            this.adLoadType_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdSource() {
            this.adSource_ = getDefaultInstance().getAdSource();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdState() {
            this.adState_ = getDefaultInstance().getAdState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdapterAdFormat() {
            this.adapterAdFormat_ = getDefaultInstance().getAdapterAdFormat();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppState() {
            this.appState_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectionType() {
            this.connectionType_ = getDefaultInstance().getConnectionType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectionTypeDetail() {
            this.connectionTypeDetail_ = getDefaultInstance().getConnectionTypeDetail();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCreativeId() {
            this.creativeId_ = getDefaultInstance().getCreativeId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventId() {
            this.eventId_ = getDefaultInstance().getEventId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExperiments() {
            this.experiments_ = getDefaultInstance().getExperiments();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAdPodding() {
            this.isAdPodding_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAdoEnabled() {
            this.isAdoEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsHbPlacement() {
            this.isHbPlacement_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsLowDataModeEnabled() {
            this.isLowDataModeEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsPartialDownloadEnabled() {
            this.isPartialDownloadEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMake() {
            this.make_ = getDefaultInstance().getMake();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMediationName() {
            this.mediationName_ = getDefaultInstance().getMediationName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMeta() {
            this.meta_ = getDefaultInstance().getMeta();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModel() {
            this.model_ = getDefaultInstance().getModel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOs() {
            this.os_ = getDefaultInstance().getOs();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOsVersion() {
            this.osVersion_ = getDefaultInstance().getOsVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlacementReferenceId() {
            this.placementReferenceId_ = getDefaultInstance().getPlacementReferenceId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlacementType() {
            this.placementType_ = getDefaultInstance().getPlacementType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVmVersion() {
            this.vmVersion_ = getDefaultInstance().getVmVersion();
        }

        public static SDKMetric getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKMetric parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKMetric parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SDKMetric> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdLoadType(long j) {
            this.adLoadType_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdSource(String str) {
            str.getClass();
            this.adSource_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdSourceBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.adSource_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdState(String str) {
            str.getClass();
            this.adState_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdStateBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.adState_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdapterAdFormat(String str) {
            str.getClass();
            this.adapterAdFormat_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdapterAdFormatBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.adapterAdFormat_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppState(long j) {
            this.appState_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionType(String str) {
            str.getClass();
            this.connectionType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.connectionType_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetail(String str) {
            str.getClass();
            this.connectionTypeDetail_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetailBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.connectionTypeDetail_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreativeId(String str) {
            str.getClass();
            this.creativeId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreativeIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.creativeId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventId(String str) {
            str.getClass();
            this.eventId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.eventId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExperiments(String str) {
            str.getClass();
            this.experiments_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExperimentsBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.experiments_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAdPodding(boolean z) {
            this.isAdPodding_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAdoEnabled(boolean z) {
            this.isAdoEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsHbPlacement(long j) {
            this.isHbPlacement_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsLowDataModeEnabled(boolean z) {
            this.isLowDataModeEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsPartialDownloadEnabled(boolean z) {
            this.isPartialDownloadEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMake(String str) {
            str.getClass();
            this.make_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMakeBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.make_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMediationName(String str) {
            str.getClass();
            this.mediationName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMediationNameBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.mediationName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMeta(String str) {
            str.getClass();
            this.meta_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMetaBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.meta_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModel(String str) {
            str.getClass();
            this.model_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModelBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.model_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOs(String str) {
            str.getClass();
            this.os_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.os_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsVersion(String str) {
            str.getClass();
            this.osVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsVersionBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.osVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementReferenceId(String str) {
            str.getClass();
            this.placementReferenceId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementReferenceIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.placementReferenceId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementType(String str) {
            str.getClass();
            this.placementType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementTypeBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.placementType_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sessionId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(SDKMetricType sDKMetricType) {
            this.type_ = sDKMetricType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeValue(int i) {
            this.type_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(long j) {
            this.value_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVmVersion(String str) {
            str.getClass();
            this.vmVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVmVersionBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.vmVersion_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SDKMetric();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u001b\u0000\u0000\u0001É\u001b\u0000\u0000\u0000\u0001\f\u0002\u0002\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\rȈ\u000e\u0002\u000fȈ\u0010Ȉ\u0011Ȉ\u0012\u0002\u0013Ȉ\u0014\u0007\u0015\u0007\u0016\u0007\u0017Ȉ\u0018Ȉ\u0019\u0002\u001aȈÉ\u0007", new Object[]{"type_", "value_", "meta_", "make_", "model_", "os_", "osVersion_", "connectionType_", "connectionTypeDetail_", "placementReferenceId_", "creativeId_", "eventId_", "sessionId_", "isHbPlacement_", "placementType_", "adSource_", "mediationName_", "appState_", "vmVersion_", "isAdoEnabled_", "isPartialDownloadEnabled_", "isAdPodding_", "adState_", "experiments_", "adLoadType_", "adapterAdFormat_", "isLowDataModeEnabled_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SDKMetric.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getAdLoadType() {
            return this.adLoadType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getAdSource() {
            return this.adSource_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getAdSourceBytes() {
            return ByteString.copyFromUtf8(this.adSource_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getAdState() {
            return this.adState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getAdStateBytes() {
            return ByteString.copyFromUtf8(this.adState_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getAdapterAdFormat() {
            return this.adapterAdFormat_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getAdapterAdFormatBytes() {
            return ByteString.copyFromUtf8(this.adapterAdFormat_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getAppState() {
            return this.appState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getConnectionType() {
            return this.connectionType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getConnectionTypeBytes() {
            return ByteString.copyFromUtf8(this.connectionType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getConnectionTypeDetail() {
            return this.connectionTypeDetail_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getConnectionTypeDetailBytes() {
            return ByteString.copyFromUtf8(this.connectionTypeDetail_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getCreativeId() {
            return this.creativeId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getCreativeIdBytes() {
            return ByteString.copyFromUtf8(this.creativeId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getEventId() {
            return this.eventId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getEventIdBytes() {
            return ByteString.copyFromUtf8(this.eventId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getExperiments() {
            return this.experiments_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getExperimentsBytes() {
            return ByteString.copyFromUtf8(this.experiments_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsAdPodding() {
            return this.isAdPodding_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsAdoEnabled() {
            return this.isAdoEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getIsHbPlacement() {
            return this.isHbPlacement_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsLowDataModeEnabled() {
            return this.isLowDataModeEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsPartialDownloadEnabled() {
            return this.isPartialDownloadEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getMake() {
            return this.make_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getMakeBytes() {
            return ByteString.copyFromUtf8(this.make_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getMediationName() {
            return this.mediationName_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getMediationNameBytes() {
            return ByteString.copyFromUtf8(this.mediationName_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getMeta() {
            return this.meta_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getMetaBytes() {
            return ByteString.copyFromUtf8(this.meta_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getModel() {
            return this.model_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getModelBytes() {
            return ByteString.copyFromUtf8(this.model_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getOs() {
            return this.os_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getOsBytes() {
            return ByteString.copyFromUtf8(this.os_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getOsVersion() {
            return this.osVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getOsVersionBytes() {
            return ByteString.copyFromUtf8(this.osVersion_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getPlacementReferenceId() {
            return this.placementReferenceId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getPlacementReferenceIdBytes() {
            return ByteString.copyFromUtf8(this.placementReferenceId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getPlacementType() {
            return this.placementType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getPlacementTypeBytes() {
            return ByteString.copyFromUtf8(this.placementType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public SDKMetricType getType() {
            SDKMetricType sDKMetricTypeForNumber = SDKMetricType.forNumber(this.type_);
            return sDKMetricTypeForNumber == null ? SDKMetricType.UNRECOGNIZED : sDKMetricTypeForNumber;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getValue() {
            return this.value_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getVmVersion() {
            return this.vmVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getVmVersionBytes() {
            return ByteString.copyFromUtf8(this.vmVersion_);
        }

        public static Builder newBuilder(SDKMetric sDKMetric) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(sDKMetric);
        }

        public static SDKMetric parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKMetric parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SDKMetric parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SDKMetric parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SDKMetric parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKMetric parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SDKMetric parseFrom(InputStream inputStream) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKMetric parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKMetric parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SDKMetric parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface SDKMetricOrBuilder extends MessageLiteOrBuilder {
        long getAdLoadType();

        String getAdSource();

        ByteString getAdSourceBytes();

        String getAdState();

        ByteString getAdStateBytes();

        String getAdapterAdFormat();

        ByteString getAdapterAdFormatBytes();

        long getAppState();

        String getConnectionType();

        ByteString getConnectionTypeBytes();

        String getConnectionTypeDetail();

        ByteString getConnectionTypeDetailBytes();

        String getCreativeId();

        ByteString getCreativeIdBytes();

        String getEventId();

        ByteString getEventIdBytes();

        String getExperiments();

        ByteString getExperimentsBytes();

        boolean getIsAdPodding();

        boolean getIsAdoEnabled();

        long getIsHbPlacement();

        boolean getIsLowDataModeEnabled();

        boolean getIsPartialDownloadEnabled();

        String getMake();

        ByteString getMakeBytes();

        String getMediationName();

        ByteString getMediationNameBytes();

        String getMeta();

        ByteString getMetaBytes();

        String getModel();

        ByteString getModelBytes();

        String getOs();

        ByteString getOsBytes();

        String getOsVersion();

        ByteString getOsVersionBytes();

        String getPlacementReferenceId();

        ByteString getPlacementReferenceIdBytes();

        String getPlacementType();

        ByteString getPlacementTypeBytes();

        String getSessionId();

        ByteString getSessionIdBytes();

        SDKMetric.SDKMetricType getType();

        int getTypeValue();

        long getValue();

        String getVmVersion();

        ByteString getVmVersionBytes();
    }

    private Sdk() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
