package com.vungle.ads.internal.model;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DeviceNode.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/vungle/ads/internal/model/DeviceNode.VungleExt.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/vungle/ads/internal/model/DeviceNode$VungleExt;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class DeviceNode$VungleExt$$serializer implements GeneratedSerializer<DeviceNode.VungleExt> {

    @NotNull
    public static final DeviceNode$VungleExt$$serializer INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        DeviceNode$VungleExt$$serializer deviceNode$VungleExt$$serializer = new DeviceNode$VungleExt$$serializer();
        INSTANCE = deviceNode$VungleExt$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode.VungleExt", deviceNode$VungleExt$$serializer, 23);
        pluginGeneratedSerialDescriptor.addElement("is_google_play_services_available", true);
        pluginGeneratedSerialDescriptor.addElement("app_set_id", true);
        pluginGeneratedSerialDescriptor.addElement("app_set_id_scope", true);
        pluginGeneratedSerialDescriptor.addElement("battery_level", true);
        pluginGeneratedSerialDescriptor.addElement("battery_state", true);
        pluginGeneratedSerialDescriptor.addElement("battery_saver_enabled", true);
        pluginGeneratedSerialDescriptor.addElement("connection_type", true);
        pluginGeneratedSerialDescriptor.addElement("connection_type_detail", true);
        pluginGeneratedSerialDescriptor.addElement("locale", true);
        pluginGeneratedSerialDescriptor.addElement("language", true);
        pluginGeneratedSerialDescriptor.addElement("time_zone", true);
        pluginGeneratedSerialDescriptor.addElement("volume_level", true);
        pluginGeneratedSerialDescriptor.addElement("sound_enabled", true);
        pluginGeneratedSerialDescriptor.addElement("is_tv", true);
        pluginGeneratedSerialDescriptor.addElement("sd_card_available", true);
        pluginGeneratedSerialDescriptor.addElement("is_sideload_enabled", true);
        pluginGeneratedSerialDescriptor.addElement("gaid", true);
        pluginGeneratedSerialDescriptor.addElement("amazon_advertising_id", true);
        pluginGeneratedSerialDescriptor.addElement("sit", true);
        pluginGeneratedSerialDescriptor.addElement("oit", true);
        pluginGeneratedSerialDescriptor.addElement("ort", true);
        pluginGeneratedSerialDescriptor.addElement("obt", true);
        pluginGeneratedSerialDescriptor.addElement("gp_version", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private DeviceNode$VungleExt$$serializer() {
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        KSerializer<?> nullable = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> kSerializer = IntSerializer.INSTANCE;
        KSerializer<?> nullable2 = BuiltinSerializersKt.getNullable(kSerializer);
        KSerializer<?> nullable3 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable4 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable5 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable6 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable7 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable8 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable9 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable10 = BuiltinSerializersKt.getNullable(stringSerializer);
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        KSerializer<?> nullable11 = BuiltinSerializersKt.getNullable(longSerializer);
        KSerializer<?> nullable12 = BuiltinSerializersKt.getNullable(longSerializer);
        KSerializer<?> nullable13 = BuiltinSerializersKt.getNullable(longSerializer);
        KSerializer<?> nullable14 = BuiltinSerializersKt.getNullable(longSerializer);
        KSerializer<?> nullable15 = BuiltinSerializersKt.getNullable(stringSerializer);
        BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        return new KSerializer[]{booleanSerializer, nullable, nullable2, floatSerializer, nullable3, kSerializer, nullable4, nullable5, nullable6, nullable7, nullable8, floatSerializer, kSerializer, booleanSerializer, kSerializer, booleanSerializer, nullable9, nullable10, nullable11, nullable12, nullable13, nullable14, nullable15};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public DeviceNode.VungleExt m144deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        Object objDecodeNullableSerializableElement;
        Object objDecodeNullableSerializableElement2;
        Object objDecodeNullableSerializableElement3;
        Object obj;
        Object obj2;
        int i;
        Object obj3;
        Object objDecodeNullableSerializableElement4;
        Object objDecodeNullableSerializableElement5;
        Object objDecodeNullableSerializableElement6;
        Object objDecodeNullableSerializableElement7;
        boolean z;
        float f;
        Object objDecodeNullableSerializableElement8;
        Object objDecodeNullableSerializableElement9;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        float f2;
        Object objDecodeNullableSerializableElement10;
        Object objDecodeNullableSerializableElement11;
        Object objDecodeNullableSerializableElement12;
        int i5;
        Object obj4;
        Object objDecodeNullableSerializableElement13;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i6 = 0;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 0);
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            Object objDecodeNullableSerializableElement14 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, IntSerializer.INSTANCE, (Object) null);
            float fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 3);
            objDecodeNullableSerializableElement12 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, stringSerializer, (Object) null);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
            objDecodeNullableSerializableElement9 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement10 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 9, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 10, stringSerializer, (Object) null);
            float fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 11);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 12);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 13);
            int iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 14);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 15);
            obj2 = objDecodeNullableSerializableElement14;
            Object objDecodeNullableSerializableElement15 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 16, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 17, stringSerializer, (Object) null);
            LongSerializer longSerializer = LongSerializer.INSTANCE;
            Object objDecodeNullableSerializableElement16 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 18, longSerializer, (Object) null);
            Object objDecodeNullableSerializableElement17 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 19, longSerializer, (Object) null);
            objDecodeNullableSerializableElement11 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 20, longSerializer, (Object) null);
            Object objDecodeNullableSerializableElement18 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 21, longSerializer, (Object) null);
            objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 22, stringSerializer, (Object) null);
            i = 8388607;
            i2 = iDecodeIntElement2;
            i4 = iDecodeIntElement;
            f2 = fDecodeFloatElement2;
            obj3 = objDecodeNullableSerializableElement16;
            z = zDecodeBooleanElement3;
            i3 = iDecodeIntElement3;
            z3 = zDecodeBooleanElement2;
            z2 = zDecodeBooleanElement;
            f = fDecodeFloatElement;
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement17;
            objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement18;
            obj = objDecodeNullableSerializableElement15;
        } else {
            objDecodeNullableSerializableElement = null;
            boolean z4 = true;
            Object objDecodeNullableSerializableElement19 = null;
            Object objDecodeNullableSerializableElement20 = null;
            Object objDecodeNullableSerializableElement21 = null;
            Object objDecodeNullableSerializableElement22 = null;
            Object obj5 = null;
            objDecodeNullableSerializableElement2 = null;
            Object objDecodeNullableSerializableElement23 = null;
            Object objDecodeNullableSerializableElement24 = null;
            Object objDecodeNullableSerializableElement25 = null;
            Object objDecodeNullableSerializableElement26 = null;
            Object objDecodeNullableSerializableElement27 = null;
            Object objDecodeNullableSerializableElement28 = null;
            Object objDecodeNullableSerializableElement29 = null;
            boolean zDecodeBooleanElement4 = false;
            int iDecodeIntElement4 = 0;
            boolean zDecodeBooleanElement5 = false;
            boolean zDecodeBooleanElement6 = false;
            int iDecodeIntElement5 = 0;
            int iDecodeIntElement6 = 0;
            float fDecodeFloatElement3 = 0.0f;
            float fDecodeFloatElement4 = 0.0f;
            Object objDecodeNullableSerializableElement30 = null;
            while (z4) {
                Object obj6 = obj5;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                switch (iDecodeElementIndex) {
                    case -1:
                        z4 = false;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        objDecodeNullableSerializableElement28 = objDecodeNullableSerializableElement28;
                        obj5 = obj6;
                        break;
                    case 0:
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 0);
                        i6 |= 1;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        objDecodeNullableSerializableElement19 = objDecodeNullableSerializableElement19;
                        objDecodeNullableSerializableElement28 = objDecodeNullableSerializableElement28;
                        obj5 = obj6;
                        break;
                    case 1:
                        i6 |= 2;
                        objDecodeNullableSerializableElement29 = objDecodeNullableSerializableElement29;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement19 = objDecodeNullableSerializableElement19;
                        objDecodeNullableSerializableElement28 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, StringSerializer.INSTANCE, objDecodeNullableSerializableElement28);
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 2:
                        objDecodeNullableSerializableElement19 = objDecodeNullableSerializableElement19;
                        obj4 = objDecodeNullableSerializableElement20;
                        objDecodeNullableSerializableElement29 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, IntSerializer.INSTANCE, objDecodeNullableSerializableElement29);
                        i6 |= 4;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = obj4;
                        objDecodeNullableSerializableElement19 = objDecodeNullableSerializableElement19;
                        break;
                    case 3:
                        obj4 = objDecodeNullableSerializableElement20;
                        objDecodeNullableSerializableElement13 = obj6;
                        fDecodeFloatElement3 = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 3);
                        i6 |= 8;
                        obj5 = objDecodeNullableSerializableElement13;
                        objDecodeNullableSerializableElement20 = obj4;
                        objDecodeNullableSerializableElement19 = objDecodeNullableSerializableElement19;
                        break;
                    case 4:
                        obj4 = objDecodeNullableSerializableElement20;
                        objDecodeNullableSerializableElement13 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, StringSerializer.INSTANCE, obj6);
                        i6 |= 16;
                        obj5 = objDecodeNullableSerializableElement13;
                        objDecodeNullableSerializableElement20 = obj4;
                        objDecodeNullableSerializableElement19 = objDecodeNullableSerializableElement19;
                        break;
                    case 5:
                        iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
                        i6 |= 32;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        objDecodeNullableSerializableElement19 = objDecodeNullableSerializableElement19;
                        obj5 = obj6;
                        break;
                    case 6:
                        objDecodeNullableSerializableElement20 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, StringSerializer.INSTANCE, objDecodeNullableSerializableElement20);
                        i6 |= 64;
                        objDecodeNullableSerializableElement19 = objDecodeNullableSerializableElement19;
                        obj5 = obj6;
                        break;
                    case 7:
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        objDecodeNullableSerializableElement21 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, StringSerializer.INSTANCE, objDecodeNullableSerializableElement21);
                        i6 |= Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 8:
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        objDecodeNullableSerializableElement27 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, StringSerializer.INSTANCE, objDecodeNullableSerializableElement27);
                        i6 |= 256;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 9:
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        objDecodeNullableSerializableElement26 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 9, StringSerializer.INSTANCE, objDecodeNullableSerializableElement26);
                        i6 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 10:
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        objDecodeNullableSerializableElement25 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 10, StringSerializer.INSTANCE, objDecodeNullableSerializableElement25);
                        i6 |= 1024;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 11:
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        fDecodeFloatElement4 = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 11);
                        i6 |= 2048;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 12:
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 12);
                        i6 |= ConstantsKt.DEFAULT_BLOCK_SIZE;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 13:
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 13);
                        i6 |= ConstantsKt.DEFAULT_BUFFER_SIZE;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 14:
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 14);
                        i6 |= 16384;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 15:
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 15);
                        i6 |= 32768;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 16:
                        objDecodeNullableSerializableElement22 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 16, StringSerializer.INSTANCE, objDecodeNullableSerializableElement22);
                        i5 = 65536;
                        i6 |= i5;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 17:
                        objDecodeNullableSerializableElement24 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 17, StringSerializer.INSTANCE, objDecodeNullableSerializableElement24);
                        i5 = 131072;
                        i6 |= i5;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 18:
                        objDecodeNullableSerializableElement23 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 18, LongSerializer.INSTANCE, objDecodeNullableSerializableElement23);
                        i5 = 262144;
                        i6 |= i5;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 19:
                        objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 19, LongSerializer.INSTANCE, objDecodeNullableSerializableElement);
                        i5 = 524288;
                        i6 |= i5;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 20:
                        objDecodeNullableSerializableElement30 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 20, LongSerializer.INSTANCE, objDecodeNullableSerializableElement30);
                        i5 = 1048576;
                        i6 |= i5;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 21:
                        objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 21, LongSerializer.INSTANCE, objDecodeNullableSerializableElement2);
                        i5 = 2097152;
                        i6 |= i5;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    case 22:
                        objDecodeNullableSerializableElement19 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 22, StringSerializer.INSTANCE, objDecodeNullableSerializableElement19);
                        i5 = 4194304;
                        i6 |= i5;
                        obj5 = obj6;
                        objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement19;
            Object obj7 = objDecodeNullableSerializableElement20;
            Object obj8 = obj5;
            obj = objDecodeNullableSerializableElement22;
            obj2 = objDecodeNullableSerializableElement28;
            i = i6;
            obj3 = objDecodeNullableSerializableElement23;
            objDecodeNullableSerializableElement4 = objDecodeNullableSerializableElement24;
            objDecodeNullableSerializableElement5 = objDecodeNullableSerializableElement25;
            objDecodeNullableSerializableElement6 = objDecodeNullableSerializableElement26;
            objDecodeNullableSerializableElement7 = objDecodeNullableSerializableElement27;
            z = zDecodeBooleanElement4;
            f = fDecodeFloatElement3;
            objDecodeNullableSerializableElement8 = objDecodeNullableSerializableElement29;
            objDecodeNullableSerializableElement9 = obj7;
            i2 = iDecodeIntElement4;
            z2 = zDecodeBooleanElement5;
            z3 = zDecodeBooleanElement6;
            i3 = iDecodeIntElement5;
            i4 = iDecodeIntElement6;
            f2 = fDecodeFloatElement4;
            objDecodeNullableSerializableElement10 = objDecodeNullableSerializableElement21;
            objDecodeNullableSerializableElement11 = objDecodeNullableSerializableElement30;
            objDecodeNullableSerializableElement12 = obj8;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new DeviceNode.VungleExt(i, z2, (String) obj2, (Integer) objDecodeNullableSerializableElement8, f, (String) objDecodeNullableSerializableElement12, i4, (String) objDecodeNullableSerializableElement9, (String) objDecodeNullableSerializableElement10, (String) objDecodeNullableSerializableElement7, (String) objDecodeNullableSerializableElement6, (String) objDecodeNullableSerializableElement5, f2, i2, z3, i3, z, (String) obj, (String) objDecodeNullableSerializableElement4, (Long) obj3, (Long) objDecodeNullableSerializableElement, (Long) objDecodeNullableSerializableElement11, (Long) objDecodeNullableSerializableElement2, (String) objDecodeNullableSerializableElement3, (SerializationConstructorMarker) null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull DeviceNode.VungleExt value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        DeviceNode.VungleExt.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
