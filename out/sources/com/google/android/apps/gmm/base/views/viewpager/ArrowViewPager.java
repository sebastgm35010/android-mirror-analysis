package com.google.android.apps.gmm.base.views.viewpager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.cx;

/* JADX INFO: loaded from: classes3.dex */
public class ArrowViewPager extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cx f2364a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ViewPager.OnPageChangeListener f2365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ViewPager f2366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PagerAdapter f2367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f2368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f2369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f2370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f2371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f2372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f2373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f2374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2377n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2378o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f2379p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ViewGroup.OnHierarchyChangeListener f2380q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final View.OnClickListener f2381r;

    public final class ArrowViewNext extends FrameLayout {
        public ArrowViewNext(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public ArrowViewNext(Context context, AttributeSet attributeSet, @AttrRes int i7) {
            super(context, attributeSet, i7);
        }
    }

    public final class ArrowViewPrevious extends FrameLayout {
        public ArrowViewPrevious(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public ArrowViewPrevious(Context context, AttributeSet attributeSet, @AttrRes int i7) {
            super(context, attributeSet, i7);
        }
    }

    public interface a {
        void a(int i7, b bVar, com.google.android.libraries.navigation.internal.jp.d dVar);
    }

    public enum b {
        USER_SWIPE,
        USER_ARROW_CLICK_PREVIOUS,
        USER_ARROW_CLICK_NEXT,
        PROGRAMMATIC
    }

    public ArrowViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2365b = new com.google.android.apps.gmm.base.views.viewpager.a(this);
        this.f2377n = 0;
        this.f2380q = new c(this);
        this.f2381r = new d(this);
        h();
    }

    public static com.google.android.libraries.navigation.internal.jp.d b(View view) {
        ab abVarC = com.google.android.libraries.navigation.internal.jn.d.c(view);
        com.google.android.libraries.navigation.internal.jp.d dVarA = com.google.android.libraries.navigation.internal.jn.d.a(view);
        if (abVarC != null && dVarA != null) {
            return dVarA;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() > 0) {
            return b(viewGroup.getChildAt(0));
        }
        return null;
    }

    private final void h() {
        GmmViewPager gmmViewPager = new GmmViewPager(getContext(), null);
        this.f2366c = gmmViewPager;
        addView(gmmViewPager, 0, new ViewGroup.LayoutParams(-1, -1));
        this.f2366c.addOnPageChangeListener(new com.google.android.apps.gmm.base.views.viewpager.b(this));
        this.f2379p = b.PROGRAMMATIC;
        g(Boolean.TRUE);
        setOnHierarchyChangeListener(this.f2380q);
        this.f2366c.addOnPageChangeListener(this.f2365b);
    }

    public final int a() {
        return this.f2366c.getCurrentItem();
    }

    public final void c() {
        this.f2379p = b.USER_ARROW_CLICK_NEXT;
        ViewPager viewPager = this.f2366c;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
    }

    public final void d() {
        this.f2379p = b.USER_ARROW_CLICK_PREVIOUS;
        ViewPager viewPager = this.f2366c;
        viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z6 = false;
        if (motionEvent.getAction() == 0 && !com.google.android.libraries.navigation.internal.at.a.a(this, motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        f fVar = this.f2370g;
        boolean z7 = fVar != null && fVar.a(motionEvent);
        f fVar2 = this.f2371h;
        if (fVar2 != null && fVar2.a(motionEvent)) {
            z6 = true;
        }
        if (!z7) {
            if (z6) {
                c();
            } else if (motionEvent.getAction() == 1) {
                this.f2379p = b.USER_SWIPE;
            }
            boolean zDispatchTouchEvent = this.f2366c.dispatchTouchEvent(motionEvent);
            this.f2379p = b.PROGRAMMATIC;
            return zDispatchTouchEvent;
        }
        d();
        motionEvent.setAction(3);
        boolean zDispatchTouchEvent2 = this.f2366c.dispatchTouchEvent(motionEvent);
        this.f2379p = b.PROGRAMMATIC;
        return zDispatchTouchEvent2;
    }

    public final void e(View view) {
        view.setOnClickListener(this.f2381r);
        bringChildToFront(view);
    }

    public final void f(int i7) {
        PagerAdapter pagerAdapter = this.f2367d;
        int count = pagerAdapter == null ? 0 : pagerAdapter.getCount();
        boolean z6 = this.f2372i;
        boolean z7 = z6 && i7 > 0;
        boolean z8 = z6 && (i7 < count + (-1) || count == 0);
        View view = this.f2368e;
        if (view != null) {
            view.setVisibility(true != z7 ? 4 : 0);
        }
        View view2 = this.f2369f;
        if (view2 != null) {
            view2.setVisibility(true != z8 ? 4 : 0);
        }
    }

    public final void g(Boolean bool) {
        this.f2372i = bool.booleanValue();
        f(this.f2366c.getCurrentItem());
    }

    public ArrowViewPager(Context context, AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        this.f2365b = new com.google.android.apps.gmm.base.views.viewpager.a(this);
        this.f2377n = 0;
        this.f2380q = new c(this);
        this.f2381r = new d(this);
        h();
    }
}
