package androidx.viewpager2.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes.dex */
final class MyFakeDrag {
    private int mActualDraggedDistance;
    private long mFakeDragBeginTime;
    private int mMaximumVelocity;
    private final RecyclerView mRecyclerView;
    private float mRequestedDragDistance;
    private final MyScrollEventAdapter mScrollEventAdapter;
    private VelocityTracker mVelocityTracker;
    private final MyViewPager2 mViewPager;

    MyFakeDrag(MyViewPager2 myViewPager2, MyScrollEventAdapter myScrollEventAdapter, RecyclerView recyclerView) {
        this.mViewPager = myViewPager2;
        this.mScrollEventAdapter = myScrollEventAdapter;
        this.mRecyclerView = recyclerView;
    }

    private void addFakeMotionEvent(long j7, int i7, float f7, float f8) {
        MotionEvent motionEventObtain = MotionEvent.obtain(this.mFakeDragBeginTime, j7, i7, f7, f8, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    private void beginFakeVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        } else {
            this.mVelocityTracker = VelocityTracker.obtain();
            this.mMaximumVelocity = ViewConfiguration.get(this.mViewPager.getContext()).getScaledMaximumFlingVelocity();
        }
    }

    @UiThread
    boolean beginFakeDrag() {
        if (this.mScrollEventAdapter.isDragging()) {
            return false;
        }
        this.mActualDraggedDistance = 0;
        this.mRequestedDragDistance = 0;
        this.mFakeDragBeginTime = SystemClock.uptimeMillis();
        beginFakeVelocityTracker();
        this.mScrollEventAdapter.notifyBeginFakeDrag();
        if (!this.mScrollEventAdapter.isIdle()) {
            this.mRecyclerView.stopScroll();
        }
        addFakeMotionEvent(this.mFakeDragBeginTime, 0, 0.0f, 0.0f);
        return true;
    }

    @UiThread
    boolean endFakeDrag() {
        if (!this.mScrollEventAdapter.isFakeDragging()) {
            return false;
        }
        this.mScrollEventAdapter.notifyEndFakeDrag();
        VelocityTracker velocityTracker = this.mVelocityTracker;
        velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
        if (this.mRecyclerView.fling((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            return true;
        }
        this.mViewPager.snapToPage();
        return true;
    }

    @UiThread
    boolean fakeDragBy(float f7) {
        L.d("MyFakeDrag", "fakeDragBy: " + f7);
        if (!this.mScrollEventAdapter.isFakeDragging()) {
            return false;
        }
        float f8 = this.mRequestedDragDistance - f7;
        this.mRequestedDragDistance = f8;
        int iRound = Math.round(f8 - this.mActualDraggedDistance);
        this.mActualDraggedDistance += iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z6 = this.mViewPager.getOrientation() == 0;
        int i7 = z6 ? iRound : 0;
        int i8 = z6 ? 0 : iRound;
        float f9 = z6 ? this.mRequestedDragDistance : 0.0f;
        float f10 = z6 ? 0.0f : this.mRequestedDragDistance;
        this.mRecyclerView.scrollBy(i7, i8);
        addFakeMotionEvent(jUptimeMillis, 2, f9, f10);
        return true;
    }

    boolean isFakeDragging() {
        return this.mScrollEventAdapter.isFakeDragging();
    }
}
