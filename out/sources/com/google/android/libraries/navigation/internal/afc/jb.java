package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class jb extends jj implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jn f20002a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private jh f20003h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb(jn jnVar) {
        super(jnVar);
        this.f20002a = jnVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.jj
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        jh jhVar = new jh(this.f20002a, i7);
        this.f20003h = jhVar;
        obj.accept(jhVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.d(consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        jh jhVar = new jh(this.f20002a, c());
        this.f20003h = jhVar;
        return jhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.jj, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f20003h.f20010a = -1;
    }
}
