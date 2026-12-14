package com.google.android.libraries.navigation.internal.hf;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.gs.k;
import com.google.android.libraries.navigation.internal.nk.e;
import e6.o;
import e6.p;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class c extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f25844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f25845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f25846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25847d = 0;

    public c(ByteArrayOutputStream byteArrayOutputStream, k kVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f25844a = byteArrayOutputStream.toByteArray();
        this.f25845b = kVar;
        this.f25846c = bVar;
    }

    @Override // e6.o
    public final long getLength() throws IOException {
        return this.f25844a.length;
    }

    @Override // e6.o
    public final void read(p pVar, ByteBuffer byteBuffer) throws IOException {
        com.google.android.libraries.navigation.internal.nk.d dVarB = e.b("RequestUploader Upload request data");
        try {
            int iRemaining = byteBuffer.remaining();
            int length = this.f25844a.length;
            int i7 = this.f25847d;
            int iMin = Math.min(iRemaining, length - i7);
            if (i7 == 0) {
                this.f25845b.c(this.f25846c.c());
            }
            byteBuffer.put(this.f25844a, this.f25847d, iMin);
            int i8 = this.f25847d + iMin;
            this.f25847d = i8;
            if (i8 == this.f25844a.length) {
                this.f25845b.e(this.f25846c.c());
            }
            pVar.a(false);
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // e6.o
    public final void rewind(p pVar) throws IOException {
        this.f25847d = 0;
        pVar.b();
    }
}
