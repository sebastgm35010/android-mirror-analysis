package com.google.android.libraries.navigation.internal.aak;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.libraries.navigation.internal.ace.hy;
import com.google.android.libraries.navigation.internal.ace.hz;
import com.google.android.libraries.navigation.internal.yc.er;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Bitmap f7420a = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final cu f7421b = new cu(f.f7530a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final f f7422c;

    @VisibleForTesting
    public cu(@NonNull f fVar) {
        this.f7422c = fVar;
    }

    @NonNull
    public static Bitmap c(@NonNull PatternItem[] patternItemArr, @NonNull com.google.android.libraries.navigation.internal.nw.c cVar) {
        int i7;
        com.google.android.libraries.navigation.internal.aad.s.k(patternItemArr, "patternItems");
        for (PatternItem patternItem : patternItemArr) {
            if (patternItem != null) {
                int i8 = patternItem.f3532a;
                if (i8 == 0) {
                    cVar.f29666c.add(new com.google.android.libraries.navigation.internal.nw.a(-1, Math.round((patternItem.f3533b.floatValue() * 8.0f) / cVar.f29665b)));
                } else if (i8 == 1) {
                    cVar.f29666c.add(new com.google.android.libraries.navigation.internal.nw.b());
                } else if (i8 == 2) {
                    cVar.f29666c.add(new com.google.android.libraries.navigation.internal.nw.a(0, Math.round((patternItem.f3533b.floatValue() * 8.0f) / cVar.f29665b)));
                }
            }
        }
        Iterator it = cVar.f29666c.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((com.google.android.libraries.navigation.internal.nw.d) it.next()).a(cVar.f29664a);
        }
        if (iA == 0 || (i7 = cVar.f29664a) == 0) {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }
        List list = cVar.f29666c;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i7 * 4 * iA);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((com.google.android.libraries.navigation.internal.nw.d) it2.next()).b(byteBufferAllocate, cVar.f29664a);
        }
        byteBufferAllocate.position(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(cVar.f29664a, iA, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocate);
        return bitmapCreateBitmap;
    }

    public final int a(@NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull Bitmap bitmap, float f7) {
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        com.google.android.libraries.navigation.internal.aad.s.k(bitmap, "bitmap");
        return ((com.google.android.libraries.navigation.internal.ow.dr) yVar.e().n(bitmap, this.f7422c.b(f7))).f30632e;
    }

    public final int b(@NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull hy hyVar, int i7, float f7) {
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        com.google.android.libraries.navigation.internal.aad.s.k(hyVar, "strokeStyleBuilder");
        int iB = this.f7422c.b(f7);
        return ((com.google.android.libraries.navigation.internal.ow.dr) yVar.e().b(i7, iB, yVar.e().d(iB, er.q(new com.google.android.libraries.navigation.internal.nu.b((hz) hyVar.v(), null, null, null))))).f30632e;
    }

    public final void d(@NonNull com.google.android.libraries.navigation.internal.nu.y yVar, int i7) {
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        yVar.e().k(yVar.e().i().c(i7));
    }
}
