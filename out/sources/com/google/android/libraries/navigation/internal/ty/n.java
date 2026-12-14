package com.google.android.libraries.navigation.internal.ty;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.libraries.navigation.internal.mk.cc;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.da;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.ua.d;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n<T extends com.google.android.libraries.navigation.internal.ua.d> extends com.google.android.libraries.navigation.internal.mk.bt<T> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.mu.ap f37016a = com.google.android.libraries.navigation.internal.mu.a.i(32);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final dd f37017b = new dd() { // from class: com.google.android.libraries.navigation.internal.ty.l
        @Override // com.google.android.libraries.navigation.internal.mk.dd
        public final Object a(cs csVar) {
            com.google.android.libraries.navigation.internal.ua.d dVar = (com.google.android.libraries.navigation.internal.ua.d) csVar;
            int i7 = n.f37020f;
            com.google.android.libraries.navigation.internal.ua.d.b bVarN = dVar.n();
            com.google.android.libraries.navigation.internal.ua.b bVarJ = bVarN != null ? bVarN.j() : null;
            boolean z6 = true;
            if (!dVar.t().booleanValue() && (bVarJ == null || !bVarJ.g().booleanValue())) {
                z6 = false;
            }
            return Boolean.valueOf(z6);
        }

        @Override // com.google.android.libraries.navigation.internal.mk.dd
        public final /* synthetic */ boolean b() {
            return false;
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final dd f37018c = new dd() { // from class: com.google.android.libraries.navigation.internal.ty.b
        @Override // com.google.android.libraries.navigation.internal.mk.dd
        public final Object a(cs csVar) {
            int i7 = n.f37020f;
            com.google.android.libraries.navigation.internal.ua.d.b bVarN = ((com.google.android.libraries.navigation.internal.ua.d) csVar).n();
            boolean z6 = false;
            if (bVarN != null && bVarN.m().booleanValue()) {
                z6 = true;
            }
            return Boolean.valueOf(z6);
        }

        @Override // com.google.android.libraries.navigation.internal.mk.dd
        public final /* synthetic */ boolean b() {
            return false;
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final com.google.android.libraries.navigation.internal.mk.c f37019d = new com.google.android.libraries.navigation.internal.mk.c() { // from class: com.google.android.libraries.navigation.internal.ty.c
        @Override // com.google.android.libraries.navigation.internal.mk.c
        public final void a(View view, boolean z6) {
            int i7 = n.f37020f;
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f37020f = 0;

    public final class a extends com.google.android.libraries.navigation.internal.mu.ah {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.mu.ah f37021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.mu.a f37022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.mu.a f37023c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.mu.x f37024d;

        public a(com.google.android.libraries.navigation.internal.mu.ah ahVar, com.google.android.libraries.navigation.internal.mu.a aVar, com.google.android.libraries.navigation.internal.mu.a aVar2, com.google.android.libraries.navigation.internal.mu.x xVar) {
            super(new Object[]{ahVar, aVar, aVar2, xVar});
            this.f37021a = ahVar;
            this.f37022b = aVar;
            this.f37023c = aVar2;
            this.f37024d = xVar;
        }

        @Override // com.google.android.libraries.navigation.internal.mu.ah
        public final Drawable a(Context context) {
            m mVar = new m(this.f37023c.e(context), this.f37024d.b(context));
            com.google.android.libraries.navigation.internal.mu.ah ahVar = this.f37021a;
            int iD = this.f37022b.d(context);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{ahVar.a(context), mVar});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.progress);
            layerDrawable.setLayerInset(0, iD, iD, iD, iD);
            return layerDrawable;
        }
    }

    final class b extends com.google.android.libraries.navigation.internal.mk.bt<com.google.android.libraries.navigation.internal.am.c> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f37025a = com.google.android.libraries.navigation.internal.wo.b.d("TertiaryTextItemLayout");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Boolean f37026b;

        public b(Boolean bool) {
            super(bool);
            this.f37026b = bool;
        }

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, new com.google.android.libraries.navigation.internal.mp.e(TextView.class, new com.google.android.libraries.navigation.internal.mp.r(da.a(this.f37026b), com.google.android.libraries.navigation.internal.y.e.h(), com.google.android.libraries.navigation.internal.mk.ah.aM(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.i.f23876e))), com.google.android.libraries.navigation.internal.mk.ah.aO(com.google.android.libraries.navigation.internal.y.b.e()), com.google.android.libraries.navigation.internal.mk.ah.ah(2), com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(6)), com.google.android.libraries.navigation.internal.mk.ah.A(TextUtils.TruncateAt.END), com.google.android.libraries.navigation.internal.mk.ah.L(Boolean.FALSE), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.o
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.am.c) csVar).a();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.aL(5)));
        }

        @Override // com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f37025a;
        }
    }

    public static com.google.android.libraries.navigation.internal.mp.m d() {
        if (Build.VERSION.SDK_INT < 28) {
            return com.google.android.libraries.navigation.internal.mp.m.f28975e;
        }
        return ch.e(com.google.android.libraries.navigation.internal.mk.e.OUTLINE_AMBIENT_SHADOW_COLOR, new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.a(), com.google.android.libraries.navigation.internal.y.a.r()));
    }

    public static com.google.android.libraries.navigation.internal.mp.m h() {
        if (Build.VERSION.SDK_INT < 28) {
            return com.google.android.libraries.navigation.internal.mp.m.f28975e;
        }
        return ch.e(com.google.android.libraries.navigation.internal.mk.e.OUTLINE_SPOT_SHADOW_COLOR, new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.a(), com.google.android.libraries.navigation.internal.y.a.q()));
    }

    public static com.google.android.libraries.navigation.internal.mu.ah i(com.google.android.libraries.navigation.internal.mu.x xVar) {
        return com.google.android.libraries.navigation.internal.ai.c.d(xVar, xVar, com.google.android.libraries.navigation.internal.mu.a.g(0), com.google.android.libraries.navigation.internal.ui.a.f37467b);
    }

    public com.google.android.libraries.navigation.internal.wo.b c() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final /* bridge */ /* synthetic */ void m(int i7, cs csVar, com.google.android.libraries.navigation.internal.mk.bs bsVar) {
        com.google.android.libraries.navigation.internal.ua.d dVar = (com.google.android.libraries.navigation.internal.ua.d) csVar;
        dVar.N();
        if (i7 != 0) {
            nk it = ((er) dVar.H()).iterator();
            while (it.hasNext()) {
                bsVar.b(new b(dVar.s()), (com.google.android.libraries.navigation.internal.am.c) it.next());
            }
            return;
        }
        if (dVar.G().size() < 2) {
            dVar.v().booleanValue();
            cc ccVar = at.f36994b;
            bsVar.b(new at.e(), dVar);
        }
        for (com.google.android.libraries.navigation.internal.ua.d.b bVar : dVar.G()) {
            cc ccVar2 = at.f36994b;
            if (bVar instanceof com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) {
                com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d interfaceC0118d = (com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) bVar;
                if (interfaceC0118d.p().booleanValue()) {
                    bsVar.b(new at.f(), interfaceC0118d);
                } else {
                    bsVar.b(new at.c(), interfaceC0118d);
                }
            } else if (bVar.o().booleanValue()) {
                bsVar.b(new at.a(), bVar);
            } else {
                bsVar.b(new at.d(), bVar);
            }
        }
    }
}
