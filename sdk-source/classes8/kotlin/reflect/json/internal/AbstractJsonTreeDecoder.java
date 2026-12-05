package kotlin.reflect.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.DeserializationStrategy;
import kotlin.reflect.descriptors.PolymorphicKind;
import kotlin.reflect.descriptors.PrimitiveKind;
import kotlin.reflect.descriptors.SerialDescriptor;
import kotlin.reflect.descriptors.SerialKind;
import kotlin.reflect.descriptors.StructureKind;
import kotlin.reflect.encoding.CompositeDecoder;
import kotlin.reflect.encoding.Decoder;
import kotlin.reflect.internal.NamedValueDecoder;
import kotlin.reflect.json.Json;
import kotlin.reflect.json.JsonArray;
import kotlin.reflect.json.JsonConfiguration;
import kotlin.reflect.json.JsonDecoder;
import kotlin.reflect.json.JsonElement;
import kotlin.reflect.json.JsonElementKt;
import kotlin.reflect.json.JsonLiteral;
import kotlin.reflect.json.JsonNull;
import kotlin.reflect.json.JsonObject;
import kotlin.reflect.json.JsonPrimitive;
import kotlin.reflect.modules.SerializersModule;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\nJ#\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u000bH\u0004¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u000bH$¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u0002002\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u001fH\u0014¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u0004\u0018\u00010\r2\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\b3\u0010\u000fJ\u0017\u00104\u001a\u00020'2\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020'2\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\b6\u00105J\u0017\u00108\u001a\u0002072\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020:2\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u0002002\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020B2\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020H2\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0014¢\u0006\u0004\bK\u0010LJ\u001f\u0010O\u001a\u00020N2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u001fH\u0014¢\u0006\u0004\bO\u0010PR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010Q\u001a\u0004\bR\u0010SR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010T\u001a\u0004\bU\u0010\nR\u0014\u0010X\u001a\u00020V8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b6\u0010WR\u0014\u0010\\\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[\u0082\u0001\u0003]^_¨\u0006`"}, d2 = {"Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "Lkotlinx/serialization/internal/NamedValueDecoder;", "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/json/Json;", "json", "Lkotlinx/serialization/json/JsonElement;", "value", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonElement;)V", "d", "()Lkotlinx/serialization/json/JsonElement;", "", TreeJsonEncoderKt.PRIMITIVE_TAG, "", "t", "(Ljava/lang/String;)Ljava/lang/Void;", "Lkotlinx/serialization/json/JsonPrimitive;", "type", "Lkotlinx/serialization/json/JsonLiteral;", "b", "(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;)Lkotlinx/serialization/json/JsonLiteral;", "decodeJsonElement", "T", "Lkotlinx/serialization/DeserializationStrategy;", "deserializer", "decodeSerializableValue", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "parentName", "childName", "composeName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/encoding/CompositeDecoder;", "beginStructure", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "", "endStructure", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "decodeNotNullMark", "()Z", "tag", "r", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", "c", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "enumDescriptor", "", "i", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "o", "n", "(Ljava/lang/String;)Z", "e", "", "f", "(Ljava/lang/String;)B", "", "p", "(Ljava/lang/String;)S", "l", "(Ljava/lang/String;)I", "", "m", "(Ljava/lang/String;)J", "", "j", "(Ljava/lang/String;)F", "", "h", "(Ljava/lang/String;)D", "", "g", "(Ljava/lang/String;)C", "q", "(Ljava/lang/String;)Ljava/lang/String;", "inlineDescriptor", "Lkotlinx/serialization/encoding/Decoder;", "k", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/JsonElement;", "s", "Lkotlinx/serialization/json/JsonConfiguration;", "Lkotlinx/serialization/json/JsonConfiguration;", "configuration", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "Lkotlinx/serialization/json/internal/JsonPrimitiveDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeListDecoder;", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1}, xi = 48)
abstract class AbstractJsonTreeDecoder extends NamedValueDecoder implements JsonDecoder {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Json json;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final JsonElement value;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final JsonConfiguration configuration;

    public /* synthetic */ AbstractJsonTreeDecoder(Json json, JsonElement jsonElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, jsonElement);
    }

    public final JsonLiteral b(JsonPrimitive jsonPrimitive, String str) {
        JsonLiteral jsonLiteral = jsonPrimitive instanceof JsonLiteral ? (JsonLiteral) jsonPrimitive : null;
        if (jsonLiteral != null) {
            return jsonLiteral;
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, "Unexpected 'null' when " + str + " was expected");
    }

    @Override // kotlin.reflect.internal.TaggedDecoder, kotlin.reflect.encoding.Decoder
    @NotNull
    public CompositeDecoder beginStructure(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        JsonElement jsonElementD = d();
        SerialKind kind = descriptor.getKind();
        if (Intrinsics.areEqual(kind, StructureKind.LIST.INSTANCE) ? true : kind instanceof PolymorphicKind) {
            Json json = getJson();
            if (jsonElementD instanceof JsonArray) {
                return new JsonTreeListDecoder(json, (JsonArray) jsonElementD);
            }
            throw JsonExceptionsKt.JsonDecodingException(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonArray.class) + " as the serialized body of " + descriptor.getSerialName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementD.getClass()));
        }
        if (!Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
            Json json2 = getJson();
            if (jsonElementD instanceof JsonObject) {
                return new JsonTreeDecoder(json2, (JsonObject) jsonElementD, null, null, 12, null);
            }
            throw JsonExceptionsKt.JsonDecodingException(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class) + " as the serialized body of " + descriptor.getSerialName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementD.getClass()));
        }
        Json json3 = getJson();
        SerialDescriptor serialDescriptorCarrierDescriptor = WriteModeKt.carrierDescriptor(descriptor.getElementDescriptor(0), json3.getSerializersModule());
        SerialKind kind2 = serialDescriptorCarrierDescriptor.getKind();
        if ((kind2 instanceof PrimitiveKind) || Intrinsics.areEqual(kind2, SerialKind.ENUM.INSTANCE)) {
            Json json4 = getJson();
            if (jsonElementD instanceof JsonObject) {
                return new JsonTreeMapDecoder(json4, (JsonObject) jsonElementD);
            }
            throw JsonExceptionsKt.JsonDecodingException(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class) + " as the serialized body of " + descriptor.getSerialName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementD.getClass()));
        }
        if (!json3.getConfiguration().getAllowStructuredMapKeys()) {
            throw JsonExceptionsKt.InvalidKeyKindException(serialDescriptorCarrierDescriptor);
        }
        Json json5 = getJson();
        if (jsonElementD instanceof JsonArray) {
            return new JsonTreeListDecoder(json5, (JsonArray) jsonElementD);
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonArray.class) + " as the serialized body of " + descriptor.getSerialName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementD.getClass()));
    }

    @NotNull
    public abstract JsonElement c(@NotNull String tag);

    @Override // kotlin.reflect.internal.NamedValueDecoder
    @NotNull
    public String composeName(@NotNull String parentName, @NotNull String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    public final JsonElement d() {
        JsonElement jsonElementC;
        String currentTagOrNull = getCurrentTagOrNull();
        return (currentTagOrNull == null || (jsonElementC = c(currentTagOrNull)) == null) ? getValue() : jsonElementC;
    }

    @Override // kotlin.reflect.json.JsonDecoder
    @NotNull
    public JsonElement decodeJsonElement() {
        return d();
    }

    @Override // kotlin.reflect.internal.TaggedDecoder, kotlin.reflect.encoding.Decoder
    public boolean decodeNotNullMark() {
        return !(d() instanceof JsonNull);
    }

    @Override // kotlin.reflect.internal.TaggedDecoder, kotlin.reflect.encoding.Decoder
    public <T> T decodeSerializableValue(@NotNull DeserializationStrategy<T> deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) PolymorphicKt.decodeSerializableValuePolymorphic(this, deserializer);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // kotlin.reflect.internal.TaggedDecoder
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean decodeTaggedBoolean(@NotNull String tag) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonPrimitive jsonPrimitiveR = r(tag);
        if (!getJson().getConfiguration().getIsLenient() && b(jsonPrimitiveR, "boolean").getIsString()) {
            throw JsonExceptionsKt.JsonDecodingException(-1, "Boolean literal for key '" + tag + "' should be unquoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", d().toString());
        }
        try {
            Boolean booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitiveR);
            if (booleanOrNull != null) {
                return booleanOrNull.booleanValue();
            }
            throw new IllegalArgumentException();
        } catch (IllegalArgumentException unused) {
            t("boolean");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.reflect.internal.TaggedDecoder, kotlin.reflect.encoding.CompositeDecoder
    public void endStructure(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // kotlin.reflect.internal.TaggedDecoder
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public byte decodeTaggedByte(@NotNull String tag) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            int i = JsonElementKt.getInt(r(tag));
            Byte bValueOf = (-128 > i || i > 127) ? null : Byte.valueOf((byte) i);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            t("byte");
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            t("byte");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // kotlin.reflect.internal.TaggedDecoder
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public char decodeTaggedChar(@NotNull String tag) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            return StringsKt.single(r(tag).getContent());
        } catch (IllegalArgumentException unused) {
            t("char");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.reflect.json.JsonDecoder
    @NotNull
    public Json getJson() {
        return this.json;
    }

    @Override // kotlin.reflect.internal.TaggedDecoder, kotlin.reflect.encoding.Decoder, kotlin.reflect.encoding.CompositeDecoder
    @NotNull
    public SerializersModule getSerializersModule() {
        return getJson().getSerializersModule();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // kotlin.reflect.internal.TaggedDecoder
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public double decodeTaggedDouble(@NotNull String tag) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            double d = JsonElementKt.getDouble(r(tag));
            if (getJson().getConfiguration().getAllowSpecialFloatingPointValues() || !(Double.isInfinite(d) || Double.isNaN(d))) {
                return d;
            }
            throw JsonExceptionsKt.InvalidFloatingPointDecoded(Double.valueOf(d), tag, d().toString());
        } catch (IllegalArgumentException unused) {
            t("double");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.reflect.internal.TaggedDecoder
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int decodeTaggedEnum(@NotNull String tag, @NotNull SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return JsonNamesMapKt.getJsonNameIndexOrThrow$default(enumDescriptor, getJson(), r(tag).getContent(), null, 4, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // kotlin.reflect.internal.TaggedDecoder
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public float decodeTaggedFloat(@NotNull String tag) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            float f = JsonElementKt.getFloat(r(tag));
            if (getJson().getConfiguration().getAllowSpecialFloatingPointValues() || !(Float.isInfinite(f) || Float.isNaN(f))) {
                return f;
            }
            throw JsonExceptionsKt.InvalidFloatingPointDecoded(Float.valueOf(f), tag, d().toString());
        } catch (IllegalArgumentException unused) {
            t("float");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.reflect.internal.TaggedDecoder
    @NotNull
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Decoder decodeTaggedInline(@NotNull String tag, @NotNull SerialDescriptor inlineDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        return StreamingJsonEncoderKt.isUnsignedNumber(inlineDescriptor) ? new JsonDecoderForUnsignedTypes(new StringJsonLexer(r(tag).getContent()), getJson()) : super.decodeTaggedInline(tag, inlineDescriptor);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // kotlin.reflect.internal.TaggedDecoder
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public int decodeTaggedInt(@NotNull String tag) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            return JsonElementKt.getInt(r(tag));
        } catch (IllegalArgumentException unused) {
            t("int");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // kotlin.reflect.internal.TaggedDecoder
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public long decodeTaggedLong(@NotNull String tag) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            return JsonElementKt.getLong(r(tag));
        } catch (IllegalArgumentException unused) {
            t("long");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.reflect.internal.TaggedDecoder
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public boolean decodeTaggedNotNullMark(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return c(tag) != JsonNull.INSTANCE;
    }

    @Override // kotlin.reflect.internal.TaggedDecoder
    @Nullable
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Void decodeTaggedNull(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // kotlin.reflect.internal.TaggedDecoder
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public short decodeTaggedShort(@NotNull String tag) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            int i = JsonElementKt.getInt(r(tag));
            Short shValueOf = (-32768 > i || i > 32767) ? null : Short.valueOf((short) i);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            t("short");
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            t("short");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.reflect.internal.TaggedDecoder
    @NotNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public String decodeTaggedString(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonPrimitive jsonPrimitiveR = r(tag);
        if (getJson().getConfiguration().getIsLenient() || b(jsonPrimitiveR, "string").getIsString()) {
            if (jsonPrimitiveR instanceof JsonNull) {
                throw JsonExceptionsKt.JsonDecodingException(-1, "Unexpected 'null' value instead of string literal", d().toString());
            }
            return jsonPrimitiveR.getContent();
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, "String literal for key '" + tag + "' should be quoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", d().toString());
    }

    @NotNull
    public final JsonPrimitive r(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementC = c(tag);
        JsonPrimitive jsonPrimitive = jsonElementC instanceof JsonPrimitive ? (JsonPrimitive) jsonElementC : null;
        if (jsonPrimitive != null) {
            return jsonPrimitive;
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, "Expected JsonPrimitive at " + tag + ", found " + jsonElementC, d().toString());
    }

    @NotNull
    /* JADX INFO: renamed from: s, reason: from getter */
    public JsonElement getValue() {
        return this.value;
    }

    public final Void t(String primitive) {
        throw JsonExceptionsKt.JsonDecodingException(-1, "Failed to parse '" + primitive + '\'', d().toString());
    }

    public AbstractJsonTreeDecoder(Json json, JsonElement jsonElement) {
        this.json = json;
        this.value = jsonElement;
        this.configuration = getJson().getConfiguration();
    }
}
