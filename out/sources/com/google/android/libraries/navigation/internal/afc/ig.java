package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class ig extends im implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ iq f19963a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ik f19964h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig(iq iqVar) {
        super(iqVar);
        this.f19963a = iqVar;
        this.f19964h = new ik(iqVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.im
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ik ikVar = this.f19964h;
        ikVar.f19968a = i7;
        ((Consumer) obj).accept(ikVar);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ik next() {
        ik ikVar = this.f19964h;
        ikVar.f19968a = c();
        return ikVar;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }
}
