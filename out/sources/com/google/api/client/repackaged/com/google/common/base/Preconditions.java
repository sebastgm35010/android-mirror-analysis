package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import com.google.api.client.repackaged.com.google.common.annotations.VisibleForTesting;
import com.mapbox.search.result.SearchAddress;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
public final class Preconditions {
    private Preconditions() {
    }

    private static String badElementIndex(int i7, int i8, String str) {
        if (i7 < 0) {
            return format("%s (%s) must not be negative", str, Integer.valueOf(i7));
        }
        if (i8 >= 0) {
            return format("%s (%s) must be less than size (%s)", str, Integer.valueOf(i7), Integer.valueOf(i8));
        }
        throw new IllegalArgumentException("negative size: " + i8);
    }

    private static String badPositionIndex(int i7, int i8, String str) {
        if (i7 < 0) {
            return format("%s (%s) must not be negative", str, Integer.valueOf(i7));
        }
        if (i8 >= 0) {
            return format("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i7), Integer.valueOf(i8));
        }
        throw new IllegalArgumentException("negative size: " + i8);
    }

    private static String badPositionIndexes(int i7, int i8, int i9) {
        if (i7 < 0 || i7 > i9) {
            return badPositionIndex(i7, i9, "start index");
        }
        return (i8 < 0 || i8 > i9) ? badPositionIndex(i8, i9, "end index") : format("end index (%s) must not be less than start index (%s)", Integer.valueOf(i8), Integer.valueOf(i7));
    }

    public static void checkArgument(boolean z6) {
        if (!z6) {
            throw new IllegalArgumentException();
        }
    }

    public static int checkElementIndex(int i7, int i8) {
        return checkElementIndex(i7, i8, "index");
    }

    public static <T> T checkNotNull(T t6) {
        t6.getClass();
        return t6;
    }

    public static int checkPositionIndex(int i7, int i8) {
        return checkPositionIndex(i7, i8, "index");
    }

    public static void checkPositionIndexes(int i7, int i8, int i9) {
        if (i7 < 0 || i8 < i7 || i8 > i9) {
            throw new IndexOutOfBoundsException(badPositionIndexes(i7, i8, i9));
        }
    }

    public static void checkState(boolean z6) {
        if (!z6) {
            throw new IllegalStateException();
        }
    }

    @VisibleForTesting
    static String format(String str, @Nullable Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        StringBuilder sb = new StringBuilder(strValueOf.length() + (objArr.length * 16));
        int i7 = 0;
        int i8 = 0;
        while (i7 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i8)) != -1) {
            sb.append(strValueOf.substring(i8, iIndexOf));
            sb.append(objArr[i7]);
            i8 = iIndexOf + 2;
            i7++;
        }
        sb.append(strValueOf.substring(i8));
        if (i7 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i7]);
            for (int i9 = i7 + 1; i9 < objArr.length; i9++) {
                sb.append(SearchAddress.SEPARATOR);
                sb.append(objArr[i9]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static void checkArgument(boolean z6, @Nullable Object obj) {
        if (!z6) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static int checkElementIndex(int i7, int i8, @Nullable String str) {
        if (i7 < 0 || i7 >= i8) {
            throw new IndexOutOfBoundsException(badElementIndex(i7, i8, str));
        }
        return i7;
    }

    public static <T> T checkNotNull(T t6, @Nullable Object obj) {
        if (t6 != null) {
            return t6;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static int checkPositionIndex(int i7, int i8, @Nullable String str) {
        if (i7 < 0 || i7 > i8) {
            throw new IndexOutOfBoundsException(badPositionIndex(i7, i8, str));
        }
        return i7;
    }

    public static void checkState(boolean z6, @Nullable Object obj) {
        if (!z6) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void checkArgument(boolean z6, @Nullable String str, @Nullable Object... objArr) {
        if (!z6) {
            throw new IllegalArgumentException(format(str, objArr));
        }
    }

    public static <T> T checkNotNull(T t6, @Nullable String str, @Nullable Object... objArr) {
        if (t6 != null) {
            return t6;
        }
        throw new NullPointerException(format(str, objArr));
    }

    public static void checkState(boolean z6, @Nullable String str, @Nullable Object... objArr) {
        if (!z6) {
            throw new IllegalStateException(format(str, objArr));
        }
    }
}
