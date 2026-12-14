package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseDataSource implements DataSource {

    @Nullable
    private DataSpec dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<TransferListener> listeners = new ArrayList<>(1);

    protected BaseDataSource(boolean z6) {
        this.isNetwork = z6;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final void addTransferListener(TransferListener transferListener) {
        Assertions.checkNotNull(transferListener);
        if (this.listeners.contains(transferListener)) {
            return;
        }
        this.listeners.add(transferListener);
        this.listenerCount++;
    }

    protected final void bytesTransferred(int i7) {
        DataSpec dataSpec = (DataSpec) Util.castNonNull(this.dataSpec);
        for (int i8 = 0; i8 < this.listenerCount; i8++) {
            this.listeners.get(i8).onBytesTransferred(this, dataSpec, this.isNetwork, i7);
        }
    }

    protected final void transferEnded() {
        DataSpec dataSpec = (DataSpec) Util.castNonNull(this.dataSpec);
        for (int i7 = 0; i7 < this.listenerCount; i7++) {
            this.listeners.get(i7).onTransferEnd(this, dataSpec, this.isNetwork);
        }
        this.dataSpec = null;
    }

    protected final void transferInitializing(DataSpec dataSpec) {
        for (int i7 = 0; i7 < this.listenerCount; i7++) {
            this.listeners.get(i7).onTransferInitializing(this, dataSpec, this.isNetwork);
        }
    }

    protected final void transferStarted(DataSpec dataSpec) {
        this.dataSpec = dataSpec;
        for (int i7 = 0; i7 < this.listenerCount; i7++) {
            this.listeners.get(i7).onTransferStart(this, dataSpec, this.isNetwork);
        }
    }
}
