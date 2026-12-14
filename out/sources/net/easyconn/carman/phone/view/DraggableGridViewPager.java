package net.easyconn.carman.phone.view;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.Scroller;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import java.util.ArrayList;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class DraggableGridViewPager extends ViewGroup {
    private static final Interpolator X0 = new a();
    private float A0;
    private float B0;
    private float C0;
    private float D0;
    private int E0;
    private VelocityTracker F0;
    private int G0;
    private int H0;
    private int I0;
    private int J0;
    private int K0;
    private long L0;
    private int M0;
    private int N0;
    private int O0;
    private long P0;
    private ArrayList Q0;
    private boolean R0;
    private d S0;
    private AdapterView.OnItemClickListener T0;
    private AdapterView.OnItemLongClickListener U0;
    private final Runnable V0;
    private int W0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56721b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f56722f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f56723g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f56724h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f56725i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f56726j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f56727k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f56728l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f56729m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f56730n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f56731o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f56732p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f56733q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f56734r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Adapter f56735s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final DataSetObserver f56736t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Scroller f56737u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f56738v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f56739w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f56740x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f56741y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f56742z0;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f56743b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f56743b);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f56743b = parcel.readInt();
        }
    }

    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f7) {
            float f8 = f7 - 1.0f;
            return (f8 * f8 * f8 * f8 * f8) + 1.0f;
        }
    }

    class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            DraggableGridViewPager.this.g();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            DraggableGridViewPager.this.g();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DraggableGridViewPager.this.setScrollState(0);
        }
    }

    public interface d {
        void onPageScrollStateChanged(int i7);

        void onPageScrolled(int i7, float f7, int i8);

        void onPageSelected(int i7);
    }

    public interface e {
    }

    public DraggableGridViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56721b = 2;
        this.f56722f0 = 4;
        this.f56723g0 = 2 * 4;
        this.f56736t0 = new b();
        this.E0 = -1;
        this.K0 = -1;
        this.L0 = Long.MAX_VALUE;
        this.M0 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.P0 = Long.MAX_VALUE;
        this.Q0 = new ArrayList();
        this.V0 = new c();
        this.W0 = 0;
        o();
    }

    private void C(int i7) {
        int i8;
        int i9;
        if (i7 == 0 && (i9 = this.f56734r0) > 0) {
            y(i9 - 1, true);
        } else {
            if (i7 != 1 || (i8 = this.f56734r0) >= this.f56725i0 - 1) {
                return;
            }
            y(i8 + 1, true);
        }
    }

    private static void a(String str) {
        L.v("DraggableGridViewPager", str);
    }

    private void d() {
        int i7 = this.M0;
        if (i7 >= 0) {
            View childAt = getChildAt(i7);
            Rect rect = new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
            rect.inset((-rect.width()) / 20, (-rect.height()) / 20);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(rect.height(), 1073741824));
            childAt.layout(rect.left, rect.top, rect.right, rect.bottom);
            AnimationSet animationSet = new AnimationSet(true);
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.9091f, 1.0f, 0.9091f, 1.0f, childAt.getWidth() / 2, childAt.getHeight() / 2);
            scaleAnimation.setDuration(150L);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.5f);
            alphaAnimation.setDuration(150L);
            animationSet.addAnimation(scaleAnimation);
            animationSet.addAnimation(alphaAnimation);
            animationSet.setFillEnabled(true);
            animationSet.setFillAfter(true);
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
        }
    }

    private void e(int i7) {
        int i8;
        int i9 = 0;
        while (i9 < getChildCount()) {
            View childAt = getChildAt(i9);
            int i10 = this.M0;
            if (i9 != i10) {
                if (i10 >= i7 || i9 < i10 + 1 || i9 > i7) {
                    i8 = (i7 >= i10 || i9 < i7 || i9 >= i10) ? i9 : i9 + 1;
                } else {
                    i8 = i9 - 1;
                }
                int iIntValue = ((Integer) this.Q0.get(i9)).intValue() != -1 ? ((Integer) this.Q0.get(i9)).intValue() : i9;
                if (iIntValue != i8) {
                    a("animateGap from=" + iIntValue + ", to=" + i8);
                    Rect rectM = m(iIntValue);
                    Rect rectM2 = m(i8);
                    rectM.offset(-childAt.getLeft(), -childAt.getTop());
                    rectM2.offset(-childAt.getLeft(), -childAt.getTop());
                    TranslateAnimation translateAnimation = new TranslateAnimation((float) rectM.left, (float) rectM2.left, (float) rectM.top, (float) rectM2.top);
                    translateAnimation.setDuration(150L);
                    translateAnimation.setFillEnabled(true);
                    translateAnimation.setFillAfter(true);
                    childAt.clearAnimation();
                    childAt.startAnimation(translateAnimation);
                    this.Q0.set(i9, Integer.valueOf(i8));
                }
            }
            i9++;
        }
    }

    private void f(boolean z6) {
        if (this.W0 == 2) {
            setScrollingCacheEnabled(false);
            this.f56737u0.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f56737u0.getCurrX();
            int currY = this.f56737u0.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
            if (z6) {
                ViewCompat.postOnAnimation(this, this.V0);
            } else {
                this.V0.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        a("dataSetChanged");
        for (int i7 = 0; i7 < getChildCount() && i7 < this.f56735s0.getCount(); i7++) {
            View childAt = getChildAt(i7);
            View view = this.f56735s0.getView(i7, childAt, this);
            if (view != childAt) {
                removeViewAt(i7);
                addView(view, i7);
            }
        }
        for (int childCount = getChildCount(); childCount < this.f56735s0.getCount(); childCount++) {
            addView(this.f56735s0.getView(childCount, null, this));
        }
        while (getChildCount() > this.f56735s0.getCount()) {
            removeViewAt(getChildCount() - 1);
        }
    }

    private int h(int i7, float f7, int i8, int i9) {
        if (Math.abs(i9) <= this.I0 || Math.abs(i8) <= this.G0) {
            return (int) (i7 + f7 + (i7 >= this.f56734r0 ? 0.4f : 0.6f));
        }
        return i8 > 0 ? i7 : i7 + 1;
    }

    private void j() {
        this.f56740x0 = false;
        this.f56741y0 = false;
        VelocityTracker velocityTracker = this.F0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.F0 = null;
        }
    }

    private int k(int i7, int i8) {
        if (i7 < this.f56729m0) {
            return 0;
        }
        return i7 >= getWidth() - this.f56729m0 ? 1 : -1;
    }

    private int l(int i7, int i8) {
        int i9;
        int i10;
        int i11 = this.f56730n0;
        int i12 = this.f56726j0;
        int i13 = this.f56724h0;
        int i14 = (i7 - i11) / (i12 + i13);
        int i15 = this.f56731o0;
        int i16 = this.f56727k0;
        int i17 = (i8 - i15) / (i16 + i13);
        if (i7 < i11 || i7 >= i11 + ((i12 + i13) * i14) + i12 || i8 < i15 || i8 >= i15 + ((i13 + i16) * i17) + i16 || i14 < 0 || i14 >= (i9 = this.f56721b) || i17 < 0 || i17 >= this.f56722f0 || (i10 = (this.f56734r0 * this.f56723g0) + (i17 * i9) + i14) < 0 || i10 >= getChildCount()) {
            return -1;
        }
        return i10;
    }

    private Rect m(int i7) {
        int i8 = this.f56723g0;
        int i9 = i7 / i8;
        int i10 = this.f56721b;
        int i11 = (i7 % i8) % i10;
        int i12 = (i7 % i8) / i10;
        int width = (getWidth() * i9) + this.f56730n0;
        int i13 = this.f56726j0;
        int i14 = this.f56724h0;
        int i15 = width + (i11 * (i13 + i14));
        int i16 = this.f56731o0 + (i12 * (this.f56727k0 + i14));
        L.i("DraggableGridViewPager", "mGridWidth=" + this.f56726j0);
        return new Rect(i15, i16, this.f56726j0 + i15, this.f56727k0 + i16);
    }

    private int n(int i7, int i8) {
        int iL = l(i7, i8);
        if (iL < 0) {
            return -1;
        }
        Rect rectM = m(iL);
        int i9 = iL / this.f56723g0;
        rectM.inset(rectM.width() / 4, rectM.height() / 4);
        rectM.offset((-getWidth()) * i9, 0);
        if (rectM.contains(i7, i8)) {
            return iL;
        }
        return -1;
    }

    private void o() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        setChildrenDrawingOrderEnabled(true);
        Context context = getContext();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f7 = context.getResources().getDisplayMetrics().density;
        this.f56724h0 = (int) (8.0f * f7);
        this.f56730n0 = getPaddingLeft();
        this.f56731o0 = getPaddingTop();
        this.f56732p0 = getPaddingRight();
        this.f56733q0 = getPaddingBottom();
        super.setPadding(0, 0, 0, 0);
        this.f56737u0 = new Scroller(context, X0);
        this.f56742z0 = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.G0 = (int) (400.0f * f7);
        this.H0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.I0 = (int) (25.0f * f7);
        this.J0 = (int) (f7 * 2.0f);
    }

    private void p(int i7) {
        a("onItemClick position=" + i7);
        AdapterView.OnItemClickListener onItemClickListener = this.T0;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(null, getChildAt(i7), i7, i7 / this.f56721b);
        }
    }

    private boolean q(int i7) {
        a("onItemLongClick position=" + i7);
        AdapterView.OnItemLongClickListener onItemLongClickListener = this.U0;
        if (onItemLongClickListener != null) {
            return onItemLongClickListener.onItemLongClick(null, getChildAt(i7), i7, i7 / this.f56721b);
        }
        return false;
    }

    private void s(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.E0) {
            int i7 = actionIndex == 0 ? 1 : 0;
            this.A0 = MotionEventCompat.getX(motionEvent, i7);
            this.E0 = MotionEventCompat.getPointerId(motionEvent, i7);
            VelocityTracker velocityTracker = this.F0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i7) {
        if (this.W0 == i7) {
            return;
        }
        this.W0 = i7;
        d dVar = this.S0;
        if (dVar != null) {
            dVar.onPageScrollStateChanged(i7);
        }
    }

    private void setScrollingCacheEnabled(boolean z6) {
        if (this.f56739w0 != z6) {
            this.f56739w0 = z6;
        }
    }

    private boolean t(int i7) {
        if (this.f56725i0 <= 0) {
            this.R0 = false;
            r(0, 0.0f, 0);
            if (this.R0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        int width = getWidth();
        int i8 = i7 / width;
        int i9 = i7 - (i8 * width);
        this.R0 = false;
        r(i8, i9 / width, i9);
        if (this.R0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean u(float f7) {
        float f8 = this.A0 - f7;
        this.A0 = f7;
        float scrollX = getScrollX() + f8;
        float f9 = 0;
        float width = getWidth() * (this.f56725i0 - 1);
        if (scrollX < f9) {
            scrollX = f9 - Math.min(f9 - scrollX, this.f56728l0);
        } else if (scrollX > width) {
            scrollX = Math.min(scrollX - width, this.f56728l0) + width;
        }
        int i7 = (int) scrollX;
        this.A0 += scrollX - i7;
        scrollTo(i7, getScrollY());
        t(i7);
        return false;
    }

    private void v() {
        int i7;
        if (this.M0 >= 0) {
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                getChildAt(i8).clearAnimation();
            }
            int i9 = this.N0;
            if (i9 >= 0 && (i7 = this.M0) != i9) {
                View childAt = getChildAt(i7);
                removeViewAt(this.M0);
                addView(childAt, this.N0);
            }
            this.M0 = -1;
            this.N0 = -1;
            requestLayout();
            invalidate();
        }
    }

    private void w(boolean z6) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z6);
        }
    }

    private void x(int i7, boolean z6, int i8, boolean z7) {
        d dVar;
        d dVar2;
        int width = getWidth() * i7;
        if (z6) {
            B(width, 0, i8);
            if (!z7 || (dVar2 = this.S0) == null) {
                return;
            }
            dVar2.onPageSelected(i7);
            return;
        }
        if (z7 && (dVar = this.S0) != null) {
            dVar.onPageSelected(i7);
        }
        f(false);
        scrollTo(width, 0);
        t(width);
    }

    void A(int i7, boolean z6, boolean z7, int i8) {
        int i9 = this.f56725i0;
        if (i9 <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z7 && this.f56734r0 == i7) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        } else if (i7 >= i9) {
            i7 = i9 - 1;
        }
        boolean z8 = this.f56734r0 != i7;
        this.f56734r0 = i7;
        x(i7, z6, i8, z8);
    }

    void B(int i7, int i8, int i9) {
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i10 = i7 - scrollX;
        int i11 = i8 - scrollY;
        if (i10 == 0 && i11 == 0) {
            f(false);
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int width = getWidth();
        int i12 = width / 2;
        float f7 = width;
        float f8 = i12;
        float fI = f8 + (i(Math.min(1.0f, (Math.abs(i10) * 1.0f) / f7)) * f8);
        int iAbs = Math.abs(i9);
        this.f56737u0.startScroll(scrollX, scrollY, i10, i11, Math.min(iAbs > 0 ? Math.round(Math.abs(fI / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / f7) + 1.0f) * 100.0f), 600));
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f56737u0.isFinished() || !this.f56737u0.computeScrollOffset()) {
            f(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f56737u0.getCurrX();
        int currY = this.f56737u0.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!t(currX)) {
                this.f56737u0.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i7, int i8) {
        int i9 = this.M0;
        if (i9 == -1) {
            return i8;
        }
        if (i8 == i7 - 1) {
            return i9;
        }
        return i8 >= i9 ? i8 + 1 : i8;
    }

    public int getColCount() {
        return this.f56721b;
    }

    public int getCurrentItem() {
        return this.f56734r0;
    }

    public int getGridGap() {
        return this.f56724h0;
    }

    public int getPageCount() {
        int childCount = getChildCount();
        int i7 = this.f56723g0;
        return ((childCount + i7) - 1) / i7;
    }

    public int getRowCount() {
        return this.f56722f0;
    }

    float i(float f7) {
        return (float) Math.sin((float) (((double) (f7 - 0.5f)) * 0.4712389167638204d));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.V0);
        Adapter adapter = this.f56735s0;
        if (adapter != null) {
            try {
                adapter.unregisterDataSetObserver(this.f56736t0);
            } catch (Exception unused) {
                a("not registered");
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f56738v0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            a("Intercept done!");
            this.f56740x0 = false;
            this.f56741y0 = false;
            this.E0 = -1;
            VelocityTracker velocityTracker = this.F0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.F0 = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.f56740x0 || this.M0 >= 0) {
                a("Intercept returning true!");
                return true;
            }
            if (this.f56741y0) {
                a("Intercept returning false!");
                return false;
            }
        }
        if (action == 0) {
            float x6 = motionEvent.getX();
            this.C0 = x6;
            this.A0 = x6;
            float y6 = motionEvent.getY();
            this.D0 = y6;
            this.B0 = y6;
            this.E0 = MotionEventCompat.getPointerId(motionEvent, 0);
            this.f56741y0 = false;
            this.f56737u0.computeScrollOffset();
            if (this.W0 != 2 || Math.abs(this.f56737u0.getFinalX() - this.f56737u0.getCurrX()) <= this.J0) {
                f(false);
                this.f56740x0 = false;
            } else {
                this.f56737u0.abortAnimation();
                this.f56740x0 = true;
                w(true);
                setScrollState(1);
            }
            a("***Down at " + this.A0 + "," + this.B0 + " mIsBeingDragged=" + this.f56740x0 + " mIsUnableToDrag=" + this.f56741y0);
            this.M0 = -1;
        } else if (action == 2) {
            int i7 = this.E0;
            if (i7 != -1) {
                int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i7);
                float x7 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                float f7 = x7 - this.A0;
                float fAbs = Math.abs(f7);
                float y7 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                float fAbs2 = Math.abs(y7 - this.D0);
                a("***Moved to " + x7 + "," + y7 + " diff=" + fAbs + "," + fAbs2);
                int i8 = this.f56742z0;
                if (fAbs > i8 && fAbs * 0.5f > fAbs2) {
                    a("***Starting drag!");
                    this.f56740x0 = true;
                    w(true);
                    setScrollState(1);
                    this.A0 = f7 > 0.0f ? this.C0 + this.f56742z0 : this.C0 - this.f56742z0;
                    this.B0 = y7;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i8) {
                    a("***Unable to drag!");
                    this.f56741y0 = true;
                }
                if (this.f56740x0 && u(x7)) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
        } else if (action == 6) {
            s(motionEvent);
        }
        if (this.F0 == null) {
            this.F0 = VelocityTracker.obtain();
        }
        this.F0.addMovement(motionEvent);
        return this.f56740x0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int childCount = getChildCount();
        int i11 = this.f56723g0;
        this.f56725i0 = ((childCount + i11) - 1) / i11;
        int width = (getWidth() - this.f56730n0) - this.f56732p0;
        int i12 = this.f56721b;
        this.f56726j0 = (width - ((i12 - 1) * this.f56724h0)) / i12;
        int height = (getHeight() - this.f56731o0) - this.f56733q0;
        int i13 = this.f56722f0;
        this.f56727k0 = (height - ((i13 - 1) * this.f56724h0)) / i13;
        int i14 = this.f56726j0;
        this.f56728l0 = i14 / 2;
        this.f56729m0 = i14 / 2;
        this.Q0.clear();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            Rect rectM = m(i15);
            a("child.layout position=" + i15 + ", rect=" + rectM);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(rectM.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(rectM.height(), 1073741824));
            a("child.layout position=" + i15 + ", rect=" + rectM);
            childAt.layout(rectM.left, rectM.top, rectM.right, rectM.bottom);
            this.Q0.add(-1);
        }
        int i16 = this.f56734r0;
        if (i16 <= 0 || i16 >= this.f56725i0) {
            return;
        }
        this.f56734r0 = 0;
        setCurrentItem(i16);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f56734r0 = savedState.f56743b;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f56743b = this.f56734r0;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f56738v0) {
            return false;
        }
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || this.f56725i0 <= 0) {
            return false;
        }
        if (this.F0 == null) {
            this.F0 = VelocityTracker.obtain();
        }
        this.F0.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f56737u0.abortAnimation();
            float x6 = motionEvent.getX();
            this.C0 = x6;
            this.A0 = x6;
            float y6 = motionEvent.getY();
            this.D0 = y6;
            this.B0 = y6;
            this.E0 = MotionEventCompat.getPointerId(motionEvent, 0);
            a("Down at " + this.A0 + "," + this.B0 + " mIsBeingDragged=" + this.f56740x0 + " mIsUnableToDrag=" + this.f56741y0);
            if (this.f56740x0 || this.W0 != 0) {
                this.K0 = -1;
            } else {
                this.K0 = l((int) this.A0, (int) this.B0);
            }
            if (this.K0 >= 0) {
                this.L0 = System.currentTimeMillis();
            } else {
                this.L0 = Long.MAX_VALUE;
            }
            a("Down at mLastPosition=" + this.K0);
            this.M0 = -1;
        } else if (action == 1) {
            a("Touch up!!!");
            int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.E0);
            float x7 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
            float y7 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
            if (this.M0 >= 0) {
                v();
            } else if (this.f56740x0) {
                VelocityTracker velocityTracker = this.F0;
                velocityTracker.computeCurrentVelocity(1000, this.H0);
                int xVelocity = (int) VelocityTrackerCompat.getXVelocity(velocityTracker, this.E0);
                int width = getWidth();
                int scrollX = getScrollX();
                int i7 = scrollX / width;
                A(h(i7, (scrollX - (i7 * width)) / width, xVelocity, (int) (x7 - this.C0)), true, true, xVelocity);
                this.E0 = -1;
                j();
            } else if (this.K0 >= 0) {
                int iL = l((int) x7, (int) y7);
                a("Touch up!!! currentPosition=" + iL);
                if (iL == this.K0) {
                    p(iL);
                }
            }
        } else if (action == 2) {
            int iFindPointerIndex2 = MotionEventCompat.findPointerIndex(motionEvent, this.E0);
            float x8 = MotionEventCompat.getX(motionEvent, iFindPointerIndex2);
            float y8 = MotionEventCompat.getY(motionEvent, iFindPointerIndex2);
            int i8 = this.M0;
            if (i8 >= 0) {
                View childAt = getChildAt(i8);
                int i9 = (int) x8;
                int scrollX2 = (getScrollX() + i9) - (childAt.getWidth() / 2);
                int i10 = (int) y8;
                int scrollY = (getScrollY() + i10) - (childAt.getHeight() / 2);
                childAt.layout(scrollX2, scrollY, childAt.getWidth() + scrollX2, childAt.getHeight() + scrollY);
                if (this.W0 == 0) {
                    int iN = n(i9, i10);
                    if (iN != -1 && this.N0 != iN) {
                        e(iN);
                        this.N0 = iN;
                        a("Moved to mLastTarget=" + this.N0);
                    }
                    int iK = k(i9, i10);
                    int i11 = this.O0;
                    if (i11 == -1) {
                        if (iK != i11) {
                            this.O0 = iK;
                            this.P0 = System.currentTimeMillis();
                        }
                    } else if (iK != i11) {
                        this.O0 = -1;
                    } else if (System.currentTimeMillis() - this.P0 >= 1200) {
                        performHapticFeedback(0);
                        C(iK);
                        this.O0 = -1;
                    }
                }
            } else if (!this.f56740x0) {
                float fAbs = Math.abs(x8 - this.A0);
                float fAbs2 = Math.abs(y8 - this.B0);
                a("Moved to " + x8 + "," + y8 + " diff=" + fAbs + "," + fAbs2);
                if (fAbs > this.f56742z0 && fAbs > fAbs2) {
                    a("Starting drag!");
                    this.f56740x0 = true;
                    w(true);
                    float f7 = this.C0;
                    this.A0 = x8 - f7 > 0.0f ? f7 + this.f56742z0 : f7 - this.f56742z0;
                    this.B0 = y8;
                    setScrollState(1);
                    setScrollingCacheEnabled(true);
                }
            }
            if (this.f56740x0) {
                if (u(x8)) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            } else if (this.K0 >= 0) {
                int iL2 = l((int) x8, (int) y8);
                a("Moved to currentPosition=" + iL2);
                if (iL2 != this.K0) {
                    this.K0 = -1;
                } else if (System.currentTimeMillis() - this.L0 >= 1000) {
                    if (q(iL2)) {
                        performHapticFeedback(0);
                        this.M0 = this.K0;
                        w(true);
                        this.N0 = -1;
                        d();
                        this.K0 = -1;
                    }
                    this.L0 = Long.MAX_VALUE;
                }
            }
        } else if (action == 3) {
            a("Touch cancel!!!");
            if (this.M0 >= 0) {
                v();
            } else if (this.f56740x0) {
                x(this.f56734r0, true, 0, false);
                this.E0 = -1;
                j();
            }
        } else if (action == 5) {
            int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
            this.A0 = MotionEventCompat.getX(motionEvent, actionIndex);
            this.E0 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
        } else if (action == 6) {
            s(motionEvent);
            this.A0 = MotionEventCompat.getX(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.E0));
        }
        return true;
    }

    protected void r(int i7, float f7, int i8) {
        d dVar = this.S0;
        if (dVar != null) {
            dVar.onPageScrolled(i7, f7, i8);
        }
        this.R0 = true;
    }

    public void setAdapter(Adapter adapter) {
        Adapter adapter2 = this.f56735s0;
        if (adapter2 != null) {
            try {
                adapter2.unregisterDataSetObserver(this.f56736t0);
            } catch (Exception unused) {
                a("not registered");
            }
            removeAllViews();
            this.f56734r0 = 0;
            scrollTo(0, 0);
        }
        this.f56735s0 = adapter;
        if (adapter != null) {
            adapter.registerDataSetObserver(this.f56736t0);
            for (int i7 = 0; i7 < this.f56735s0.getCount(); i7++) {
                addView(this.f56735s0.getView(i7, null, this));
            }
        }
    }

    public void setColCount(int i7) {
        if (i7 < 1) {
            i7 = 1;
        }
        this.f56721b = i7;
        this.f56723g0 = i7 * this.f56722f0;
        requestLayout();
    }

    public void setCurrentItem(int i7) {
        z(i7, false, false);
    }

    public void setGridGap(int i7) {
        if (i7 < 0) {
            i7 = 0;
        }
        this.f56724h0 = i7;
        requestLayout();
    }

    public void setNoScroll(boolean z6) {
        this.f56738v0 = z6;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.T0 = onItemClickListener;
    }

    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.U0 = onItemLongClickListener;
    }

    public void setOnPageChangeListener(d dVar) {
        this.S0 = dVar;
    }

    public void setOnRearrangeListener(e eVar) {
    }

    public void setRowCount(int i7) {
        if (i7 < 1) {
            i7 = 1;
        }
        this.f56722f0 = i7;
        this.f56723g0 = this.f56721b * i7;
        requestLayout();
    }

    public void y(int i7, boolean z6) {
        z(i7, z6, false);
    }

    void z(int i7, boolean z6, boolean z7) {
        A(i7, z6, z7, 0);
    }

    public DraggableGridViewPager(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f56721b = 2;
        this.f56722f0 = 4;
        this.f56723g0 = 2 * 4;
        this.f56736t0 = new b();
        this.E0 = -1;
        this.K0 = -1;
        this.L0 = Long.MAX_VALUE;
        this.M0 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.P0 = Long.MAX_VALUE;
        this.Q0 = new ArrayList();
        this.V0 = new c();
        this.W0 = 0;
        o();
    }
}
