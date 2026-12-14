package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements gy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f6208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f6209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Cif f6210d;

    protected a(View view, View view2, Executor executor, Cif cif) {
        this.f6207a = view;
        this.f6209c = view2;
        this.f6208b = executor;
        this.f6210d = cif;
    }

    public static final void b(com.google.android.libraries.navigation.internal.lq.ch chVar, Bitmap bitmap) {
        try {
            ((com.google.android.gms.maps.o) chVar).f3599a.onSnapshotReady((Bitmap) com.google.android.libraries.navigation.internal.lg.n.a(new com.google.android.libraries.navigation.internal.lg.n(bitmap)));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void a(Bitmap bitmap) {
        com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().J();
        this.f6209c.draw(new Canvas(bitmap));
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gy
    public final synchronized void c(@Nullable Bitmap bitmap, com.google.android.libraries.navigation.internal.lq.ch chVar) {
        try {
            View view = this.f6207a;
            int width = view.getWidth();
            int height = view.getHeight();
            if (bitmap == null) {
                bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            } else if (bitmap.getWidth() != width || bitmap.getHeight() != height) {
                com.google.android.libraries.navigation.internal.aad.p.a(5, "The Bitmap provided in the snapshot() method does not match the map's dimensions, hence another Bitmap is allocated with the right dimensions. If you think this is due to the fact that the map was resized, you can ignore this message. Otherwise, you should check the dimensions of the Bitmap passed to the method.", new Object[0]);
                bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            }
            d(bitmap, chVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    protected abstract void d(Bitmap bitmap, com.google.android.libraries.navigation.internal.lq.ch chVar);
}
