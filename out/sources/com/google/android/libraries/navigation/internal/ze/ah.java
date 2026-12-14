package com.google.android.libraries.navigation.internal.ze;

/* JADX INFO: loaded from: classes4.dex */
final class ah implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aj f42295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f42296b;

    public ah(aj ajVar, s sVar) {
        this.f42295a = ajVar;
        this.f42296b = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.s
    public final bh a() throws Exception {
        return !this.f42295a.compareAndSet(ai.NOT_RUN, ai.STARTED) ? ax.e() : this.f42296b.a();
    }

    public final String toString() {
        return this.f42296b.toString();
    }
}
