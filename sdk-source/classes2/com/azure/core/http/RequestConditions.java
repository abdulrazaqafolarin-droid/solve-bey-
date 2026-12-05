package com.azure.core.http;

import java.time.OffsetDateTime;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class RequestConditions extends MatchConditions {
    public OffsetDateTime c;
    public OffsetDateTime d;

    public OffsetDateTime getIfModifiedSince() {
        return this.c;
    }

    public OffsetDateTime getIfUnmodifiedSince() {
        return this.d;
    }

    public RequestConditions setIfModifiedSince(OffsetDateTime offsetDateTime) {
        this.c = offsetDateTime;
        return this;
    }

    public RequestConditions setIfUnmodifiedSince(OffsetDateTime offsetDateTime) {
        this.d = offsetDateTime;
        return this;
    }

    @Override // com.azure.core.http.MatchConditions
    public RequestConditions setIfMatch(String str) {
        super.setIfMatch(str);
        return this;
    }

    @Override // com.azure.core.http.MatchConditions
    public RequestConditions setIfNoneMatch(String str) {
        super.setIfNoneMatch(str);
        return this;
    }
}
