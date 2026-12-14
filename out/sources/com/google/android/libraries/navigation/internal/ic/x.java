package com.google.android.libraries.navigation.internal.ic;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class x extends ObjectOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f26202a;

    public x(OutputStream outputStream, h hVar) throws IOException {
        super(outputStream);
        this.f26202a = hVar;
    }

    final void a() {
        enableReplaceObject(true);
    }

    @Override // java.io.ObjectOutputStream
    protected final Object replaceObject(Object obj) throws IOException {
        if (obj instanceof v) {
            v vVar = (v) obj;
            this.f26202a.d(vVar);
            vVar.c(this.f26202a);
        }
        return obj;
    }
}
