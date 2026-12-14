package com.google.android.libraries.navigation.internal.dy;

import com.google.android.libraries.navigation.internal.io.ap;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f23328e;

    public aa(int i7, Class cls, t tVar, ap apVar) {
        super(cls, tVar, apVar);
        this.f23328e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        boolean z6;
        switch (this.f23328e) {
            case 0:
                m mVar = ((t) this.f26733b).f23424a.f23443m;
                if (mVar.f23385k != null && mVar.f23389o) {
                    mVar.f23385k.e();
                } else {
                    mVar.f23395u = true;
                }
                break;
            case 1:
                ((t) this.f26733b).c((com.google.android.libraries.navigation.internal.di.p) aVar);
                break;
            case 2:
                t tVar = (t) this.f26733b;
                com.google.android.libraries.navigation.internal.df.f fVar = (com.google.android.libraries.navigation.internal.df.f) aVar;
                z zVar = tVar.f23424a;
                int i7 = fVar.f22541a;
                int i8 = zVar.f23454x;
                if (i8 == 0 && zVar.f23455y && i7 == -1) {
                    i7 = -1;
                    z6 = true;
                } else {
                    z6 = false;
                }
                zVar.f23455y = false;
                if (zVar.f23432b.f16516k && i8 == 1) {
                    zVar.f23456z = 3;
                    zVar.f23443m.c(3);
                } else if (zVar.f23456z != i7 && !z6) {
                    zVar.f23456z = i7;
                    zVar.f23443m.c(i7);
                }
                tVar.f23424a.f23436f.d(fVar);
                break;
            case 3:
                ((t) this.f26733b).e();
                break;
            case 4:
                ((t) this.f26733b).f();
                break;
            case 5:
                ((t) this.f26733b).b((com.google.android.libraries.navigation.internal.df.a) aVar);
                break;
            case 6:
                ((t) this.f26733b).a((com.google.android.libraries.navigation.internal.p002do.p) aVar);
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                ((t) this.f26733b).d((com.google.android.libraries.navigation.internal.dd.d) aVar);
                break;
            default:
                t.g();
                break;
        }
    }
}
