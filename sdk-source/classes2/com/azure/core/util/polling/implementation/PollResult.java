package com.azure.core.util.polling.implementation;

import com.azure.core.util.polling.LongRunningOperationStatus;
import com.fasterxml.jackson.annotation.JsonSetter;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class PollResult {
    public LongRunningOperationStatus a;
    public String b;

    public String getResourceLocation() {
        return this.b;
    }

    public LongRunningOperationStatus getStatus() {
        return this.a;
    }

    public PollResult setResourceLocation(String str) {
        this.b = str;
        return this;
    }

    @JsonSetter
    public PollResult setStatus(String str) {
        if (PollingConstants.STATUS_NOT_STARTED.equalsIgnoreCase(str)) {
            this.a = LongRunningOperationStatus.NOT_STARTED;
        } else if (PollingConstants.STATUS_IN_PROGRESS.equalsIgnoreCase(str) || PollingConstants.STATUS_RUNNING.equalsIgnoreCase(str)) {
            this.a = LongRunningOperationStatus.IN_PROGRESS;
        } else if (PollingConstants.STATUS_SUCCEEDED.equalsIgnoreCase(str)) {
            this.a = LongRunningOperationStatus.SUCCESSFULLY_COMPLETED;
        } else if (PollingConstants.STATUS_FAILED.equalsIgnoreCase(str)) {
            this.a = LongRunningOperationStatus.FAILED;
        } else if (PollingConstants.STATUS_CANCELLED.equalsIgnoreCase(str)) {
            this.a = LongRunningOperationStatus.USER_CANCELLED;
        } else {
            this.a = LongRunningOperationStatus.fromString(str, false);
        }
        return this;
    }

    public PollResult setStatus(LongRunningOperationStatus longRunningOperationStatus) {
        this.a = longRunningOperationStatus;
        return this;
    }
}
