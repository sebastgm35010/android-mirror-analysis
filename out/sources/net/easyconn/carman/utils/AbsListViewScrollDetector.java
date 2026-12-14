package net.easyconn.carman.utils;

import android.widget.AbsListView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbsListViewScrollDetector implements AbsListView.OnScrollListener {
    public static final String TAG = "AbsListViewScrollDetector";
    private int mLastScrollY;
    private AbsListView mListView;
    private int mPreviousFirstVisibleItem;
    private int mScrollThreshold;
    private int preLast;

    public AbsListViewScrollDetector() {
        this.preLast = -1;
    }

    private int getTopItemScrollY() {
        AbsListView absListView = this.mListView;
        if (absListView == null || absListView.getChildAt(0) == null) {
            return 0;
        }
        return this.mListView.getChildAt(0).getTop();
    }

    private boolean isSameRow(int i7) {
        return i7 == this.mPreviousFirstVisibleItem;
    }

    public abstract void onLastItemVisible();

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i7, int i8, int i9) {
        int i10;
        if (i9 != 0) {
            if (isSameRow(i7)) {
                int topItemScrollY = getTopItemScrollY();
                if (Math.abs(this.mLastScrollY - topItemScrollY) > this.mScrollThreshold) {
                    if (this.mLastScrollY > topItemScrollY) {
                        onScrollUp();
                    } else {
                        onScrollDown();
                    }
                }
                this.mLastScrollY = topItemScrollY;
            } else {
                if (i7 > this.mPreviousFirstVisibleItem) {
                    onScrollUp();
                } else {
                    onScrollDown();
                }
                this.mLastScrollY = getTopItemScrollY();
                this.mPreviousFirstVisibleItem = i7;
            }
            int i11 = i7 + i8;
            if (i11 != i9 || (i10 = this.preLast) == i11 || i10 == i11 - 1) {
                return;
            }
            L.d(TAG, "onLastItemVisible-->preLast=" + this.preLast + ",lastItem=" + i11);
            onLastItemVisible();
            this.preLast = i11;
        }
    }

    public abstract void onScrollDown();

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i7) {
    }

    public abstract void onScrollUp();

    public void resetPreLast() {
        this.preLast = -1;
    }

    public void setListView(@NonNull AbsListView absListView) {
        this.mListView = absListView;
    }

    public void setScrollThreshold(int i7) {
        this.mScrollThreshold = i7;
    }

    public AbsListViewScrollDetector(@NonNull AbsListView absListView) {
        this(0, absListView);
    }

    public AbsListViewScrollDetector(int i7, @NonNull AbsListView absListView) {
        this.preLast = -1;
        this.mScrollThreshold = i7;
        this.mListView = absListView;
    }
}
