package com.google.android.libraries.navigation.internal.to;

/* JADX INFO: loaded from: classes4.dex */
final class w implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aa f36735a;

    public w(aa aaVar) {
        this.f36735a = aaVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        Boolean bool = (Boolean) mVar.c();
        if (bool == null || this.f36735a.f36656c == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.f36735a.p();
        }
        this.f36735a.f36655b.f23968h = bool.booleanValue();
        this.f36735a.q();
    }
}
