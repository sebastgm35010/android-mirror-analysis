package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface Experimental {
    void generateEh360(double d7, @NonNull GenerateEh360Callback generateEh360Callback);

    @Nullable
    EdgeAdasAttributes getAdasAttributes(long j7);

    void updateETCGateInfo(@NonNull ETCGateInfo eTCGateInfo);
}
