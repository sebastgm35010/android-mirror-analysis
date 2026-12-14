package com.google.android.libraries.navigation.internal.n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.libraries.navigation.internal.aj.e;
import com.google.android.libraries.navigation.internal.f.d;
import com.google.android.libraries.navigation.internal.mu.ae;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ai;
import com.google.android.libraries.navigation.internal.mu.j;
import com.google.android.libraries.navigation.internal.mu.x;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f29170a = c.d(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f29171b = c.d(ae.g(), false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f29172c = c.d(e.a(com.google.android.libraries.navigation.internal.f.b.I, com.google.android.libraries.navigation.internal.w.a.f38149s), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ah f29173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f29174e;

    static {
        ai.a(ae.g());
        ah ahVarG = j.g(d.f24240j);
        f29173d = ahVarG;
        f29174e = c.d(ahVarG, true);
    }

    public static int a(Context context, x xVar) {
        if (xVar == null) {
            return 0;
        }
        return xVar.b(context);
    }

    public static ah b(int i7, int i8, c cVar) {
        return c(i7 == 0 ? null : j.f(i7), i8 != 0 ? j.f(i8) : null, cVar);
    }

    public static ah c(final x xVar, final x xVar2, final c cVar) {
        return new ah(new Object[]{xVar, xVar2, cVar}) { // from class: com.google.android.libraries.navigation.internal.n.b.1
            @Override // com.google.android.libraries.navigation.internal.mu.ah
            public final Drawable a(Context context) {
                Drawable drawableMutate;
                c cVar2 = cVar;
                ah ahVar = cVar2 == null ? null : ((a) cVar2).f29168a;
                x xVar3 = xVar2;
                if (xVar3 == null) {
                    drawableMutate = null;
                } else if (ahVar == null) {
                    drawableMutate = new ColorDrawable(xVar3.b(context));
                } else {
                    drawableMutate = ahVar.a(context).mutate();
                    drawableMutate.setColorFilter(b.a(context, xVar2), PorterDuff.Mode.SRC_IN);
                }
                return new RippleDrawable(ColorStateList.valueOf(b.a(context, xVar)), drawableMutate, ahVar != null ? ahVar.a(context) : null);
            }
        };
    }
}
