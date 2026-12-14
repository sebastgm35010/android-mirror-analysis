package net.easyconn.carman.view;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes8.dex */
public class HomeNestedScrollView extends NestedScrollView {
    private static final int MSG_UP = 0;
    private static final String TAG = "HomeNestedScrollView";
    private a mActionListener;
    private b mScrollHandler;
    private AtomicBoolean up;
    private View vPlaceholderView;
    private Rect vPlaceholderViewRect;

    public interface a {
        void a();

        void b(int i7, int i8, int i9, int i10);
    }

    private static class b extends WeakReferenceHandler {
        b(HomeNestedScrollView homeNestedScrollView) {
            super(homeNestedScrollView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            HomeNestedScrollView homeNestedScrollView = (HomeNestedScrollView) this.mWeakReferenceInstance.get();
            if (homeNestedScrollView == null || message.what != 0 || homeNestedScrollView.mActionListener == null) {
                return;
            }
            homeNestedScrollView.mActionListener.a();
        }
    }

    public HomeNestedScrollView(@NonNull Context context) {
        this(context, null);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e7) {
            L.e(TAG, e7);
            return false;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected void onScrollChanged(int i7, int i8, int i9, int i10) {
        super.onScrollChanged(i7, i8, i9, i10);
        a aVar = this.mActionListener;
        if (aVar != null) {
            aVar.b(i7, i8, i9, i10);
        }
        this.mScrollHandler.removeCallbacksAndMessages(null);
        if (this.up.get()) {
            this.mScrollHandler.sendEmptyMessageDelayed(0, 90L);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            this.mScrollHandler.removeCallbacksAndMessages(null);
            if (motionEvent.getAction() == 0) {
                this.up.set(false);
            } else if (motionEvent.getAction() == 1) {
                this.up.set(true);
                this.mScrollHandler.sendEmptyMessageDelayed(0, 60L);
            }
            return onTouchPlaceholderView(motionEvent) || super.onTouchEvent(motionEvent);
        } catch (Exception e7) {
            L.e(TAG, e7);
            return false;
        }
    }

    public boolean onTouchPlaceholderView(MotionEvent motionEvent) {
        Rect rect;
        View view = this.vPlaceholderView;
        if (view == null || (rect = this.vPlaceholderViewRect) == null) {
            return false;
        }
        view.getGlobalVisibleRect(rect);
        return this.vPlaceholderViewRect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    public void setActionListener(a aVar) {
        this.mActionListener = aVar;
    }

    public void setPlaceholderView(View view) {
        this.vPlaceholderView = view;
    }

    public HomeNestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HomeNestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.up = new AtomicBoolean();
        this.vPlaceholderViewRect = new Rect();
        this.mScrollHandler = new b(this);
    }
}
