package com.google.android.libraries.navigation.internal.yc;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
final class z extends x implements ListIterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ aa f40241d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(aa aaVar) {
        super(aaVar);
        this.f40241d = aaVar;
    }

    private final ListIterator b() {
        a();
        return (ListIterator) this.f40233a;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        boolean zIsEmpty = this.f40241d.isEmpty();
        b().add(obj);
        aa aaVar = this.f40241d;
        aaVar.f39718f.f39723b++;
        if (zIsEmpty) {
            aaVar.a();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(aa aaVar, int i7) {
        super(aaVar, aaVar.d().listIterator(i7));
        this.f40241d = aaVar;
    }
}
