package com.squareup.moshi;

import java.io.IOException;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class Rfc3339DateJsonAdapter extends JsonAdapter<Date> {
    public final com.squareup.moshi.adapters.Rfc3339DateJsonAdapter a = new com.squareup.moshi.adapters.Rfc3339DateJsonAdapter();

    @Override // com.squareup.moshi.JsonAdapter
    public Date fromJson(JsonReader jsonReader) throws IOException {
        return this.a.fromJson(jsonReader);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(JsonWriter jsonWriter, Date date) throws IOException {
        this.a.toJson(jsonWriter, date);
    }
}
