package com.google.android.libraries.navigation.internal.xb;

import com.google.android.libraries.navigation.internal.xc.f;
import com.google.android.libraries.navigation.internal.xd.b;
import com.google.android.libraries.navigation.internal.yc.go;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f39165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f39166b;

    public final void a() throws IOException {
        c();
    }

    public final void b(List list) throws IOException {
        OutputStream outputStream = (OutputStream) go.d(list);
        if (outputStream instanceof b) {
            this.f39166b = (b) outputStream;
            this.f39165a = (OutputStream) list.get(0);
        }
    }

    public final void c() throws IOException {
        if (this.f39166b == null) {
            throw new f("Cannot sync underlying stream");
        }
        this.f39165a.flush();
        this.f39166b.b();
    }
}
