package com.google.android.libraries.navigation.internal.afc;

import com.mapbox.search.result.SearchAddress;
import java.util.AbstractCollection;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ad extends AbstractCollection implements kx {
    protected ad() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract gi iterator();

    public /* synthetic */ hj b() {
        throw null;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return b();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = new StringBuilder();
        gi it = iterator();
        int size = size();
        sb.append("{");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            size--;
            Object next = it.next();
            if (this == next) {
                sb.append("(this collection)");
            } else {
                sb.append(String.valueOf(next));
            }
            z6 = false;
        }
        sb.append("}");
        return sb.toString();
    }
}
