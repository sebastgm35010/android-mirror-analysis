package com.google.android.libraries.navigation.internal.xt;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f39330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f39331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ab f39332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f39333d = new HashMap(0);

    public ab(int i7, int i8) {
        if (i7 > i8) {
            throw new IllegalArgumentException();
        }
        this.f39330a = i7;
        this.f39331b = i8;
        this.f39332c = null;
    }

    public final String toString() {
        return "Node" + System.identityHashCode(this);
    }
}
