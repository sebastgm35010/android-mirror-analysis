package com.mapbox.common;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface SdkInfoRegistryInterface {
    @NonNull
    List<SdkInformation> getSdkInformation();

    void registerSdkInformation(@NonNull SdkInformation sdkInformation);
}
