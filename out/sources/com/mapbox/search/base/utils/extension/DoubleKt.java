package com.mapbox.search.base.utils.extension;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"safeCompareTo", "", "", "other", "(Ljava/lang/Double;Ljava/lang/Double;)Z", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class DoubleKt {
    public static final boolean safeCompareTo(@Nullable Double d7, @Nullable Double d8) {
        if (d7 == null) {
            if (d8 == null) {
                return true;
            }
        } else if (d8 != null && Double.compare(d7.doubleValue(), d8.doubleValue()) == 0) {
            return true;
        }
        return false;
    }
}
