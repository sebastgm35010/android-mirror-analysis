package com.google.android.libraries.navigation.internal.dh;

import com.google.android.libraries.navigation.internal.p002do.ai;

/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f22562a;

    public b(d dVar) {
        this.f22562a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:4:0x0005, B:6:0x000b, B:10:0x000f, B:12:0x0017, B:14:0x001d, B:20:0x0034, B:17:0x0028, B:19:0x002e), top: B:24:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002e A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:4:0x0005, B:6:0x000b, B:10:0x000f, B:12:0x0017, B:14:0x001d, B:20:0x0034, B:17:0x0028, B:19:0x002e), top: B:24:0x0005 }] */
    public final void a(ai aiVar) {
        d dVar;
        synchronized (this.f22562a.f22567c) {
            try {
                if (aiVar.f()) {
                    float f7 = aiVar.f22994b;
                    if (f7 <= 30.0f) {
                        d dVar2 = this.f22562a;
                        if (!dVar2.f22568d) {
                            dVar2.f22568d = true;
                            dVar2.c();
                        } else if (f7 > 30.0f) {
                            dVar = this.f22562a;
                            if (dVar.f22568d) {
                                dVar.f22568d = false;
                                dVar.c();
                            }
                        }
                    } else if (f7 > 30.0f) {
                        dVar = this.f22562a;
                        if (dVar.f22568d) {
                            dVar.f22568d = false;
                            dVar.c();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
