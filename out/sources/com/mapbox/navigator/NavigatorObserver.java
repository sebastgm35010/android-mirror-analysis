package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface NavigatorObserver {
    void onStatus(@NonNull NavigationStatusOrigin navigationStatusOrigin, @NonNull NavigationStatus navigationStatus);
}
