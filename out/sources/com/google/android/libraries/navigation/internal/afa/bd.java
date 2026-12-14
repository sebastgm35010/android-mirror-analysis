package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gv;
import com.google.android.libraries.navigation.internal.afc.gw;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bd extends bc implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ be f19074a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(be beVar) {
        super(beVar);
        this.f19074a = beVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bc
    public final /* bridge */ /* synthetic */ void aM(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19074a.f19076b[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        gv.a();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f19074a.f19076b[g()];
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        return this.f19074a.f19076b[h()];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        gv.c();
    }
}
