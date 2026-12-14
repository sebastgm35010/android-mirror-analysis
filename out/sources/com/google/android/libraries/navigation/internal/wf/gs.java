package com.google.android.libraries.navigation.internal.wf;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.libraries.navigation.NavigationRoadStretchRenderingData;
import com.google.android.libraries.navigation.internal.aco.ig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class gs extends com.google.android.libraries.navigation.internal.mk.bt<gt> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static LayerDrawable f38609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.ap f38610b = com.google.android.libraries.navigation.internal.mu.a.g(6);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.ah f38611c = com.google.android.libraries.navigation.internal.ai.c.c(com.google.android.libraries.navigation.internal.ef.g.f23833n);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.x f38612d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.ah f38613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ViewOutlineProvider f38614g;

    static {
        com.google.android.libraries.navigation.internal.mu.ae aeVar = new com.google.android.libraries.navigation.internal.mu.ae(-12216321);
        f38612d = aeVar;
        com.google.android.libraries.navigation.internal.mu.ah ahVarC = com.google.android.libraries.navigation.internal.ai.c.c(com.google.android.libraries.navigation.internal.ef.g.f23832m);
        com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(4);
        com.google.android.libraries.navigation.internal.mu.a aVarG2 = com.google.android.libraries.navigation.internal.mu.a.g(0);
        com.google.android.libraries.navigation.internal.mu.a aVarG3 = com.google.android.libraries.navigation.internal.mu.a.g(0);
        f38613f = new com.google.android.libraries.navigation.internal.mu.ak(new Object[]{ahVarC, aVarG, aVarG2, aVarG3, aeVar, Boolean.FALSE}, ahVarC, aVarG, aVarG2, aVarG3, aeVar);
        f38614g = new gr();
    }

    static double c(int i7, float f7, int i8) {
        return (((double) i7) / ((double) i8)) * ((double) f7);
    }

    static float d(Context context) {
        return (int) (context.getResources().getDisplayMetrics().density * (context.getResources().getConfiguration().orientation == 2 ? 120.0f : 290.0f));
    }

    public static ShapeDrawable h(int i7, int i8) {
        LayerDrawable layerDrawable = f38609a;
        ShapeDrawable shapeDrawable = (layerDrawable == null || i7 >= layerDrawable.getNumberOfLayers() + (-1)) ? new ShapeDrawable(new RectShape()) : (ShapeDrawable) f38609a.getDrawable(i7);
        shapeDrawable.getPaint().setColor(i8);
        return shapeDrawable;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        return new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(40)), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(-10)), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.g(), com.google.android.libraries.navigation.internal.mk.bz.p()), com.google.android.libraries.navigation.internal.mk.ah.an(1), new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, com.google.android.libraries.navigation.internal.mk.ah.aG(f38611c), com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(20)), com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(20)), com.google.android.libraries.navigation.internal.mk.ch.e(com.google.android.libraries.navigation.internal.mk.e.TRANSLATION_Z, com.google.android.libraries.navigation.internal.mu.a.g(20))), new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(12)), com.google.android.libraries.navigation.internal.mk.ch.c(com.google.android.libraries.navigation.internal.mk.e.LAYOUT_HEIGHT, new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.gp
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                return Integer.valueOf((int) gs.d(context));
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(-10)), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(4)), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.u(Boolean.TRUE), com.google.android.libraries.navigation.internal.mk.ch.e(com.google.android.libraries.navigation.internal.mk.e.OUTLINE_PROVIDER, f38614g)}), com.google.android.libraries.navigation.internal.mk.ah.m(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.gq
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                int i7;
                ig igVar;
                gj gjVarA = ((gt) csVar).a();
                int iA = gjVarA.a();
                int i8 = gjVarA.f38597b;
                List<NavigationRoadStretchRenderingData> arrayList = (i8 == 0 || (igVar = gjVarA.f38596a) == null) ? new ArrayList<>() : bc.a(igVar, gjVarA.f38599d, 0).getRoadStretchRenderingDataList();
                float fD = gs.d(context);
                double d7 = fD;
                Drawable[] drawableArr = new Drawable[arrayList.size() + 3];
                drawableArr[0] = gs.h(0, -12216321);
                int i9 = 0;
                while (i9 < arrayList.size()) {
                    NavigationRoadStretchRenderingData navigationRoadStretchRenderingData = arrayList.get(i9);
                    i9++;
                    NavigationRoadStretchRenderingData.Style style = navigationRoadStretchRenderingData.getStyle();
                    NavigationRoadStretchRenderingData.Style style2 = NavigationRoadStretchRenderingData.Style.UNKNOWN;
                    int iOrdinal = style.ordinal();
                    if (iOrdinal != 1) {
                        i7 = iOrdinal != 2 ? -12216321 : -1245162;
                    } else {
                        i7 = -485842;
                    }
                    drawableArr[i9] = gs.h(i9, i7);
                }
                drawableArr[arrayList.size() + 1] = gs.h(arrayList.size() + 1, -3881788);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setStroke(6, -1);
                gradientDrawable.setColor(0);
                gradientDrawable.setCornerRadius(gs.f38610b.a(context));
                drawableArr[arrayList.size() + 2] = gradientDrawable;
                gs.f38609a = new LayerDrawable(drawableArr);
                int i10 = 0;
                while (i10 < arrayList.size()) {
                    NavigationRoadStretchRenderingData navigationRoadStretchRenderingData2 = arrayList.get(i10);
                    double dC = gs.c(navigationRoadStretchRenderingData2.getOffsetMeters(), fD, i8);
                    i10++;
                    gs.f38609a.setLayerInset(i10, 0, Math.max((int) Math.round((d7 - dC) - Math.max(1.0d, gs.c(navigationRoadStretchRenderingData2.getLengthMeters(), fD, i8))), 0), 0, (int) Math.round(dC));
                }
                gs.f38609a.setLayerInset(arrayList.size() + 1, 0, (int) Math.round(d7 - (iA == 0 ? 0.0d : gs.c(iA, fD, i8))), 0, 0);
                gs.f38609a.setLayerInset(2 + arrayList.size(), 0, 0, 0, 0);
                return gs.f38609a;
            }
        }))), new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, com.google.android.libraries.navigation.internal.mk.ah.aG(f38613f), com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(38)), com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(32)), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(-9)), com.google.android.libraries.navigation.internal.mk.ch.c(com.google.android.libraries.navigation.internal.mk.e.LAYOUT_MARGIN_TOP, new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.go
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                LayerDrawable layerDrawable = gs.f38609a;
                gj gjVarA = ((gt) csVar).a();
                int i7 = gjVarA.f38597b;
                return Integer.valueOf(i7 != 0 ? (-64) + ((int) ((-(gjVarA.a() / i7)) * gs.d(context))) : -64);
            }
        })));
    }
}
