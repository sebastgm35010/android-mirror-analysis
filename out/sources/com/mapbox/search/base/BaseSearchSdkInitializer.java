package com.mapbox.search.base;

import androidx.startup.Initializer;
import com.mapbox.common.BaseMapboxInitializer;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mapbox/search/base/BaseSearchSdkInitializer;", "Lcom/mapbox/common/BaseMapboxInitializer;", "", "()V", "initializerClass", "Ljava/lang/Class;", "Lcom/mapbox/search/base/BaseSearchSdkInitializerImpl;", "getInitializerClass", "()Ljava/lang/Class;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BaseSearchSdkInitializer extends BaseMapboxInitializer<Unit> {

    @NotNull
    private final Class<BaseSearchSdkInitializerImpl> initializerClass = BaseSearchSdkInitializerImpl.class;

    @Override // com.mapbox.common.BaseMapboxInitializer
    @NotNull
    public Class<? extends Initializer<Unit>> getInitializerClass() {
        return this.initializerClass;
    }
}
