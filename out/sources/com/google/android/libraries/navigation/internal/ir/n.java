package com.google.android.libraries.navigation.internal.ir;

/* JADX INFO: loaded from: classes4.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.it.a f26738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l f26739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ o f26740c;

    public n(o oVar, com.google.android.libraries.navigation.internal.it.a aVar, l lVar) {
        this.f26738a = aVar;
        this.f26739b = lVar;
        this.f26740c = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i.h(this.f26738a, this.f26739b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("{event:{");
        sb.append(this.f26738a);
        sb.append("}, handler:{");
        sb.append(this.f26739b);
        sb.append("}}");
        return sb.toString();
    }
}
