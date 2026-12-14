package com.google.android.libraries.navigation.internal.aad;

import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.adh.dg;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f6120a = new u();

    private u() {
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [com.google.android.libraries.navigation.internal.adh.cy, java.lang.Object] */
    public final cy a(dg dgVar, DataInputStream dataInputStream) throws IOException {
        int i7 = dataInputStream.readInt();
        InputStream cVar = new c(dataInputStream, Math.abs(i7));
        if (i7 < 0) {
            cVar = new GZIPInputStream(cVar);
        }
        try {
            return dgVar.e(cVar);
        } finally {
            cVar.close();
        }
    }

    public final void b(OutputStream outputStream, cy cyVar) throws IOException {
        new DataOutputStream(outputStream).writeInt(cyVar.p());
        cyVar.l(outputStream);
    }
}
