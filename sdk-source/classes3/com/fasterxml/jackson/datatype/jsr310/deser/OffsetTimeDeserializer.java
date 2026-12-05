package com.fasterxml.jackson.datatype.jsr310.deser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.OffsetTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class OffsetTimeDeserializer extends JSR310DateTimeDeserializerBase<OffsetTime> {
    public static final OffsetTimeDeserializer INSTANCE = new OffsetTimeDeserializer();
    private static final long serialVersionUID = 1;

    public OffsetTimeDeserializer() {
        this(DateTimeFormatter.ISO_OFFSET_TIME);
    }

    public OffsetTime _fromString(JsonParser jsonParser, DeserializationContext deserializationContext, String str) throws IOException {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return _fromEmptyString(jsonParser, deserializationContext, strTrim);
        }
        try {
            return OffsetTime.parse(strTrim, this._formatter);
        } catch (DateTimeException e) {
            return (OffsetTime) _handleDateTimeException(deserializationContext, e, strTrim);
        }
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase
    public JSR310DateTimeDeserializerBase<OffsetTime> withShape(JsonFormat.Shape shape) {
        return this;
    }

    public OffsetTimeDeserializer(DateTimeFormatter dateTimeFormatter) {
        super(OffsetTime.class, dateTimeFormatter);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public OffsetTime deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        int i;
        JsonToken jsonToken = JsonToken.VALUE_STRING;
        if (jsonParser.hasToken(jsonToken)) {
            return _fromString(jsonParser, deserializationContext, jsonParser.getText());
        }
        if (jsonParser.isExpectedStartObjectToken()) {
            return _fromString(jsonParser, deserializationContext, deserializationContext.extractScalarFromObject(jsonParser, this, handledType()));
        }
        if (!jsonParser.isExpectedStartArrayToken()) {
            if (jsonParser.hasToken(JsonToken.VALUE_EMBEDDED_OBJECT)) {
                return (OffsetTime) jsonParser.getEmbeddedObject();
            }
            if (jsonParser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
                _throwNoNumericTimestampNeedTimeZone(jsonParser, deserializationContext);
            }
            throw deserializationContext.wrongTokenException(jsonParser, handledType(), JsonToken.START_ARRAY, "Expected array or string.");
        }
        JsonToken jsonTokenNextToken = jsonParser.nextToken();
        JsonToken jsonToken2 = JsonToken.VALUE_NUMBER_INT;
        if (jsonTokenNextToken != jsonToken2) {
            JsonToken jsonToken3 = JsonToken.END_ARRAY;
            if (jsonTokenNextToken == jsonToken3) {
                return null;
            }
            if ((jsonTokenNextToken == jsonToken || jsonTokenNextToken == JsonToken.VALUE_EMBEDDED_OBJECT) && deserializationContext.isEnabled(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                OffsetTime offsetTimeDeserialize = deserialize(jsonParser, deserializationContext);
                if (jsonParser.nextToken() != jsonToken3) {
                    handleMissingEndArrayForSingle(jsonParser, deserializationContext);
                }
                return offsetTimeDeserialize;
            }
            deserializationContext.reportInputMismatch(handledType(), "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT", jsonTokenNextToken);
        }
        int intValue = jsonParser.getIntValue();
        int iNextIntValue = jsonParser.nextIntValue(-1);
        if (iNextIntValue == -1) {
            JsonToken currentToken = jsonParser.getCurrentToken();
            if (currentToken == JsonToken.END_ARRAY) {
                return null;
            }
            if (currentToken != jsonToken2) {
                _reportWrongToken(deserializationContext, jsonToken2, "minutes");
            }
            iNextIntValue = jsonParser.getIntValue();
        }
        int i2 = 0;
        if (jsonParser.nextToken() == jsonToken2) {
            int intValue2 = jsonParser.getIntValue();
            if (jsonParser.nextToken() == jsonToken2) {
                int intValue3 = jsonParser.getIntValue();
                if (intValue3 < 1000 && !deserializationContext.isEnabled(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS)) {
                    intValue3 *= 1000000;
                }
                i2 = intValue3;
                jsonParser.nextToken();
            }
            i = i2;
            i2 = intValue2;
        } else {
            i = 0;
        }
        if (jsonParser.getCurrentToken() != jsonToken) {
            throw deserializationContext.wrongTokenException(jsonParser, handledType(), jsonToken, "Expected string for TimeZone after numeric values");
        }
        OffsetTime offsetTimeOf = OffsetTime.of(intValue, iNextIntValue, i2, i, ZoneOffset.of(jsonParser.getText()));
        JsonToken jsonTokenNextToken2 = jsonParser.nextToken();
        JsonToken jsonToken4 = JsonToken.END_ARRAY;
        if (jsonTokenNextToken2 != jsonToken4) {
            _reportWrongToken(deserializationContext, jsonToken4, "timezone");
        }
        return offsetTimeOf;
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase
    public JSR310DateTimeDeserializerBase<OffsetTime> withDateFormat(DateTimeFormatter dateTimeFormatter) {
        return new OffsetTimeDeserializer(dateTimeFormatter);
    }

    public OffsetTimeDeserializer(OffsetTimeDeserializer offsetTimeDeserializer, Boolean bool) {
        super(offsetTimeDeserializer, bool);
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase, com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase
    public OffsetTimeDeserializer withLeniency(Boolean bool) {
        return new OffsetTimeDeserializer(this, bool);
    }
}
