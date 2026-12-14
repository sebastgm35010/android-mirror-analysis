package com.google.android.libraries.navigation.internal.pr;

import com.google.android.libraries.navigation.internal.ir.e;
import com.google.android.libraries.navigation.internal.mb.b;
import com.google.android.libraries.navigation.internal.oq.d;
import com.google.android.libraries.navigation.internal.yw.ao;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f32318a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f32319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f32320c;

    public a(b bVar, e eVar) {
        this.f32319b = bVar;
        this.f32320c = eVar;
    }

    public final void a(ao aoVar, float f7) {
        b(aoVar, 0, f7);
    }

    public final void b(ao aoVar, int i7, float f7) {
        synchronized (this.f32318a) {
            try {
                long jC = this.f32319b.c();
                boolean z6 = true;
                if (this.f32318a.get(aoVar) != null && jC - ((Long) this.f32318a.get(aoVar)).longValue() < 500) {
                    z6 = false;
                }
                this.f32318a.put(aoVar, Long.valueOf(jC));
                if (z6) {
                    this.f32320c.a(new d());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
