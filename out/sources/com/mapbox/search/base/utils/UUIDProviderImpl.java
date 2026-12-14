package com.mapbox.search.base.utils;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/mapbox/search/base/utils/UUIDProviderImpl;", "Lcom/mapbox/search/base/utils/UUIDProvider;", "()V", "generateUUID", "", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UUIDProviderImpl implements UUIDProvider {
    @Override // com.mapbox.search.base.utils.UUIDProvider
    @NotNull
    public String generateUUID() {
        String string = UUID.randomUUID().toString();
        Intrinsics.i(string, "randomUUID().toString()");
        return string;
    }
}
