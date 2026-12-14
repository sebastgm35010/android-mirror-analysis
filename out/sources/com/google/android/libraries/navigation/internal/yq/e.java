package com.google.android.libraries.navigation.internal.yq;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f40594a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f40595b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f40596c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Writer f40597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ f f40598e;

    public e(f fVar, Writer writer) {
        this.f40597d = writer;
        this.f40598e = fVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i7 = this.f40595b;
        if (i7 > 0) {
            int i8 = this.f40594a;
            a aVar = this.f40598e.f40599b;
            this.f40597d.write(aVar.a((i8 << (aVar.f40586c - i7)) & aVar.f40585b));
            this.f40596c++;
            if (this.f40598e.f40600c != null) {
                while (true) {
                    int i9 = this.f40596c;
                    f fVar = this.f40598e;
                    if (i9 % fVar.f40599b.f40587d == 0) {
                        break;
                    }
                    Writer writer = this.f40597d;
                    fVar.f40600c.charValue();
                    writer.write(61);
                    this.f40596c++;
                }
            }
        }
        this.f40597d.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.f40597d.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i7) throws IOException {
        this.f40594a = (i7 & 255) | (this.f40594a << 8);
        int i8 = this.f40595b + 8;
        while (true) {
            this.f40595b = i8;
            int i9 = this.f40595b;
            a aVar = this.f40598e.f40599b;
            int i10 = aVar.f40586c;
            if (i9 < i10) {
                return;
            }
            this.f40597d.write(aVar.a((this.f40594a >> (i9 - i10)) & aVar.f40585b));
            this.f40596c++;
            i8 = this.f40595b - this.f40598e.f40599b.f40586c;
        }
    }
}
