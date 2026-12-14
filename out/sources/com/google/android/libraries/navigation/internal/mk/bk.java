package com.google.android.libraries.navigation.internal.mk;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public final class bk extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.mp.g f28779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.mp.j f28781c;

    public bk(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(8);
        setWillNotDraw(true);
    }

    @SafeVarargs
    public static com.google.android.libraries.navigation.internal.mp.y a(final dd ddVar, com.google.android.libraries.navigation.internal.mp.m... mVarArr) {
        return new com.google.android.libraries.navigation.internal.mp.y(new by() { // from class: com.google.android.libraries.navigation.internal.mk.bh
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return (Boolean) ddVar.a(csVar);
            }
        }, mVarArr);
    }

    @SafeVarargs
    public static com.google.android.libraries.navigation.internal.mp.y b(final dd ddVar, com.google.android.libraries.navigation.internal.mp.m... mVarArr) {
        return new com.google.android.libraries.navigation.internal.mp.y(new by() { // from class: com.google.android.libraries.navigation.internal.mk.bi
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return Boolean.valueOf(!((Boolean) ddVar.a(csVar)).booleanValue());
            }
        }, mVarArr);
    }

    public static void c(ck ckVar) {
        View view = ckVar.f28817c;
        bb bbVarB = ckVar.f28821g.b();
        bk bkVar = (bk) view;
        ViewGroup viewGroup = (ViewGroup) bkVar.getParent();
        int iIndexOfChild = viewGroup.indexOfChild(bkVar);
        viewGroup.removeView(bkVar);
        ck ckVarA = bbVarB.a(ckVar.f28820f, bkVar.f28779a, viewGroup, false, null, bkVar, bkVar.f28780b, bkVar.f28781c);
        viewGroup.addView(ckVarA.f28817c, iIndexOfChild);
        cs csVar = ckVar.f28824j;
        cq cqVarE = ckVar.e();
        ckVar.p(null);
        ckVar.r(null, 2);
        ckVarA.p(csVar);
        ckVarA.r(csVar, 2);
        if (cqVarE != null) {
            ckVar.f(null);
            cqVarE.f28831a = ckVarA;
            ckVarA.f(cqVarE);
        }
    }

    @Override // android.view.View
    protected final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    protected final void onMeasure(int i7, int i8) {
        setMeasuredDimension(0, 0);
    }
}
