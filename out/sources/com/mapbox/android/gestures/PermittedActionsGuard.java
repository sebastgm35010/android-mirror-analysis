package com.mapbox.android.gestures;

import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes5.dex */
class PermittedActionsGuard {
    private static final int BITS_PER_PERMITTED_ACTION = 8;
    private static final int NO_ACTION_PERMITTED = 255;
    private static final int PERMITTED_ACTION_MASK = 255;

    PermittedActionsGuard() {
    }

    private long updatePermittedActions(@IntRange(from = 0) int i7, @IntRange(from = 0) int i8) {
        if (i8 == 0) {
            return 0L;
        }
        if (Math.abs(i7 - i8) > 1) {
            return 255L;
        }
        if (i7 > i8) {
            return 5L;
        }
        if (i7 < i8) {
            return 255L;
        }
        return ((i7 == 1 ? 1L : 6L) << 8) + 2;
    }

    boolean isMissingActions(int i7, @IntRange(from = 0) int i8, @IntRange(from = 0) int i9) {
        long jUpdatePermittedActions = updatePermittedActions(i8, i9);
        long j7 = i7;
        if (j7 == jUpdatePermittedActions) {
            return false;
        }
        while (jUpdatePermittedActions != 0) {
            if (j7 == (255 & jUpdatePermittedActions)) {
                return false;
            }
            jUpdatePermittedActions >>= 8;
        }
        return true;
    }
}
