package com.google.android.libraries.navigation.internal.or;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f30173a = new Comparator() { // from class: com.google.android.libraries.navigation.internal.or.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return -Integer.compare(c.a(((d) obj).a()), c.a(((d) obj2).a()));
        }
    };

    int a();
}
