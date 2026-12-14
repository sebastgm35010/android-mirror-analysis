package com.google.android.libraries.navigation.internal.mk;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.AnyRes;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ah {
    public static com.google.android.libraries.navigation.internal.mp.w A(TextUtils.TruncateAt truncateAt) {
        return ch.e(e.ELLIPSIZE, truncateAt);
    }

    public static com.google.android.libraries.navigation.internal.mp.w B(dd ddVar) {
        return ch.d(e.ENABLED, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w C(dd ddVar) {
        return ch.d(e.FOCUSABLE, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w D(Boolean bool) {
        return ch.e(e.FOCUSABLE, bool);
    }

    public static com.google.android.libraries.navigation.internal.mp.w E(com.google.android.libraries.navigation.internal.mu.ah ahVar) {
        return ch.e(e.FOREGROUND, ahVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w F(final dd ddVar) {
        return aX(new dd() { // from class: com.google.android.libraries.navigation.internal.mk.w
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((Boolean) ddVar.a(csVar)).booleanValue() ? 0 : 8);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
    }

    public static com.google.android.libraries.navigation.internal.mp.w G(final dd ddVar) {
        return aX(new dd() { // from class: com.google.android.libraries.navigation.internal.mk.q
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((Boolean) ddVar.a(csVar)).booleanValue() ? 8 : 0);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
    }

    public static com.google.android.libraries.navigation.internal.mp.w H(Integer num) {
        return ch.e(e.GRAVITY, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w I(@IdRes Integer num) {
        return ch.e(e.ID, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w J(dd ddVar) {
        return ch.d(e.IMPORTANT_FOR_ACCESSIBILITY, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w K(Integer num) {
        return ch.e(e.IMPORTANT_FOR_ACCESSIBILITY, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w L(Boolean bool) {
        return ch.e(e.INCLUDE_FONT_PADDING, bool);
    }

    public static com.google.android.libraries.navigation.internal.mp.w M(final dd ddVar) {
        return aX(new dd() { // from class: com.google.android.libraries.navigation.internal.mk.u
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((Boolean) ddVar.a(csVar)).booleanValue() ? 0 : 4);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
    }

    public static com.google.android.libraries.navigation.internal.mp.w N(final dd ddVar) {
        return aX(new dd() { // from class: com.google.android.libraries.navigation.internal.mk.y
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((Boolean) ddVar.a(csVar)).booleanValue() ? 4 : 0);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
    }

    public static com.google.android.libraries.navigation.internal.mp.w O(dd ddVar) {
        return ch.d(e.LAYOUT_GRAVITY, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w P(Integer num) {
        return ch.e(e.LAYOUT_GRAVITY, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w Q(dd ddVar) {
        return ch.d(e.LAYOUT_HEIGHT, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w R(com.google.android.libraries.navigation.internal.mu.ag agVar) {
        return ch.e(e.LAYOUT_HEIGHT, agVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w S(Integer num) {
        return ch.e(e.LAYOUT_HEIGHT, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w T(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.LAYOUT_MARGIN, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w U(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.LAYOUT_MARGIN_BOTTOM, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w V(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.LAYOUT_MARGIN_END, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w W(dd ddVar) {
        return ch.d(e.LAYOUT_MARGIN_START, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w X(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.LAYOUT_MARGIN_START, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w Y(dd ddVar) {
        return ch.d(e.LAYOUT_MARGIN_TOP, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w Z(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.LAYOUT_MARGIN_TOP, apVar);
    }

    public static bu a(bt btVar, cs csVar) {
        return bu.e(btVar, csVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aA(ImageView.ScaleType scaleType) {
        return ch.e(e.SCALE_TYPE, scaleType);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aB(Float f7) {
        return ch.e(e.SCALE_X, f7);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aC(Float f7) {
        return ch.e(e.SCALE_Y, f7);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aD(Boolean bool) {
        return ch.e(e.SCROLLBARS, bool);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aE(Boolean bool) {
        return ch.e(e.SINGLE_LINE, bool);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aF(dd ddVar) {
        return ch.d(e.SRC, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aG(com.google.android.libraries.navigation.internal.mu.ah ahVar) {
        return ch.e(e.SRC, ahVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aH(@AnyRes Integer num) {
        return ch.e(e.SRC, num);
    }

    @Deprecated
    public static com.google.android.libraries.navigation.internal.mp.w aI(by byVar) {
        return ch.c(e.TEXT, byVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aJ(dd ddVar) {
        return ch.d(e.TEXT, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aK(@StringRes Integer num) {
        return ch.e(e.TEXT, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aL(Integer num) {
        return ch.e(e.TEXT_ALIGNMENT, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aM(@StyleRes Integer num) {
        return ch.e(e.TEXT_APPEARANCE, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aN(dd ddVar) {
        return ch.d(e.TEXT_COLOR, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aO(com.google.android.libraries.navigation.internal.mu.x xVar) {
        return ch.e(e.TEXT_COLOR, xVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aP(dd ddVar) {
        return ch.d(e.TEXT_SIZE, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aQ(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.TEXT_SIZE, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aR(dd ddVar) {
        return ch.d(e.TEXT_STYLE, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aS(dd ddVar) {
        return ch.d(e.TEXT_TYPEFACE, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aT(com.google.android.libraries.navigation.internal.mu.bh bhVar) {
        return ch.e(e.TEXT_TYPEFACE, bhVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aU(dd ddVar) {
        return ch.d(e.TINT, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aV(com.google.android.libraries.navigation.internal.mu.x xVar) {
        return ch.e(e.TINT, xVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aW(dd ddVar) {
        return ch.d(e.TRANSLATION_Y, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aX(dd ddVar) {
        return ch.d(e.VISIBILITY, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aY(Integer num) {
        return ch.e(e.VISIBILITY, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aa(bz... bzVarArr) {
        e eVar = e.RELATIVE_LAYOUT_RULES;
        bz[] bzVarArr2 = new bz[ca.f28807a];
        for (bz bzVar : bzVarArr) {
            bzVarArr2[bzVar.a()] = bzVar;
        }
        return new com.google.android.libraries.navigation.internal.mp.t(eVar, new aj(Arrays.asList(bzVarArr2)), false);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ab(Float f7) {
        return ch.e(e.LAYOUT_WEIGHT, f7);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ac(dd ddVar) {
        return ch.d(e.LAYOUT_WIDTH, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ad(com.google.android.libraries.navigation.internal.mu.ag agVar) {
        return ch.e(e.LAYOUT_WIDTH, agVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ae(Integer num) {
        return ch.e(e.LAYOUT_WIDTH, num);
    }

    @Deprecated
    public static com.google.android.libraries.navigation.internal.mp.w af(by byVar) {
        return ch.c(e.LIST_ADAPTER, byVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ag(dd ddVar) {
        return ch.d(e.MAX, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ah(Integer num) {
        return ch.e(e.MAX_LINES, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ai(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.MIN_HEIGHT, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aj(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.MIN_WIDTH, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ak(dd ddVar) {
        return ch.d(e.ON_CLICK, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w al(dd ddVar) {
        return ch.d(e.ON_PRE_DRAW_APPLY_CALLBACK, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w am(dd ddVar) {
        return ch.d(e.ON_TOUCH, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w an(Integer num) {
        return ch.e(e.ORIENTATION, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ao(com.google.android.libraries.navigation.internal.mu.ap apVar, com.google.android.libraries.navigation.internal.mu.ap apVar2, com.google.android.libraries.navigation.internal.mu.ap apVar3, com.google.android.libraries.navigation.internal.mu.ap apVar4) {
        e eVar = e.PADDING;
        boolean z6 = false;
        com.google.android.libraries.navigation.internal.mu.ap[] apVarArr = {apVar, apVar2, apVar3, apVar4};
        if (com.google.android.libraries.navigation.internal.mu.bi.a(apVar) && com.google.android.libraries.navigation.internal.mu.bi.a(apVar2) && com.google.android.libraries.navigation.internal.mu.bi.a(apVar3) && com.google.android.libraries.navigation.internal.mu.bi.a(apVar4)) {
            z6 = true;
        }
        return new com.google.android.libraries.navigation.internal.mp.t(eVar, apVarArr, z6);
    }

    @Deprecated
    public static com.google.android.libraries.navigation.internal.mp.w ap(Object obj, Object obj2, Object obj3, Object obj4) {
        e eVar = e.PADDING;
        Object[] objArr = {obj, obj2, obj3, obj4};
        boolean z6 = false;
        if (com.google.android.libraries.navigation.internal.mu.bi.a(obj) && com.google.android.libraries.navigation.internal.mu.bi.a(obj2) && com.google.android.libraries.navigation.internal.mu.bi.a(obj3) && com.google.android.libraries.navigation.internal.mu.bi.a(obj4)) {
            z6 = true;
        }
        return new com.google.android.libraries.navigation.internal.mp.t(eVar, objArr, z6);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aq(dd ddVar) {
        return ch.d(e.PADDING_BOTTOM, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ar(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.PADDING_BOTTOM, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w as(dd ddVar) {
        return ch.d(e.PADDING_END, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w at(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.PADDING_END, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w au(dd ddVar) {
        return ch.d(e.PADDING_START, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w av(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.PADDING_START, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w aw(dd ddVar) {
        return ch.d(e.PADDING_TOP, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ax(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.PADDING_TOP, apVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w ay(dd ddVar) {
        return ch.d(e.PROGRESS, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w az(dd ddVar) {
        return ch.d(e.PROGRESS_DRAWABLE, ddVar);
    }

    @SafeVarargs
    public static com.google.android.libraries.navigation.internal.mp.g b(bt btVar, final dd ddVar, final dd ddVar2, com.google.android.libraries.navigation.internal.mp.m... mVarArr) {
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, new com.google.android.libraries.navigation.internal.mp.j(btVar, new by() { // from class: com.google.android.libraries.navigation.internal.mk.r
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return (cs) ddVar.a(csVar);
            }
        }, mVarArr), bk.a(new dd() { // from class: com.google.android.libraries.navigation.internal.mk.s
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                boolean z6 = true;
                if (!ch.g(ddVar.a(csVar)) && !((Boolean) ddVar2.a(csVar)).booleanValue()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]));
    }

    @SafeVarargs
    public static com.google.android.libraries.navigation.internal.mp.j c(bt btVar, final dd ddVar, com.google.android.libraries.navigation.internal.mp.m... mVarArr) {
        return new com.google.android.libraries.navigation.internal.mp.j(btVar, new by() { // from class: com.google.android.libraries.navigation.internal.mk.x
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return (cs) ddVar.a(csVar);
            }
        }, mVarArr);
    }

    @SafeVarargs
    public static com.google.android.libraries.navigation.internal.mp.j d(bt btVar, final dd ddVar, com.google.android.libraries.navigation.internal.mp.m... mVarArr) {
        com.google.android.libraries.navigation.internal.mp.j jVar = new com.google.android.libraries.navigation.internal.mp.j(btVar, new by() { // from class: com.google.android.libraries.navigation.internal.mk.v
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return (cs) ddVar.a(csVar);
            }
        }, mVarArr);
        jVar.b(F(new cg(ddVar)));
        return jVar;
    }

    public static com.google.android.libraries.navigation.internal.mp.k e(com.google.android.libraries.navigation.internal.mu.ag agVar) {
        return new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{ad(agVar), R(agVar)});
    }

    public static com.google.android.libraries.navigation.internal.mp.k f(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{av(apVar), at(apVar)});
    }

    public static com.google.android.libraries.navigation.internal.mp.w g(View.AccessibilityDelegate accessibilityDelegate) {
        return ch.e(e.ACCESSIBILITY_DELEGATE, accessibilityDelegate);
    }

    public static com.google.android.libraries.navigation.internal.mp.w h(dd ddVar) {
        return ch.d(e.ACCESSIBILITY_DELEGATE, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w i(Boolean bool) {
        return ch.e(e.ALL_CAPS, bool);
    }

    public static com.google.android.libraries.navigation.internal.mp.w j(Number number) {
        return ch.e(e.ALPHA, number);
    }

    public static com.google.android.libraries.navigation.internal.mp.w k(Boolean bool) {
        return ch.e(e.ANIMATE_LAYOUT_CHANGES, bool);
    }

    @Deprecated
    public static com.google.android.libraries.navigation.internal.mp.w l(by byVar) {
        return ch.c(e.BACKGROUND, byVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w m(dd ddVar) {
        return ch.d(e.BACKGROUND, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w n(com.google.android.libraries.navigation.internal.mu.ah ahVar) {
        return ch.e(e.BACKGROUND, ahVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w o(@AnyRes Integer num) {
        return ch.e(e.BACKGROUND, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w p(dd ddVar) {
        return ch.d(e.BACKGROUND_COLOR, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w q(com.google.android.libraries.navigation.internal.mu.x xVar) {
        return ch.e(e.BACKGROUND_COLOR, xVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w r(dd ddVar) {
        return ch.d(e.CLICKABLE, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w s(Boolean bool) {
        return ch.e(e.CLICKABLE, bool);
    }

    public static com.google.android.libraries.navigation.internal.mp.w t(Boolean bool) {
        return ch.e(e.CLIP_CHILDREN, bool);
    }

    public static com.google.android.libraries.navigation.internal.mp.w u(Boolean bool) {
        return ch.e(e.CLIP_TO_OUTLINE, bool);
    }

    public static com.google.android.libraries.navigation.internal.mp.w v(Boolean bool) {
        return ch.e(e.CLIP_TO_PADDING, bool);
    }

    @Deprecated
    public static com.google.android.libraries.navigation.internal.mp.w w(by byVar) {
        return ch.c(e.CONTENT_DESCRIPTION, byVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w x(dd ddVar) {
        return ch.d(e.CONTENT_DESCRIPTION, ddVar);
    }

    public static com.google.android.libraries.navigation.internal.mp.w y(@StringRes Integer num) {
        return ch.e(e.CONTENT_DESCRIPTION, num);
    }

    public static com.google.android.libraries.navigation.internal.mp.w z(com.google.android.libraries.navigation.internal.mu.ap apVar) {
        return ch.e(e.ELEVATION, apVar);
    }
}
