package com.google.android.libraries.navigation.internal.ps;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class bi implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bj f32524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bh f32525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f32529f;

    public bi(bj bjVar, com.google.android.libraries.geo.mapcore.api.model.ap apVar, int i7, int i8) {
        this.f32524a = bjVar;
        com.google.android.libraries.navigation.internal.ya.ar.a(i8 >= 0);
        this.f32525b = new bh(bjVar, apVar, bjVar.a(0));
        this.f32526c = 0;
        this.f32527d = i8;
        this.f32528e = -1;
        this.f32529f = -1;
        b();
    }

    private final void b() {
        int i7 = this.f32528e;
        int i8 = this.f32527d;
        if (i7 < i8 && i7 < this.f32529f) {
            this.f32528e = i7 + 1;
            return;
        }
        if (i7 < i8) {
            bh bhVar = this.f32525b;
            if (bhVar.hasNext()) {
                int iB = this.f32524a.b(bhVar.next().intValue());
                this.f32528e = Math.max(iB, 0);
                this.f32529f = Math.min(iB + 8, this.f32524a.f32532c.e() - 1);
                return;
            }
        }
        this.f32528e = -1;
        this.f32529f = -1;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Integer next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException();
        }
        int i7 = this.f32528e;
        b();
        return Integer.valueOf(i7);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32528e >= 0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
