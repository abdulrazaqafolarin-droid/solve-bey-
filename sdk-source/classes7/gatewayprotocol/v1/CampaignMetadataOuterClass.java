package gatewayprotocol.v1;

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
public final class CampaignMetadataOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.CampaignMetadataOuterClass$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class CampaignAsset extends GeneratedMessageLite<CampaignAsset, Builder> implements CampaignAssetOrBuilder {
        private static final CampaignAsset DEFAULT_INSTANCE;
        private static volatile Parser<CampaignAsset> PARSER = null;
        public static final int PRIORITY_FIELD_NUMBER = 2;
        public static final int REQUIRED_FIELD_NUMBER = 3;
        public static final int URL_FIELD_NUMBER = 1;
        private int priority_;
        private boolean required_;
        private String url_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<CampaignAsset, Builder> implements CampaignAssetOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearPriority() {
                copyOnWrite();
                ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).clearPriority();
                return this;
            }

            public Builder clearRequired() {
                copyOnWrite();
                ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).clearRequired();
                return this;
            }

            public Builder clearUrl() {
                copyOnWrite();
                ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).clearUrl();
                return this;
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
            public int getPriority() {
                return ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).getPriority();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
            public boolean getRequired() {
                return ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).getRequired();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
            public String getUrl() {
                return ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).getUrl();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
            public ByteString getUrlBytes() {
                return ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).getUrlBytes();
            }

            public Builder setPriority(int i) {
                copyOnWrite();
                ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).setPriority(i);
                return this;
            }

            public Builder setRequired(boolean z) {
                copyOnWrite();
                ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).setRequired(z);
                return this;
            }

            public Builder setUrl(String str) {
                copyOnWrite();
                ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).setUrl(str);
                return this;
            }

            public Builder setUrlBytes(ByteString byteString) {
                copyOnWrite();
                ((CampaignAsset) ((GeneratedMessageLite.Builder) this).instance).setUrlBytes(byteString);
                return this;
            }

            private Builder() {
                super(CampaignAsset.DEFAULT_INSTANCE);
            }
        }

        static {
            CampaignAsset campaignAsset = new CampaignAsset();
            DEFAULT_INSTANCE = campaignAsset;
            GeneratedMessageLite.registerDefaultInstance(CampaignAsset.class, campaignAsset);
        }

        private CampaignAsset() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPriority() {
            this.priority_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequired() {
            this.required_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUrl() {
            this.url_ = getDefaultInstance().getUrl();
        }

        public static CampaignAsset getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static CampaignAsset parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CampaignAsset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CampaignAsset parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CampaignAsset> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPriority(int i) {
            this.priority_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequired(boolean z) {
            this.required_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUrl(String str) {
            str.getClass();
            this.url_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUrlBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.url_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.a[methodToInvoke.ordinal()]) {
                case 1:
                    return new CampaignAsset();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u000b\u0003\u0007", new Object[]{"url_", "priority_", "required_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (CampaignAsset.class) {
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

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
        public int getPriority() {
            return this.priority_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
        public boolean getRequired() {
            return this.required_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
        public String getUrl() {
            return this.url_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
        public ByteString getUrlBytes() {
            return ByteString.copyFromUtf8(this.url_);
        }

        public static Builder newBuilder(CampaignAsset campaignAsset) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(campaignAsset);
        }

        public static CampaignAsset parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CampaignAsset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CampaignAsset parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CampaignAsset parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CampaignAsset parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CampaignAsset parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CampaignAsset parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CampaignAsset parseFrom(InputStream inputStream) throws IOException {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CampaignAsset parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CampaignAsset parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CampaignAsset parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface CampaignAssetOrBuilder extends MessageLiteOrBuilder {
        int getPriority();

        boolean getRequired();

        String getUrl();

        ByteString getUrlBytes();
    }

    public static final class CampaignMetadata extends GeneratedMessageLite<CampaignMetadata, Builder> implements CampaignMetadataOrBuilder {
        public static final int AD_DATA_REFRESH_DELAY_MS_FIELD_NUMBER = 4;
        public static final int ASSETS_TO_CACHE_FIELD_NUMBER = 3;
        public static final int CAMPAIGN_STATE_DATA_FIELD_NUMBER = 2;
        public static final int CAMPAIGN_STATE_DATA_VERSION_FIELD_NUMBER = 1;
        private static final CampaignMetadata DEFAULT_INSTANCE;
        private static volatile Parser<CampaignMetadata> PARSER = null;
        public static final int TTL_SECONDS_FIELD_NUMBER = 5;
        private int adDataRefreshDelayMs_;
        private int campaignStateDataVersion_;
        private int ttlSeconds_;
        private ByteString campaignStateData_ = ByteString.EMPTY;
        private Internal.ProtobufList<CampaignAsset> assetsToCache_ = GeneratedMessageLite.emptyProtobufList();

        public static final class Builder extends GeneratedMessageLite.Builder<CampaignMetadata, Builder> implements CampaignMetadataOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder addAllAssetsToCache(Iterable<? extends CampaignAsset> iterable) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).addAllAssetsToCache(iterable);
                return this;
            }

            public Builder addAssetsToCache(CampaignAsset campaignAsset) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).addAssetsToCache(campaignAsset);
                return this;
            }

            public Builder clearAdDataRefreshDelayMs() {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).clearAdDataRefreshDelayMs();
                return this;
            }

            public Builder clearAssetsToCache() {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).clearAssetsToCache();
                return this;
            }

            public Builder clearCampaignStateData() {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).clearCampaignStateData();
                return this;
            }

            public Builder clearCampaignStateDataVersion() {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).clearCampaignStateDataVersion();
                return this;
            }

            public Builder clearTtlSeconds() {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).clearTtlSeconds();
                return this;
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public int getAdDataRefreshDelayMs() {
                return ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).getAdDataRefreshDelayMs();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public CampaignAsset getAssetsToCache(int i) {
                return ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).getAssetsToCache(i);
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public int getAssetsToCacheCount() {
                return ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).getAssetsToCacheCount();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public List<CampaignAsset> getAssetsToCacheList() {
                return Collections.unmodifiableList(((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).getAssetsToCacheList());
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public ByteString getCampaignStateData() {
                return ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).getCampaignStateData();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public int getCampaignStateDataVersion() {
                return ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).getCampaignStateDataVersion();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public int getTtlSeconds() {
                return ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).getTtlSeconds();
            }

            public Builder removeAssetsToCache(int i) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).removeAssetsToCache(i);
                return this;
            }

            public Builder setAdDataRefreshDelayMs(int i) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).setAdDataRefreshDelayMs(i);
                return this;
            }

            public Builder setAssetsToCache(int i, CampaignAsset campaignAsset) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).setAssetsToCache(i, campaignAsset);
                return this;
            }

            public Builder setCampaignStateData(ByteString byteString) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).setCampaignStateData(byteString);
                return this;
            }

            public Builder setCampaignStateDataVersion(int i) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).setCampaignStateDataVersion(i);
                return this;
            }

            public Builder setTtlSeconds(int i) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).setTtlSeconds(i);
                return this;
            }

            private Builder() {
                super(CampaignMetadata.DEFAULT_INSTANCE);
            }

            public Builder addAssetsToCache(int i, CampaignAsset campaignAsset) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).addAssetsToCache(i, campaignAsset);
                return this;
            }

            public Builder setAssetsToCache(int i, CampaignAsset.Builder builder) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).setAssetsToCache(i, (CampaignAsset) builder.build());
                return this;
            }

            public Builder addAssetsToCache(CampaignAsset.Builder builder) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).addAssetsToCache((CampaignAsset) builder.build());
                return this;
            }

            public Builder addAssetsToCache(int i, CampaignAsset.Builder builder) {
                copyOnWrite();
                ((CampaignMetadata) ((GeneratedMessageLite.Builder) this).instance).addAssetsToCache(i, (CampaignAsset) builder.build());
                return this;
            }
        }

        static {
            CampaignMetadata campaignMetadata = new CampaignMetadata();
            DEFAULT_INSTANCE = campaignMetadata;
            GeneratedMessageLite.registerDefaultInstance(CampaignMetadata.class, campaignMetadata);
        }

        private CampaignMetadata() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAssetsToCache(Iterable<? extends CampaignAsset> iterable) {
            ensureAssetsToCacheIsMutable();
            AbstractMessageLite.addAll(iterable, this.assetsToCache_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAssetsToCache(CampaignAsset campaignAsset) {
            campaignAsset.getClass();
            ensureAssetsToCacheIsMutable();
            this.assetsToCache_.add(campaignAsset);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdDataRefreshDelayMs() {
            this.adDataRefreshDelayMs_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAssetsToCache() {
            this.assetsToCache_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCampaignStateData() {
            this.campaignStateData_ = getDefaultInstance().getCampaignStateData();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCampaignStateDataVersion() {
            this.campaignStateDataVersion_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTtlSeconds() {
            this.ttlSeconds_ = 0;
        }

        private void ensureAssetsToCacheIsMutable() {
            Internal.ProtobufList<CampaignAsset> protobufList = this.assetsToCache_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.assetsToCache_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static CampaignMetadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static CampaignMetadata parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CampaignMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CampaignMetadata parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CampaignMetadata> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeAssetsToCache(int i) {
            ensureAssetsToCacheIsMutable();
            this.assetsToCache_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdDataRefreshDelayMs(int i) {
            this.adDataRefreshDelayMs_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAssetsToCache(int i, CampaignAsset campaignAsset) {
            campaignAsset.getClass();
            ensureAssetsToCacheIsMutable();
            this.assetsToCache_.set(i, campaignAsset);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCampaignStateData(ByteString byteString) {
            byteString.getClass();
            this.campaignStateData_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCampaignStateDataVersion(int i) {
            this.campaignStateDataVersion_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTtlSeconds(int i) {
            this.ttlSeconds_ = i;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.a[methodToInvoke.ordinal()]) {
                case 1:
                    return new CampaignMetadata();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u0004\u0002\n\u0003\u001b\u0004\u0004\u0005\u0004", new Object[]{"campaignStateDataVersion_", "campaignStateData_", "assetsToCache_", CampaignAsset.class, "adDataRefreshDelayMs_", "ttlSeconds_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (CampaignMetadata.class) {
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

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public int getAdDataRefreshDelayMs() {
            return this.adDataRefreshDelayMs_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public CampaignAsset getAssetsToCache(int i) {
            return (CampaignAsset) this.assetsToCache_.get(i);
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public int getAssetsToCacheCount() {
            return this.assetsToCache_.size();
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public List<CampaignAsset> getAssetsToCacheList() {
            return this.assetsToCache_;
        }

        public CampaignAssetOrBuilder getAssetsToCacheOrBuilder(int i) {
            return (CampaignAssetOrBuilder) this.assetsToCache_.get(i);
        }

        public List<? extends CampaignAssetOrBuilder> getAssetsToCacheOrBuilderList() {
            return this.assetsToCache_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public ByteString getCampaignStateData() {
            return this.campaignStateData_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public int getCampaignStateDataVersion() {
            return this.campaignStateDataVersion_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public int getTtlSeconds() {
            return this.ttlSeconds_;
        }

        public static Builder newBuilder(CampaignMetadata campaignMetadata) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(campaignMetadata);
        }

        public static CampaignMetadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CampaignMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CampaignMetadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CampaignMetadata parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAssetsToCache(int i, CampaignAsset campaignAsset) {
            campaignAsset.getClass();
            ensureAssetsToCacheIsMutable();
            this.assetsToCache_.add(i, campaignAsset);
        }

        public static CampaignMetadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CampaignMetadata parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CampaignMetadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CampaignMetadata parseFrom(InputStream inputStream) throws IOException {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CampaignMetadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CampaignMetadata parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CampaignMetadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface CampaignMetadataOrBuilder extends MessageLiteOrBuilder {
        int getAdDataRefreshDelayMs();

        CampaignAsset getAssetsToCache(int i);

        int getAssetsToCacheCount();

        List<CampaignAsset> getAssetsToCacheList();

        ByteString getCampaignStateData();

        int getCampaignStateDataVersion();

        int getTtlSeconds();
    }

    private CampaignMetadataOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
