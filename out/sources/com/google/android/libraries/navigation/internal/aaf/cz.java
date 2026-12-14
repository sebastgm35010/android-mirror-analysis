package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class cz {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f6486c = "cz";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aad.z f6487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lq.m f6488b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ViewGroup f6489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final cy f6490e;

    @VisibleForTesting
    public cz(com.google.android.libraries.navigation.internal.aad.z zVar, ViewGroup viewGroup, cy cyVar) {
        this.f6487a = zVar;
        this.f6489d = viewGroup;
        this.f6490e = cyVar;
    }

    @Nullable
    public final Bitmap a(ew ewVar, int i7, int i8) {
        View viewB = b(ewVar);
        if (viewB == null) {
            return null;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
        viewB.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = viewB.getMeasuredWidth();
        int measuredHeight = viewB.getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0) {
            com.google.android.libraries.navigation.internal.aad.p.f(f6486c, 5);
            return null;
        }
        viewB.layout(0, 0, measuredWidth, measuredHeight);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setDensity(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.setDensity(0);
        viewB.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Nullable
    public final View b(ew ewVar) {
        try {
            com.google.android.libraries.navigation.internal.lq.m mVar = this.f6488b;
            View view = mVar != null ? (View) com.google.android.libraries.navigation.internal.lg.n.a(new com.google.android.libraries.navigation.internal.lg.n(((com.google.android.gms.maps.e) mVar).f3445a.getInfoWindow(new Marker(ewVar)))) : null;
            if (view != null) {
                return view;
            }
            try {
                com.google.android.libraries.navigation.internal.lq.m mVar2 = this.f6488b;
                View view2 = mVar2 != null ? (View) com.google.android.libraries.navigation.internal.lg.n.a(new com.google.android.libraries.navigation.internal.lg.n(((com.google.android.gms.maps.e) mVar2).f3445a.getInfoContents(new Marker(ewVar)))) : null;
                if (view2 == null) {
                    if (com.google.android.libraries.navigation.internal.aad.x.a(ewVar.j())) {
                        return null;
                    }
                    cy cyVar = this.f6490e;
                    String strJ = ewVar.j();
                    cyVar.f6484a.setText(strJ);
                    cyVar.f6484a.setVisibility(strJ != null ? 0 : 8);
                    cy cyVar2 = this.f6490e;
                    String strI = ewVar.i();
                    cyVar2.f6485b.setText(strI);
                    cyVar2.f6485b.setVisibility(strI != null ? 0 : 8);
                    view2 = this.f6490e;
                }
                this.f6489d.removeAllViews();
                this.f6489d.addView(view2);
                return this.f6489d;
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } catch (RemoteException e8) {
            throw new RuntimeRemoteException(e8);
        }
    }
}
