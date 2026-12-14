package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Bitmap;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.aaf.Cif;
import com.google.android.libraries.navigation.internal.aaf.eb;
import com.google.android.libraries.navigation.internal.aaf.gu;
import com.google.android.libraries.navigation.internal.aaf.gx;
import com.google.android.libraries.navigation.internal.acg.ag;
import com.google.android.libraries.navigation.internal.acg.ai;
import com.google.android.libraries.navigation.internal.acg.aj;
import com.google.android.libraries.navigation.internal.acg.ao;
import com.google.android.libraries.navigation.internal.acg.ap;
import com.google.android.libraries.navigation.internal.adh.bi;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7128a = "i";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.b.x f7129b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f7130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Calendar f7131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f7132e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public volatile String f7133f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public volatile aj f7134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public volatile String f7135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f7136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public aa f7137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Bitmap f7138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f7139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final j f7140m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.b.w f7141n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final k f7142o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f7143p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final eb f7144q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f7145r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Cif f7146s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.aaf.d f7147t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.c.m f7148u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.c.q f7149v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Executor f7150w;

    public i(j jVar, TextView textView, com.google.android.libraries.navigation.internal.b.w wVar, k kVar, Calendar calendar, boolean z6, eb ebVar, final gx gxVar, @Nullable com.google.android.libraries.navigation.internal.aaf.d dVar, String str, Cif cif, Executor executor) {
        this.f7140m = jVar;
        this.f7130c = textView;
        this.f7141n = wVar;
        this.f7142o = kVar;
        this.f7131d = calendar;
        this.f7143p = z6;
        this.f7144q = ebVar;
        this.f7147t = dVar;
        this.f7145r = str;
        this.f7150w = executor;
        this.f7146s = cif;
        gxVar.c(new gu() { // from class: com.google.android.libraries.navigation.internal.aaj.b
            @Override // com.google.android.libraries.navigation.internal.aaf.gu
            public final void k() {
                i iVar = this.f7120a;
                gx gxVar2 = gxVar;
                String str2 = gxVar2.f6840h;
                aj ajVar = gxVar2.f6841i;
                List list = gxVar2.f6842j;
                iVar.f7135h = str2;
                iVar.f7134g = ajVar;
                iVar.f7136i = list;
                iVar.b();
            }
        });
    }

    private final boolean e() {
        if (this.f7148u != null) {
            return (this.f7138k == null || (this.f7143p && this.f7139l == null)) ? false : true;
        }
        return true;
    }

    final void a() {
        com.google.android.libraries.navigation.internal.c.m mVar = this.f7148u;
        if (mVar != null) {
            mVar.g();
            this.f7148u = null;
            this.f7138k = null;
        }
        com.google.android.libraries.navigation.internal.c.q qVar = this.f7149v;
        if (qVar != null) {
            qVar.g();
            this.f7149v = null;
            this.f7139l = null;
        }
    }

    final void b() {
        this.f7144q.b(false);
        aa aaVarE = this.f7142o.e();
        if (aaVarE.f7112f <= 0 || aaVarE.f7113g <= 0 || this.f7134g == null || com.google.android.libraries.navigation.internal.aad.x.a(this.f7135h)) {
            return;
        }
        com.google.android.libraries.navigation.internal.acg.h hVar = this.f7134g.f12587g;
        if (hVar == null) {
            hVar = com.google.android.libraries.navigation.internal.acg.h.f12837a;
        }
        int i7 = aaVarE.f7112f;
        int i8 = aaVarE.f7113g;
        float f7 = hVar.f12840c;
        int iCeil = (int) Math.ceil(Math.max(i7 / 2048.0f, i8 / 2048.0f));
        this.f7137j = new aa(aaVarE.f7111e, i7, i8, f7, aaVarE.f7107a, aaVarE.f7108b, aaVarE.f7109c, aaVarE.f7110d);
        if (this.f7132e == 0) {
            a();
            c();
            return;
        }
        String strD = t.d(this.f7134g, this.f7137j, this.f7132e, null, this.f7135h, iCeil, this.f7133f, this.f7136i, this.f7146s);
        com.google.android.libraries.navigation.internal.c.m mVar = this.f7148u;
        if (mVar != null && strD.equals(mVar.f20421c)) {
            if (e()) {
                this.f7144q.b(true);
                return;
            }
            return;
        }
        a();
        this.f7148u = (com.google.android.libraries.navigation.internal.c.m) this.f7141n.a(new g(strD, new d(this, iCeil), this.f7145r));
        if (this.f7143p) {
            aj ajVar = this.f7134g;
            aa aaVar = this.f7137j;
            int i9 = this.f7132e;
            String str = this.f7135h;
            ag agVar = (ag) aj.f12580a.r(ajVar);
            ao aoVarC = t.c(ajVar);
            if (!agVar.f15117b.G()) {
                agVar.x();
            }
            bi biVar = agVar.f15117b;
            aj ajVar2 = (aj) biVar;
            ajVar2.f12587g = null;
            ajVar2.f12582b &= -33;
            int i10 = ai.f12574f;
            if (!biVar.G()) {
                agVar.x();
            }
            aj ajVar3 = (aj) agVar.f15117b;
            int i11 = i10 - 1;
            if (i10 == 0) {
                throw null;
            }
            ajVar3.f12586f = i11;
            ajVar3.f12582b |= 16;
            t.f(agVar, aaVar, 1);
            t.g(agVar, aoVarC, i9);
            ap apVar = (ap) aoVarC.v();
            if (!agVar.f15117b.G()) {
                agVar.x();
            }
            aj ajVar4 = (aj) agVar.f15117b;
            apVar.getClass();
            ajVar4.f12585e = apVar;
            ajVar4.f12582b |= 2;
            this.f7149v = (com.google.android.libraries.navigation.internal.c.q) this.f7141n.a(new h(t.e((aj) agVar.v(), str), new e(this), this.f7145r));
        }
        if (this.f7147t != null) {
            this.f7141n.a(new g(t.d(this.f7134g, this.f7137j, this.f7132e, this.f7147t, this.f7135h, iCeil, "", this.f7136i, this.f7146s), new f(this), this.f7145r));
        }
    }

    public final void c() {
        if (e()) {
            Bitmap bitmap = this.f7138k;
            j jVar = this.f7140m;
            aa aaVar = this.f7137j;
            jVar.f7153c = bitmap;
            jVar.f7154d = aaVar;
            jVar.f7151a.postInvalidate();
            this.f7150w.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaj.a
                @Override // java.lang.Runnable
                public final void run() {
                    i iVar = this.f7106a;
                    String str = iVar.f7139l;
                    TextView textView = iVar.f7130c;
                    if (str != null) {
                        textView.setText(str);
                    } else {
                        textView.setText("");
                    }
                }
            });
            this.f7144q.b(true);
        }
    }

    public final void d() {
        if (this.f7132e == 4 || this.f7132e == 2 || (this.f7133f != null && this.f7132e == 1)) {
            this.f7130c.setTextColor(-1);
        } else {
            this.f7130c.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }
}
