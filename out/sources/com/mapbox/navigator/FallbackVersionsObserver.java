package com.mapbox.navigator;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface FallbackVersionsObserver {
    void onCanReturnToLatest(@NonNull String str);

    void onFallbackVersionsFound(@NonNull List<String> list);
}
