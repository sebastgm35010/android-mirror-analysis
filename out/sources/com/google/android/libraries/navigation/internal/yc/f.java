package com.google.android.libraries.navigation.internal.yc;

import com.mapbox.search.result.SearchAddress;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class f extends dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set f39882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g f39883b;

    public f(g gVar) {
        this.f39883b = gVar;
        this.f39882a = gVar.f39918b.keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dm, com.google.android.libraries.navigation.internal.yc.db
    /* JADX INFO: renamed from: a */
    protected final /* synthetic */ Collection aF() {
        return this.f39882a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f39882a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dm
    /* JADX INFO: renamed from: b */
    protected final Set aF() {
        return this.f39882a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new jk(this.f39883b.entrySet().iterator());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return f();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dk
    public final String toString() {
        StringBuilder sbA = bp.a(size());
        sbA.append('[');
        boolean z6 = true;
        for (Object obj : this) {
            if (!z6) {
                sbA.append(SearchAddress.SEPARATOR);
            }
            z6 = false;
            if (obj == this) {
                sbA.append("(this Collection)");
            } else {
                sbA.append(obj);
            }
        }
        sbA.append(']');
        return sbA.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        return lf.a(this, objArr);
    }
}
