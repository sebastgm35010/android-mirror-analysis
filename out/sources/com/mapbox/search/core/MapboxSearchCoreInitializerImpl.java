package com.mapbox.search.core;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.startup.Initializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import com.mapbox.common.core.module.CommonSingletonModuleProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MapboxSearchCoreInitializerImpl implements Initializer<Boolean> {
    @Override // androidx.startup.Initializer
    @NonNull
    public List<Class<? extends Initializer<?>>> dependencies() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(MapboxSDKCommonInitializerImpl.class);
        return arrayList;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.startup.Initializer
    @NonNull
    public Boolean create(@NonNull Context context) {
        CommonSingletonModuleProvider.INSTANCE.getLoaderInstance().load("SearchCore");
        return Boolean.TRUE;
    }
}
