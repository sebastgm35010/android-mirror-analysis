package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public enum BoundType {
    OPEN(false),
    CLOSED(true);

    final boolean inclusive;

    BoundType(boolean z6) {
        this.inclusive = z6;
    }

    static BoundType forBoolean(boolean z6) {
        return z6 ? CLOSED : OPEN;
    }
}
