package com.google.android.libraries.navigation.internal.aew;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static void a(int i7, int i8, int i9) {
        if (i8 < 0) {
            throw new ArrayIndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i8, "Start index (", ") is negative"));
        }
        if (i8 > i9) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i9, i8, "Start index (", ") is greater than end index (", ")"));
        }
        if (i9 > i7) {
            throw new ArrayIndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i7, i9, "End index (", ") is greater than array length (", ")"));
        }
    }

    public static void b(int i7, int i8, int i9) {
        if (i8 < 0) {
            throw new ArrayIndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i8, "Offset (", ") is negative"));
        }
        if (i9 < 0) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.j(i9, "Length (", ") is negative"));
        }
        if (i9 <= i7 - i8) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException("Last index (" + (((long) i8) + ((long) i9)) + ") is greater than array length (" + i7 + ")");
    }
}
