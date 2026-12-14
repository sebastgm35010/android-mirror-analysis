package com.mapbox.common;

import com.mapbox.common.core.module.CommonSingletonModuleProvider;

/* JADX INFO: loaded from: classes5.dex */
class PlatformHttpService {
    PlatformHttpService() {
    }

    public static HttpServiceInterface createPlatformHttpService() {
        return CommonSingletonModuleProvider.INSTANCE.createHttpService();
    }
}
