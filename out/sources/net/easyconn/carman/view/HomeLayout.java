package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.MainThread;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class HomeLayout extends RelativeLayout implements NestedScrollingParent {
    private static final int STATE_PULL = 0;
    private static final int STATE_REFRESHING = 2;
    private static final int STATE_REFRESH_FINISH = 3;
    private static final int STATE_RELEASE_REFRESH = 1;
    private static final String TAG = "HomeLayout";
    private boolean canPullRefresh;
    private boolean isEditState;
    private boolean isRefreshing;
    private d mActionListener;
    private float mConnectCardHeight;
    private int mCurState;
    private float mDownY;
    private int mHeaderHeight;
    private int mHeight;
    private DecelerateInterpolator mInterpolator;
    private boolean mNeedChangeTitle;
    private boolean mNestedScrollInProgress;
    private NestedScrollingParentHelper mNestedScrollingParentHelper;
    private final int[] mParentOffsetInWindow;
    private final int[] mParentScrollConsumed;
    private float mRadiusSize;
    private float mTitleHeight;
    private float mTopBackgroundHeight;
    private float mTotalUnconsumed;
    private View vBlankBlock;
    private LinearLayout vCardContainer;
    private HomeNestedScrollView vCardScrollView;
    private ViewGroup vPlaceholderContainer;
    private View vTitle;
    private FrameLayout vTitleContainer;
    private View vTopBackground;
    private FrameLayout vTopBackgroundContainer;

    @Retention(RetentionPolicy.SOURCE)
    private @interface State {
    }

    class a implements HomeNestedScrollView.a {
        a() {
        }

        @Override // net.easyconn.carman.view.HomeNestedScrollView.a
        public void a() {
            HomeLayout.this.finishMove();
        }

        @Override // net.easyconn.carman.view.HomeNestedScrollView.a
        public void b(int i7, int i8, int i9, int i10) {
            float f7 = HomeLayout.this.mTopBackgroundHeight - HomeLayout.this.mTitleHeight;
            float f8 = i8;
            boolean z6 = f8 >= f7;
            if (HomeLayout.this.mNeedChangeTitle != z6) {
                HomeLayout.this.mNeedChangeTitle = z6;
                if (HomeLayout.this.vTitle instanceof l5.a) {
                    ((l5.a) HomeLayout.this.vTitle).onChanged(z6);
                }
            }
            float f9 = 1.0f - (f8 / f7);
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            float fMax = f9 < 0.0f ? Math.max(f9, 0.0f) : Math.min(f9, 1.0f);
            if (HomeLayout.this.vTopBackground instanceof l5.b) {
                ((l5.b) HomeLayout.this.vTopBackground).onAlphaChange(fMax);
            }
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewTreeObserver f57887b;

        b(ViewTreeObserver viewTreeObserver) {
            this.f57887b = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f57887b.removeOnGlobalLayoutListener(this);
            if (HomeLayout.this.vCardScrollView.getChildCount() == 1) {
                HomeLayout.this.vCardScrollView.scrollTo(0, HomeLayout.this.vCardScrollView.getChildAt(0).getHeight());
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f57889b;

        c(float f7) {
            this.f57889b = f7;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HomeLayout.this.vCardScrollView.getScrollY() < this.f57889b) {
                HomeLayout.this.vCardScrollView.scrollTo(0, (int) this.f57889b);
            }
        }
    }

    public interface d {
    }

    public HomeLayout(Context context) {
        this(context, null);
    }

    private synchronized void checkBlankCard(boolean z6) {
        int childCount;
        int iA;
        try {
            LinearLayout linearLayout = this.vCardContainer;
            if (linearLayout != null && (childCount = linearLayout.getChildCount()) > 0) {
                int viewHeight = 0;
                for (int i7 = 0; i7 < childCount; i7++) {
                    KeyEvent.Callback childAt = this.vCardContainer.getChildAt(i7);
                    if (childAt instanceof ConnectCard) {
                        this.mConnectCardHeight = ((ConnectCard) childAt).getViewHeight();
                    } else if (childAt instanceof u3.c) {
                        viewHeight = (int) (viewHeight + ((u3.c) childAt).getViewHeight());
                    }
                }
                if (this.vBlankBlock != null && viewHeight > 0 && (iA = net.easyconn.carman.common.l.a()) > 0) {
                    ViewGroup.LayoutParams layoutParams = this.vBlankBlock.getLayoutParams();
                    float f7 = viewHeight;
                    float f8 = iA;
                    float f9 = this.mTitleHeight;
                    if (f7 > f8 - f9) {
                        layoutParams.height = 0;
                    } else {
                        layoutParams.height = (int) ((f8 - f9) - f7);
                    }
                    this.vBlankBlock.setLayoutParams(layoutParams);
                    if (z6 && SpUtil.getBoolean(getContext(), "KEY_MOVE_UP", false)) {
                        moveUp((this.mTopBackgroundHeight - this.mTitleHeight) + this.mConnectCardHeight);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishMove() {
        float f7 = (this.mTopBackgroundHeight - this.mTitleHeight) + this.mConnectCardHeight;
        float f8 = f7 / 2.0f;
        float scrollY = this.vCardScrollView.getScrollY();
        if (scrollY >= f7) {
            SpUtil.put(getContext(), "KEY_MOVE_UP", Boolean.TRUE);
            L.d(TAG, "finishMove() KEY_MOVE_UP true");
        } else if (scrollY >= f8) {
            this.vCardScrollView.smoothScrollTo(0, (int) f7);
            SpUtil.put(getContext(), "KEY_MOVE_UP", Boolean.TRUE);
            L.d(TAG, "finishMove() KEY_MOVE_UP true");
        } else {
            this.vCardScrollView.smoothScrollTo(0, 0);
            SpUtil.put(getContext(), "KEY_MOVE_UP", Boolean.FALSE);
            L.d(TAG, "finishMove() KEY_MOVE_UP false");
        }
    }

    private i2.c getHomeTypeFromSlaver(int i7) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initTopBackground$0(View view, MotionEvent motionEvent) {
        try {
            try {
                this.vTopBackgroundContainer.dispatchTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getX(), motionEvent.getY(), motionEvent.getPressure(), motionEvent.getSize(), motionEvent.getMetaState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags()));
                return true;
            } catch (Throwable th) {
                th = th;
                L.e(TAG, th);
                return true;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void move(float f7) {
    }

    private void moveUp(float f7) {
        this.vCardScrollView.post(new c(f7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @MainThread
    public final void addCard(u3.c cVar) {
        if (this.vTopBackgroundContainer.getChildCount() == 0) {
            throw new RuntimeException("必须先调用initTopBackground()");
        }
        if (this.vTitleContainer.getChildCount() == 0) {
            throw new RuntimeException("必须先调用initTitle()");
        }
        LinearLayout linearLayout = this.vCardContainer;
        if (linearLayout == null || !(cVar instanceof View)) {
            return;
        }
        linearLayout.addView((View) cVar);
        checkBlankCard(false);
    }

    @MainThread
    public final void addCards(List<u3.c> list) {
        if (this.vTopBackgroundContainer.getChildCount() == 0) {
            throw new RuntimeException("必须先调用initTopBackground()");
        }
        if (this.vTitleContainer.getChildCount() == 0) {
            throw new RuntimeException("必须先调用initTitle()");
        }
        if (this.vCardContainer != null) {
            for (int i7 = 0; i7 < list.size(); i7++) {
                Object obj = (u3.c) list.get(i7);
                if (obj instanceof View) {
                    this.vCardContainer.addView((View) obj);
                }
            }
            checkBlankCard(true);
        }
    }

    public void executeC2PAction(int i7) {
    }

    public void executePage(int i7) {
    }

    public u3.c findCard(@NotNull i2.c cVar) {
        LinearLayout linearLayout = this.vCardContainer;
        if (linearLayout == null) {
            return null;
        }
        int childCount = linearLayout.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            KeyEvent.Callback childAt = this.vCardContainer.getChildAt(i7);
            if (childAt instanceof u3.c) {
                u3.c cVar2 = (u3.c) childAt;
                if (cVar2.getIHomeType() == cVar) {
                    return cVar2;
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.mNestedScrollingParentHelper.getNestedScrollAxes();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initTitle(l5.a aVar) {
        if ((aVar instanceof View) && this.vTitleContainer.getChildCount() == 0) {
            this.mTitleHeight = aVar.getViewHeight();
            this.vTitle = (View) aVar;
            L.d(TAG, "vTitle == " + this.vTitle);
            this.vTitleContainer.addView(this.vTitle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initTopBackground(l5.b bVar) {
        View view;
        FrameLayout frameLayout = this.vTopBackgroundContainer;
        if (frameLayout != null && (view = this.vTopBackground) != null) {
            frameLayout.removeView(view);
        }
        if ((bVar instanceof View) && this.vTopBackgroundContainer.getChildCount() == 1) {
            float viewHeight = bVar.getViewHeight();
            View view2 = (View) bVar;
            this.vTopBackground = view2;
            this.vTopBackgroundContainer.addView(view2, 0);
            this.mTopBackgroundHeight = viewHeight - this.mRadiusSize;
            View view3 = new View(getContext());
            view3.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) this.mTopBackgroundHeight));
            view3.setOnTouchListener(new View.OnTouchListener() { // from class: net.easyconn.carman.view.k
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view4, MotionEvent motionEvent) {
                    return this.f58329b.lambda$initTopBackground$0(view4, motionEvent);
                }
            });
            this.vPlaceholderContainer.addView(view3);
            this.vCardScrollView.setPlaceholderView(view3);
        }
    }

    public void moveToBottom() {
        ViewTreeObserver viewTreeObserver = this.vCardScrollView.getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener(new b(viewTreeObserver));
    }

    public boolean onBackPressed() {
        return false;
    }

    public void onDestroy() {
        LinearLayout linearLayout = this.vCardContainer;
        if (linearLayout != null) {
            int childCount = linearLayout.getChildCount();
            if (childCount > 0) {
                for (int i7 = 0; i7 < childCount; i7++) {
                    KeyEvent.Callback childAt = this.vCardContainer.getChildAt(i7);
                    if (childAt instanceof u3.c) {
                        ((u3.c) childAt).onDestroy();
                    }
                }
            }
            this.vCardContainer.removeAllViews();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.canPullRefresh) {
            if (this.mNestedScrollInProgress) {
                return false;
            }
            if (this.isRefreshing) {
                return true;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.mDownY = motionEvent.getY();
            } else if (action == 2 && motionEvent.getY() - this.mDownY > 0.0f && !this.vCardScrollView.canScrollVertically(-1)) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f7, float f8, boolean z6) {
        return super.onNestedFling(view, f7, f8, z6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f7, float f8) {
        return super.onNestedPreFling(view, f7, f8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i7, int i8, int[] iArr) {
        if (i8 > 0) {
            float f7 = this.mTotalUnconsumed;
            if (f7 > 0.0f) {
                float f8 = i8;
                if (f8 > f7) {
                    iArr[1] = i8 - ((int) f7);
                    this.mTotalUnconsumed = 0.0f;
                } else {
                    this.mTotalUnconsumed = f7 - f8;
                    iArr[1] = i8;
                }
                move(this.mTotalUnconsumed);
            }
        }
        int[] iArr2 = this.mParentScrollConsumed;
        if (dispatchNestedPreScroll(i7 - iArr[0], i8 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i7, int i8, int i9, int i10) {
        dispatchNestedScroll(i7, i8, i9, i10, this.mParentOffsetInWindow);
        int i11 = i10 + this.mParentOffsetInWindow[1];
        if (i11 >= 0 || this.vCardScrollView.canScrollVertically(-1)) {
            return;
        }
        float fAbs = this.mTotalUnconsumed + Math.abs(i11);
        this.mTotalUnconsumed = fAbs;
        move(fAbs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i7) {
        this.mNestedScrollingParentHelper.onNestedScrollAccepted(view, view2, i7);
        startNestedScroll(i7 & 2);
        this.mTotalUnconsumed = 0.0f;
        this.mNestedScrollInProgress = true;
    }

    public void onResume() {
        int childCount;
        int childCount2;
        LinearLayout linearLayout = this.vCardContainer;
        if (linearLayout != null && (childCount2 = linearLayout.getChildCount()) > 0) {
            for (int i7 = 0; i7 < childCount2; i7++) {
                KeyEvent.Callback childAt = this.vCardContainer.getChildAt(i7);
                if (childAt instanceof u3.c) {
                    ((u3.c) childAt).onResume();
                }
            }
        }
        FrameLayout frameLayout = this.vTopBackgroundContainer;
        if (frameLayout == null || (childCount = frameLayout.getChildCount()) <= 0) {
            return;
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt2 = this.vTopBackgroundContainer.getChildAt(i8);
            if (childAt2 instanceof HomeTopBackgroundView) {
                ((HomeTopBackgroundView) childAt2).onResume();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i7) {
        return (this.isRefreshing || (i7 & 2) == 0) ? false : true;
    }

    public void onStop() {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        this.mNestedScrollingParentHelper.onStopNestedScroll(view);
        this.mNestedScrollInProgress = false;
        if (this.mTotalUnconsumed > 0.0f) {
            finishMove();
            this.mTotalUnconsumed = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mNestedScrollInProgress) {
            return false;
        }
        if (!this.vCardScrollView.onTouchPlaceholderView(motionEvent) && !this.canPullRefresh) {
            if (this.isRefreshing) {
                return super.onTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            if (action == 1) {
                finishMove();
                return true;
            }
            if (action == 2) {
                float y6 = motionEvent.getY() - this.mDownY;
                if (y6 > 0.0f) {
                    move(y6);
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @MainThread
    public final void removeCard(u3.c cVar) {
        LinearLayout linearLayout = this.vCardContainer;
        if (linearLayout == null || linearLayout.getChildCount() <= 0 || !(cVar instanceof View)) {
            return;
        }
        this.vCardContainer.removeView((View) cVar);
        checkBlankCard(false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z6) {
    }

    public void setActionListener(d dVar) {
    }

    public HomeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HomeLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mRadiusSize = TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics());
        this.mCurState = 3;
        this.mInterpolator = new DecelerateInterpolator(6.0f);
        this.mTotalUnconsumed = 0.0f;
        this.mNestedScrollInProgress = false;
        this.mParentScrollConsumed = new int[2];
        this.mParentOffsetInWindow = new int[2];
        View.inflate(context, R.layout.layout_home_final, this);
        this.vTopBackgroundContainer = (FrameLayout) findViewById(R.id.fl_top_background_container);
        this.vTitleContainer = (FrameLayout) findViewById(R.id.fl_title_container);
        this.vCardScrollView = (HomeNestedScrollView) findViewById(R.id.scroll_view);
        this.vPlaceholderContainer = (ViewGroup) findViewById(R.id.fl_placeholder_container);
        this.vCardContainer = (LinearLayout) findViewById(R.id.ll_card_container);
        this.vCardScrollView.setActionListener(new a());
        this.vBlankBlock = findViewById(R.id.blank_block);
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
    }

    @MainThread
    public final boolean removeCard(i2.c cVar) {
        int childCount;
        LinearLayout linearLayout = this.vCardContainer;
        if (linearLayout != null && (childCount = linearLayout.getChildCount()) > 0) {
            for (int i7 = childCount - 1; i7 >= 0; i7--) {
                View childAt = this.vCardContainer.getChildAt(i7);
                if (childAt instanceof ToCustomCard) {
                    this.vCardContainer.removeView(childAt);
                    checkBlankCard(false);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @MainThread
    public final void addCard(u3.c cVar, int i7) {
        if (this.vTopBackgroundContainer.getChildCount() != 0) {
            if (this.vTitleContainer.getChildCount() != 0) {
                LinearLayout linearLayout = this.vCardContainer;
                if (linearLayout == null || !(cVar instanceof View) || i7 < 0) {
                    return;
                }
                linearLayout.addView((View) cVar, i7);
                checkBlankCard(false);
                return;
            }
            throw new RuntimeException("必须先调用initTitle()");
        }
        throw new RuntimeException("必须先调用initTopBackground()");
    }
}
