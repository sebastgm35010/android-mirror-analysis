package com.google.android.libraries.navigation.internal.aeh;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f18117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteArrayOutputStream f18118b;

    public f(InputStream inputStream) {
        this.f18117a = inputStream;
        try {
            this.f18118b = new ByteArrayOutputStream();
            byte[] bArr = new byte[256];
            while (true) {
                int i7 = this.f18117a.read(bArr);
                if (i7 == -1) {
                    this.f18118b.flush();
                    return;
                }
                this.f18118b.write(bArr, 0, i7);
            }
        } catch (IOException e7) {
            PrintStream printStream = System.out;
            printStream.println("IOException in CopyInputStream");
            printStream.println(e7.toString());
        }
    }

    public final ByteArrayInputStream a() {
        return new ByteArrayInputStream(this.f18118b.toByteArray());
    }
}
