package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.dm;
import com.google.android.libraries.navigation.internal.yc.gx;
import com.google.android.libraries.navigation.internal.yc.lf;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class c extends dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f42155a;

    public c(Set set) {
        this.f42155a = set;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dm, com.google.android.libraries.navigation.internal.yc.db
    /* JADX INFO: renamed from: a */
    protected final /* synthetic */ Collection aF() {
        return this.f42155a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f42155a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dm
    /* JADX INFO: renamed from: b */
    protected final Set aF() {
        return this.f42155a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return gx.d(this.f42155a.iterator(), new aa() { // from class: com.google.android.libraries.navigation.internal.yz.a
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                ar.q(entry);
                return new b(entry);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return f();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        return lf.a(this, objArr);
    }
}
