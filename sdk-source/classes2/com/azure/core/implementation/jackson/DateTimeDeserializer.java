package com.azure.core.implementation.jackson;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalQueries;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class DateTimeDeserializer extends JsonDeserializer<OffsetDateTime> {
    public static final SimpleModule a = new SimpleModule().addDeserializer(OffsetDateTime.class, new DateTimeDeserializer());

    public static SimpleModule d() {
        return a;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OffsetDateTime deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.currentToken() == JsonToken.VALUE_NUMBER_INT) {
            return OffsetDateTime.ofInstant(Instant.ofEpochSecond(jsonParser.getValueAsLong()), ZoneOffset.UTC);
        }
        TemporalAccessor best = DateTimeFormatter.ISO_DATE_TIME.parseBest(jsonParser.getValueAsString(), new a(), new b());
        return best.query(TemporalQueries.offset()) == null ? LocalDateTime.from(best).atOffset(ZoneOffset.UTC) : OffsetDateTime.from(best);
    }
}
