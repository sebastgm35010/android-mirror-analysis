package net.easyconn.carman.common.dialog;

import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import java.util.Stack;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes7.dex */
public class VirtualDialogLayer extends FrameLayout {
    private static final int MSG_DISMISS = 1;
    private static final int MSG_DISMISS_ALL = 2;
    private static final int MSG_SHOW = 0;
    private static final String TAG = "VirtualDialogLayer";

    @NonNull
    private Rect mDialogRect;
    private Stack<VirtualBaseDialog> mDialogStack;
    private Message mDismissAllMessage;
    private b mEventListener;
    private Handler mMainHandler;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f54898b;

        a(View view) {
            this.f54898b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f54898b.setScaleX(fFloatValue);
            this.f54898b.setScaleY(fFloatValue);
        }
    }

    public interface b {
    }

    static class c extends WeakReferenceHandler {
        public c(VirtualDialogLayer virtualDialogLayer) {
            super(virtualDialogLayer);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            VirtualDialogLayer virtualDialogLayer = (VirtualDialogLayer) this.mWeakReferenceInstance.get();
            if (virtualDialogLayer != null) {
                int i7 = message.what;
                if (i7 == 0) {
                    virtualDialogLayer.showOnMainUI((VirtualBaseDialog) message.obj);
                } else if (i7 == 1) {
                    virtualDialogLayer.dismissOnMainUI((VirtualBaseDialog) message.obj, message.arg1);
                } else {
                    if (i7 != 2) {
                        return;
                    }
                    virtualDialogLayer.dismissAllOnMainUI();
                }
            }
        }
    }

    public VirtualDialogLayer(@NonNull Context context) {
        this(context, null);
    }

    private void clearStack() {
        this.mDialogStack.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissAllOnMainUI() {
        if (isShowing()) {
            setClickable(false);
            setFocusable(false);
            L.e(TAG, "dismissAll()->>> ");
            removeAllViews();
            for (VirtualBaseDialog virtualBaseDialog : this.mDialogStack) {
                virtualBaseDialog.onDismiss();
                L.d(TAG, virtualBaseDialog.toString() + " dismiss()->>>");
            }
            clearStack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissOnMainUI(@NonNull VirtualBaseDialog virtualBaseDialog, int i7) {
        try {
            removeView(virtualBaseDialog);
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
        virtualBaseDialog.onDismiss(i7);
        L.e(TAG, "dismiss()->>> " + virtualBaseDialog.toString());
        VirtualBaseDialog stackTop = getStackTop();
        if (stackTop == null) {
            setClickable(false);
            setFocusable(false);
            L.e(TAG, "reset()->>>");
        } else {
            setClickable(true);
            setFocusable(true);
            L.e(TAG, "resume()->>> " + stackTop.toString());
        }
    }

    private VirtualBaseDialog getStackTop() {
        if (this.mDialogStack.size() > 0) {
            return this.mDialogStack.peek();
        }
        return null;
    }

    private synchronized boolean isShowing() {
        return this.mDialogStack.size() > 0;
    }

    private VirtualBaseDialog pushStackTop(VirtualBaseDialog virtualBaseDialog) {
        return this.mDialogStack.push(virtualBaseDialog);
    }

    private VirtualBaseDialog removeStackTop() {
        if (this.mDialogStack.size() > 0) {
            return this.mDialogStack.pop();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOnMainUI(@NonNull VirtualBaseDialog virtualBaseDialog) {
        setClickable(true);
        setFocusable(true);
        ViewParent parent = virtualBaseDialog.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            L.e(TAG, "repeat show need dismiss and remove stack ->>> top: " + virtualBaseDialog);
            ((ViewGroup) parent).removeView(virtualBaseDialog);
            removeStackTop();
        }
        addView(virtualBaseDialog, new FrameLayout.LayoutParams(-1, -1));
        virtualBaseDialog.onShow();
        L.e(TAG, "real show()->>> " + virtualBaseDialog.toString());
        startAnimator(virtualBaseDialog.contentView());
    }

    private void startAnimator(View view) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new FloatEvaluator(), Float.valueOf(0.8f), Float.valueOf(1.0f));
        valueAnimatorOfObject.setDuration(150L);
        valueAnimatorOfObject.addUpdateListener(new a(view));
        valueAnimatorOfObject.start();
    }

    public synchronized int dismiss(VirtualBaseDialog virtualBaseDialog, int i7) {
        int iIndexOf;
        iIndexOf = this.mDialogStack.indexOf(virtualBaseDialog);
        if (iIndexOf != -1) {
            this.mDialogStack.remove(iIndexOf);
            this.mMainHandler.obtainMessage(1, i7, -1, virtualBaseDialog).sendToTarget();
        }
        return iIndexOf;
    }

    public void dismissAll() {
        Message.obtain(this.mDismissAllMessage).sendToTarget();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !isShowing()) {
            return false;
        }
        VirtualBaseDialog stackTop = getStackTop();
        if (stackTop == null || !stackTop.canceledOnTouchOutside()) {
            return true;
        }
        stackTop.contentView().getHitRect(this.mDialogRect);
        if (this.mDialogRect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return true;
        }
        dismiss(stackTop, 3);
        return true;
    }

    public void setEventListener(b bVar) {
    }

    public synchronized void show(@NonNull VirtualBaseDialog virtualBaseDialog) {
        if (this.mDialogStack.contains(virtualBaseDialog)) {
            L.e(TAG, "return repeat show()->>> top: " + virtualBaseDialog);
            return;
        }
        pushStackTop(virtualBaseDialog);
        Message messageObtainMessage = this.mMainHandler.obtainMessage();
        messageObtainMessage.what = 0;
        messageObtainMessage.obj = virtualBaseDialog;
        this.mMainHandler.sendMessage(messageObtainMessage);
    }

    public VirtualDialogLayer(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public synchronized boolean isShowing(VirtualBaseDialog virtualBaseDialog) {
        return this.mDialogStack.size() > 0 && this.mDialogStack.indexOf(virtualBaseDialog) >= 0;
    }

    public VirtualDialogLayer(@NonNull Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mDialogRect = new Rect();
        setClickable(false);
        setFocusable(false);
        this.mDialogStack = new Stack<>();
        c cVar = new c(this);
        this.mMainHandler = cVar;
        this.mDismissAllMessage = cVar.obtainMessage(2);
    }
}
