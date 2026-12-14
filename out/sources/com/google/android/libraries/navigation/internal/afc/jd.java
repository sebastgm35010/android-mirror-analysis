package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class jd extends jj implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jn f20005a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final jh f20006h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd(jn jnVar) {
        super(jnVar);
        this.f20005a = jnVar;
        this.f20006h = new jh(jnVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.jj
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        jh jhVar = this.f20006h;
        jhVar.f20010a = i7;
        obj.accept(jhVar);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final jh next() {
        jh jhVar = this.f20006h;
        jhVar.f20010a = c();
        return jhVar;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.d(consumer);
    }
}
