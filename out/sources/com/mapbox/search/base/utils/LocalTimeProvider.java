package com.mapbox.search.base.utils;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/mapbox/search/base/utils/LocalTimeProvider;", "Lcom/mapbox/search/base/utils/TimeProvider;", "()V", "currentTimeMillis", "", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocalTimeProvider implements TimeProvider {
    @Override // com.mapbox.search.base.utils.TimeProvider
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
