package com.mapbox.navigation.utils.internal;

import com.mapbox.common.HttpServiceFactory;
import com.mapbox.common.HttpServiceInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/utils/internal/HttpServiceFactoryWrapper;", "", "()V", "getInstance", "Lcom/mapbox/common/HttpServiceInterface;", "libnavigation-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HttpServiceFactoryWrapper {

    @NotNull
    public static final HttpServiceFactoryWrapper INSTANCE = new HttpServiceFactoryWrapper();

    private HttpServiceFactoryWrapper() {
    }

    @NotNull
    public final HttpServiceInterface getInstance() {
        HttpServiceInterface httpServiceFactory = HttpServiceFactory.getInstance();
        Intrinsics.i(httpServiceFactory, "getInstance()");
        return httpServiceFactory;
    }
}
