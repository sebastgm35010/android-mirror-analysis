package com.mapbox.navigation.base.route;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\"\u001d\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0004¨\u0006\u0005"}, d2 = {"isRetryable", "", "", "Lcom/mapbox/navigation/base/route/RouterFailure;", "(Ljava/util/List;)Z", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RouterExKt {
    public static final boolean isRetryable(@Nullable List<RouterFailure> list) {
        if (list == null) {
            return false;
        }
        List<RouterFailure> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((RouterFailure) it.next()).isRetryable()) {
                return true;
            }
        }
        return false;
    }
}
