package com.google.android.libraries.navigation.internal.aam;

import android.graphics.Bitmap;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.maps.ak;
import com.google.android.gms.maps.al;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aaf.be;
import com.google.android.libraries.navigation.internal.aak.cu;
import com.google.android.libraries.navigation.internal.nu.an;
import com.google.android.libraries.navigation.internal.nu.ap;
import com.google.android.libraries.navigation.internal.nu.j;
import com.google.android.libraries.navigation.internal.nu.y;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    public static final int f7902a = al.f3342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    public static final int f7903b = al.f3354m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    public static final int f7904c = ak.f3340i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    public j f7905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y f7906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public be f7907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public cu f7908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public z f7909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7910i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7911j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SparseIntArray f7912k = new SparseIntArray();

    public final an a(int i7) {
        Bitmap bitmapK = this.f7907f.k(i7);
        s.d(bitmapK != null, "Unable to load MyLocation resources.");
        int iA = this.f7908g.a(this.f7906e, bitmapK, Float.MAX_VALUE);
        this.f7912k.put(i7, iA);
        return this.f7906e.e().i().c(iA);
    }

    public final void b() {
        if (this.f7909h == null || !this.f7911j) {
            return;
        }
        this.f7906e.a().e(this.f7905d);
    }

    public final void c(@NonNull ap apVar) {
        s.k(this.f7905d, TtmlNode.TEXT_EMPHASIS_MARK_DOT);
        this.f7905d.o(apVar);
    }
}
