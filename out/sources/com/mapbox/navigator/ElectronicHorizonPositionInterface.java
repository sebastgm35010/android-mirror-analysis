package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface ElectronicHorizonPositionInterface {
    @NonNull
    GraphPosition position();

    @NonNull
    ElectronicHorizon tree();

    @NonNull
    ElectronicHorizonResultType type();
}
