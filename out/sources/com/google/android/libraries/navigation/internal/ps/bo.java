package com.google.android.libraries.navigation.internal.ps;

import android.util.SparseIntArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bo {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32568c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32567b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ah f32566a = new ah();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f32569d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ByteBuffer f32570e = null;

    public bo(boolean z6) {
        this.f32568c = z6;
    }

    public final bn a(long j7, SparseIntArray sparseIntArray) {
        ByteBuffer byteBuffer = this.f32570e;
        if (byteBuffer == null) {
            return new bn(j7, null, null, sparseIntArray, this.f32568c);
        }
        List list = this.f32569d;
        return new bn(j7, (ai[]) list.toArray(new ai[0]), byteBuffer.array(), sparseIntArray, this.f32568c);
    }

    public final void b(int i7) {
        ah ahVar = this.f32566a;
        ahVar.f32368v = this.f32567b;
        this.f32569d.add(new ai(ahVar));
        ByteBuffer byteBuffer = this.f32570e;
        if (byteBuffer != null) {
            byteBuffer.put((byte) i7);
        }
    }

    public final void c(int i7) {
        this.f32566a = new ah();
        this.f32569d.clear();
        this.f32570e = ByteBuffer.allocate(i7);
        this.f32567b = 0;
    }
}
