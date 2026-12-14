package net.easyconn.carman.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.viewpager.widget.PagerAdapter;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class ManagerAppPager extends ViewGroup {

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    static final int[] f57930f1 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private static final Comparator f57931g1 = new a();

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private static final Interpolator f57932h1 = new b();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final i f57933i1 = new i();
    private boolean A0;
    private int B0;
    private boolean C0;
    private boolean D0;
    private int E0;
    private int F0;
    private int G0;
    private float H0;
    private float I0;
    private float J0;
    private float K0;
    private int L0;
    private VelocityTracker M0;
    private int N0;
    private int O0;
    private int P0;
    private int Q0;
    private boolean R0;
    private EdgeEffect S0;
    private EdgeEffect T0;
    private boolean U0;
    private boolean V0;
    private boolean W0;
    private int X0;
    private List Y0;
    private List Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f57934a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f57935b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private ArrayList f57936b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final Runnable f57937c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f57938d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private float f57939e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ArrayList f57940f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final e f57941g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Rect f57942h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    PagerAdapter f57943i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    int f57944j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f57945k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Parcelable f57946l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private ClassLoader f57947m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Scroller f57948n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f57949o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private h f57950p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f57951q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private Drawable f57952r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f57953s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f57954t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private float f57955u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private float f57956v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f57957w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f57958x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f57959y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f57960z0;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DecorView {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f57967b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Parcelable f57968f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        ClassLoader f57969g0;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f57967b + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f57967b);
            parcel.writeParcelable(this.f57968f0, i7);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f57967b = parcel.readInt();
            this.f57968f0 = parcel.readParcelable(classLoader);
            this.f57969g0 = classLoader;
        }
    }

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e eVar, e eVar2) {
            return eVar.f57974b - eVar2.f57974b;
        }
    }

    class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f7) {
            float f8 = f7 - 1.0f;
            return (f8 * f8 * f8 * f8 * f8) + 1.0f;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ManagerAppPager.this.setScrollState(0);
            ManagerAppPager.this.B();
        }
    }

    class d implements OnApplyWindowInsetsListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f57971a = new Rect();

        d() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
            if (windowInsetsCompatOnApplyWindowInsets.isConsumed()) {
                return windowInsetsCompatOnApplyWindowInsets;
            }
            Rect rect = this.f57971a;
            rect.left = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetLeft();
            rect.top = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetTop();
            rect.right = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetRight();
            rect.bottom = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetBottom();
            int childCount = ManagerAppPager.this.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                WindowInsetsCompat windowInsetsCompatDispatchApplyWindowInsets = ViewCompat.dispatchApplyWindowInsets(ManagerAppPager.this.getChildAt(i7), windowInsetsCompatOnApplyWindowInsets);
                rect.left = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetLeft(), rect.left);
                rect.top = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetTop(), rect.top);
                rect.right = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetRight(), rect.right);
                rect.bottom = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetBottom(), rect.bottom);
            }
            return windowInsetsCompatOnApplyWindowInsets.replaceSystemWindowInsets(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f57974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f57975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f57976d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f57977e;

        e() {
        }
    }

    class f extends AccessibilityDelegateCompat {
        f() {
        }

        private boolean canScroll() {
            PagerAdapter pagerAdapter = ManagerAppPager.this.f57943i0;
            return pagerAdapter != null && pagerAdapter.getCount() > 1;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            PagerAdapter pagerAdapter;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ManagerAppPager.class.getName());
            accessibilityEvent.setScrollable(canScroll());
            if (accessibilityEvent.getEventType() != 4096 || (pagerAdapter = ManagerAppPager.this.f57943i0) == null) {
                return;
            }
            accessibilityEvent.setItemCount(pagerAdapter.getCount());
            accessibilityEvent.setFromIndex(ManagerAppPager.this.f57944j0);
            accessibilityEvent.setToIndex(ManagerAppPager.this.f57944j0);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName(ManagerAppPager.class.getName());
            accessibilityNodeInfoCompat.setScrollable(canScroll());
            if (ManagerAppPager.this.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.addAction(4096);
            }
            if (ManagerAppPager.this.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.addAction(8192);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
            if (super.performAccessibilityAction(view, i7, bundle)) {
                return true;
            }
            if (i7 == 4096) {
                if (!ManagerAppPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ManagerAppPager managerAppPager = ManagerAppPager.this;
                managerAppPager.setCurrentItem(managerAppPager.f57944j0 + 1);
                return true;
            }
            if (i7 != 8192 || !ManagerAppPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ManagerAppPager managerAppPager2 = ManagerAppPager.this;
            managerAppPager2.setCurrentItem(managerAppPager2.f57944j0 - 1);
            return true;
        }
    }

    public interface g {
    }

    private class h extends DataSetObserver {
        h() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ManagerAppPager.this.f();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ManagerAppPager.this.f();
        }
    }

    static class i implements Comparator {
        i() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z6 = layoutParams.f57961a;
            if (z6 != layoutParams2.f57961a) {
                return z6 ? 1 : -1;
            }
            return layoutParams.f57965e - layoutParams2.f57965e;
        }
    }

    public ManagerAppPager(Context context) {
        super(context);
        this.f57940f0 = new ArrayList();
        this.f57941g0 = new e();
        this.f57942h0 = new Rect();
        this.f57945k0 = -1;
        this.f57946l0 = null;
        this.f57947m0 = null;
        this.f57955u0 = -3.4028235E38f;
        this.f57956v0 = Float.MAX_VALUE;
        this.B0 = 1;
        this.L0 = -1;
        this.U0 = true;
        this.V0 = false;
        this.f57937c1 = new c();
        this.f57938d1 = 0;
        this.f57939e1 = 0.6f;
        s();
    }

    private boolean A(float f7) {
        boolean z6;
        boolean z7;
        float f8 = this.H0 - f7;
        this.H0 = f7;
        float scrollX = getScrollX() + f8;
        float clientWidth = getClientWidth();
        float f9 = this.f57955u0 * clientWidth;
        float f10 = this.f57956v0 * clientWidth;
        boolean z8 = false;
        e eVar = (e) this.f57940f0.get(0);
        ArrayList arrayList = this.f57940f0;
        e eVar2 = (e) arrayList.get(arrayList.size() - 1);
        if (eVar.f57974b != 0) {
            f9 = eVar.f57977e * clientWidth;
            z6 = false;
        } else {
            z6 = true;
        }
        if (eVar2.f57974b != this.f57943i0.getCount() - 1) {
            f10 = eVar2.f57977e * clientWidth;
            z7 = false;
        } else {
            z7 = true;
        }
        if (scrollX < f9) {
            if (z6) {
                this.S0.onPull(Math.abs(f9 - scrollX) / clientWidth);
                z8 = true;
            }
            scrollX = f9;
        } else if (scrollX > f10) {
            if (z7) {
                this.T0.onPull(Math.abs(scrollX - f10) / clientWidth);
                z8 = true;
            }
            scrollX = f10;
        }
        int i7 = (int) scrollX;
        this.H0 += scrollX - i7;
        scrollTo(i7, getScrollY());
        z(i7);
        return z8;
    }

    private void D(int i7, int i8, int i9, int i10) {
        if (i8 > 0 && !this.f57940f0.isEmpty()) {
            if (!this.f57948n0.isFinished()) {
                this.f57948n0.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i8 - getPaddingLeft()) - getPaddingRight()) + i10)) * (((i7 - getPaddingLeft()) - getPaddingRight()) + i9)), getScrollY());
                return;
            }
        }
        e eVarR = r(this.f57944j0);
        int iMin = (int) ((eVarR != null ? Math.min(eVarR.f57977e, this.f57956v0) : 0.0f) * ((i7 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            e(false);
            scrollTo(iMin, getScrollY());
        }
    }

    private void E() {
        int i7 = 0;
        while (i7 < getChildCount()) {
            if (!((LayoutParams) getChildAt(i7).getLayoutParams()).f57961a) {
                removeViewAt(i7);
                i7--;
            }
            i7++;
        }
    }

    private void F(boolean z6) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z6);
        }
    }

    private boolean G() {
        this.L0 = -1;
        l();
        this.S0.onRelease();
        this.T0.onRelease();
        return this.S0.isFinished() || this.T0.isFinished();
    }

    private void H(int i7, boolean z6, int i8, boolean z7) {
        e eVarR = r(i7);
        int clientWidth = eVarR != null ? (int) (getClientWidth() * Math.max(this.f57955u0, Math.min(eVarR.f57977e, this.f57956v0))) : 0;
        if (z6) {
            M(clientWidth, 0, i8);
            if (z7) {
                i(i7);
                return;
            }
            return;
        }
        if (z7) {
            i(i7);
        }
        e(false);
        scrollTo(clientWidth, 0);
        z(clientWidth);
    }

    private void L(PagerAdapter pagerAdapter, DataSetObserver dataSetObserver) {
        if (pagerAdapter != null) {
            try {
                Method declaredMethod = PagerAdapter.class.getDeclaredMethod("setViewPagerObserver", DataSetObserver.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(pagerAdapter, dataSetObserver);
            } catch (Exception e7) {
                L.e("ManagerAppPager", "setViewPagerObserver" + e7);
            }
        }
    }

    private void N() {
        if (this.f57934a1 != 0) {
            ArrayList arrayList = this.f57936b1;
            if (arrayList == null) {
                this.f57936b1 = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                this.f57936b1.add(getChildAt(i7));
            }
            Collections.sort(this.f57936b1, f57933i1);
        }
    }

    private void c(e eVar, int i7, e eVar2) {
        int i8;
        int i9;
        e eVar3;
        e eVar4;
        int count = this.f57943i0.getCount();
        int clientWidth = getClientWidth();
        float f7 = clientWidth > 0 ? this.f57951q0 / clientWidth : 0.0f;
        if (eVar2 != null) {
            int i10 = eVar2.f57974b;
            int i11 = eVar.f57974b;
            if (i10 < i11) {
                float pageWidth = eVar2.f57977e + eVar2.f57976d + f7;
                int i12 = i10 + 1;
                int i13 = 0;
                while (i12 <= eVar.f57974b && i13 < this.f57940f0.size()) {
                    Object obj = this.f57940f0.get(i13);
                    while (true) {
                        eVar4 = (e) obj;
                        if (i12 <= eVar4.f57974b || i13 >= this.f57940f0.size() - 1) {
                            break;
                        }
                        i13++;
                        obj = this.f57940f0.get(i13);
                    }
                    while (i12 < eVar4.f57974b) {
                        pageWidth += this.f57943i0.getPageWidth(i12) + f7;
                        i12++;
                    }
                    eVar4.f57977e = pageWidth;
                    pageWidth += eVar4.f57976d + f7;
                    i12++;
                }
            } else if (i10 > i11) {
                int size = this.f57940f0.size() - 1;
                float pageWidth2 = eVar2.f57977e;
                while (true) {
                    i10--;
                    if (i10 < eVar.f57974b || size < 0) {
                        break;
                    }
                    Object obj2 = this.f57940f0.get(size);
                    while (true) {
                        eVar3 = (e) obj2;
                        if (i10 >= eVar3.f57974b || size <= 0) {
                            break;
                        }
                        size--;
                        obj2 = this.f57940f0.get(size);
                    }
                    while (i10 > eVar3.f57974b) {
                        pageWidth2 -= this.f57943i0.getPageWidth(i10) + f7;
                        i10--;
                    }
                    pageWidth2 -= eVar3.f57976d + f7;
                    eVar3.f57977e = pageWidth2;
                }
            }
        }
        int size2 = this.f57940f0.size();
        float pageWidth3 = eVar.f57977e;
        int i14 = eVar.f57974b;
        int i15 = i14 - 1;
        this.f57955u0 = i14 == 0 ? pageWidth3 : -3.4028235E38f;
        int i16 = count - 1;
        this.f57956v0 = i14 == i16 ? (eVar.f57976d + pageWidth3) - 1.0f : Float.MAX_VALUE;
        int i17 = i7 - 1;
        while (i17 >= 0) {
            e eVar5 = (e) this.f57940f0.get(i17);
            while (true) {
                i9 = eVar5.f57974b;
                if (i15 <= i9) {
                    break;
                }
                pageWidth3 -= this.f57943i0.getPageWidth(i15) + f7;
                i15--;
            }
            pageWidth3 -= eVar5.f57976d + f7;
            eVar5.f57977e = pageWidth3;
            if (i9 == 0) {
                this.f57955u0 = pageWidth3;
            }
            i17--;
            i15--;
        }
        float pageWidth4 = eVar.f57977e + eVar.f57976d + f7;
        int i18 = eVar.f57974b + 1;
        int i19 = i7 + 1;
        while (i19 < size2) {
            e eVar6 = (e) this.f57940f0.get(i19);
            while (true) {
                i8 = eVar6.f57974b;
                if (i18 >= i8) {
                    break;
                }
                pageWidth4 += this.f57943i0.getPageWidth(i18) + f7;
                i18++;
            }
            if (i8 == i16) {
                this.f57956v0 = (eVar6.f57976d + pageWidth4) - 1.0f;
            }
            eVar6.f57977e = pageWidth4;
            pageWidth4 += eVar6.f57976d + f7;
            i19++;
            i18++;
        }
        this.V0 = false;
    }

    private void e(boolean z6) {
        boolean z7 = this.f57938d1 == 2;
        if (z7) {
            setScrollingCacheEnabled(false);
            if (!this.f57948n0.isFinished()) {
                this.f57948n0.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f57948n0.getCurrX();
                int currY = this.f57948n0.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        z(currX);
                    }
                }
            }
        }
        this.A0 = false;
        for (int i7 = 0; i7 < this.f57940f0.size(); i7++) {
            e eVar = (e) this.f57940f0.get(i7);
            if (eVar.f57975c) {
                eVar.f57975c = false;
                z7 = true;
            }
        }
        if (z7) {
            if (z6) {
                ViewCompat.postOnAnimation(this, this.f57937c1);
            } else {
                this.f57937c1.run();
            }
        }
    }

    private int g(int i7, float f7, int i8, int i9) {
        if (Math.abs(i9) <= this.P0 || Math.abs(i8) <= this.N0) {
            i7 = (int) (i7 + f7 + (i7 >= this.f57944j0 ? 1.0f - this.f57939e1 : this.f57939e1));
        } else if (i8 <= 0) {
            i7++;
        }
        if (this.f57940f0.size() <= 0) {
            return i7;
        }
        e eVar = (e) this.f57940f0.get(0);
        ArrayList arrayList = this.f57940f0;
        return Math.max(eVar.f57974b, Math.min(i7, ((e) arrayList.get(arrayList.size() - 1)).f57974b));
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void h(int i7, float f7, int i8) {
        List list = this.Y0;
        if (list != null) {
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                com.google.android.libraries.navigation.internal.zi.q.a(this.Y0.get(i9));
            }
        }
    }

    private void i(int i7) {
        List list = this.Y0;
        if (list != null) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                com.google.android.libraries.navigation.internal.zi.q.a(this.Y0.get(i8));
            }
        }
    }

    private void j(int i7) {
        List list = this.Y0;
        if (list != null) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                com.google.android.libraries.navigation.internal.zi.q.a(this.Y0.get(i8));
            }
        }
    }

    private void l() {
        this.C0 = false;
        this.D0 = false;
        VelocityTracker velocityTracker = this.M0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.M0 = null;
        }
    }

    private Rect n(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private e q() {
        int i7;
        int clientWidth = getClientWidth();
        float f7 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f8 = clientWidth > 0 ? this.f57951q0 / clientWidth : 0.0f;
        int i8 = 0;
        boolean z6 = true;
        e eVar = null;
        int i9 = -1;
        float f9 = 0.0f;
        while (i8 < this.f57940f0.size()) {
            e eVar2 = (e) this.f57940f0.get(i8);
            if (!z6 && eVar2.f57974b != (i7 = i9 + 1)) {
                eVar2 = this.f57941g0;
                eVar2.f57977e = f7 + f9 + f8;
                eVar2.f57974b = i7;
                eVar2.f57976d = this.f57943i0.getPageWidth(i7);
                i8--;
            }
            e eVar3 = eVar2;
            f7 = eVar3.f57977e;
            float f10 = eVar3.f57976d + f7 + f8;
            if (!z6 && scrollX < f7) {
                return eVar;
            }
            if (scrollX < f10 || i8 == this.f57940f0.size() - 1) {
                return eVar3;
            }
            int i10 = eVar3.f57974b;
            float f11 = eVar3.f57976d;
            i8++;
            z6 = false;
            i9 = i10;
            f9 = f11;
            eVar = eVar3;
        }
        return eVar;
    }

    private void setScrollingCacheEnabled(boolean z6) {
        if (this.f57960z0 != z6) {
            this.f57960z0 = z6;
        }
    }

    private static boolean t(View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    private boolean u(float f7, float f8) {
        return (f7 < ((float) this.F0) && f8 > 0.0f) || (f7 > ((float) (getWidth() - this.F0)) && f8 < 0.0f);
    }

    private void w(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.L0) {
            int i7 = actionIndex == 0 ? 1 : 0;
            this.H0 = motionEvent.getX(i7);
            this.L0 = motionEvent.getPointerId(i7);
            VelocityTracker velocityTracker = this.M0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean z(int i7) {
        if (this.f57940f0.size() == 0) {
            if (this.U0) {
                return false;
            }
            this.W0 = false;
            v(0, 0.0f, 0);
            if (this.W0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        e eVarQ = q();
        int clientWidth = getClientWidth();
        int i8 = this.f57951q0;
        int i9 = clientWidth + i8;
        float f7 = clientWidth;
        int i10 = eVarQ.f57974b;
        float f8 = ((i7 / f7) - eVarQ.f57977e) / (eVarQ.f57976d + (i8 / f7));
        this.W0 = false;
        v(i10, f8, (int) (i9 * f8));
        if (this.W0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    void B() {
        C(this.f57944j0);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cb A[PHI: r7 r10 r15
  0x00cb: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00ef, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00cb: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00ef, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00cb: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00ef, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    void C(int i7) {
        e eVarR;
        String hexString;
        e eVarA;
        e eVarP;
        e eVar;
        int i8 = this.f57944j0;
        if (i8 != i7) {
            eVarR = r(i8);
            this.f57944j0 = i7;
        } else {
            eVarR = null;
        }
        if (this.f57943i0 == null) {
            N();
            return;
        }
        if (this.A0) {
            N();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.f57943i0.startUpdate((ViewGroup) this);
        int i9 = this.B0;
        int iMax = Math.max(0, this.f57944j0 - i9);
        int count = this.f57943i0.getCount();
        int iMin = Math.min(count - 1, this.f57944j0 + i9);
        if (count != this.f57935b) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f57935b + ", found: " + count + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f57943i0.getClass());
        }
        int i10 = 0;
        while (true) {
            if (i10 < this.f57940f0.size()) {
                eVarA = (e) this.f57940f0.get(i10);
                int i11 = eVarA.f57974b;
                int i12 = this.f57944j0;
                if (i11 >= i12) {
                    if (i11 != i12) {
                        break;
                    } else {
                        break;
                    }
                }
                i10++;
            }
            eVarA = null;
            break;
        }
        if (eVarA == null && count > 0) {
            eVarA = a(this.f57944j0, i10);
        }
        if (eVarA != null) {
            int i13 = i10 - 1;
            e eVar2 = i13 >= 0 ? (e) this.f57940f0.get(i13) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - eVarA.f57976d) + (getPaddingLeft() / clientWidth);
            float f7 = 0.0f;
            for (int i14 = this.f57944j0 - 1; i14 >= 0; i14--) {
                if (f7 < paddingLeft || i14 >= iMax) {
                    if (eVar2 == null || i14 != eVar2.f57974b) {
                        f7 += a(i14, i13 + 1).f57976d;
                        i10++;
                        if (i13 >= 0) {
                            eVar = (e) this.f57940f0.get(i13);
                        } else {
                            eVar = null;
                        }
                    } else {
                        f7 += eVar2.f57976d;
                        i13--;
                        if (i13 >= 0) {
                            eVar = (e) this.f57940f0.get(i13);
                        } else {
                            eVar = null;
                        }
                    }
                    eVar2 = eVar;
                } else {
                    if (eVar2 == null) {
                        break;
                    }
                    if (i14 == eVar2.f57974b && !eVar2.f57975c) {
                        this.f57940f0.remove(i13);
                        this.f57943i0.destroyItem((ViewGroup) this, i14, eVar2.f57973a);
                        i13--;
                        i10--;
                        if (i13 >= 0) {
                            eVar = (e) this.f57940f0.get(i13);
                        } else {
                            eVar = null;
                        }
                        eVar2 = eVar;
                    }
                }
            }
            float f8 = eVarA.f57976d;
            int i15 = i10 + 1;
            if (f8 < 2.0f) {
                e eVar3 = i15 < this.f57940f0.size() ? (e) this.f57940f0.get(i15) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i16 = this.f57944j0;
                while (true) {
                    i16++;
                    if (i16 >= count) {
                        break;
                    }
                    if (f8 >= paddingRight && i16 > iMin) {
                        if (eVar3 == null) {
                            break;
                        }
                        if (i16 == eVar3.f57974b && !eVar3.f57975c) {
                            this.f57940f0.remove(i15);
                            this.f57943i0.destroyItem((ViewGroup) this, i16, eVar3.f57973a);
                            if (i15 < this.f57940f0.size()) {
                                eVar3 = (e) this.f57940f0.get(i15);
                            }
                        }
                    } else if (eVar3 == null || i16 != eVar3.f57974b) {
                        e eVarA2 = a(i16, i15);
                        i15++;
                        f8 += eVarA2.f57976d;
                        eVar3 = i15 < this.f57940f0.size() ? (e) this.f57940f0.get(i15) : null;
                    } else {
                        f8 += eVar3.f57976d;
                        i15++;
                        if (i15 < this.f57940f0.size()) {
                            eVar3 = (e) this.f57940f0.get(i15);
                        }
                    }
                }
            }
            c(eVarA, i10, eVarR);
            this.f57943i0.setPrimaryItem((ViewGroup) this, this.f57944j0, eVarA.f57973a);
        }
        this.f57943i0.finishUpdate((ViewGroup) this);
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.f57966f = i17;
            if (!layoutParams.f57961a && layoutParams.f57963c == 0.0f && (eVarP = p(childAt)) != null) {
                layoutParams.f57963c = eVarP.f57976d;
                layoutParams.f57965e = eVarP.f57974b;
            }
        }
        N();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            e eVarO = viewFindFocus != null ? o(viewFindFocus) : null;
            if (eVarO == null || eVarO.f57974b != this.f57944j0) {
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    e eVarP2 = p(childAt2);
                    if (eVarP2 != null && eVarP2.f57974b == this.f57944j0 && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void I(int i7, boolean z6) {
        this.A0 = false;
        J(i7, z6, false);
    }

    void J(int i7, boolean z6, boolean z7) {
        K(i7, z6, z7, 0);
    }

    void K(int i7, boolean z6, boolean z7, int i8) {
        PagerAdapter pagerAdapter = this.f57943i0;
        if (pagerAdapter == null || pagerAdapter.getCount() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z7 && this.f57944j0 == i7 && this.f57940f0.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        } else if (i7 >= this.f57943i0.getCount()) {
            i7 = this.f57943i0.getCount() - 1;
        }
        int i9 = this.B0;
        int i10 = this.f57944j0;
        if (i7 > i10 + i9 || i7 < i10 - i9) {
            for (int i11 = 0; i11 < this.f57940f0.size(); i11++) {
                ((e) this.f57940f0.get(i11)).f57975c = true;
            }
        }
        boolean z8 = this.f57944j0 != i7;
        if (!this.U0) {
            C(i7);
            H(i7, z6, i8, z8);
        } else {
            this.f57944j0 = i7;
            if (z8) {
                i(i7);
            }
            requestLayout();
        }
    }

    void M(int i7, int i8, int i9) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f57948n0;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.f57949o0 ? this.f57948n0.getCurrX() : this.f57948n0.getStartX();
            this.f57948n0.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i10 = scrollX;
        int scrollY = getScrollY();
        int i11 = i7 - i10;
        int i12 = i8 - scrollY;
        if (i11 == 0 && i12 == 0) {
            e(false);
            B();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i13 = clientWidth / 2;
        float f7 = clientWidth;
        float f8 = i13;
        float fK = f8 + (k(Math.min(1.0f, (Math.abs(i11) * 1.0f) / f7)) * f8);
        int iAbs2 = Math.abs(i9);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fK / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i11) / ((f7 * this.f57943i0.getPageWidth(this.f57944j0)) + this.f57951q0)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.f57949o0 = false;
        this.f57948n0.startScroll(i10, scrollY, i11, i12, iMin);
        ViewCompat.postInvalidateOnAnimation(this);
    }

    e a(int i7, int i8) {
        e eVar = new e();
        eVar.f57974b = i7;
        eVar.f57973a = this.f57943i0.instantiateItem((ViewGroup) this, i7);
        eVar.f57976d = this.f57943i0.getPageWidth(i7);
        if (i8 < 0 || i8 >= this.f57940f0.size()) {
            this.f57940f0.add(eVar);
        } else {
            this.f57940f0.add(i8, eVar);
        }
        return eVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i7, int i8) {
        e eVarP;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                View childAt = getChildAt(i9);
                if (childAt.getVisibility() == 0 && (eVarP = p(childAt)) != null && eVarP.f57974b == this.f57944j0) {
                    childAt.addFocusables(arrayList, i7, i8);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i8 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        e eVarP;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 0 && (eVarP = p(childAt)) != null && eVarP.f57974b == this.f57944j0) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean zT = layoutParams2.f57961a | t(view);
        layoutParams2.f57961a = zT;
        if (!this.f57959y0) {
            super.addView(view, i7, layoutParams);
        } else {
            if (zT) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.f57964d = true;
            addViewInLayout(view, i7, layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    public boolean b(int i7) {
        boolean zX;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ManagerAppPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i7);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i7 == 17 || i7 == 1) {
                zX = x();
            } else if (i7 == 66 || i7 == 2) {
                zX = y();
            } else {
                zX = false;
            }
        } else if (i7 == 17) {
            zX = (viewFindFocus == null || n(this.f57942h0, viewFindNextFocus).left < n(this.f57942h0, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : x();
        } else if (i7 == 66) {
            zX = (viewFindFocus == null || n(this.f57942h0, viewFindNextFocus).left > n(this.f57942h0, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : y();
        } else {
            zX = false;
        }
        if (zX) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i7));
        }
        return zX;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i7) {
        if (this.f57943i0 == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i7 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.f57955u0));
        }
        return i7 > 0 && scrollX < ((int) (((float) clientWidth) * this.f57956v0));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f57949o0 = true;
        if (this.f57948n0.isFinished() || !this.f57948n0.computeScrollOffset()) {
            e(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f57948n0.getCurrX();
        int currY = this.f57948n0.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!z(currX)) {
                this.f57948n0.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    protected boolean d(View view, boolean z6, int i7, int i8, int i9) {
        int i10;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i11 = i8 + scrollX;
                if (i11 >= childAt.getLeft() && i11 < childAt.getRight() && (i10 = i9 + scrollY) >= childAt.getTop() && i10 < childAt.getBottom() && d(childAt, true, i7, i11 - childAt.getLeft(), i10 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z6 && view.canScrollHorizontally(-i7);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e eVarP;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 0 && (eVarP = p(childAt)) != null && eVarP.f57974b == this.f57944j0 && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean zDraw;
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0 && (overScrollMode != 1 || (pagerAdapter = this.f57943i0) == null || pagerAdapter.getCount() <= 1)) {
            this.S0.finish();
            this.T0.finish();
            return;
        }
        if (this.S0.isFinished()) {
            zDraw = false;
        } else {
            int iSave = canvas.save();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int width = getWidth();
            canvas.rotate(270.0f);
            canvas.translate((-height) + getPaddingTop(), this.f57955u0 * width);
            this.S0.setSize(height, width);
            zDraw = this.S0.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        if (!this.T0.isFinished()) {
            int iSave2 = canvas.save();
            int width2 = getWidth();
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            canvas.rotate(90.0f);
            canvas.translate(-getPaddingTop(), (-(this.f57956v0 + 1.0f)) * width2);
            this.T0.setSize(height2, width2);
            zDraw |= this.T0.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        if (zDraw) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f57952r0;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    void f() {
        int count = this.f57943i0.getCount();
        this.f57935b = count;
        boolean z6 = this.f57940f0.size() < (this.B0 * 2) + 1 && this.f57940f0.size() < count;
        int iMax = this.f57944j0;
        int i7 = 0;
        boolean z7 = false;
        while (i7 < this.f57940f0.size()) {
            e eVar = (e) this.f57940f0.get(i7);
            int itemPosition = this.f57943i0.getItemPosition(eVar.f57973a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.f57940f0.remove(i7);
                    i7--;
                    if (!z7) {
                        this.f57943i0.startUpdate((ViewGroup) this);
                        z7 = true;
                    }
                    this.f57943i0.destroyItem((ViewGroup) this, eVar.f57974b, eVar.f57973a);
                    int i8 = this.f57944j0;
                    if (i8 == eVar.f57974b) {
                        iMax = Math.max(0, Math.min(i8, count - 1));
                    }
                } else {
                    int i9 = eVar.f57974b;
                    if (i9 != itemPosition) {
                        if (i9 == this.f57944j0) {
                            iMax = itemPosition;
                        }
                        eVar.f57974b = itemPosition;
                    }
                }
                z6 = true;
            }
            i7++;
        }
        if (z7) {
            this.f57943i0.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.f57940f0, f57931g1);
        if (z6) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i10).getLayoutParams();
                if (!layoutParams.f57961a) {
                    layoutParams.f57963c = 0.0f;
                }
            }
            J(iMax, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Nullable
    public PagerAdapter getAdapter() {
        return this.f57943i0;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i7, int i8) {
        if (this.f57934a1 == 2) {
            i8 = (i7 - 1) - i8;
        }
        return ((LayoutParams) ((View) this.f57936b1.get(i8)).getLayoutParams()).f57966f;
    }

    public int getCurrentItem() {
        return this.f57944j0;
    }

    public int getOffscreenPageLimit() {
        return this.B0;
    }

    public int getPageMargin() {
        return this.f57951q0;
    }

    float k(float f7) {
        return (float) Math.sin((f7 - 0.5f) * 0.47123894f);
    }

    public boolean m(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return keyEvent.hasModifiers(2) ? x() : b(17);
            }
            if (keyCode == 22) {
                return keyEvent.hasModifiers(2) ? y() : b(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return b(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return b(1);
                }
            }
        }
        return false;
    }

    e o(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return p(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f57937c1);
        Scroller scroller = this.f57948n0;
        if (scroller != null && !scroller.isFinished()) {
            this.f57948n0.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i7;
        float f7;
        super.onDraw(canvas);
        if (this.f57951q0 <= 0 || this.f57952r0 == null || this.f57940f0.size() <= 0 || this.f57943i0 == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f8 = width;
        float f9 = this.f57951q0 / f8;
        int i8 = 0;
        e eVar = (e) this.f57940f0.get(0);
        float f10 = eVar.f57977e;
        int size = this.f57940f0.size();
        int i9 = eVar.f57974b;
        int i10 = ((e) this.f57940f0.get(size - 1)).f57974b;
        while (i9 < i10) {
            while (true) {
                i7 = eVar.f57974b;
                if (i9 <= i7 || i8 >= size) {
                    break;
                }
                i8++;
                eVar = (e) this.f57940f0.get(i8);
            }
            if (i9 == i7) {
                float f11 = eVar.f57977e;
                float f12 = eVar.f57976d;
                f7 = (f11 + f12) * f8;
                f10 = f11 + f12 + f9;
            } else {
                float pageWidth = this.f57943i0.getPageWidth(i9);
                f7 = (f10 + pageWidth) * f8;
                f10 += pageWidth + f9;
            }
            if (this.f57951q0 + f7 > scrollX) {
                this.f57952r0.setBounds(Math.round(f7), this.f57953s0, Math.round(this.f57951q0 + f7), this.f57954t0);
                this.f57952r0.draw(canvas);
            }
            if (f7 > scrollX + width) {
                return;
            }
            i9++;
            f9 = f9;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            G();
            return false;
        }
        if (action != 0) {
            if (this.C0) {
                return true;
            }
            if (this.D0) {
                return false;
            }
        }
        if (action == 0) {
            float x6 = motionEvent.getX();
            this.J0 = x6;
            this.H0 = x6;
            float y6 = motionEvent.getY();
            this.K0 = y6;
            this.I0 = y6;
            this.L0 = motionEvent.getPointerId(0);
            this.D0 = false;
            this.f57949o0 = true;
            this.f57948n0.computeScrollOffset();
            if (this.f57938d1 != 2 || Math.abs(this.f57948n0.getFinalX() - this.f57948n0.getCurrX()) <= this.Q0) {
                e(false);
                this.C0 = false;
            } else {
                this.f57948n0.abortAnimation();
                this.A0 = false;
                B();
                this.C0 = true;
                F(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i7 = this.L0;
            if (i7 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i7);
                float x7 = motionEvent.getX(iFindPointerIndex);
                float f7 = x7 - this.H0;
                float fAbs = Math.abs(f7);
                float y7 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y7 - this.K0);
                if (f7 != 0.0f && !u(this.H0, f7) && d(this, false, (int) f7, (int) x7, (int) y7)) {
                    this.H0 = x7;
                    this.I0 = y7;
                    this.D0 = true;
                    return false;
                }
                int i8 = this.G0;
                if (fAbs > i8 && fAbs * 0.5f > fAbs2) {
                    this.C0 = true;
                    F(true);
                    setScrollState(1);
                    this.H0 = f7 > 0.0f ? this.J0 + this.G0 : this.J0 - this.G0;
                    this.I0 = y7;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i8) {
                    this.D0 = true;
                }
                if (this.C0 && A(x7)) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
        } else if (action == 6) {
            w(motionEvent);
        }
        if (this.M0 == null) {
            this.M0 = VelocityTracker.obtain();
        }
        this.M0.addMovement(motionEvent);
        return this.C0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        boolean z7;
        e eVarP;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i11 = i9 - i7;
        int i12 = i10 - i8;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f57961a) {
                    int i15 = layoutParams.f57962b;
                    int i16 = i15 & 7;
                    int i17 = i15 & 112;
                    if (i16 != 1) {
                        if (i16 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i16 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i11 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i17 != 16) {
                            if (i17 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i17 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i12 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i18 = paddingLeft + scrollX;
                            childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, paddingTop + childAt.getMeasuredHeight());
                            i13++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i12 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i19 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i19;
                        int i110 = paddingLeft + scrollX;
                        childAt.layout(i110, paddingTop, childAt.getMeasuredWidth() + i110, paddingTop + childAt.getMeasuredHeight());
                        i13++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i11 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i20 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i20;
                    if (i17 != 16) {
                        if (i17 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i17 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i12 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i111 = paddingLeft + scrollX;
                        childAt.layout(i111, paddingTop, childAt.getMeasuredWidth() + i111, paddingTop + childAt.getMeasuredHeight());
                        i13++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i12 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i112 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i112;
                    int i113 = paddingLeft + scrollX;
                    childAt.layout(i113, paddingTop, childAt.getMeasuredWidth() + i113, paddingTop + childAt.getMeasuredHeight());
                    i13++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i21 = (i11 - paddingLeft) - paddingRight;
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt2 = getChildAt(i22);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f57961a && (eVarP = p(childAt2)) != null) {
                    float f7 = i21;
                    int i23 = ((int) (eVarP.f57977e * f7)) + paddingLeft;
                    if (layoutParams2.f57964d) {
                        layoutParams2.f57964d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f7 * layoutParams2.f57963c), 1073741824), View.MeasureSpec.makeMeasureSpec((i12 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i23, paddingTop, childAt2.getMeasuredWidth() + i23, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f57953s0 = paddingTop;
        this.f57954t0 = i12 - paddingBottom;
        this.X0 = i13;
        if (this.U0) {
            z7 = false;
            H(this.f57944j0, false, 0, false);
        } else {
            z7 = false;
        }
        this.U0 = z7;
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i9;
        setMeasuredDimension(View.getDefaultSize(0, i7), View.getDefaultSize(0, i8));
        int measuredWidth = getMeasuredWidth();
        this.F0 = Math.min(measuredWidth / 10, this.E0);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i10 = 0;
        while (true) {
            boolean z6 = true;
            int i11 = 1073741824;
            if (i10 >= childCount) {
                break;
            }
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.f57961a) {
                int i12 = layoutParams2.f57962b;
                int i13 = i12 & 7;
                int i14 = i12 & 112;
                boolean z7 = i14 == 48 || i14 == 80;
                if (i13 != 3 && i13 != 5) {
                    z6 = false;
                }
                int i15 = Integer.MIN_VALUE;
                if (z7) {
                    i9 = Integer.MIN_VALUE;
                    i15 = 1073741824;
                } else {
                    i9 = z6 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i16 = ((ViewGroup.LayoutParams) layoutParams2).width;
                if (i16 != -2) {
                    if (i16 == -1) {
                        i16 = paddingLeft;
                    }
                    i15 = 1073741824;
                } else {
                    i16 = paddingLeft;
                }
                int i17 = ((ViewGroup.LayoutParams) layoutParams2).height;
                if (i17 == -2) {
                    i17 = measuredHeight;
                    i11 = i9;
                } else if (i17 == -1) {
                    i17 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i16, i15), View.MeasureSpec.makeMeasureSpec(i17, i11));
                if (z7) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z6) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i10++;
        }
        this.f57957w0 = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f57958x0 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f57959y0 = true;
        B();
        this.f57959y0 = false;
        int childCount2 = getChildCount();
        for (int i18 = 0; i18 < childCount2; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f57961a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f57963c), 1073741824), this.f57958x0);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i7, Rect rect) {
        int i8;
        int i9;
        int i10;
        e eVarP;
        int childCount = getChildCount();
        if ((i7 & 2) != 0) {
            i9 = childCount;
            i8 = 0;
            i10 = 1;
        } else {
            i8 = childCount - 1;
            i9 = -1;
            i10 = -1;
        }
        while (i8 != i9) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() == 0 && (eVarP = p(childAt)) != null && eVarP.f57974b == this.f57944j0 && childAt.requestFocus(i7, rect)) {
                return true;
            }
            i8 += i10;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PagerAdapter pagerAdapter = this.f57943i0;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.f57968f0, savedState.f57969g0);
            J(savedState.f57967b, false, true);
        } else {
            this.f57945k0 = savedState.f57967b;
            this.f57946l0 = savedState.f57968f0;
            this.f57947m0 = savedState.f57969g0;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f57967b = this.f57944j0;
        PagerAdapter pagerAdapter = this.f57943i0;
        if (pagerAdapter != null) {
            savedState.f57968f0 = pagerAdapter.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        if (i7 != i9) {
            int i11 = this.f57951q0;
            D(i7, i9, i11, i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x0139  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter pagerAdapter;
        boolean zG;
        if (this.R0) {
            return true;
        }
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (pagerAdapter = this.f57943i0) == null || pagerAdapter.getCount() == 0) {
            return false;
        }
        if (this.M0 == null) {
            this.M0 = VelocityTracker.obtain();
        }
        this.M0.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f57948n0.abortAnimation();
            this.A0 = false;
            B();
            float x6 = motionEvent.getX();
            this.J0 = x6;
            this.H0 = x6;
            float y6 = motionEvent.getY();
            this.K0 = y6;
            this.I0 = y6;
            this.L0 = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.H0 = motionEvent.getX(actionIndex);
                        this.L0 = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        w(motionEvent);
                        this.H0 = motionEvent.getX(motionEvent.findPointerIndex(this.L0));
                    }
                } else if (this.C0) {
                    H(this.f57944j0, true, 0, false);
                    zG = G();
                    if (zG) {
                        ViewCompat.postInvalidateOnAnimation(this);
                    }
                }
            } else if (!this.C0) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.L0);
                if (iFindPointerIndex == -1) {
                    zG = G();
                } else {
                    float x7 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x7 - this.H0);
                    float y7 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y7 - this.I0);
                    if (fAbs > this.G0 && fAbs > fAbs2) {
                        this.C0 = true;
                        F(true);
                        float f7 = this.J0;
                        this.H0 = x7 - f7 > 0.0f ? f7 + this.G0 : f7 - this.G0;
                        this.I0 = y7;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.C0) {
                        zG = A(motionEvent.getX(motionEvent.findPointerIndex(this.L0)));
                    }
                }
                if (zG) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            } else if (this.C0) {
                zG = A(motionEvent.getX(motionEvent.findPointerIndex(this.L0)));
                if (zG) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
        } else if (this.C0) {
            VelocityTracker velocityTracker = this.M0;
            velocityTracker.computeCurrentVelocity(1000, this.O0);
            int xVelocity = (int) velocityTracker.getXVelocity(this.L0);
            this.A0 = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            e eVarQ = q();
            float f8 = clientWidth;
            K(g(eVarQ.f57974b, ((scrollX / f8) - eVarQ.f57977e) / (eVarQ.f57976d + (this.f57951q0 / f8)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.L0)) - this.J0)), true, true, xVelocity);
            zG = G();
            if (zG) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }
        return true;
    }

    e p(View view) {
        for (int i7 = 0; i7 < this.f57940f0.size(); i7++) {
            e eVar = (e) this.f57940f0.get(i7);
            if (this.f57943i0.isViewFromObject(view, eVar.f57973a)) {
                return eVar;
            }
        }
        return null;
    }

    e r(int i7) {
        for (int i8 = 0; i8 < this.f57940f0.size(); i8++) {
            e eVar = (e) this.f57940f0.get(i8);
            if (eVar.f57974b == i7) {
                return eVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f57959y0) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    void s() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f57948n0 = new Scroller(context, f57932h1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f7 = context.getResources().getDisplayMetrics().density;
        this.G0 = viewConfiguration.getScaledPagingTouchSlop();
        this.N0 = (int) (400.0f * f7);
        this.O0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.S0 = new EdgeEffect(context);
        this.T0 = new EdgeEffect(context);
        this.P0 = (int) (25.0f * f7);
        this.Q0 = (int) (2.0f * f7);
        this.E0 = (int) (f7 * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new f());
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        ViewCompat.setOnApplyWindowInsetsListener(this, new d());
    }

    public void setAdapter(@Nullable PagerAdapter pagerAdapter) {
        if (this.f57943i0 != null) {
            L(pagerAdapter, null);
            this.f57943i0.startUpdate((ViewGroup) this);
            for (int i7 = 0; i7 < this.f57940f0.size(); i7++) {
                e eVar = (e) this.f57940f0.get(i7);
                this.f57943i0.destroyItem((ViewGroup) this, eVar.f57974b, eVar.f57973a);
            }
            this.f57943i0.finishUpdate((ViewGroup) this);
            this.f57940f0.clear();
            E();
            this.f57944j0 = 0;
            scrollTo(0, 0);
        }
        this.f57943i0 = pagerAdapter;
        this.f57935b = 0;
        if (pagerAdapter != null) {
            if (this.f57950p0 == null) {
                this.f57950p0 = new h();
            }
            L(pagerAdapter, this.f57950p0);
            this.A0 = false;
            boolean z6 = this.U0;
            this.U0 = true;
            this.f57935b = this.f57943i0.getCount();
            if (this.f57945k0 >= 0) {
                this.f57943i0.restoreState(this.f57946l0, this.f57947m0);
                J(this.f57945k0, false, true);
                this.f57945k0 = -1;
                this.f57946l0 = null;
                this.f57947m0 = null;
            } else if (z6) {
                requestLayout();
            } else {
                B();
            }
        }
        List list = this.Z0;
        if (list == null || list.isEmpty() || this.Z0.size() <= 0) {
            return;
        }
        com.google.android.libraries.navigation.internal.zi.q.a(this.Z0.get(0));
        throw null;
    }

    public void setCurrentItem(int i7) {
        this.A0 = false;
        J(i7, !this.U0, false);
    }

    public void setMinPageOffset(float f7) {
        this.f57939e1 = f7;
    }

    public void setOffscreenPageLimit(int i7) {
        if (i7 < 1) {
            Log.w("ManagerAppPager", "Requested offscreen page limit " + i7 + " too small; defaulting to 1");
            i7 = 1;
        }
        if (i7 != this.B0) {
            this.B0 = i7;
            B();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(g gVar) {
    }

    public void setPageMargin(int i7) {
        int i8 = this.f57951q0;
        this.f57951q0 = i7;
        int width = getWidth();
        D(width, width, i7, i8);
        requestLayout();
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f57952r0 = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i7) {
        if (this.f57938d1 == i7) {
            return;
        }
        this.f57938d1 = i7;
        j(i7);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    protected void v(int i7, float f7, int i8) {
        int iMax;
        int width;
        int left;
        if (this.X0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f57961a) {
                    int i10 = layoutParams.f57962b & 7;
                    if (i10 != 1) {
                        if (i10 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i10 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i11 = iMax;
                    width = paddingLeft;
                    paddingLeft = i11;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        h(i7, f7, i8);
        this.W0 = true;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f57952r0;
    }

    boolean x() {
        int i7 = this.f57944j0;
        if (i7 <= 0) {
            return false;
        }
        I(i7 - 1, true);
        return true;
    }

    boolean y() {
        PagerAdapter pagerAdapter = this.f57943i0;
        if (pagerAdapter == null || this.f57944j0 >= pagerAdapter.getCount() - 1) {
            return false;
        }
        I(this.f57944j0 + 1, true);
        return true;
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f57961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f57962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f57963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f57964d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f57965e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f57966f;

        public LayoutParams() {
            super(-1, -1);
            this.f57963c = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f57963c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ManagerAppPager.f57930f1);
            this.f57962b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(@DrawableRes int i7) {
        setPageMarginDrawable(ContextCompat.getDrawable(getContext(), i7));
    }

    public ManagerAppPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57940f0 = new ArrayList();
        this.f57941g0 = new e();
        this.f57942h0 = new Rect();
        this.f57945k0 = -1;
        this.f57946l0 = null;
        this.f57947m0 = null;
        this.f57955u0 = -3.4028235E38f;
        this.f57956v0 = Float.MAX_VALUE;
        this.B0 = 1;
        this.L0 = -1;
        this.U0 = true;
        this.V0 = false;
        this.f57937c1 = new c();
        this.f57938d1 = 0;
        this.f57939e1 = 0.6f;
        s();
    }
}
