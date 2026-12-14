package net.easyconn.carman.common.view;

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
import androidx.annotation.FloatRange;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorHomeViewPager extends ViewGroup {

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private static final Interpolator f55109a1 = new Interpolator() { // from class: net.easyconn.carman.common.view.b
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f7) {
            return MirrorHomeViewPager.r(f7);
        }
    };
    private float A0;
    private int B0;
    private VelocityTracker C0;
    private int D0;
    private int E0;
    private int F0;
    private int G0;
    private int H0;
    private long I0;
    private int J0;
    private int K0;
    private int L0;
    private long M0;
    private ArrayList N0;
    private boolean O0;
    private c P0;
    private AdapterView.OnItemClickListener Q0;
    private AdapterView.OnItemLongClickListener R0;
    private final Runnable S0;
    private int T0;
    private int U0;
    private b V0;
    private int W0;
    private int X0;
    private float Y0;
    private float Z0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55110b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f55111f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f55112g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f55113h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f55114i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f55115j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f55116k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f55117l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f55118m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Rect f55119n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f55120o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Adapter f55121p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final DataSetObserver f55122q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private Scroller f55123r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f55124s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f55125t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f55126u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f55127v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f55128w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private float f55129x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private float f55130y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private float f55131z0;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f55132b;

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
            parcel.writeInt(this.f55132b);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f55132b = parcel.readInt();
        }
    }

    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            MirrorHomeViewPager.this.h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            MirrorHomeViewPager.this.h();
        }
    }

    public interface b {
        void a(int i7, int i8);
    }

    public interface c {
        void onPageScrollStateChanged(int i7);

        void onPageScrolled(int i7, float f7, int i8);

        void onPageSelected(int i7);
    }

    public interface d {
    }

    public MirrorHomeViewPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A(boolean z6) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z6);
        }
    }

    private void B(int i7, boolean z6, int i8, boolean z7) {
        c cVar;
        c cVar2;
        int width = getWidth() * i7;
        int height = getHeight() * i7;
        if (z6) {
            if (this.U0 == 0) {
                G(width, 0, i8);
            } else {
                G(0, height, i8);
            }
            if (!z7 || (cVar2 = this.P0) == null) {
                return;
            }
            cVar2.onPageSelected(i7);
            return;
        }
        if (z7 && (cVar = this.P0) != null) {
            cVar.onPageSelected(i7);
        }
        g(false);
        if (this.U0 == 0) {
            scrollTo(width, 0);
        } else {
            scrollTo(0, height);
        }
        w(width, height);
    }

    private void H(int i7) {
        int i8;
        int i9;
        if (i7 == 0 && (i9 = this.f55120o0) > 0) {
            C(i9 - 1, true);
        } else {
            if (i7 != 1 || (i8 = this.f55120o0) >= this.f55113h0 - 1) {
                return;
            }
            C(i8 + 1, true);
        }
    }

    private static void c(String str) {
    }

    private void e() {
        int i7 = this.J0;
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

    private void f(int i7) {
        int i8;
        int i9 = 0;
        while (i9 < getChildCount()) {
            View childAt = getChildAt(i9);
            int i10 = this.J0;
            if (i9 != i10) {
                if (i10 >= i7 || i9 < i10 + 1 || i9 > i7) {
                    i8 = (i7 >= i10 || i9 < i7 || i9 >= i10) ? i9 : i9 + 1;
                } else {
                    i8 = i9 - 1;
                }
                int iIntValue = ((Integer) this.N0.get(i9)).intValue() != -1 ? ((Integer) this.N0.get(i9)).intValue() : i9;
                if (iIntValue != i8) {
                    c("animateGap from=" + iIntValue + ", to=" + i8);
                    Rect rectN = n(iIntValue);
                    Rect rectN2 = n(i8);
                    rectN.offset(-childAt.getLeft(), -childAt.getTop());
                    rectN2.offset(-childAt.getLeft(), -childAt.getTop());
                    TranslateAnimation translateAnimation = new TranslateAnimation((float) rectN.left, (float) rectN2.left, (float) rectN.top, (float) rectN2.top);
                    translateAnimation.setDuration(150L);
                    translateAnimation.setFillEnabled(true);
                    translateAnimation.setFillAfter(true);
                    childAt.clearAnimation();
                    childAt.startAnimation(translateAnimation);
                    this.N0.set(i9, Integer.valueOf(i8));
                }
            }
            i9++;
        }
    }

    private void g(boolean z6) {
        if (this.T0 == 2) {
            setScrollingCacheEnabled(false);
            this.f55123r0.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f55123r0.getCurrX();
            int currY = this.f55123r0.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
            if (z6) {
                ViewCompat.postOnAnimation(this, this.S0);
            } else {
                this.S0.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        c("dataSetChanged");
        for (int i7 = 0; i7 < getChildCount() && i7 < this.f55121p0.getCount(); i7++) {
            View childAt = getChildAt(i7);
            View view = this.f55121p0.getView(i7, childAt, this);
            if (view != childAt) {
                removeViewAt(i7);
                addView(view, i7);
            }
        }
        for (int childCount = getChildCount(); childCount < this.f55121p0.getCount(); childCount++) {
            addView(this.f55121p0.getView(childCount, null, this));
        }
        while (getChildCount() > this.f55121p0.getCount()) {
            removeViewAt(getChildCount() - 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0047  */
    /* JADX WARN: Code duplicated, block: B:9:0x0045  */
    private int i(int i7, float f7, int i8, int i9, int i10) {
        int i11;
        c(String.format("determineTargetPage() currentPage:%s pageOffset:%s velocity:%s deltaX:%s deltaY:%s mFlingDistance:%s mMinimumVelocity:%s", Integer.valueOf(i7), Float.valueOf(f7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(this.F0), Integer.valueOf(this.D0)));
        if (this.U0 == 0) {
            if (Math.abs(i9) <= this.F0 || Math.abs(i8) <= this.D0) {
                float f8 = i7 >= this.f55120o0 ? 1.0f - this.Y0 : this.Y0;
                c(String.format("determineTargetPage() currentPage:%s mCurItem:%s pageOffset:%s truncator:%s", Integer.valueOf(i7), Integer.valueOf(this.f55120o0), Float.valueOf(f7), Float.valueOf(f8)));
                i11 = ((int) (f7 + f8)) + i7;
            } else if (i8 > 0) {
                i11 = i7;
            } else {
                i11 = i7 + 1;
            }
        } else if (Math.abs(i10) <= this.F0 || Math.abs(i8) <= this.D0) {
            i11 = (int) (i7 + f7 + (i7 >= this.f55120o0 ? 1.0f - this.Z0 : this.Z0));
        } else if (i8 > 0) {
            i11 = i7;
        } else {
            i11 = i7 + 1;
        }
        c(String.format("determineTargetPage() currentPage:%s targetPage:%s", Integer.valueOf(i7), Integer.valueOf(i11)));
        return i11;
    }

    private void k() {
        this.f55126u0 = false;
        this.f55127v0 = false;
        VelocityTracker velocityTracker = this.C0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.C0 = null;
        }
    }

    private int l(int i7, int i8) {
        if (i7 < this.f55118m0) {
            return 0;
        }
        return i7 >= getWidth() - this.f55118m0 ? 1 : -1;
    }

    private int m(int i7, int i8) {
        int i9;
        int i10;
        Rect rect = this.f55119n0;
        int i11 = rect.left;
        int i12 = this.f55115j0;
        int i13 = this.f55114i0;
        int i14 = (i7 - i11) / (i12 + i13);
        int i15 = rect.top;
        int i16 = this.f55116k0;
        int i17 = (i8 - i15) / (i16 + i13);
        if (i7 < i11 || i7 >= i11 + ((i12 + i13) * i14) + i12 || i8 < i15 || i8 >= i15 + ((i13 + i16) * i17) + i16 || i14 < 0 || i14 >= (i9 = this.f55110b) || i17 < 0 || i17 >= this.f55111f0 || (i10 = (this.f55120o0 * this.f55112g0) + (i17 * i9) + i14) < 0 || i10 >= getChildCount()) {
            return -1;
        }
        return i10;
    }

    private Rect n(int i7) {
        int i8 = this.f55112g0;
        int i9 = i7 / i8;
        int i10 = this.f55110b;
        int i11 = (i7 % i8) % i10;
        int i12 = (i7 % i8) / i10;
        Rect rect = new Rect();
        if (this.U0 == 0) {
            int width = getWidth() * i9;
            int i13 = this.f55114i0;
            Rect rect2 = this.f55119n0;
            rect.left = width + i13 + rect2.left + (i11 * (this.f55115j0 + i13));
            rect.top = rect2.top + (i12 * (this.f55116k0 + i13));
        } else {
            rect.left = this.f55119n0.left + (i11 * (this.f55115j0 + this.f55114i0));
            int height = getHeight() * i9;
            int i14 = this.f55114i0;
            rect.top = height + i14 + this.f55119n0.top + (i12 * (this.f55116k0 + i14));
        }
        rect.right = rect.left + this.f55115j0;
        rect.bottom = rect.top + this.f55116k0;
        return rect;
    }

    private int o(int i7, int i8) {
        int iM = m(i7, i8);
        if (iM < 0) {
            return -1;
        }
        Rect rectN = n(iM);
        int i9 = iM / this.f55112g0;
        rectN.inset(rectN.width() / 4, rectN.height() / 4);
        rectN.offset((-getWidth()) * i9, 0);
        if (rectN.contains(i7, i8)) {
            return iM;
        }
        return -1;
    }

    private void p() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        setChildrenDrawingOrderEnabled(true);
        Context context = getContext();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f7 = context.getResources().getDisplayMetrics().density;
        this.f55114i0 = (int) (8.0f * f7);
        this.f55123r0 = new Scroller(context, f55109a1);
        this.f55128w0 = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.D0 = (int) (400.0f * f7);
        this.E0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.F0 = (int) (25.0f * f7);
        this.G0 = (int) (f7 * 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        setScrollState(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float r(float f7) {
        float f8 = f7 - 1.0f;
        return (f8 * f8 * f8 * f8 * f8) + 1.0f;
    }

    private void s(int i7) {
        c("onItemClick position=" + i7);
        AdapterView.OnItemClickListener onItemClickListener = this.Q0;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(null, getChildAt(i7), i7, i7 / this.f55110b);
        }
    }

    private void setScrollState(int i7) {
        if (this.T0 == i7) {
            return;
        }
        this.T0 = i7;
        c cVar = this.P0;
        if (cVar != null) {
            cVar.onPageScrollStateChanged(i7);
        }
    }

    private void setScrollingCacheEnabled(boolean z6) {
        if (this.f55125t0 != z6) {
            this.f55125t0 = z6;
        }
    }

    private boolean t(int i7) {
        c("onItemLongClick position=" + i7);
        AdapterView.OnItemLongClickListener onItemLongClickListener = this.R0;
        if (onItemLongClickListener != null) {
            return onItemLongClickListener.onItemLongClick(null, getChildAt(i7), i7, i7 / this.f55110b);
        }
        return false;
    }

    private void v(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.B0) {
            int i7 = actionIndex == 0 ? 1 : 0;
            this.f55129x0 = MotionEventCompat.getX(motionEvent, i7);
            this.B0 = MotionEventCompat.getPointerId(motionEvent, i7);
            VelocityTracker velocityTracker = this.C0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean w(int i7, int i8) {
        if (this.f55113h0 <= 0) {
            this.O0 = false;
            u(0, 0.0f, 0);
            if (this.O0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        if (this.U0 == 0) {
            int width = getWidth();
            if (width == 0) {
                return false;
            }
            int i9 = i7 / width;
            int i10 = i7 - (i9 * width);
            this.O0 = false;
            u(i9, i10 / width, i10);
            if (this.O0) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        int height = getHeight();
        if (height == 0) {
            return false;
        }
        int i11 = i8 / height;
        int i12 = i8 - (i11 * height);
        this.O0 = false;
        u(i11, i12 / height, i12);
        if (this.O0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean x(float f7, float f8) {
        if (this.U0 == 0) {
            float f9 = this.f55129x0 - f7;
            this.f55129x0 = f7;
            float scrollX = getScrollX() + f9;
            float width = getWidth() * (this.f55113h0 - 1);
            if (scrollX < 0.0f) {
                scrollX = 0.0f - Math.min(0.0f - scrollX, this.f55117l0);
            } else if (scrollX > width) {
                scrollX = Math.min(scrollX - width, this.f55117l0) + width;
            }
            int i7 = (int) scrollX;
            this.f55129x0 += scrollX - i7;
            scrollTo(i7, getScrollY());
            w(i7, getScrollY());
            return false;
        }
        float f10 = this.f55130y0 - f8;
        this.f55130y0 = f8;
        float scrollY = getScrollY() + f10;
        float height = getHeight() * (this.f55113h0 - 1);
        if (scrollY < 0.0f) {
            scrollY = 0.0f - Math.min(0.0f - scrollY, this.f55117l0);
        } else if (scrollY > height) {
            scrollY = Math.min(scrollY - height, this.f55117l0) + height;
        }
        int i8 = (int) scrollY;
        this.f55129x0 += scrollY - i8;
        scrollTo(getScrollX(), i8);
        w(getScrollX(), i8);
        return false;
    }

    private void y() {
        if (this.J0 >= 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                getChildAt(i7).clearAnimation();
            }
            if (this.K0 >= 0) {
                View childAt = getChildAt(this.J0);
                removeViewAt(this.J0);
                addView(childAt, this.K0);
            }
            this.J0 = -1;
            this.K0 = -1;
            requestLayout();
            invalidate();
        }
    }

    private void z(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }

    public void C(int i7, boolean z6) {
        D(i7, z6, false);
    }

    void D(int i7, boolean z6, boolean z7) {
        E(i7, z6, z7, 0);
    }

    void E(int i7, boolean z6, boolean z7, int i8) {
        int i9 = this.f55113h0;
        if (i9 <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z7 && this.f55120o0 == i7) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        } else if (i7 >= i9) {
            i7 = i9 - 1;
        }
        boolean z8 = this.f55120o0 != i7;
        this.f55120o0 = i7;
        B(i7, z6, i8, z8);
    }

    public void F(int i7, int i8, int i9) {
        if (i8 <= 0 || i9 <= 0) {
            throw new RuntimeException(String.format("row:%s, column:%s must > 0", Integer.valueOf(i8), Integer.valueOf(i9)));
        }
        c(String.format("orientation:%s, row:%s, column:%s", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9)));
        this.U0 = i7;
        this.f55111f0 = i8;
        this.f55110b = i9;
        this.f55112g0 = i8 * i9;
        this.f55114i0 = 0;
        requestLayout();
    }

    void G(int i7, int i8, int i9) {
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i10 = i7 - scrollX;
        int i11 = i8 - scrollY;
        if (i10 == 0 && i11 == 0) {
            g(false);
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int width = getWidth();
        int i12 = width / 2;
        float f7 = width;
        float f8 = i12;
        float fJ = f8 + (j(Math.min(1.0f, (Math.abs(i10) * 1.0f) / f7)) * f8);
        int iAbs = Math.abs(i9);
        this.f55123r0.startScroll(scrollX, scrollY, i10, i11, Math.min(iAbs > 0 ? Math.round(Math.abs(fJ / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / f7) + 1.0f) * 100.0f), 600));
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (view != null) {
            z(view);
            super.addView(view);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i7) {
        if (this.f55120o0 != 0) {
            return true;
        }
        int currX = this.f55123r0.getCurrX();
        c("canScrollHorizontally() offset: " + currX);
        if (i7 < 0) {
            return currX > 0;
        }
        return currX <= 0;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f55123r0.isFinished() || !this.f55123r0.computeScrollOffset()) {
            g(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f55123r0.getCurrX();
        int currY = this.f55123r0.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!w(currX, currY)) {
                this.f55123r0.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f55120o0 == 0) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.W0 = (int) motionEvent.getX();
                this.X0 = (int) motionEvent.getY();
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (action == 1) {
                getParent().requestDisallowInterceptTouchEvent(false);
            } else if (action == 2) {
                int x6 = (int) motionEvent.getX();
                int y6 = (int) motionEvent.getY();
                if (this.U0 == 0) {
                    getParent().requestDisallowInterceptTouchEvent(this.W0 - x6 > 0);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(this.X0 - y6 > 0);
                }
            } else if (action == 3) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i7, int i8) {
        int i9 = this.J0;
        if (i9 == -1) {
            return i8;
        }
        if (i8 == i7 - 1) {
            return i9;
        }
        return i8 >= i9 ? i8 + 1 : i8;
    }

    public int getCurrentItem() {
        return this.f55120o0;
    }

    public int getGridGap() {
        return this.f55114i0;
    }

    public int getOrientation() {
        return this.U0;
    }

    public int getPageCount() {
        int childCount = getChildCount();
        int i7 = this.f55112g0;
        return ((childCount + i7) - 1) / i7;
    }

    float j(float f7) {
        return (float) Math.sin((float) (((double) (f7 - 0.5f)) * 0.4712389167638204d));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f55124s0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            c("Intercept done!");
            this.f55126u0 = false;
            this.f55127v0 = false;
            this.B0 = -1;
            VelocityTracker velocityTracker = this.C0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.C0 = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.f55126u0 || this.J0 >= 0) {
                c("Intercept returning true!");
                return true;
            }
            if (this.f55127v0) {
                c("Intercept returning false!");
                return false;
            }
        }
        if (action == 0) {
            float x6 = motionEvent.getX();
            this.f55131z0 = x6;
            this.f55129x0 = x6;
            float y6 = motionEvent.getY();
            this.A0 = y6;
            this.f55130y0 = y6;
            this.B0 = MotionEventCompat.getPointerId(motionEvent, 0);
            this.f55127v0 = false;
            this.f55123r0.computeScrollOffset();
            if (this.T0 != 2 || (Math.abs(this.f55123r0.getFinalX() - this.f55123r0.getCurrX()) <= this.G0 && Math.abs(this.f55123r0.getFinalY() - this.f55123r0.getCurrY()) <= this.G0)) {
                g(false);
                this.f55126u0 = false;
            } else {
                this.f55123r0.abortAnimation();
                this.f55126u0 = true;
                A(true);
                setScrollState(1);
            }
            c("***Down at " + this.f55129x0 + "," + this.f55130y0 + " mIsBeingDragged=" + this.f55126u0 + " mIsUnableToDrag=" + this.f55127v0);
            this.J0 = -1;
        } else if (action == 2) {
            int i7 = this.B0;
            if (i7 != -1) {
                int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i7);
                float x7 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                float f7 = x7 - this.f55129x0;
                float fAbs = Math.abs(f7);
                float y7 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                float f8 = y7 - this.f55130y0;
                float fAbs2 = Math.abs(y7 - this.A0);
                c("***Moved to " + x7 + "," + y7 + " diff=" + fAbs + "," + fAbs2 + ", mTouchSlop:" + this.f55128w0);
                if (this.U0 == 0) {
                    int i8 = this.f55128w0;
                    if (fAbs > i8 && fAbs * 0.5f > fAbs2) {
                        c("***Starting drag horizontal !");
                        this.f55126u0 = true;
                        A(true);
                        setScrollState(1);
                        this.f55129x0 = f7 > 0.0f ? this.f55131z0 + this.f55128w0 : this.f55131z0 - this.f55128w0;
                        this.f55130y0 = y7;
                        setScrollingCacheEnabled(true);
                    } else if (fAbs2 > i8) {
                        c("***Unable to drag vertical !");
                        this.f55127v0 = true;
                    }
                } else {
                    int i9 = this.f55128w0;
                    if (fAbs2 > i9 && fAbs2 * 0.5f > fAbs) {
                        c("***Starting drag vertical !");
                        this.f55126u0 = true;
                        A(true);
                        setScrollState(1);
                        this.f55129x0 = x7;
                        this.f55130y0 = f8 > 0.0f ? this.A0 + this.f55128w0 : this.A0 - this.f55128w0;
                        setScrollingCacheEnabled(true);
                    } else if (fAbs > i9) {
                        c("***Unable to drag horizontal !");
                        this.f55127v0 = true;
                    }
                }
                if (this.f55126u0 && x(x7, y7)) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
        } else if (action == 6) {
            v(motionEvent);
        }
        if (this.C0 == null) {
            this.C0 = VelocityTracker.obtain();
        }
        this.C0.addMovement(motionEvent);
        return this.f55126u0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int childCount = getChildCount();
        if (childCount > 0) {
            int width = getWidth();
            int height = getHeight();
            Rect rect = this.f55119n0;
            int i11 = (int) (width * 0.04f);
            rect.left = i11;
            rect.top = getPaddingTop();
            Rect rect2 = this.f55119n0;
            rect2.right = i11;
            rect2.bottom = getPaddingBottom();
            Rect rect3 = this.f55119n0;
            int i12 = (width - rect3.left) - rect3.right;
            int i13 = (height - rect3.top) - rect3.bottom;
            c(String.format("onLayout() validWidth:%s validHeight:%s mGridGap:%s padding:%s", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(this.f55114i0), this.f55119n0));
            if (this.U0 == 0) {
                int i14 = this.f55112g0;
                this.f55113h0 = ((childCount + i14) - 1) / i14;
                int i15 = this.f55110b;
                int i16 = this.f55114i0;
                int i17 = (i12 - ((i15 - 1) * i16)) / i15;
                this.f55115j0 = i17;
                int i18 = this.f55111f0;
                this.f55116k0 = (i13 - ((i18 - 1) * i16)) / i18;
                this.f55117l0 = i17 / 2;
                this.f55118m0 = i17 / 2;
            } else {
                int i19 = this.f55112g0;
                this.f55113h0 = ((childCount + i19) - 1) / i19;
                int i20 = this.f55110b;
                int i21 = this.f55114i0;
                this.f55115j0 = (i12 - ((i20 - 1) * i21)) / i20;
                int i22 = this.f55111f0;
                int i23 = (i13 - ((i22 - 1) * i21)) / i22;
                this.f55116k0 = i23;
                this.f55117l0 = i23 / 2;
                this.f55118m0 = i23 / 2;
            }
            c(String.format("onLayout() mPageCount:%s mGridWidth:%s mGridHeight:%s", Integer.valueOf(this.f55113h0), Integer.valueOf(this.f55115j0), Integer.valueOf(this.f55116k0)));
            this.N0.clear();
            for (int i24 = 0; i24 < childCount; i24++) {
                View childAt = getChildAt(i24);
                Rect rectN = n(i24);
                childAt.measure(View.MeasureSpec.makeMeasureSpec(rectN.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(rectN.height(), 1073741824));
                c(String.format("onLayout() measureChild position:%s size:%s", Integer.valueOf(i24), rectN));
                childAt.layout(rectN.left, rectN.top, rectN.right, rectN.bottom);
                this.N0.add(-1);
            }
            int i25 = this.f55120o0;
            if (i25 > 0 && i25 < this.f55113h0) {
                this.f55120o0 = 0;
                setCurrentItem(i25);
            }
            b bVar = this.V0;
            if (bVar != null) {
                int i26 = this.f55112g0;
                bVar.a(((childCount + i26) - 1) / i26, this.f55120o0);
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f55120o0 = savedState.f55132b;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f55132b = this.f55120o0;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i7;
        int i8;
        if (this.f55124s0) {
            return false;
        }
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || this.f55113h0 <= 0) {
            return false;
        }
        if (this.C0 == null) {
            this.C0 = VelocityTracker.obtain();
        }
        this.C0.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f55123r0.abortAnimation();
            float x6 = motionEvent.getX();
            this.f55131z0 = x6;
            this.f55129x0 = x6;
            float y6 = motionEvent.getY();
            this.A0 = y6;
            this.f55130y0 = y6;
            this.B0 = MotionEventCompat.getPointerId(motionEvent, 0);
            c("Down at " + this.f55129x0 + "," + this.f55130y0 + " mIsBeingDragged=" + this.f55126u0 + " mIsUnableToDrag=" + this.f55127v0);
            if (this.f55126u0 || this.T0 != 0) {
                this.H0 = -1;
            } else {
                this.H0 = m((int) this.f55129x0, (int) this.f55130y0);
            }
            if (this.H0 >= 0) {
                this.I0 = System.currentTimeMillis();
            } else {
                this.I0 = Long.MAX_VALUE;
            }
            c("Down at mLastPosition=" + this.H0);
            this.J0 = -1;
        } else if (action == 1) {
            c("Touch up!!!");
            int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.B0);
            float x7 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
            float y7 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
            if (this.J0 >= 0) {
                y();
            } else if (this.f55126u0) {
                VelocityTracker velocityTracker = this.C0;
                velocityTracker.computeCurrentVelocity(1000, this.E0);
                if (this.U0 == 0) {
                    int xVelocity = (int) velocityTracker.getXVelocity(this.B0);
                    int width = getWidth();
                    int scrollX = getScrollX();
                    int i9 = scrollX / width;
                    float f7 = (scrollX - (i9 * width)) / width;
                    int i10 = (int) (x7 - this.f55131z0);
                    i7 = (i10 <= 0 || xVelocity >= 0) ? xVelocity : 0;
                    i8 = i(i9, f7, i7, i10, 0);
                } else {
                    int yVelocity = (int) velocityTracker.getYVelocity(this.B0);
                    int height = getHeight();
                    int scrollY = getScrollY();
                    int i11 = scrollY / height;
                    float f8 = (scrollY - (i11 * height)) / height;
                    int i12 = (int) (y7 - this.A0);
                    i7 = (i12 <= 0 || yVelocity >= 0) ? yVelocity : 0;
                    i8 = i(i11, f8, i7, 0, i12);
                }
                E(i8, true, true, i7);
                this.B0 = -1;
                k();
            } else if (this.H0 >= 0) {
                int iM = m((int) x7, (int) y7);
                c("Touch up!!! currentPosition=" + iM);
                if (iM == this.H0) {
                    s(iM);
                }
            }
        } else if (action == 2) {
            int iFindPointerIndex2 = MotionEventCompat.findPointerIndex(motionEvent, this.B0);
            float x8 = MotionEventCompat.getX(motionEvent, iFindPointerIndex2);
            float y8 = MotionEventCompat.getY(motionEvent, iFindPointerIndex2);
            int i13 = this.J0;
            if (i13 >= 0) {
                View childAt = getChildAt(i13);
                int i14 = (int) x8;
                int scrollX2 = (getScrollX() + i14) - (childAt.getWidth() / 2);
                int i15 = (int) y8;
                int scrollY2 = (getScrollY() + i15) - (childAt.getHeight() / 2);
                childAt.layout(scrollX2, scrollY2, childAt.getWidth() + scrollX2, childAt.getHeight() + scrollY2);
                if (this.T0 == 0) {
                    int iO = o(i14, i15);
                    if (iO != -1 && this.K0 != iO) {
                        f(iO);
                        this.K0 = iO;
                        c("Moved to mLastTarget=" + this.K0);
                    }
                    int iL = l(i14, i15);
                    int i16 = this.L0;
                    if (i16 == -1) {
                        if (iL != i16) {
                            this.L0 = iL;
                            this.M0 = System.currentTimeMillis();
                        }
                    } else if (iL != i16) {
                        this.L0 = -1;
                    } else if (System.currentTimeMillis() - this.M0 >= 1200) {
                        performHapticFeedback(0);
                        H(iL);
                        this.L0 = -1;
                    }
                }
            } else if (!this.f55126u0) {
                float fAbs = Math.abs(x8 - this.f55129x0);
                float fAbs2 = Math.abs(y8 - this.f55130y0);
                c("Moved to " + x8 + "," + y8 + " diff=" + fAbs + "," + fAbs2);
                if (this.U0 == 0) {
                    if (fAbs > this.f55128w0 && fAbs > fAbs2) {
                        c("Starting drag horizontal!");
                        this.f55126u0 = true;
                        A(true);
                        float f9 = this.f55131z0;
                        this.f55129x0 = x8 - f9 > 0.0f ? f9 + this.f55128w0 : f9 - this.f55128w0;
                        this.f55130y0 = y8;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                    }
                } else if (fAbs2 > this.f55128w0 && fAbs2 > fAbs) {
                    c("Starting drag vertical!");
                    this.f55126u0 = true;
                    A(true);
                    this.f55129x0 = x8;
                    float f10 = this.A0;
                    this.f55130y0 = y8 - f10 > 0.0f ? f10 + this.f55128w0 : f10 - this.f55128w0;
                    setScrollState(1);
                    setScrollingCacheEnabled(true);
                }
            }
            if (this.f55126u0) {
                if (x(x8, y8)) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            } else if (this.H0 >= 0) {
                int iM2 = m((int) x8, (int) y8);
                c("Moved to currentPosition=" + iM2);
                if (iM2 != this.H0) {
                    this.H0 = -1;
                } else if (System.currentTimeMillis() - this.I0 >= 1000) {
                    if (t(iM2)) {
                        performHapticFeedback(0);
                        this.J0 = this.H0;
                        A(true);
                        this.K0 = -1;
                        e();
                        this.H0 = -1;
                    }
                    this.I0 = Long.MAX_VALUE;
                }
            }
        } else if (action == 3) {
            c("Touch cancel!!!");
            if (this.J0 >= 0) {
                y();
            } else if (this.f55126u0) {
                B(this.f55120o0, true, 0, false);
                this.B0 = -1;
                k();
            }
        } else if (action == 5) {
            int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
            this.f55129x0 = MotionEventCompat.getX(motionEvent, actionIndex);
            this.B0 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
        } else if (action == 6) {
            v(motionEvent);
            this.f55129x0 = MotionEventCompat.getX(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.B0));
        }
        return true;
    }

    public void setAdapter(Adapter adapter) {
        Adapter adapter2 = this.f55121p0;
        if (adapter2 != null) {
            adapter2.unregisterDataSetObserver(this.f55122q0);
            try {
                removeAllViews();
            } catch (Exception e7) {
                L.e("MirrorHomeViewPager", "removeAllViews error = " + e7.getMessage());
            }
            this.f55120o0 = 0;
            scrollTo(0, 0);
        }
        this.f55121p0 = adapter;
        if (adapter != null) {
            adapter.registerDataSetObserver(this.f55122q0);
            for (int i7 = 0; i7 < this.f55121p0.getCount(); i7++) {
                try {
                    addView(this.f55121p0.getView(i7, null, this));
                } catch (Exception e8) {
                    L.e("MirrorHomeViewPager", "addView error = " + e8.getMessage());
                    return;
                }
            }
        }
    }

    public void setCurrentItem(int i7) {
        D(i7, false, false);
    }

    public void setGridGap(int i7) {
        if (i7 < 0) {
            i7 = 0;
        }
        this.f55114i0 = i7;
        requestLayout();
    }

    public void setHorizontalMinPageOffset(@FloatRange(from = 0.01d, to = 0.99d) float f7) {
        if (f7 <= 0.0f || f7 >= 1.0f) {
            return;
        }
        this.Y0 = f7;
    }

    public void setNoScroll(boolean z6) {
        this.f55124s0 = z6;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.Q0 = onItemClickListener;
    }

    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.R0 = onItemLongClickListener;
    }

    public void setOnLayoutChangedListener(b bVar) {
        this.V0 = bVar;
    }

    public void setOnPageChangeListener(c cVar) {
        this.P0 = cVar;
    }

    public void setOnRearrangeListener(d dVar) {
    }

    public void setVerticalMinPageOffset(@FloatRange(from = 0.01d, to = 0.99d) float f7) {
        if (f7 <= 0.0f || f7 >= 1.0f) {
            return;
        }
        this.Z0 = f7;
    }

    protected void u(int i7, float f7, int i8) {
        c cVar = this.P0;
        if (cVar != null) {
            cVar.onPageScrolled(i7, f7, i8);
        }
        this.O0 = true;
    }

    public MirrorHomeViewPager(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55110b = 2;
        this.f55111f0 = 4;
        this.f55112g0 = 2 * 4;
        this.f55119n0 = new Rect();
        this.f55122q0 = new a();
        this.B0 = -1;
        this.H0 = -1;
        this.I0 = Long.MAX_VALUE;
        this.J0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.M0 = Long.MAX_VALUE;
        this.N0 = new ArrayList();
        this.S0 = new Runnable() { // from class: net.easyconn.carman.common.view.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f55177b.q();
            }
        };
        this.T0 = 0;
        this.U0 = 0;
        this.Y0 = 0.6f;
        this.Z0 = 0.6f;
        p();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7) {
        if (view != null) {
            z(view);
            super.addView(view, i7);
        }
    }
}
