package com.google.android.apps.gmm.base.views.viewpager;

import android.database.DataSetObserver;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
final class i extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f2417a;

    public i(GmmViewPager gmmViewPager) {
        this.f2417a = new WeakReference(gmmViewPager);
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        GmmViewPager.a aVar;
        GmmViewPager gmmViewPager = (GmmViewPager) this.f2417a.get();
        if (gmmViewPager == null || (aVar = gmmViewPager.f2391e) == null) {
            return;
        }
        gmmViewPager.f2390d = false;
        aVar.b(2);
        gmmViewPager.f2390d = true;
    }
}
