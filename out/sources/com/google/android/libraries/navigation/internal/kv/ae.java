package com.google.android.libraries.navigation.internal.kv;

/* JADX INFO: loaded from: classes4.dex */
public final class ae extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ku.d f27915a;

    public ae(com.google.android.libraries.navigation.internal.ku.d dVar) {
        this.f27915a = dVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f27915a));
    }
}
