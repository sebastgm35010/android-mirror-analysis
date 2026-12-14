package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.yc.fu;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class et {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.aa f31794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fu f31796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f31797d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final fu f31798e;

    public et(com.google.android.libraries.navigation.internal.nu.aa aaVar, Set set, Set set2) {
        this.f31794a = aaVar;
        this.f31795b = set.size();
        this.f31796c = fu.n(set);
        this.f31798e = fu.n(set2);
    }
}
