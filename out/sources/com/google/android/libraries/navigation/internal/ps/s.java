package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends bp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f32770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f32771b;

    public s() {
        this.f32770a = new ArrayList();
        this.f32771b = null;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bp
    public final int a() {
        int size;
        synchronized (this.f32770a) {
            size = this.f32770a.size();
        }
        return size;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bp
    public final bn b(int i7) {
        return bp.f32571c;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bp
    public final bn c(long j7) {
        synchronized (this.f32770a) {
            if (j7 >= 0) {
                try {
                    if (j7 < this.f32770a.size()) {
                        return (bn) this.f32770a.get((int) j7);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return bp.f32571c;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bp
    public final bn d(int i7, ey eyVar, br brVar) {
        return bp.f32571c;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bp
    public final byte[] e() {
        return bp.f32572d;
    }

    public s(List list) {
        this.f32770a = new ArrayList(list.size());
        this.f32771b = null;
    }
}
