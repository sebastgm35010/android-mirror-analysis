package com.google.android.libraries.navigation.internal.vv;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38087a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38088b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f38089c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f38090d = null;

    public final Object a(b bVar) {
        if (bVar == null) {
            throw new NoSuchElementException();
        }
        this.f38087a--;
        this.f38088b++;
        b bVar2 = bVar.f38086c;
        b bVar3 = bVar.f38085b;
        if (bVar2 != null) {
            bVar2.f38085b = bVar3;
        } else {
            this.f38089c = bVar3;
        }
        b bVar4 = bVar.f38085b;
        if (bVar4 != null) {
            bVar4.f38086c = bVar2;
        } else {
            this.f38090d = bVar2;
        }
        bVar.f38085b = null;
        bVar.f38086c = null;
        return bVar.f38084a;
    }

    public final Object b() {
        return a(this.f38090d);
    }

    public final boolean c(b bVar) {
        return bVar.f38086c == null && this.f38089c != bVar && bVar.f38085b == null && this.f38090d != bVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new a(this);
    }
}
