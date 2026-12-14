package com.google.android.libraries.navigation.internal.ag;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.apps.gmm.base.views.core.ExpandableTextView;
import com.google.android.apps.gmm.base.views.linear.CircularMaskedLinearLayout;
import com.google.android.apps.gmm.base.views.linear.ClippingLinearLayout;
import com.google.android.apps.gmm.base.views.linear.CompactMultiTextLinearLayout;
import com.google.android.apps.gmm.base.views.linear.EllipsizingListLayout;
import com.google.android.apps.gmm.base.views.listview.EllipsizedList;
import com.google.android.apps.gmm.base.views.listview.EllipsizedMultiLineList;
import com.google.android.apps.gmm.base.views.scrollview.GmmHorizontalScrollView;
import com.google.android.apps.gmm.base.views.squeezedlabel.SqueezedLabelView;
import com.google.android.apps.gmm.base.views.textview.ConstrainedTextView;
import com.google.android.apps.gmm.base.views.textview.ShortVersionEllipsizingTextView;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.hp.s;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.ju.y;
import com.google.android.libraries.navigation.internal.mk.bq;
import com.google.android.libraries.navigation.internal.mk.cf;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cn;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.m;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.mu.t;
import com.google.android.libraries.navigation.internal.ya.ao;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ys.bh;
import com.google.android.libraries.navigation.internal.ys.bi;
import com.google.android.libraries.navigation.internal.ys.bj;
import com.google.android.libraries.navigation.internal.ys.bk;
import com.google.android.libraries.navigation.internal.yt.r;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class f extends com.google.android.libraries.navigation.internal.mk.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bq f20206a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final View.OnLayoutChangeListener f20207f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f20208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f20209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f20210d = new e(Looper.getMainLooper());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.af.a f20211g;

    static {
        cf.f28811a = false;
        cf.f28812b = true;
        f20207f = new b();
        f20206a = new bq();
    }

    public f(n nVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.af.a aVar) {
        this.f20208b = nVar;
        this.f20209c = dVar;
        ar.q(aVar);
        this.f20211g = aVar;
    }

    private static boolean c(Object obj, View view) {
        if ((view instanceof EllipsizingListLayout) && (obj instanceof Integer)) {
            ((EllipsizingListLayout) view).f2327a = ((Integer) obj).intValue() == 1;
            return true;
        }
        if ((view instanceof RecyclerView) && (obj instanceof Integer)) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) view).getLayoutManager();
            if (layoutManager instanceof com.google.android.libraries.navigation.internal.ar.a) {
                com.google.android.libraries.navigation.internal.ar.a aVar = (com.google.android.libraries.navigation.internal.ar.a) layoutManager;
                int iIntValue = ((Integer) obj).intValue();
                if (aVar.f20342a != iIntValue) {
                    aVar.f20344c = 0;
                    aVar.f20342a = iIntValue;
                    aVar.f20343b = OrientationHelper.createOrientationHelper(aVar, iIntValue);
                    aVar.requestLayout();
                }
                return true;
            }
        }
        return false;
    }

    private final boolean d(Object obj, View view) {
        bh bhVar;
        if (!(obj instanceof ab) && obj != null) {
            return false;
        }
        ab abVarA = null;
        if (obj != null) {
            ab abVar = (ab) obj;
            if (abVar.k()) {
                y yVarB = ab.b(abVar);
                int i7 = r.f40939b;
                bi biVarC = yVarB.c();
                if (biVarC == null) {
                    bhVar = (bh) bi.f40740a.q();
                } else {
                    bb bbVar = (bb) biVarC.H(5);
                    bbVar.z(biVarC);
                    bhVar = (bh) bbVar;
                }
                com.google.android.libraries.navigation.internal.yt.a aVar = (com.google.android.libraries.navigation.internal.yt.a) com.google.android.libraries.navigation.internal.yt.b.f40899a.q();
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                com.google.android.libraries.navigation.internal.yt.b bVar = (com.google.android.libraries.navigation.internal.yt.b) aVar.f15117b;
                int i8 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                bVar.f40902c = i8;
                bVar.f40901b |= 1;
                com.google.android.libraries.navigation.internal.yt.b bVar2 = (com.google.android.libraries.navigation.internal.yt.b) aVar.v();
                if (!bhVar.f15117b.G()) {
                    bhVar.x();
                }
                bi biVar = (bi) bhVar.f15117b;
                bVar2.getClass();
                biVar.f40747g = bVar2;
                biVar.f40744d |= 16;
                yVarB.h((bi) bhVar.v());
                bj bjVar = yVarB.f27004d;
                com.google.android.libraries.navigation.internal.yt.c cVar = (com.google.android.libraries.navigation.internal.yt.c) com.google.android.libraries.navigation.internal.yt.d.f40903a.q();
                if (!cVar.f15117b.G()) {
                    cVar.x();
                }
                com.google.android.libraries.navigation.internal.yt.d dVar = (com.google.android.libraries.navigation.internal.yt.d) cVar.f15117b;
                if (i7 == 0) {
                    throw null;
                }
                dVar.f40906c = i8;
                dVar.f40905b |= 1;
                com.google.android.libraries.navigation.internal.yt.d dVar2 = (com.google.android.libraries.navigation.internal.yt.d) cVar.v();
                if (!bjVar.f15117b.G()) {
                    bjVar.x();
                }
                bk bkVar = (bk) bjVar.f15117b;
                bk bkVar2 = bk.f40756a;
                dVar2.getClass();
                bkVar.f40762f = dVar2;
                bkVar.f40758b |= Integer.MIN_VALUE;
                abVarA = yVarB.a();
            }
        }
        com.google.android.libraries.navigation.internal.jn.d.g(view, abVarA);
        this.f20211g.a(view);
        return true;
    }

    private final void e(Object obj, View view) {
        cn cnVarA = cn.a(view);
        if (obj != null) {
            cnVarA.c(com.google.android.libraries.navigation.internal.af.e.f19019a, new d(this, view, obj));
        } else {
            cnVarA.c(com.google.android.libraries.navigation.internal.af.e.f19019a, null);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mk.a, com.google.android.libraries.navigation.internal.mk.cx
    public final boolean a(cw cwVar, Object obj, ck ckVar) {
        int iIntValue;
        View view = ckVar.f28817c;
        Object obj2 = null;
        if (!(cwVar instanceof com.google.android.libraries.navigation.internal.ah.c)) {
            if (!(cwVar instanceof com.google.android.libraries.navigation.internal.mk.e)) {
                if (!(cwVar instanceof com.google.android.libraries.navigation.internal.mr.b)) {
                    return false;
                }
                int iOrdinal = ((com.google.android.libraries.navigation.internal.mr.b) cwVar).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 21) {
                        return false;
                    }
                    return c(obj, view);
                }
                if (!(view instanceof ConstrainedTextView) || !(obj instanceof com.google.android.libraries.navigation.internal.mt.b)) {
                    return false;
                }
                throw null;
            }
            int iOrdinal2 = ((com.google.android.libraries.navigation.internal.mk.e) cwVar).ordinal();
            if (iOrdinal2 == 119) {
                if (!(obj instanceof ap)) {
                    return false;
                }
                ((ap) obj).d(view.getContext());
                if (view instanceof com.google.android.apps.gmm.base.views.scrollview.d) {
                    throw null;
                }
                if (!(view instanceof com.google.android.libraries.navigation.internal.aq.b)) {
                    return false;
                }
                throw null;
            }
            if (iOrdinal2 != 123) {
                if (iOrdinal2 == 151) {
                    e(obj, view);
                    return true;
                }
                if (iOrdinal2 != 164) {
                    return false;
                }
                return c(obj, view);
            }
            if (!(view instanceof com.google.android.libraries.navigation.internal.aq.b) || !(obj instanceof ap)) {
                return false;
            }
            ((ap) obj).d(view.getContext());
            throw null;
        }
        int iOrdinal3 = ((com.google.android.libraries.navigation.internal.ah.c) cwVar).ordinal();
        if (iOrdinal3 == 5) {
            if (!(view instanceof ExpandableTextView) || obj == null) {
                return false;
            }
            ExpandableTextView expandableTextView = (ExpandableTextView) view;
            com.google.android.apps.gmm.base.views.core.b bVar = new com.google.android.apps.gmm.base.views.core.b(((Boolean) obj).booleanValue());
            expandableTextView.f2305a = bVar.f2311b;
            expandableTextView.f2306b = bVar.f2310a;
            return true;
        }
        if (iOrdinal3 == 11) {
            if (!(view instanceof com.google.android.libraries.navigation.internal.aq.a)) {
                return false;
            }
            if (!(obj instanceof Number)) {
                return true;
            }
            ((Number) obj).floatValue();
            throw null;
        }
        if (iOrdinal3 == 25) {
            if (!(view instanceof ExpandableTextView)) {
                return false;
            }
            if (obj == null) {
                return true;
            }
            ExpandableTextView expandableTextView2 = (ExpandableTextView) view;
            int iIntValue2 = ((Integer) obj).intValue();
            expandableTextView2.f2307c = iIntValue2;
            if (true == expandableTextView2.f2306b) {
                iIntValue2 = Integer.MAX_VALUE;
            }
            expandableTextView2.setMaxLines(iIntValue2);
            expandableTextView2.requestLayout();
            return true;
        }
        if (iOrdinal3 == 46) {
            if (!(obj instanceof Boolean)) {
                return false;
            }
            view.setTag(ClippingLinearLayout.f2320a, (Boolean) obj);
            return true;
        }
        if (iOrdinal3 == 53) {
            if (view instanceof EllipsizedList) {
                if (obj == null) {
                    return true;
                }
                ((EllipsizedList) view).setMarginBetweenItems(((ap) obj).d(view.getContext()));
                return true;
            }
            if (!(view instanceof EllipsizedMultiLineList)) {
                return false;
            }
            if (obj == null) {
                return true;
            }
            ((EllipsizedMultiLineList) view).setMarginBetweenItems(((ap) obj).d(view.getContext()));
            return true;
        }
        if (iOrdinal3 == 58) {
            if (!(obj instanceof com.google.android.libraries.navigation.internal.jz.a)) {
                return false;
            }
            ((com.google.android.libraries.navigation.internal.jz.a) obj).f27292a = view;
            return true;
        }
        if (iOrdinal3 == 80) {
            cn cnVarA = cn.a(view);
            if (obj != null) {
                cnVarA.b(com.google.android.libraries.navigation.internal.af.e.f19019a, new c(this, view, obj, ckVar));
            } else {
                cnVarA.b(com.google.android.libraries.navigation.internal.af.e.f19019a, null);
            }
            view.setOnClickListener(new a(this));
            return true;
        }
        if (iOrdinal3 == 85) {
            if (!(obj instanceof Boolean)) {
                return false;
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            int i7 = ClippingLinearLayout.f2320a;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            com.google.android.apps.gmm.base.views.linear.b bVar2 = layoutParams == null ? new com.google.android.apps.gmm.base.views.linear.b() : new com.google.android.apps.gmm.base.views.linear.b(layoutParams);
            bVar2.f2332a = zBooleanValue;
            view.setLayoutParams(bVar2);
            return true;
        }
        if (iOrdinal3 == 99) {
            if (!(view instanceof ShortVersionEllipsizingTextView)) {
                return false;
            }
            if (!(obj instanceof CharSequence)) {
                if (obj != null) {
                    return false;
                }
                obj = null;
            }
            ShortVersionEllipsizingTextView shortVersionEllipsizingTextView = (ShortVersionEllipsizingTextView) view;
            shortVersionEllipsizingTextView.f2362a = (CharSequence) obj;
            shortVersionEllipsizingTextView.forceLayout();
            return true;
        }
        if (iOrdinal3 == 101) {
            if (!(view instanceof com.google.android.apps.gmm.base.views.textview.c) || !(obj instanceof Boolean)) {
                return false;
            }
            ((Boolean) obj).booleanValue();
            throw null;
        }
        if (iOrdinal3 == 28) {
            if (!(obj instanceof com.google.android.libraries.navigation.internal.ap.a)) {
                return false;
            }
            if (view instanceof com.google.android.libraries.navigation.internal.aby.a) {
                int i8 = ((com.google.android.libraries.navigation.internal.ap.a) obj).f20339a;
                throw null;
            }
            if (!(view instanceof com.google.android.libraries.navigation.internal.abz.a)) {
                return false;
            }
            int i9 = ((com.google.android.libraries.navigation.internal.ap.a) obj).f20339a;
            throw null;
        }
        if (iOrdinal3 == 29) {
            if (!(view instanceof SqueezedLabelView)) {
                return false;
            }
            if (obj == null) {
                return true;
            }
            ((SqueezedLabelView) view).setDesiredTextSize(((ap) obj).a(view.getContext()));
            return true;
        }
        if (iOrdinal3 == 55) {
            if (!(view instanceof com.google.android.apps.gmm.base.views.textview.c)) {
                return false;
            }
            if (!(obj instanceof CharSequence)) {
                if (obj != null) {
                    return false;
                }
                obj = null;
            }
            throw null;
        }
        if (iOrdinal3 == 56) {
            if (!(view instanceof EllipsizedMultiLineList)) {
                return false;
            }
            if (obj == null) {
                return true;
            }
            ((EllipsizedMultiLineList) view).setMarginBetweenLines(((ap) obj).d(view.getContext()));
            return true;
        }
        if (iOrdinal3 == 82) {
            if (!(view instanceof com.google.android.libraries.navigation.internal.ao.b)) {
                return false;
            }
            if (!(obj instanceof com.google.android.libraries.navigation.internal.ao.a)) {
                return false;
            }
            throw null;
        }
        if (iOrdinal3 == 83) {
            if (!(view instanceof ShortVersionEllipsizingTextView)) {
                return false;
            }
            ShortVersionEllipsizingTextView shortVersionEllipsizingTextView2 = (ShortVersionEllipsizingTextView) view;
            if (!(obj instanceof CharSequence)) {
                if (obj != null) {
                    if (!(obj instanceof t)) {
                        return false;
                    }
                    shortVersionEllipsizingTextView2.setOriginalText(((t) obj).b(view.getContext()));
                    return true;
                }
                obj = null;
            }
            shortVersionEllipsizingTextView2.setOriginalText((CharSequence) obj);
            return true;
        }
        if (iOrdinal3 == 96) {
            if (!(view instanceof com.google.android.libraries.navigation.internal.as.a)) {
                return false;
            }
            if (!(obj instanceof com.google.android.libraries.navigation.internal.as.b)) {
                if (obj != null) {
                    return false;
                }
                obj = null;
            }
            throw null;
        }
        if (iOrdinal3 == 97) {
            if ((view instanceof com.google.android.apps.gmm.base.views.scrollview.c) && (obj instanceof com.google.android.apps.gmm.base.views.scrollview.b)) {
                throw null;
            }
            if (!(view instanceof GmmHorizontalScrollView) || !(obj instanceof com.google.android.apps.gmm.base.views.scrollview.a)) {
                return false;
            }
            ((GmmHorizontalScrollView) view).f2350a = (com.google.android.apps.gmm.base.views.scrollview.a) obj;
            return true;
        }
        switch (iOrdinal3) {
            case 15:
                if (!(view instanceof CircularMaskedLinearLayout) || !(obj instanceof Integer)) {
                    return false;
                }
                CircularMaskedLinearLayout circularMaskedLinearLayout = (CircularMaskedLinearLayout) view;
                int color = circularMaskedLinearLayout.getResources().getColor(((Integer) obj).intValue());
                if (circularMaskedLinearLayout.f2317b == color) {
                    return true;
                }
                circularMaskedLinearLayout.f2317b = color;
                circularMaskedLinearLayout.f2316a = null;
                return true;
            case 16:
                if (!(view instanceof CircularMaskedLinearLayout)) {
                    return false;
                }
                CircularMaskedLinearLayout circularMaskedLinearLayout2 = (CircularMaskedLinearLayout) view;
                if (obj instanceof ap) {
                    iIntValue = ((ap) obj).e(view.getContext());
                } else {
                    if (!(obj instanceof Integer)) {
                        throw new IllegalArgumentException("Unable to resolve dimension pixel size: ".concat(String.valueOf(obj)));
                    }
                    iIntValue = ((Integer) obj).intValue();
                }
                circularMaskedLinearLayout2.f2318c = iIntValue;
                return true;
            case 17:
                if (!(view instanceof com.google.android.libraries.navigation.internal.as.a)) {
                    return false;
                }
                m.aY(obj, view);
                throw null;
            default:
                switch (iOrdinal3) {
                    case 32:
                        if (!(view instanceof com.google.android.libraries.navigation.internal.ao.b)) {
                            return false;
                        }
                        if (obj == null) {
                            throw null;
                        }
                        throw null;
                    case 33:
                        if (!(obj instanceof Integer)) {
                            return false;
                        }
                        if (view instanceof EllipsizedList) {
                            EllipsizedList ellipsizedList = (EllipsizedList) view;
                            ellipsizedList.f2342a = ((Integer) obj).intValue();
                            ellipsizedList.requestLayout();
                            ellipsizedList.invalidate();
                            return true;
                        }
                        if (view instanceof EllipsizingListLayout) {
                            ((EllipsizingListLayout) view).f2328b = ((Integer) obj).intValue();
                            return true;
                        }
                        if (!(view instanceof EllipsizedMultiLineList)) {
                            return false;
                        }
                        EllipsizedMultiLineList ellipsizedMultiLineList = (EllipsizedMultiLineList) view;
                        ellipsizedMultiLineList.f2345a = ((Integer) obj).intValue();
                        ellipsizedMultiLineList.requestLayout();
                        ellipsizedMultiLineList.invalidate();
                        return true;
                    case 34:
                        if (!(view instanceof com.google.android.apps.gmm.base.views.listview.a)) {
                            return false;
                        }
                        if (obj == null) {
                            return true;
                        }
                        throw null;
                    case 35:
                        if (!(view instanceof com.google.android.apps.gmm.base.views.textview.c)) {
                            return false;
                        }
                        if (!(obj instanceof CharSequence)) {
                            if (obj != null) {
                                return false;
                            }
                            obj = null;
                        }
                        throw null;
                    case 36:
                        if (!(view instanceof ExpandableTextView) || obj == null) {
                            return false;
                        }
                        ((ExpandableTextView) view).setExpanded$ar$ds(((Boolean) obj).booleanValue());
                        return true;
                    case 37:
                        if (!(view instanceof ConstrainedTextView)) {
                            return false;
                        }
                        if (obj != null) {
                            ((ConstrainedTextView) view).f2359b = (com.google.android.apps.gmm.base.views.textview.b) obj;
                            return true;
                        }
                        ((ConstrainedTextView) view).f2359b = ConstrainedTextView.f2358a;
                        return true;
                    default:
                        switch (iOrdinal3) {
                            case 64:
                                if (!(obj instanceof Integer)) {
                                    return true;
                                }
                                view.setTag(((Integer) obj).intValue(), Boolean.TRUE);
                                return true;
                            case 65:
                                if (!(view instanceof com.google.android.apps.gmm.base.views.textview.a) || !(obj instanceof Integer)) {
                                    return false;
                                }
                                throw null;
                            case 66:
                                if (!(view instanceof CompactMultiTextLinearLayout)) {
                                    return false;
                                }
                                if (obj == null) {
                                    return true;
                                }
                                ((CompactMultiTextLinearLayout) view).setMaxLinesInTotal(((Integer) obj).intValue());
                                return true;
                            case 67:
                                if (!(view instanceof CompactMultiTextLinearLayout)) {
                                    return false;
                                }
                                if (obj == null) {
                                    return true;
                                }
                                ((CompactMultiTextLinearLayout) view).setMaxLinesPerView(((Integer) obj).intValue());
                                return true;
                            case 68:
                                if (!(view instanceof com.google.android.apps.gmm.base.views.textview.a) || !(obj instanceof Integer)) {
                                    return false;
                                }
                                throw null;
                            case 69:
                                if (!(view instanceof SqueezedLabelView)) {
                                    return false;
                                }
                                if (obj == null) {
                                    return true;
                                }
                                ((SqueezedLabelView) view).setMinScaleX(((Float) obj).floatValue());
                                return true;
                            case 70:
                                if (!(view instanceof SqueezedLabelView)) {
                                    return false;
                                }
                                if (obj == null) {
                                    return true;
                                }
                                ((SqueezedLabelView) view).setMinTextSize(((ap) obj).e(view.getContext()));
                                return true;
                            case 71:
                                view.setScaleX(true != s.d(view) ? 1.0f : -1.0f);
                                return true;
                            default:
                                switch (iOrdinal3) {
                                    case 108:
                                        if (!(view instanceof com.google.android.libraries.navigation.internal.as.a)) {
                                            return false;
                                        }
                                        m.aY(obj, view);
                                        throw null;
                                    case 109:
                                        if (obj == null) {
                                            view.removeOnLayoutChangeListener(f20207f);
                                            ckVar.o(f20206a, null);
                                            view.setTranslationY(0.0f);
                                            return true;
                                        }
                                        if (!(obj instanceof Number)) {
                                            return false;
                                        }
                                        View.OnLayoutChangeListener onLayoutChangeListener = f20207f;
                                        view.addOnLayoutChangeListener(onLayoutChangeListener);
                                        ckVar.o(f20206a, (Number) obj);
                                        onLayoutChangeListener.onLayoutChange(view, 0, 0, 0, 0, 0, 0, 0, 0);
                                        return true;
                                    case 110:
                                        return d(obj, view);
                                    case 111:
                                        if (!(obj instanceof ao)) {
                                            return false;
                                        }
                                        ao aoVar = (ao) obj;
                                        Object obj3 = aoVar.f39444a;
                                        Object obj4 = aoVar.f39445b;
                                        if (obj3 instanceof ab) {
                                            obj2 = obj3;
                                        } else if (obj3 != null) {
                                            return false;
                                        }
                                        if (obj4 instanceof com.google.android.libraries.navigation.internal.ys.cf) {
                                            return d(com.google.android.libraries.navigation.internal.jn.d.d((ab) obj2, (com.google.android.libraries.navigation.internal.ys.cf) obj4), view);
                                        }
                                        return false;
                                    default:
                                        return false;
                                }
                        }
                }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mk.a, com.google.android.libraries.navigation.internal.mk.cx
    public final boolean b(cw cwVar, ck ckVar) {
        boolean z6 = cwVar instanceof com.google.android.libraries.navigation.internal.mk.e;
        View view = ckVar.f28817c;
        if (z6) {
            if (((com.google.android.libraries.navigation.internal.mk.e) cwVar).ordinal() != 151) {
                return false;
            }
            e(null, view);
            return true;
        }
        if (!(cwVar instanceof com.google.android.libraries.navigation.internal.ah.c)) {
            return false;
        }
        int iOrdinal = ((com.google.android.libraries.navigation.internal.ah.c) cwVar).ordinal();
        if (iOrdinal != 110 && iOrdinal != 111) {
            return false;
        }
        com.google.android.libraries.navigation.internal.af.a.b(view);
        com.google.android.libraries.navigation.internal.jn.d.g(view, null);
        return true;
    }
}
