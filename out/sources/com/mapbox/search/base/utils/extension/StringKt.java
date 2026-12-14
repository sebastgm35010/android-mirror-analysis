package com.mapbox.search.base.utils.extension;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0001¨\u0006\u0002"}, d2 = {"nullIfEmpty", "", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class StringKt {
    @Nullable
    public static final String nullIfEmpty(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }
}
