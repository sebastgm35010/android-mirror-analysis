package net.easyconn.carman.common.base.mirror;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Stack;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes7.dex */
public class DialogContainer extends FrameLayout {
    private static final int MSG_DISMISS = 1;
    private static final int MSG_DISMISS_ALL = 2;
    private static final int MSG_SHOW = 0;
    private static final String TAG = "DialogContainer";
    private final Stack<MirrorDialog> mDialogStack;
    private a mEventListener;
    private final b mMainHandler;

    public interface a {
        void a(int i7);

        void b(MirrorDialog mirrorDialog);

        void c(MirrorDialog mirrorDialog);
    }

    private static class b extends WeakReferenceHandler {
        b(DialogContainer dialogContainer) {
            super(dialogContainer);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            DialogContainer dialogContainer = (DialogContainer) this.mWeakReferenceInstance.get();
            if (dialogContainer != null) {
                int i7 = message.what;
                if (i7 == 0) {
                    dialogContainer.showOnMainUI((MirrorDialog) message.obj);
                } else if (i7 == 1) {
                    dialogContainer.dismissOnMainUI((MirrorDialog) message.obj, message.arg1);
                } else {
                    if (i7 != 2) {
                        return;
                    }
                    dialogContainer.dismissAllOnMainUI(message.arg1);
                }
            }
        }
    }

    public DialogContainer(@NonNull Context context) {
        this(context, null);
    }

    private void clearStack() {
        synchronized (this.mDialogStack) {
            this.mDialogStack.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissAllOnMainUI(int i7) {
        if (isShowing()) {
            setClickable(false);
            setFocusable(false);
            L.e(TAG, "dismissAll()->>> ");
            removeAllViews();
            synchronized (this.mDialogStack) {
                try {
                    for (MirrorDialog mirrorDialog : this.mDialogStack) {
                        mirrorDialog.onDismiss(i7);
                        L.d(TAG, mirrorDialog.toString() + " dismiss()->>>");
                    }
                    clearStack();
                } catch (Throwable th) {
                    throw th;
                }
            }
            a aVar = this.mEventListener;
            if (aVar != null) {
                aVar.a(1);
            }
        }
    }

    private MirrorDialog getStackTop() {
        if (this.mDialogStack.size() > 0) {
            return this.mDialogStack.peek();
        }
        return null;
    }

    private synchronized boolean isShowing() {
        return this.mDialogStack.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissOnMainUI$0(MirrorDialog mirrorDialog, int i7) {
        endViewTransition(mirrorDialog);
        mirrorDialog.onDismiss(i7);
        L.e(TAG, "real dismiss()->>> " + mirrorDialog.toString());
        a aVar = this.mEventListener;
        if (aVar != null) {
            aVar.a(i7);
        }
        MirrorDialog stackTop = getStackTop();
        if (stackTop == null) {
            setClickable(false);
            setFocusable(false);
            L.e(TAG, "reset()->>>");
            return;
        }
        setClickable(true);
        setFocusable(true);
        L.e(TAG, "resume()->>> " + stackTop.toString());
        a aVar2 = this.mEventListener;
        if (aVar2 != null) {
            aVar2.c(stackTop);
        }
    }

    private MirrorDialog pushStackTop(MirrorDialog mirrorDialog) {
        MirrorDialog mirrorDialogPush;
        synchronized (this.mDialogStack) {
            mirrorDialogPush = this.mDialogStack.push(mirrorDialog);
        }
        return mirrorDialogPush;
    }

    private MirrorDialog removeStack(int i7) {
        synchronized (this.mDialogStack) {
            try {
                if (this.mDialogStack.size() <= 0) {
                    return null;
                }
                return this.mDialogStack.remove(i7);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void dismiss(MirrorDialog mirrorDialog, int i7) {
        Message messageObtainMessage = this.mMainHandler.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = mirrorDialog;
        messageObtainMessage.arg1 = i7;
        this.mMainHandler.sendMessage(messageObtainMessage);
    }

    public void dismissAll() {
        Message messageObtainMessage = this.mMainHandler.obtainMessage();
        messageObtainMessage.what = 2;
        messageObtainMessage.arg1 = 1;
        this.mMainHandler.sendMessage(messageObtainMessage);
    }

    public void dismissOnMainUI(@NonNull final MirrorDialog mirrorDialog, final int i7) {
        int iIndexOf;
        try {
            try {
                iIndexOf = this.mDialogStack.indexOf(mirrorDialog);
            } catch (Exception e7) {
                L.e(TAG, e7);
                L.e(TAG, "dismiss() dialog: " + mirrorDialog + " mDialogStack.size: " + this.mDialogStack.size());
                iIndexOf = -1;
            }
            L.d(TAG, "dismiss() " + mirrorDialog + " index: " + iIndexOf);
            if (iIndexOf != -1) {
                removeStack(iIndexOf);
                startViewTransition(mirrorDialog);
                mirrorDialog.runDismissAnimator(new Runnable() { // from class: net.easyconn.carman.common.base.mirror.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54481b.lambda$dismissOnMainUI$0(mirrorDialog, i7);
                    }
                });
                removeView(mirrorDialog);
            }
        } catch (Exception e8) {
            L.e(TAG, e8);
        }
    }

    public int getMax() {
        return Math.max(getWidth(), getHeight());
    }

    public int getMin() {
        return Math.min(getWidth(), getHeight());
    }

    public synchronized boolean isContains(MirrorDialog mirrorDialog) {
        if (TextUtils.isEmpty(mirrorDialog.getLabel())) {
            return false;
        }
        Iterator<MirrorDialog> it = this.mDialogStack.iterator();
        while (it.hasNext()) {
            if (mirrorDialog.getLabel().equals(it.next().getLabel())) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i7, KeyEvent keyEvent) {
        L.d(TAG, "onKeyDown  keyCode == " + i7);
        if (i7 != 4) {
            return super.onKeyDown(i7, keyEvent);
        }
        return true;
    }

    public void setEventListener(a aVar) {
        this.mEventListener = aVar;
    }

    public synchronized void show(@NonNull MirrorDialog mirrorDialog) {
        Message messageObtainMessage = this.mMainHandler.obtainMessage();
        messageObtainMessage.what = 0;
        messageObtainMessage.obj = mirrorDialog;
        this.mMainHandler.sendMessage(messageObtainMessage);
    }

    public void showOnMainUI(@NonNull MirrorDialog mirrorDialog) {
        L.d(TAG, "show() " + mirrorDialog);
        if (isContains(mirrorDialog) || this.mDialogStack.contains(mirrorDialog)) {
            L.d(TAG, "return repeat show()->>> top: " + mirrorDialog);
            return;
        }
        ViewParent parent = mirrorDialog.getParent();
        if (parent instanceof ViewGroup) {
            L.e(TAG, "repeat show need dismiss and remove stack ->>> top: " + mirrorDialog);
            ((ViewGroup) parent).removeView(mirrorDialog);
        }
        pushStackTop(mirrorDialog);
        setClickable(true);
        setFocusable(true);
        addView(mirrorDialog, new FrameLayout.LayoutParams(-1, -1));
        mirrorDialog.runShowAnimator();
        mirrorDialog.onShow();
        L.e(TAG, "real show()->>> " + mirrorDialog.toString());
        a aVar = this.mEventListener;
        if (aVar != null) {
            aVar.b(mirrorDialog);
        }
    }

    public DialogContainer(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public synchronized boolean isShowing(MirrorDialog mirrorDialog) {
        return this.mDialogStack.size() > 0 && this.mDialogStack.contains(mirrorDialog);
    }

    public DialogContainer(@NonNull Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        L.d(TAG, "init context:" + context);
        setClickable(false);
        setFocusable(false);
        this.mDialogStack = new Stack<>();
        this.mMainHandler = new b(this);
    }
}
