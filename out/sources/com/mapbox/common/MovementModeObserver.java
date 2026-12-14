package com.mapbox.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface MovementModeObserver {
    void onMovementModeChanged(@NonNull MovementInfo movementInfo);

    void onMovementModeError(@NonNull String str);
}
