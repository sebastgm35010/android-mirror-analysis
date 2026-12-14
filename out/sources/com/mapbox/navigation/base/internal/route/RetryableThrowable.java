package com.mapbox.navigation.base.internal.route;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "replace by a boolean filed in RouterFailure")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/base/internal/route/RetryableThrowable;", "", "()V", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RetryableThrowable extends Throwable {
    public RetryableThrowable() {
        super("It makes sense to retry in case of that error");
    }
}
