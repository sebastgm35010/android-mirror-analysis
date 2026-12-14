package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class gb extends fb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ge f39923a;

    public gb(ge geVar) {
        this.f39923a = geVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return d().iterator();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fb
    public final ez h() {
        return this.f39923a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu
    public final er k() {
        return new ga(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fb, com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
