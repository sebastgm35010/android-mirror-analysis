package com.google.android.exoplayer2.util;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
public final class RepeatModeUtil {
    public static final int REPEAT_TOGGLE_MODE_ALL = 2;
    public static final int REPEAT_TOGGLE_MODE_NONE = 0;
    public static final int REPEAT_TOGGLE_MODE_ONE = 1;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatToggleModes {
    }

    private RepeatModeUtil() {
    }

    public static int getNextRepeatMode(int i7, int i8) {
        for (int i9 = 1; i9 <= 2; i9++) {
            int i10 = (i7 + i9) % 3;
            if (isRepeatModeEnabled(i10, i8)) {
                return i10;
            }
        }
        return i7;
    }

    public static boolean isRepeatModeEnabled(int i7, int i8) {
        if (i7 == 0) {
            return true;
        }
        if (i7 != 1) {
            return i7 == 2 && (i8 & 2) != 0;
        }
        return (i8 & 1) != 0;
    }
}
