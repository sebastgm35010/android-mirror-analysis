package com.mapbox.common;

import com.mapbox.common.core.module.CommonSingletonModuleProvider;

/* JADX INFO: loaded from: classes5.dex */
class PlatformUploadService {
    PlatformUploadService() {
    }

    public static UploadServiceInterface createPlatformUploadService() {
        return CommonSingletonModuleProvider.INSTANCE.createUploadService();
    }
}
