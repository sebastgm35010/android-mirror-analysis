package com.mapbox.android.core.location;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface LocationEngineCallback<T> {
    void onFailure(@NonNull Exception exc);

    void onSuccess(T t6);
}
