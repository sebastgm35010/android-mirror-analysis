package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fc extends fk implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fo f19831a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private fi f19832h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc(fo foVar) {
        super(foVar);
        this.f19831a = foVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.fk
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        fi fiVar = new fi(this.f19831a, i7);
        this.f19832h = fiVar;
        obj.accept(fiVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.c(consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        fi fiVar = new fi(this.f19831a, b());
        this.f19832h = fiVar;
        return fiVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.fk, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19832h.f19839a = -1;
    }
}
