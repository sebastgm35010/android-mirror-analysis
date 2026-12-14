package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fe extends fk implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fo f19834a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final fi f19835h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe(fo foVar) {
        super(foVar);
        this.f19834a = foVar;
        this.f19835h = new fi(foVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.fk
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        fi fiVar = this.f19835h;
        fiVar.f19839a = i7;
        obj.accept(fiVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.c(consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        fi fiVar = this.f19835h;
        fiVar.f19839a = b();
        return fiVar;
    }
}
