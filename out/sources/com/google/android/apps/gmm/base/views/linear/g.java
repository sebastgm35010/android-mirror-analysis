package com.google.android.apps.gmm.base.views.linear;

import java.util.Comparator;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes3.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Comparator f2333a = Comparator.comparingInt(new ToIntFunction() { // from class: com.google.android.apps.gmm.base.views.linear.c
        @Override // java.util.function.ToIntFunction
        public final int applyAsInt(Object obj) {
            int i7 = g.f2335f;
            return ((g) obj).f2336c;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Comparator f2334b = Comparator.comparingDouble(new ToDoubleFunction() { // from class: com.google.android.apps.gmm.base.views.linear.d
        @Override // java.util.function.ToDoubleFunction
        public final double applyAsDouble(Object obj) {
            int i7 = g.f2335f;
            return ((g) obj).f2337d;
        }
    }).reversed().thenComparing(new Function() { // from class: com.google.android.apps.gmm.base.views.linear.e
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return Integer.valueOf(((g) obj).f2336c);
        }
    }, new Comparator() { // from class: com.google.android.apps.gmm.base.views.linear.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int i7 = g.f2335f;
            return ((Integer) obj).intValue() - ((Integer) obj2).intValue();
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f2335f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f2337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f2338e;
}
