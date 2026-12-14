package com.google.api.client.testing.util;

import com.google.api.client.util.BackOff;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@Beta
public class MockBackOff implements BackOff {
    private long backOffMillis;
    private int maxTries = 10;
    private int numTries;

    public final int getMaxTries() {
        return this.numTries;
    }

    public final int getNumberOfTries() {
        return this.numTries;
    }

    @Override // com.google.api.client.util.BackOff
    public long nextBackOffMillis() throws IOException {
        int i7 = this.numTries;
        if (i7 < this.maxTries) {
            long j7 = this.backOffMillis;
            if (j7 != -1) {
                this.numTries = i7 + 1;
                return j7;
            }
        }
        return -1L;
    }

    @Override // com.google.api.client.util.BackOff
    public void reset() throws IOException {
        this.numTries = 0;
    }

    public MockBackOff setBackOffMillis(long j7) {
        Preconditions.checkArgument(j7 == -1 || j7 >= 0);
        this.backOffMillis = j7;
        return this;
    }

    public MockBackOff setMaxTries(int i7) {
        Preconditions.checkArgument(i7 >= 0);
        this.maxTries = i7;
        return this;
    }
}
