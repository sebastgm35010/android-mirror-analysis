package com.google.android.libraries.navigation.internal.aae;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.b.ad;
import com.google.android.libraries.navigation.internal.b.z;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class r extends com.google.android.libraries.navigation.internal.b.t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final s f6178n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final byte[] f6179o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final t f6180p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.c.p f6181q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f6182r;

    public r(s sVar, byte[] bArr, t tVar, String str, com.google.android.libraries.navigation.internal.c.p pVar, boolean z6) {
        super(1, str, pVar);
        this.f6178n = sVar;
        this.f6179o = bArr;
        this.f6180p = tVar;
        this.f6181q = pVar;
        this.f6182r = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    protected final z b(com.google.android.libraries.navigation.internal.b.o oVar) {
        String str = (String) oVar.f20413c.get("Content-Type");
        try {
            s sVar = this.f6178n;
            int i7 = oVar.f20411a;
            if (i7 == 200) {
                if (Objects.equals(str, "application/binary")) {
                    this.f6180p.a();
                    return new z(oVar.f20412b, null);
                }
                com.google.android.libraries.navigation.internal.aad.p.f(s.f6183a, 6);
                throw new IOException("Bad HTTP content type: " + str + " for " + s.a(sVar.f6185c));
            }
            com.google.android.libraries.navigation.internal.aad.p.f(s.f6183a, 5);
            if (i7 == 500) {
                Iterator it = sVar.f6185c.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).c();
                }
                throw new u("Serverside failure (HTTP500) for " + s.a(sVar.f6185c));
            }
            if (i7 == 403) {
                sVar.f6186d.c();
                sVar.f6186d.b(sVar.f6184b);
                i7 = 403;
            } else if (i7 == 501) {
                sVar.f6184b.n(2);
                throw new IOException("Server side HTTP not implemented");
            }
            throw new IOException("Bad HTTP response code: " + i7 + " for " + s.a(sVar.f6185c));
        } catch (u e7) {
            e = e7;
            return new z(new ad(e));
        } catch (IOException e8) {
            e = e8;
            return new z(new ad(e));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    public final String c() {
        return "application/binary";
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    public final Map e() throws com.google.android.libraries.navigation.internal.b.a {
        HashMap map = new HashMap();
        map.put(HttpHeaders.CONTENT_LENGTH, String.valueOf(this.f6179o.length));
        if (!this.f6182r) {
            s sVar = this.f6178n;
            String strF = sVar.f6184b.f();
            String strE = sVar.f6184b.e();
            com.google.android.libraries.navigation.internal.aad.s.d(strE != null, "app version not set");
            map.put("X-Google-Maps-Mobile-API", com.google.android.libraries.navigation.internal.aad.x.b(new String[]{strF, strE, sVar.f6189g, "9.0.0", sVar.f6188f}));
        }
        return map;
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    protected final /* bridge */ /* synthetic */ void h(Object obj) {
        this.f6181q.b((byte[]) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    public final byte[] o() throws com.google.android.libraries.navigation.internal.b.a {
        return this.f6179o;
    }
}
