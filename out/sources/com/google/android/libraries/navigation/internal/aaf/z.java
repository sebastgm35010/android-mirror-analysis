package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final Map f7032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final be f7033b;

    public z(@NonNull be beVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(beVar, "contextManager");
        this.f7033b = beVar;
        this.f7032a = new HashMap();
    }

    public final synchronized Bitmap a(@NonNull x xVar) {
        y yVar;
        yVar = (y) this.f7032a.get(xVar);
        com.google.android.libraries.navigation.internal.aad.s.a(yVar != null, "Unmanaged descriptor");
        return yVar.f7031b;
    }

    public final void b(@NonNull x xVar) {
        synchronized (this) {
            try {
                y yVar = (y) this.f7032a.get(xVar);
                if (yVar != null) {
                    yVar.f7030a++;
                    return;
                }
                Bitmap bitmapA = xVar.a(this.f7033b);
                synchronized (this) {
                    try {
                        y yVar2 = (y) this.f7032a.get(xVar);
                        if (yVar2 == null) {
                            this.f7032a.put(xVar, new y(bitmapA));
                        } else {
                            yVar2.f7030a++;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized void c(@NonNull x xVar) {
        y yVar = (y) this.f7032a.get(xVar);
        if (yVar == null) {
            com.google.android.libraries.navigation.internal.aad.p.c("Unmanaged Bitmap descriptor");
            return;
        }
        int i7 = yVar.f7030a;
        if (i7 == 1) {
            this.f7032a.remove(xVar);
        } else {
            yVar.f7030a = i7 - 1;
        }
    }
}
