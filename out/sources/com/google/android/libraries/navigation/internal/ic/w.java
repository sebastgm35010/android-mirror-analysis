package com.google.android.libraries.navigation.internal.ic;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class w extends ObjectInputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f26201a;

    public w(InputStream inputStream, h hVar) throws IOException {
        super(inputStream);
        this.f26201a = hVar;
    }

    final void a() {
        enableResolveObject(true);
    }

    @Override // java.io.ObjectInputStream
    protected final Object resolveObject(Object obj) throws IOException {
        b bVar;
        return (!(obj instanceof v) || (bVar = ((v) obj).f26196a) == null) ? obj : this.f26201a.a(bVar);
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }
}
