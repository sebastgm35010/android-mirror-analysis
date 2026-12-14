package com.google.android.gms.common.data;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface DataBufferObserver {

    public interface Observable {
        void addObserver(@NonNull DataBufferObserver dataBufferObserver);

        void removeObserver(@NonNull DataBufferObserver dataBufferObserver);
    }

    void onDataChanged();

    void onDataRangeChanged(int i7, int i8);

    void onDataRangeInserted(int i7, int i8);

    void onDataRangeMoved(int i7, int i8, int i9);

    void onDataRangeRemoved(int i7, int i8);
}
