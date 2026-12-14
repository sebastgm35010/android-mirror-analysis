package com.google.android.apps.gmm.base.views.viewpager;

import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.ml.k;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements cx {
    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean a(cw cwVar, Object obj, ck ckVar) {
        int itemPosition;
        if (!(cwVar instanceof com.google.android.libraries.navigation.internal.ah.c)) {
            return false;
        }
        View view = ckVar.f28817c;
        int iOrdinal = ((com.google.android.libraries.navigation.internal.ah.c) cwVar).ordinal();
        if (iOrdinal == 79) {
            if (!(view instanceof ArrowViewPager)) {
                return false;
            }
            if (obj == null) {
                obj = null;
            } else if (!(obj instanceof ArrowViewPager.a)) {
                return false;
            }
            ((ArrowViewPager) view).f2373j = (ArrowViewPager.a) obj;
            return true;
        }
        if (iOrdinal == 81) {
            if (!(view instanceof ArrowViewPager)) {
                return false;
            }
            if (obj == null) {
                obj = null;
            } else if (!(obj instanceof e)) {
                return false;
            }
            ((ArrowViewPager) view).f2374k = (e) obj;
            return true;
        }
        if (iOrdinal == 114) {
            if (!(view instanceof ArrowViewPager) || !(obj instanceof Boolean)) {
                return false;
            }
            ((ArrowViewPager) view).f2366c.setFocusable(((Boolean) obj).booleanValue());
            return true;
        }
        switch (iOrdinal) {
            case 7:
                if (!(view instanceof ArrowViewPager) || !(obj instanceof bt)) {
                    return false;
                }
                ArrowViewPager arrowViewPager = (ArrowViewPager) view;
                k kVar = new k(ckVar.f28821g.l(), (bt) obj);
                arrowViewPager.f2367d = kVar;
                arrowViewPager.f2366c.setAdapter(kVar);
                arrowViewPager.f(arrowViewPager.f2366c.getCurrentItem());
                return true;
            case 8:
                if (!(view instanceof ArrowViewPager)) {
                    return false;
                }
                if (obj == null) {
                    obj = null;
                }
                ArrowViewPager arrowViewPager2 = (ArrowViewPager) view;
                PagerAdapter pagerAdapter = arrowViewPager2.f2367d;
                if (pagerAdapter != null && obj != null && (itemPosition = pagerAdapter.getItemPosition(obj)) != -2 && itemPosition != arrowViewPager2.a()) {
                    arrowViewPager2.f2366c.setCurrentItem(itemPosition);
                    arrowViewPager2.f(itemPosition);
                }
                return true;
            case 9:
                if (!(view instanceof ArrowViewPager) || !(obj instanceof List)) {
                    return false;
                }
                List list = (List) obj;
                PagerAdapter pagerAdapter2 = ((ArrowViewPager) view).f2367d;
                if (pagerAdapter2 != null) {
                    ((com.google.android.libraries.navigation.internal.ml.b) pagerAdapter2).b(list);
                }
                return true;
            case 10:
                if (!(view instanceof ArrowViewPager) || !(obj instanceof Boolean)) {
                    return false;
                }
                ((ArrowViewPager) view).g((Boolean) obj);
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean b(cw cwVar, ck ckVar) {
        return false;
    }
}
