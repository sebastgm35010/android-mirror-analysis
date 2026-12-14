package com.google.android.apps.gmm.base.views.viewpager;

import android.content.Context;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.libraries.navigation.internal.ye.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class GmmViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f2387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f2388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f2389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f2390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f2391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ViewPager.OnPageChangeListener f2392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PagerAdapter f2393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewPager.OnPageChangeListener f2394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2397k;

    class a extends PagerAdapter {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final j f2398e = j.e("com.google.android.apps.gmm.base.views.viewpager.GmmViewPager$a");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        GmmViewPager f2399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final PagerAdapter f2400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        DataSetObserver f2401c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2402d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final HashMap f2403f = new HashMap();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private WeakReference f2404g = new WeakReference(null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f2405h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f2406i;

        public a(GmmViewPager gmmViewPager, PagerAdapter pagerAdapter) {
            this.f2399a = gmmViewPager;
            this.f2400b = pagerAdapter;
            i iVar = new i(gmmViewPager);
            this.f2401c = iVar;
            pagerAdapter.registerDataSetObserver(iVar);
            this.f2405h = pagerAdapter.getCount();
            this.f2406i = gmmViewPager.f2389c;
        }

        final int a(int i7) {
            int i8 = this.f2405h;
            if (i8 == 0) {
                return 0;
            }
            return this.f2406i ? (i8 - i7) - 1 : i7;
        }

        final void b(int i7) {
            boolean z6 = true;
            this.f2402d = i7 == 1;
            try {
                int currentItem = this.f2399a.getCurrentItem();
                Object obj = this.f2404g.get();
                if (obj != null && getItemPosition(obj) != -2) {
                    z6 = false;
                }
                this.f2406i = this.f2399a.f2389c;
                this.f2405h = this.f2400b.getCount();
                notifyDataSetChanged();
                if (z6) {
                    this.f2399a.setCurrentItem(Math.max(0, Math.min(this.f2405h - 1, currentItem)), false);
                }
                GmmViewPager gmmViewPager = this.f2399a;
                gmmViewPager.b(gmmViewPager.getCurrentItem());
            } finally {
                this.f2402d = false;
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
            if (obj == this.f2404g.get()) {
                this.f2404g = new WeakReference(null);
            }
            this.f2403f.remove(obj);
            try {
                this.f2400b.destroyItem(viewGroup, a(i7), obj);
            } catch (RuntimeException e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2398e.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new RuntimeException(String.format("destroyItem failed for container %s and object %s. Mostly likely object is null.", viewGroup, obj), e7))).F((char) 15)).o();
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final void finishUpdate(ViewGroup viewGroup) {
            this.f2400b.finishUpdate(viewGroup);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getCount() {
            return this.f2405h;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getItemPosition(Object obj) {
            if (this.f2402d) {
                return a(((Integer) this.f2403f.get(obj)).intValue());
            }
            int itemPosition = this.f2400b.getItemPosition(obj);
            if (itemPosition == -1) {
                return a(((Integer) this.f2403f.get(obj)).intValue());
            }
            if (itemPosition == -2) {
                return -2;
            }
            return a(itemPosition);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final CharSequence getPageTitle(int i7) {
            return this.f2400b.getPageTitle(a(i7));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final float getPageWidth(int i7) {
            return this.f2400b.getPageWidth(a(i7));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final Object instantiateItem(ViewGroup viewGroup, int i7) {
            PagerAdapter pagerAdapter = this.f2400b;
            int iA = a(i7);
            Object objInstantiateItem = pagerAdapter.instantiateItem(viewGroup, iA);
            this.f2403f.put(objInstantiateItem, Integer.valueOf(iA));
            return objInstantiateItem;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final boolean isViewFromObject(View view, Object obj) {
            return this.f2400b.isViewFromObject(view, obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
            this.f2400b.restoreState(parcelable, classLoader);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final Parcelable saveState() {
            return this.f2400b.saveState();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final void setPrimaryItem(ViewGroup viewGroup, int i7, Object obj) {
            int iA = a(i7);
            this.f2404g = new WeakReference(obj);
            this.f2400b.setPrimaryItem(viewGroup, iA, obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final void startUpdate(ViewGroup viewGroup) {
            this.f2400b.startUpdate(viewGroup);
        }
    }

    public GmmViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2387a = true;
        this.f2388b = true;
        this.f2389c = false;
        this.f2396j = true;
        this.f2390d = true;
        this.f2395i = new ArrayList(1);
        h hVar = new h(this);
        this.f2392f = hVar;
        super.addOnPageChangeListener(hVar);
    }

    public final int a(int i7) {
        a aVar = this.f2391e;
        return aVar != null ? aVar.a(i7) : i7;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f2395i.add(onPageChangeListener);
    }

    public final void b(int i7) {
        View childAt;
        if (i7 != this.f2397k) {
            this.f2397k = i7;
            ViewPager.OnPageChangeListener onPageChangeListener = this.f2394h;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(i7);
            }
            ArrayList arrayList = this.f2395i;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((ViewPager.OnPageChangeListener) arrayList.get(i8)).onPageSelected(i7);
            }
            if (this.f2396j && this.f2390d && (childAt = getChildAt(i7)) != null) {
                int importantForAccessibility = childAt.getImportantForAccessibility();
                childAt.setImportantForAccessibility(1);
                childAt.sendAccessibilityEvent(8);
                childAt.setImportantForAccessibility(importantForAccessibility);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean canScrollHorizontally(int i7) {
        if (isShown() && this.f2387a) {
            return super.canScrollHorizontally(i7);
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final PagerAdapter getAdapter() {
        return this.f2393g;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final int getCurrentItem() {
        return a(super.getCurrentItem());
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f2387a) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (IllegalArgumentException unused) {
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        boolean zB = com.google.android.libraries.navigation.internal.ka.c.b(this);
        if (zB != this.f2389c) {
            this.f2389c = zB;
            a aVar = this.f2391e;
            if (aVar != null) {
                this.f2390d = false;
                aVar.b(1);
                this.f2390d = true;
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f2387a) {
            try {
                return super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException | IndexOutOfBoundsException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f2395i.remove(onPageChangeListener);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setAdapter(PagerAdapter pagerAdapter) {
        a aVar = this.f2391e;
        if (aVar != null) {
            aVar.f2400b.unregisterDataSetObserver(aVar.f2401c);
            aVar.f2399a = null;
            aVar.f2401c = null;
            this.f2391e = null;
        }
        this.f2393g = pagerAdapter;
        if (pagerAdapter != null) {
            this.f2391e = new a(this, pagerAdapter);
        }
        super.setAdapter(this.f2391e);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i7) {
        this.f2390d = false;
        boolean z6 = this.f2388b;
        int iA = a(i7);
        if (z6) {
            super.setCurrentItem(iA);
        } else {
            super.setCurrentItem(iA, false);
        }
        this.f2390d = true;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f2394h = onPageChangeListener;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i7, boolean z6) {
        this.f2390d = false;
        super.setCurrentItem(a(i7), z6);
        this.f2390d = true;
    }
}
