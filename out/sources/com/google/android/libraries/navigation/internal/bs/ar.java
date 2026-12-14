package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends AbstractList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f20925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final List f20926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20927c = -1;

    static {
        int i7 = er.f39868d;
        f20925a = new ar(lr.f40142a);
    }

    protected ar(List list) {
        this.f20926b = list;
    }

    public final Object a() {
        if (this.f20927c != -1) {
            return get(0);
        }
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        return this.f20926b.get(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((lr) this.f20926b).f40144c;
    }
}
