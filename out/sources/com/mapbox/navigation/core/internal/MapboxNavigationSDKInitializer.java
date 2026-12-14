package com.mapbox.navigation.core.internal;

import androidx.startup.Initializer;
import com.mapbox.common.BaseMapboxInitializer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/internal/MapboxNavigationSDKInitializer;", "Lcom/mapbox/common/BaseMapboxInitializer;", "Lcom/mapbox/navigation/core/internal/MapboxNavigationSDK;", "()V", "initializerClass", "Ljava/lang/Class;", "Lcom/mapbox/navigation/core/internal/MapboxNavigationSDKInitializerImpl;", "getInitializerClass", "()Ljava/lang/Class;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationSDKInitializer extends BaseMapboxInitializer<MapboxNavigationSDK> {

    @NotNull
    private final Class<MapboxNavigationSDKInitializerImpl> initializerClass = MapboxNavigationSDKInitializerImpl.class;

    @Override // com.mapbox.common.BaseMapboxInitializer
    @NotNull
    public Class<? extends Initializer<MapboxNavigationSDK>> getInitializerClass() {
        return this.initializerClass;
    }
}
