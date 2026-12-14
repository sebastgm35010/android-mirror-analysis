package com.google.android.libraries.navigation.internal.aal;

/* JADX INFO: loaded from: classes4.dex */
final class ap implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ar f7726a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ float f7728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ as f7729d;

    public ap(as asVar, float f7) {
        this.f7728c = f7;
        this.f7729d = asVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        float height = (this.f7728c / awVar.g().getHeight()) * 6.0f;
        this.f7727b = height;
        this.f7726a = this.f7729d.B(awVar, height, null, 0);
    }
}
