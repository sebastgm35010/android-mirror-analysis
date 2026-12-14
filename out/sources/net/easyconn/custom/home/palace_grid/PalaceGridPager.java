package net.easyconn.custom.home.palace_grid;

import android.content.Context;
import android.database.Observable;
import android.graphics.Point;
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
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Scroller;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Locale;
import net.easyconn.custom.home.R;

/* JADX INFO: loaded from: classes8.dex */
public class PalaceGridPager extends ViewGroup {

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final Interpolator f58497d1 = new Interpolator() { // from class: net.easyconn.custom.home.palace_grid.k
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f7) {
            return PalaceGridPager.u(f7);
        }
    };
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
    private final ArrayList Q0;
    private boolean R0;
    private e S0;
    private AdapterView.OnItemClickListener T0;
    private AdapterView.OnItemLongClickListener U0;
    private final Runnable V0;
    private int W0;
    private int X0;
    private net.easyconn.custom.home.palace_grid.d Y0;
    private int Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f58498a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58499b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private float f58500b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private float f58501c1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f58502f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f58503g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f58504h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f58505i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f58506j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f58507k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f58508l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f58509m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f58510n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f58511o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f58512p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final Rect f58513q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f58514r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Adapter f58515s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final d f58516t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Scroller f58517u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f58518v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f58519w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f58520x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f58521y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f58522z0;

    public static abstract class Adapter extends BaseAdapter {
        private final b mObservable = new b();

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            this.mObservable.a();
        }

        public void notifyItemChanged(int i7) {
            notifyItemRangeChanged(i7, 1);
        }

        public void notifyItemInserted(int i7) {
            notifyItemRangeInserted(i7, 1);
        }

        public void notifyItemMoved(int i7, int i8) {
            this.mObservable.b(i7, i8);
        }

        public void notifyItemRangeChanged(int i7, int i8) {
            this.mObservable.c(i7, i8);
        }

        public void notifyItemRangeInserted(int i7, int i8) {
            this.mObservable.d(i7, i8);
        }

        public void notifyItemRangeRemoved(int i7, int i8) {
            this.mObservable.e(i7, i8);
        }

        public void notifyItemRemoved(int i7) {
            notifyItemRangeRemoved(i7, 1);
        }

        public void registerAdapterDataObserver(@NonNull d dVar) {
            this.mObservable.registerObserver(dVar);
        }

        public void unregisterAdapterDataObserver(@NonNull d dVar) {
            this.mObservable.unregisterObserver(dVar);
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f58523b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f58523b);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f58523b = parcel.readInt();
        }
    }

    static class b extends Observable {
        b() {
        }

        public void a() {
            synchronized (((Observable) this).mObservers) {
                try {
                    for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                        ((d) ((Observable) this).mObservers.get(size)).a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b(int i7, int i8) {
            synchronized (((Observable) this).mObservers) {
                try {
                    for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                        ((d) ((Observable) this).mObservers.get(size)).d(i7, i8, 1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void c(int i7, int i8) {
            synchronized (((Observable) this).mObservers) {
                try {
                    for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                        ((d) ((Observable) this).mObservers.get(size)).b(i7, i8);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void d(int i7, int i8) {
            synchronized (((Observable) this).mObservers) {
                try {
                    for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                        ((d) ((Observable) this).mObservers.get(size)).c(i7, i8);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void e(int i7, int i8) {
            synchronized (((Observable) this).mObservers) {
                try {
                    for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                        ((d) ((Observable) this).mObservers.get(size)).e(i7, i8);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface c {
    }

    private class d {
        d() {
        }

        public void a() {
            for (int i7 = 0; i7 < PalaceGridPager.this.getChildCount() && i7 < PalaceGridPager.this.f58515s0.getCount(); i7++) {
                View childAt = PalaceGridPager.this.getChildAt(i7);
                View view = PalaceGridPager.this.f58515s0.getView(i7, childAt, PalaceGridPager.this);
                if (view != childAt) {
                    Object tag = childAt.getTag(R.id.tag_palace_grid);
                    if (tag instanceof j) {
                        ((j) tag).onDestroy();
                    }
                    childAt.setTag(R.id.tag_palace_grid, null);
                    PalaceGridPager.this.removeViewAt(i7);
                    PalaceGridPager.this.addView(view, i7);
                    Object tag2 = view.getTag(R.id.tag_palace_grid);
                    if (tag2 instanceof j) {
                        ((j) tag2).onCreate();
                    }
                }
            }
            for (int childCount = PalaceGridPager.this.getChildCount(); childCount < PalaceGridPager.this.f58515s0.getCount(); childCount++) {
                View view2 = PalaceGridPager.this.f58515s0.getView(childCount, null, PalaceGridPager.this);
                PalaceGridPager.this.addView(view2);
                Object tag3 = view2.getTag(R.id.tag_palace_grid);
                if (tag3 instanceof j) {
                    ((j) tag3).onCreate();
                }
            }
            while (PalaceGridPager.this.getChildCount() > PalaceGridPager.this.f58515s0.getCount()) {
                int childCount2 = PalaceGridPager.this.getChildCount() - 1;
                View childAt2 = PalaceGridPager.this.getChildAt(childCount2);
                Object tag4 = childAt2.getTag(R.id.tag_palace_grid);
                if (tag4 instanceof j) {
                    ((j) tag4).onDestroy();
                }
                childAt2.setTag(R.id.tag_palace_grid, null);
                PalaceGridPager.this.removeViewAt(childCount2);
            }
            PalaceGridPager.this.w("onChanged");
        }

        public void b(int i7, int i8) {
        }

        public void c(int i7, int i8) {
            for (int i9 = i7; i9 < i7 + i8; i9++) {
                View view = PalaceGridPager.this.f58515s0.getView(i9, null, PalaceGridPager.this);
                if (view != null) {
                    PalaceGridPager.this.addView(view, i9);
                    Object tag = view.getTag(R.id.tag_palace_grid);
                    if (tag instanceof j) {
                        ((j) tag).onCreate();
                    }
                }
            }
            PalaceGridPager.this.w("notifyItemInserted");
        }

        public void d(int i7, int i8, int i9) {
            View childAt;
            int childCount = PalaceGridPager.this.getChildCount();
            if (i7 < 0 || i7 >= childCount || i8 < 0 || i8 >= childCount || (childAt = PalaceGridPager.this.getChildAt(i7)) == null) {
                return;
            }
            PalaceGridPager.this.removeViewAt(i7);
            PalaceGridPager.this.addView(childAt, i8);
            PalaceGridPager.this.w("onItemRangeMoved");
        }

        public void e(int i7, int i8) {
            int childCount = PalaceGridPager.this.getChildCount();
            for (int i9 = i7; i9 < childCount && i9 < i7 + i8; i9++) {
                View childAt = PalaceGridPager.this.getChildAt(i9);
                Object tag = childAt.getTag(R.id.tag_palace_grid);
                if (tag instanceof j) {
                    ((j) tag).onDestroy();
                }
                childAt.setTag(R.id.tag_palace_grid, null);
                PalaceGridPager.this.removeViewAt(i9);
            }
            PalaceGridPager.this.w("onItemRangeRemoved");
        }
    }

    public PalaceGridPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A(MotionEvent motionEvent) {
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

    private boolean B(int i7, int i8) {
        if (this.f58504h0 <= 0) {
            this.R0 = false;
            z(0, 0.0f, 0);
            if (this.R0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        if (this.X0 == 0) {
            int width = getWidth();
            if (width == 0) {
                return false;
            }
            int i9 = i7 / width;
            int i10 = i7 - (i9 * width);
            this.R0 = false;
            z(i9, i10 / width, i10);
            if (this.R0) {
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
        this.R0 = false;
        z(i11, i12 / height, i12);
        if (this.R0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean C(float f7, float f8) {
        if (this.X0 != 0) {
            float f9 = this.B0 - f8;
            this.B0 = f8;
            float scrollY = getScrollY() + f9;
            float height = getHeight() * (this.f58504h0 - 1);
            if (scrollY < 0.0f) {
                scrollY = 0.0f - Math.min(0.0f - scrollY, this.f58511o0);
            } else if (scrollY > height) {
                scrollY = Math.min(scrollY - height, this.f58511o0) + height;
            }
            int i7 = (int) scrollY;
            this.A0 += scrollY - i7;
            scrollTo(getScrollX(), i7);
            B(getScrollX(), i7);
            return false;
        }
        float f10 = this.A0 - f7;
        this.A0 = f7;
        float scrollX = getScrollX() + f10;
        int width = getWidth();
        float f11 = s() ? (-width) * (this.f58504h0 - 1) : 0.0f;
        float f12 = s() ? 0.0f : width * (this.f58504h0 - 1);
        if (scrollX < f11) {
            scrollX = f11 - Math.min(f11 - scrollX, this.f58511o0);
        } else if (scrollX > f12) {
            scrollX = Math.min(scrollX - f12, this.f58511o0) + f12;
        }
        int i8 = (int) scrollX;
        this.A0 += scrollX - i8;
        scrollTo(i8, getScrollY());
        B(i8, getScrollY());
        return false;
    }

    private static void D(String str) {
        net.easyconn.custom.home.b.f58460a.f("PalaceGridPager", str);
    }

    private void E() {
        if (this.M0 >= 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                getChildAt(i7).clearAnimation();
            }
            if (this.N0 >= 0) {
                View childAt = getChildAt(this.M0);
                removeViewAt(this.M0);
                addView(childAt, this.N0);
            }
            this.M0 = -1;
            this.N0 = -1;
            requestLayout();
            invalidate();
        }
    }

    private void F(View view) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    private void G(boolean z6) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z6);
        }
    }

    private void H(int i7, boolean z6, int i8, boolean z7) {
        e eVar;
        e eVar2;
        int width = (this.X0 == 0 && s()) ? -getWidth() : getWidth();
        int i9 = width * i7;
        int height = getHeight() * i7;
        if (z6) {
            if (this.X0 == 0) {
                M(i9, 0, i8);
            } else {
                M(0, height, i8);
            }
            if (!z7 || (eVar2 = this.S0) == null) {
                return;
            }
            eVar2.onPageSelected(i7);
            return;
        }
        if (z7 && (eVar = this.S0) != null) {
            eVar.onPageSelected(i7);
        }
        j(false);
        if (this.X0 == 0) {
            scrollTo(i9, 0);
        } else {
            scrollTo(0, height);
        }
        B(i9, height);
    }

    private void N(int i7) {
        int i8;
        int i9;
        if (i7 == 0 && (i9 = this.f58514r0) > 0) {
            I(i9 - 1, true);
        } else {
            if (i7 != 1 || (i8 = this.f58514r0) >= this.f58504h0 - 1) {
                return;
            }
            I(i8 + 1, true);
        }
    }

    private static void c(String str) {
    }

    private void f() {
        int i7 = this.M0;
        if (i7 >= 0) {
            View childAt = getChildAt(i7);
            Rect rect = new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
            rect.inset((-rect.width()) / 20, (-rect.height()) / 20);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(rect.height(), 1073741824));
            childAt.layout(rect.left, rect.top, rect.right, rect.bottom);
            AnimationSet animationSet = new AnimationSet(true);
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.9091f, 1.0f, 0.9091f, 1.0f, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
            scaleAnimation.setDuration(150L);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.5f);
            alphaAnimation.setDuration(150L);
            animationSet.addAnimation(scaleAnimation);
            animationSet.addAnimation(alphaAnimation);
            animationSet.setFillEnabled(true);
            animationSet.setFillAfter(true);
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            postInvalidateOnAnimation();
        }
    }

    private void g(int i7) {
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
                    c("animateGap from=" + iIntValue + ", to=" + i8);
                    Rect rectP = p(iIntValue);
                    Rect rectP2 = p(i8);
                    rectP.offset(-childAt.getLeft(), -childAt.getTop());
                    rectP2.offset(-childAt.getLeft(), -childAt.getTop());
                    TranslateAnimation translateAnimation = new TranslateAnimation((float) rectP.left, (float) rectP2.left, (float) rectP.top, (float) rectP2.top);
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

    private Point h(int i7) {
        int i8;
        int i9 = this.f58507k0;
        int i10 = 1;
        if (i9 >= i7) {
            return new Point(1, 0);
        }
        int i11 = i7 / i9;
        do {
            i8 = (i7 - (this.f58507k0 * i11)) / (i11 + 1);
            v("colSpace:" + i8 + ", mMinColSpace:" + this.f58509m0);
            if (i8 >= this.f58509m0) {
                i10 = i11;
                break;
            }
            i11--;
        } while (i11 != 0);
        return new Point(i10, i8);
    }

    private Point i(int i7) {
        int i8;
        int i9 = this.f58508l0;
        int i10 = 1;
        if (i9 >= i7) {
            return new Point(1, 0);
        }
        int i11 = i7 / i9;
        do {
            i8 = (i7 - (this.f58508l0 * i11)) / (i11 + 1);
            v("rowSpace:" + i8 + ", mMinRowSpace:" + this.f58510n0);
            if (i8 >= this.f58510n0) {
                i10 = i11;
                break;
            }
            i11--;
        } while (i11 != 0);
        return new Point(i10, i8);
    }

    private void j(boolean z6) {
        if (this.W0 == 2) {
            setScrollingCacheEnabled(false);
            this.f58517u0.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f58517u0.getCurrX();
            int currY = this.f58517u0.getCurrY();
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

    /* JADX WARN: Code duplicated, block: B:11:0x004b  */
    /* JADX WARN: Code duplicated, block: B:12:0x004d  */
    private int k(int i7, float f7, int i8, int i9, int i10) {
        int i11;
        v(String.format("determineTargetPage() currentPage:%s pageOffset:%s velocity:%s deltaX:%s deltaY:%s mFlingDistance:%s mMinimumVelocity:%s", Integer.valueOf(i7), Float.valueOf(f7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(this.I0), Integer.valueOf(this.G0)));
        if (this.X0 == 0) {
            if (Math.abs(i9) <= this.I0 || Math.abs(i8) <= this.G0) {
                float f8 = i7 >= this.f58514r0 ? 1.0f - this.f58500b1 : this.f58500b1;
                v(String.format("determineTargetPage() currentPage:%s mCurItem:%s pageOffset:%s truncator:%s", Integer.valueOf(i7), Integer.valueOf(this.f58514r0), Float.valueOf(f7), Float.valueOf(f8)));
                i11 = ((int) (f7 + f8)) + i7;
            } else if (!s() ? i8 > 0 : i8 < 0) {
                i11 = i7 + 1;
            } else {
                i11 = i7;
            }
        } else if (Math.abs(i10) <= this.I0 || Math.abs(i8) <= this.G0) {
            i11 = (int) (i7 + f7 + (i7 >= this.f58514r0 ? 1.0f - this.f58501c1 : this.f58501c1));
        } else if (i8 > 0) {
            i11 = i7;
        } else {
            i11 = i7 + 1;
        }
        v(String.format("determineTargetPage() currentPage:%s targetPage:%s", Integer.valueOf(i7), Integer.valueOf(i11)));
        return i11;
    }

    private void m() {
        this.f58520x0 = false;
        this.f58521y0 = false;
        VelocityTracker velocityTracker = this.F0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.F0 = null;
        }
    }

    private int n(int i7, int i8) {
        if (i7 < this.f58512p0) {
            return 0;
        }
        return i7 >= getWidth() - this.f58512p0 ? 1 : -1;
    }

    private int o(int i7, int i8) {
        int i9;
        int i10;
        Rect rect = this.f58513q0;
        int i11 = rect.left;
        int i12 = this.f58507k0;
        int i13 = this.f58505i0;
        int i14 = (i7 - i11) / (i12 + i13);
        int i15 = rect.top;
        int i16 = this.f58508l0;
        int i17 = this.f58506j0;
        int i18 = (i8 - i15) / (i16 + i17);
        if (i7 < i11 || i7 >= i11 + ((i13 + i12) * i14) + i12 || i8 < i15 || i8 >= i15 + ((i17 + i16) * i18) + i16 || i14 < 0 || i14 >= (i9 = this.f58499b) || i18 < 0 || i18 >= this.f58502f0 || (i10 = (this.f58514r0 * this.f58503g0) + (i18 * i9) + i14) < 0 || i10 >= getChildCount()) {
            return -1;
        }
        return i10;
    }

    private Rect p(int i7) {
        int i8 = this.f58503g0;
        int i9 = i7 / i8;
        int i10 = (i7 % i8) % this.f58499b;
        if (s()) {
            i10 = (this.f58499b - 1) - i10;
        }
        int i11 = (i7 % this.f58503g0) / this.f58499b;
        c("getRectByPosition() position:" + i7 + ", page:" + i9 + ", col:" + i10 + ", row:" + i11);
        Rect rect = new Rect();
        if (this.X0 == 0) {
            if (s()) {
                int i12 = (-getWidth()) * i9;
                int i13 = this.f58505i0;
                rect.left = i12 + i13 + (i10 * (this.f58507k0 + i13));
            } else {
                int width = getWidth() * i9;
                int i14 = this.f58505i0;
                rect.left = width + i14 + (i10 * (this.f58507k0 + i14));
            }
            rect.top = this.f58513q0.top + (i11 * (this.f58508l0 + this.f58506j0));
        } else {
            rect.left = this.f58513q0.left + (i10 * (this.f58507k0 + this.f58505i0));
            int height = getHeight() * i9;
            int i15 = this.f58506j0;
            rect.top = height + i15 + (i11 * (this.f58508l0 + i15));
        }
        rect.right = rect.left + this.f58507k0;
        rect.bottom = rect.top + this.f58508l0;
        return rect;
    }

    private int q(int i7, int i8) {
        int iO = o(i7, i8);
        if (iO < 0) {
            return -1;
        }
        Rect rectP = p(iO);
        int i9 = iO / this.f58503g0;
        rectP.inset(rectP.width() / 4, rectP.height() / 4);
        rectP.offset((-getWidth()) * i9, 0);
        if (rectP.contains(i7, i8)) {
            return iO;
        }
        return -1;
    }

    private void r() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        setChildrenDrawingOrderEnabled(true);
        Context context = getContext();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f7 = context.getResources().getDisplayMetrics().density;
        this.f58517u0 = new Scroller(context, f58497d1);
        this.f58522z0 = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.G0 = (int) (400.0f * f7);
        this.H0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.I0 = (int) (25.0f * f7);
        this.J0 = (int) (f7 * 2.0f);
    }

    private boolean s() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    private void setScrollState(int i7) {
        if (this.W0 == i7) {
            return;
        }
        this.W0 = i7;
        e eVar = this.S0;
        if (eVar != null) {
            eVar.onPageScrollStateChanged(i7);
        }
    }

    private void setScrollingCacheEnabled(boolean z6) {
        if (this.f58519w0 != z6) {
            this.f58519w0 = z6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        setScrollState(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float u(float f7) {
        float f8 = f7 - 1.0f;
        return (f8 * f8 * f8 * f8 * f8) + 1.0f;
    }

    private static void v(String str) {
        net.easyconn.custom.home.b.f58460a.a("PalaceGridPager", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(String str) {
        int left = getLeft();
        int top2 = getTop();
        int right = getRight();
        int bottom = getBottom();
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0 || right - left != width || bottom - top2 != height) {
            return;
        }
        c(str + " width:" + width + ", height:" + height + ", left:" + left + ", top:" + top2 + ", right:" + right + ", bottom:" + bottom);
        onLayout(true, left, top2, right, bottom);
    }

    private void x(int i7) {
        c("onItemClick position=" + i7);
        AdapterView.OnItemClickListener onItemClickListener = this.T0;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(null, getChildAt(i7), i7, i7 / this.f58499b);
        }
    }

    private boolean y(int i7) {
        c("onItemLongClick position=" + i7);
        AdapterView.OnItemLongClickListener onItemLongClickListener = this.U0;
        if (onItemLongClickListener != null) {
            return onItemLongClickListener.onItemLongClick(null, getChildAt(i7), i7, i7 / this.f58499b);
        }
        return false;
    }

    public void I(int i7, boolean z6) {
        J(i7, z6, false);
    }

    void J(int i7, boolean z6, boolean z7) {
        K(i7, z6, z7, 0);
    }

    void K(int i7, boolean z6, boolean z7, int i8) {
        if (this.f58504h0 <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z7 && this.f58514r0 == i7) {
            setScrollingCacheEnabled(false);
            return;
        }
        v("setCurrentItemInternal() item:" + i7 + ", mCurItem:" + this.f58514r0 + ", mPageCount:" + this.f58504h0);
        if (i7 < 0) {
            i7 = 0;
        } else {
            int i9 = this.f58504h0;
            if (i7 >= i9) {
                i7 = i9 - 1;
            }
        }
        boolean z8 = this.f58514r0 != i7;
        this.f58514r0 = i7;
        H(i7, z6, i8, z8);
    }

    public void L(int i7, int i8, int i9, int i10) {
        this.f58507k0 = i7;
        this.f58508l0 = i8;
        this.f58509m0 = i9;
        this.f58510n0 = i10;
        if (getChildCount() > 0) {
            postInvalidate();
        }
    }

    void M(int i7, int i8, int i9) {
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i10 = i7 - scrollX;
        int i11 = i8 - scrollY;
        if (i10 == 0 && i11 == 0) {
            j(false);
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int width = getWidth();
        int i12 = width / 2;
        float f7 = width;
        float f8 = i12;
        float fL = f8 + (l(Math.min(1.0f, (Math.abs(i10) * 1.0f) / f7)) * f8);
        int iAbs = Math.abs(i9);
        this.f58517u0.startScroll(scrollX, scrollY, i10, i11, Math.min(iAbs > 0 ? Math.round(Math.abs(fL / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / f7) + 1.0f) * 100.0f), 600));
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        F(view);
        super.addView(view);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i7) {
        if (this.f58514r0 != 0) {
            return true;
        }
        int currX = this.f58517u0.getCurrX();
        c("canScrollHorizontally() offset: " + currX);
        if (i7 < 0) {
            return currX > 0;
        }
        return currX <= 0;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f58517u0.isFinished() || !this.f58517u0.computeScrollOffset()) {
            j(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f58517u0.getCurrX();
        int currY = this.f58517u0.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!B(currX, currY)) {
                this.f58517u0.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f58514r0 == 0) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.Z0 = (int) motionEvent.getX();
                this.f58498a1 = (int) motionEvent.getY();
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (action == 1) {
                getParent().requestDisallowInterceptTouchEvent(false);
            } else if (action == 2) {
                int x6 = (int) motionEvent.getX();
                int y6 = (int) motionEvent.getY();
                if (this.X0 == 0) {
                    getParent().requestDisallowInterceptTouchEvent(this.Z0 - x6 > 0);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(this.f58498a1 - y6 > 0);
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
        int i9 = this.M0;
        if (i9 == -1) {
            return i8;
        }
        if (i8 == i7 - 1) {
            return i9;
        }
        return i8 >= i9 ? i8 + 1 : i8;
    }

    public int getCurrentItem() {
        return this.f58514r0;
    }

    public int getOrientation() {
        return this.X0;
    }

    public int getPageCount() {
        int childCount = getChildCount();
        int i7 = this.f58503g0;
        return ((childCount + i7) - 1) / i7;
    }

    float l(float f7) {
        return (float) Math.sin((float) (((double) (f7 - 0.5f)) * 0.4712389167638204d));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f58518v0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            c("Intercept done!");
            this.f58520x0 = false;
            this.f58521y0 = false;
            this.E0 = -1;
            VelocityTracker velocityTracker = this.F0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.F0 = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.f58520x0 || this.M0 >= 0) {
                c("Intercept returning true!");
                return true;
            }
            if (this.f58521y0) {
                c("Intercept returning false!");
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
            this.f58521y0 = false;
            this.f58517u0.computeScrollOffset();
            if (this.W0 != 2 || (Math.abs(this.f58517u0.getFinalX() - this.f58517u0.getCurrX()) <= this.J0 && Math.abs(this.f58517u0.getFinalY() - this.f58517u0.getCurrY()) <= this.J0)) {
                j(false);
                this.f58520x0 = false;
            } else {
                this.f58517u0.abortAnimation();
                this.f58520x0 = true;
                G(true);
                setScrollState(1);
            }
            c("***Down at " + this.A0 + "," + this.B0 + " mIsBeingDragged=" + this.f58520x0 + " mIsUnableToDrag=" + this.f58521y0);
            this.M0 = -1;
        } else if (action == 2) {
            int i7 = this.E0;
            if (i7 != -1) {
                int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i7);
                float x7 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                float f7 = x7 - this.A0;
                float fAbs = Math.abs(f7);
                float y7 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                float f8 = y7 - this.B0;
                float fAbs2 = Math.abs(y7 - this.D0);
                c("***Moved to " + x7 + "," + y7 + " diff=" + fAbs + "," + fAbs2 + ", mTouchSlop:" + this.f58522z0);
                if (this.X0 == 0) {
                    int i8 = this.f58522z0;
                    if (fAbs > i8 && fAbs * 0.5f > fAbs2) {
                        c("***Starting drag horizontal !");
                        this.f58520x0 = true;
                        G(true);
                        setScrollState(1);
                        this.A0 = f7 > 0.0f ? this.C0 + this.f58522z0 : this.C0 - this.f58522z0;
                        this.B0 = y7;
                        setScrollingCacheEnabled(true);
                    } else if (fAbs2 > i8) {
                        c("***Unable to drag vertical !");
                        this.f58521y0 = true;
                    }
                } else {
                    int i9 = this.f58522z0;
                    if (fAbs2 > i9 && fAbs2 * 0.5f > fAbs) {
                        c("***Starting drag vertical !");
                        this.f58520x0 = true;
                        G(true);
                        setScrollState(1);
                        this.A0 = x7;
                        this.B0 = f8 > 0.0f ? this.D0 + this.f58522z0 : this.D0 - this.f58522z0;
                        setScrollingCacheEnabled(true);
                    } else if (fAbs > i9) {
                        c("***Unable to drag horizontal !");
                        this.f58521y0 = true;
                    }
                }
                if (this.f58520x0 && C(x7, y7)) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
        } else if (action == 6) {
            A(motionEvent);
        }
        if (this.F0 == null) {
            this.F0 = VelocityTracker.obtain();
        }
        this.F0.addMovement(motionEvent);
        return this.f58520x0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int childCount;
        int i11;
        if (z6 && this.f58507k0 > 0 && this.f58508l0 > 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (measuredWidth <= 0 || measuredHeight <= 0 || (childCount = getChildCount()) <= 0) {
                return;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = getPaddingRight();
            int paddingBottom = getPaddingBottom();
            v(String.format("paddingLeft:%s, paddingTop:%s, paddingRight:%s, paddingBottom:%s", Integer.valueOf(paddingLeft), Integer.valueOf(paddingTop), Integer.valueOf(paddingRight), Integer.valueOf(paddingBottom)));
            int i12 = (measuredWidth - paddingLeft) - paddingRight;
            int i13 = (measuredHeight - paddingTop) - paddingBottom;
            Point pointH = h(i12);
            int i14 = pointH.x;
            int i15 = pointH.y;
            Point pointI = i(i13);
            int i16 = pointI.x;
            int i17 = pointI.y;
            this.f58499b = i14;
            this.f58502f0 = i16;
            this.f58505i0 = i15;
            this.f58506j0 = i17;
            int i18 = i16 * i14;
            this.f58503g0 = i18;
            if (i18 <= 0) {
                D("mPageItemCount is " + this.f58503g0 + ", w:" + i12 + ", h:" + i13);
                return;
            }
            this.f58504h0 = ((childCount + i18) - 1) / i18;
            Rect rect = this.f58513q0;
            int i19 = paddingLeft + i15;
            rect.left = i19;
            int i20 = paddingTop + i17;
            rect.top = i20;
            int i21 = paddingRight + i15;
            rect.right = i21;
            int i22 = paddingBottom + i17;
            rect.bottom = i22;
            v(String.format("display:%s\nwidth:%s, height:%s, validWidth:%s, validHeight:%s, padding:%s, mGridWidth:%s, mGridHeight:%s, colCount:%s, rowCount:%s, colSpace:%s, rowSpace:%s, mCurItem:%s mPageCount:%s", getResources().getDisplayMetrics(), Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight), Integer.valueOf((measuredWidth - i19) - i21), Integer.valueOf((measuredHeight - i20) - i22), this.f58513q0, Integer.valueOf(this.f58507k0), Integer.valueOf(this.f58508l0), Integer.valueOf(i14), Integer.valueOf(i16), Integer.valueOf(i15), Integer.valueOf(i17), Integer.valueOf(this.f58514r0), Integer.valueOf(this.f58504h0)));
            if (this.X0 == 0) {
                int i23 = this.f58507k0;
                this.f58511o0 = i23 / 2;
                this.f58512p0 = i23 / 2;
            } else {
                int i24 = this.f58508l0;
                this.f58511o0 = i24 / 2;
                this.f58512p0 = i24 / 2;
            }
            this.Q0.clear();
            for (int i25 = 0; i25 < childCount; i25++) {
                View childAt = getChildAt(i25);
                Rect rectP = p(i25);
                childAt.measure(View.MeasureSpec.makeMeasureSpec(rectP.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(rectP.height(), 1073741824));
                c(String.format(Locale.getDefault(), "child layout position:%3d size:%s", Integer.valueOf(i25), rectP));
                childAt.layout(rectP.left, rectP.top, rectP.right, rectP.bottom);
                this.Q0.add(-1);
            }
            int i26 = this.f58514r0;
            if (i26 > 0 && i26 >= (i11 = this.f58504h0)) {
                i26 = i11 - 1;
                this.f58514r0 = 0;
            }
            J(i26, false, true);
            net.easyconn.custom.home.palace_grid.d dVar = this.Y0;
            if (dVar != null) {
                dVar.a(this.f58504h0, this.f58514r0);
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f58514r0 = savedState.f58523b;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f58523b = this.f58514r0;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        c(String.format("onSizeChanged() w:%s, h:%s, oldw:%s, oldh:%s", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10)));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iK;
        int i7;
        int i8 = 0;
        if (this.f58518v0) {
            return false;
        }
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || this.f58504h0 <= 0) {
            return false;
        }
        if (this.F0 == null) {
            this.F0 = VelocityTracker.obtain();
        }
        this.F0.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f58517u0.abortAnimation();
            float x6 = motionEvent.getX();
            this.C0 = x6;
            this.A0 = x6;
            float y6 = motionEvent.getY();
            this.D0 = y6;
            this.B0 = y6;
            this.E0 = MotionEventCompat.getPointerId(motionEvent, 0);
            c("Down at " + this.A0 + "," + this.B0 + " mIsBeingDragged=" + this.f58520x0 + " mIsUnableToDrag=" + this.f58521y0);
            if (this.f58520x0 || this.W0 != 0) {
                this.K0 = -1;
            } else {
                this.K0 = o((int) this.A0, (int) this.B0);
            }
            if (this.K0 >= 0) {
                this.L0 = System.currentTimeMillis();
            } else {
                this.L0 = Long.MAX_VALUE;
            }
            c("Down at mLastPosition=" + this.K0);
            this.M0 = -1;
        } else if (action == 1) {
            c("Touch up!!!");
            int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.E0);
            float x7 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
            float y7 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
            if (this.M0 >= 0) {
                E();
            } else if (this.f58520x0) {
                VelocityTracker velocityTracker = this.F0;
                velocityTracker.computeCurrentVelocity(1000, this.H0);
                if (this.X0 == 0) {
                    int xVelocity = (int) velocityTracker.getXVelocity(this.E0);
                    int width = getWidth();
                    int scrollX = getScrollX();
                    if (s()) {
                        scrollX = -scrollX;
                        i7 = scrollX / width;
                    } else {
                        i7 = scrollX / width;
                    }
                    int i9 = i7;
                    float f7 = (scrollX - (i7 * width)) / width;
                    int i10 = (int) (x7 - this.C0);
                    if (!s() ? i10 <= 0 || xVelocity >= 0 : i10 >= 0 || xVelocity <= 0) {
                        i8 = xVelocity;
                    }
                    iK = k(i9, f7, i8, i10, 0);
                } else {
                    int yVelocity = (int) velocityTracker.getYVelocity(this.E0);
                    int height = getHeight();
                    int scrollY = getScrollY();
                    int i11 = scrollY / height;
                    float f8 = (scrollY - (i11 * height)) / height;
                    int i12 = (int) (y7 - this.D0);
                    i8 = (i12 <= 0 || yVelocity >= 0) ? yVelocity : 0;
                    iK = k(i11, f8, i8, 0, i12);
                }
                K(iK, true, true, i8);
                this.E0 = -1;
                m();
            } else if (this.K0 >= 0) {
                int iO = o((int) x7, (int) y7);
                c("Touch up!!! currentPosition=" + iO);
                if (iO == this.K0) {
                    x(iO);
                }
            }
        } else if (action == 2) {
            int iFindPointerIndex2 = MotionEventCompat.findPointerIndex(motionEvent, this.E0);
            float x8 = MotionEventCompat.getX(motionEvent, iFindPointerIndex2);
            float y8 = MotionEventCompat.getY(motionEvent, iFindPointerIndex2);
            int i13 = this.M0;
            if (i13 >= 0) {
                View childAt = getChildAt(i13);
                int i14 = (int) x8;
                int scrollX2 = (getScrollX() + i14) - (childAt.getWidth() / 2);
                int i15 = (int) y8;
                int scrollY2 = (getScrollY() + i15) - (childAt.getHeight() / 2);
                childAt.layout(scrollX2, scrollY2, childAt.getWidth() + scrollX2, childAt.getHeight() + scrollY2);
                if (this.W0 == 0) {
                    int iQ = q(i14, i15);
                    if (iQ != -1 && this.N0 != iQ) {
                        g(iQ);
                        this.N0 = iQ;
                        c("Moved to mLastTarget=" + this.N0);
                    }
                    int iN = n(i14, i15);
                    int i16 = this.O0;
                    if (i16 == -1) {
                        if (iN != i16) {
                            this.O0 = iN;
                            this.P0 = System.currentTimeMillis();
                        }
                    } else if (iN != i16) {
                        this.O0 = -1;
                    } else if (System.currentTimeMillis() - this.P0 >= 1200) {
                        performHapticFeedback(0);
                        N(iN);
                        this.O0 = -1;
                    }
                }
            } else if (!this.f58520x0) {
                float fAbs = Math.abs(x8 - this.A0);
                float fAbs2 = Math.abs(y8 - this.B0);
                c("Moved to " + x8 + "," + y8 + " diff=" + fAbs + "," + fAbs2);
                if (this.X0 == 0) {
                    if (fAbs > this.f58522z0 && fAbs > fAbs2) {
                        c("Starting drag horizontal!");
                        this.f58520x0 = true;
                        G(true);
                        float f9 = this.C0;
                        this.A0 = x8 - f9 > 0.0f ? f9 + this.f58522z0 : f9 - this.f58522z0;
                        this.B0 = y8;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                    }
                } else if (fAbs2 > this.f58522z0 && fAbs2 > fAbs) {
                    c("Starting drag vertical!");
                    this.f58520x0 = true;
                    G(true);
                    this.A0 = x8;
                    float f10 = this.D0;
                    this.B0 = y8 - f10 > 0.0f ? f10 + this.f58522z0 : f10 - this.f58522z0;
                    setScrollState(1);
                    setScrollingCacheEnabled(true);
                }
            }
            if (this.f58520x0) {
                if (C(x8, y8)) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            } else if (this.K0 >= 0) {
                int iO2 = o((int) x8, (int) y8);
                c("Moved to currentPosition=" + iO2);
                if (iO2 != this.K0) {
                    this.K0 = -1;
                } else if (System.currentTimeMillis() - this.L0 >= 1000) {
                    if (y(iO2)) {
                        performHapticFeedback(0);
                        this.M0 = this.K0;
                        G(true);
                        this.N0 = -1;
                        f();
                        this.K0 = -1;
                    }
                    this.L0 = Long.MAX_VALUE;
                }
            }
        } else if (action == 3) {
            c("Touch cancel!!!");
            if (this.M0 >= 0) {
                E();
            } else if (this.f58520x0) {
                H(this.f58514r0, true, 0, false);
                this.E0 = -1;
                m();
            }
        } else if (action == 5) {
            int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
            this.A0 = MotionEventCompat.getX(motionEvent, actionIndex);
            this.E0 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
        } else if (action == 6) {
            A(motionEvent);
            this.A0 = MotionEventCompat.getX(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.E0));
        }
        return true;
    }

    public void setAdapter(Adapter adapter) {
        Adapter adapter2 = this.f58515s0;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.f58516t0);
            try {
                int childCount = getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = getChildAt(i7);
                    Object tag = childAt.getTag(R.id.tag_palace_grid);
                    if (tag instanceof j) {
                        ((j) tag).onDestroy();
                    }
                    childAt.setTag(R.id.tag_palace_grid, null);
                }
                removeAllViews();
            } catch (Exception e7) {
                c("removeAllViews error = " + e7.getMessage());
            }
            this.f58514r0 = 0;
            scrollTo(0, 0);
        }
        this.f58515s0 = adapter;
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f58516t0);
            this.f58515s0.notifyDataSetChanged();
        }
    }

    public void setCurrentItem(int i7) {
        J(i7, false, false);
    }

    public void setHorizontalMinPageOffset(@FloatRange(from = 0.01d, to = 0.99d) float f7) {
        if (f7 <= 0.0f || f7 >= 1.0f) {
            return;
        }
        this.f58500b1 = f7;
    }

    public void setNoScroll(boolean z6) {
        this.f58518v0 = z6;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.T0 = onItemClickListener;
    }

    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.U0 = onItemLongClickListener;
    }

    public void setOnLayoutChangedListener(@Nullable net.easyconn.custom.home.palace_grid.d dVar) {
        this.Y0 = dVar;
    }

    public void setOnPageChangeListener(@Nullable e eVar) {
        this.S0 = eVar;
    }

    public void setOnRearrangeListener(c cVar) {
    }

    public void setOrientation(int i7) {
        this.X0 = i7;
    }

    public void setVerticalMinPageOffset(@FloatRange(from = 0.01d, to = 0.99d) float f7) {
        if (f7 <= 0.0f || f7 >= 1.0f) {
            return;
        }
        this.f58501c1 = f7;
    }

    protected void z(int i7, float f7, int i8) {
        e eVar = this.S0;
        if (eVar != null) {
            eVar.onPageScrolled(i7, f7, i8);
        }
        this.R0 = true;
    }

    public PalaceGridPager(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f58499b = 6;
        this.f58502f0 = 2;
        this.f58503g0 = 6 * 2;
        this.f58513q0 = new Rect();
        this.f58516t0 = new d();
        this.E0 = -1;
        this.K0 = -1;
        this.L0 = Long.MAX_VALUE;
        this.M0 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.P0 = Long.MAX_VALUE;
        this.Q0 = new ArrayList();
        this.V0 = new Runnable() { // from class: net.easyconn.custom.home.palace_grid.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f58546b.t();
            }
        };
        this.W0 = 0;
        this.X0 = 0;
        this.f58500b1 = 0.6f;
        this.f58501c1 = 0.6f;
        r();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7) {
        F(view);
        super.addView(view, i7);
    }
}
