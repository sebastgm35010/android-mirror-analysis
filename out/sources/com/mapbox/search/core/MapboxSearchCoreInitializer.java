package com.mapbox.search.core;

import androidx.annotation.NonNull;
import androidx.startup.Initializer;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes7.dex */
public class MapboxSearchCoreInitializer extends BaseMapboxInitializer<Boolean> {
    @Override // com.mapbox.common.BaseMapboxInitializer
    @NonNull
    public Class<? extends Initializer<Boolean>> getInitializerClass() {
        return MapboxSearchCoreInitializerImpl.class;
    }
}
