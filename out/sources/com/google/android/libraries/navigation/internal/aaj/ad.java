package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import com.google.android.libraries.navigation.internal.aaf.Cif;
import com.google.android.libraries.navigation.internal.lq.ch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends com.google.android.libraries.navigation.internal.aaf.a {
    protected ad(View view, View view2, View view3, Executor executor, Cif cif) {
        super(view, view2, executor, cif);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.a
    protected final void d(final Bitmap bitmap, final ch chVar) {
        this.f6208b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaj.ac
            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmap2 = bitmap;
                Canvas canvas = new Canvas(bitmap2);
                ad adVar = this.f7117a;
                adVar.f6207a.draw(canvas);
                adVar.a(bitmap2);
                com.google.android.libraries.navigation.internal.aaf.a.b(chVar, bitmap2);
            }
        });
    }
}
