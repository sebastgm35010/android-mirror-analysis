package com.google.android.libraries.navigation.internal.afc;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f19890a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object[] f19891b = new Object[0];

    public static void a(Object[] objArr, int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.b(objArr.length, i7, i8);
    }

    public static void b(Object[] objArr) {
        d(objArr, objArr.length);
    }

    public static void c(Object[] objArr, Comparator comparator) {
        e(objArr, objArr.length, comparator);
    }

    public static void d(Object[] objArr, int i7) {
        Arrays.sort(objArr, 0, i7);
    }

    public static void e(Object[] objArr, int i7, Comparator comparator) {
        Arrays.sort(objArr, 0, i7, comparator);
    }
}
