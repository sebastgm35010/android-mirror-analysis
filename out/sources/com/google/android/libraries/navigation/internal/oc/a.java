package com.google.android.libraries.navigation.internal.oc;

import com.google.android.libraries.navigation.internal.ace.jn;

/* JADX INFO: loaded from: classes4.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private jn f29710a;

    @Override // com.google.android.libraries.navigation.internal.oc.e
    public final f a() {
        if (this.f29710a != null) {
            return new b(this.f29710a);
        }
        throw new IllegalStateException("Missing required properties: vertexEncoding");
    }

    @Override // com.google.android.libraries.navigation.internal.oc.e
    public final void b(jn jnVar) {
        if (jnVar == null) {
            throw new NullPointerException("Null vertexEncoding");
        }
        this.f29710a = jnVar;
    }
}
