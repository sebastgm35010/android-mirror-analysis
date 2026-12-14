package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.go;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class cg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f31615a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f31616b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f31617c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f31618d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f31619e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f31620f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f31621g = new HashSet();

    public final com.google.android.libraries.navigation.internal.nu.ad a() {
        fu.m(go.b(this.f31615a, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.pf.cf
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((ej) obj).n();
            }
        }));
        fu.m(go.b(this.f31616b, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.pf.cf
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((ej) obj).n();
            }
        }));
        fu.m(go.b(this.f31617c, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.pf.cf
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((ej) obj).n();
            }
        }));
        fu.m(go.b(this.f31618d, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.pf.cf
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((ej) obj).n();
            }
        }));
        fu.m(go.b(this.f31619e, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.pf.cf
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((ej) obj).n();
            }
        }));
        fu.m(go.b(this.f31621g, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.pf.cf
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((ej) obj).n();
            }
        }));
        fu.m(go.b(this.f31620f, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.pf.cf
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((ej) obj).n();
            }
        }));
        return new com.google.android.libraries.navigation.internal.nu.ad();
    }

    public final void b() {
        this.f31615a.clear();
        this.f31616b.clear();
        this.f31617c.clear();
        this.f31618d.clear();
        this.f31619e.clear();
        this.f31620f.clear();
        this.f31621g.clear();
    }

    public final void c(ej ejVar, int i7) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            this.f31615a.add(ejVar);
            return;
        }
        if (i8 == 1) {
            this.f31616b.add(ejVar);
            return;
        }
        if (i8 == 2) {
            this.f31617c.add(ejVar);
            return;
        }
        if (i8 == 3) {
            this.f31618d.add(ejVar);
            return;
        }
        if (i8 == 4) {
            this.f31619e.add(ejVar);
        } else if (i8 != 5) {
            this.f31621g.add(ejVar);
        } else {
            this.f31620f.add(ejVar);
        }
    }
}
