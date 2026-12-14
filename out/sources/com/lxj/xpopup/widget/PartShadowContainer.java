package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.interfaces.OnClickOutsideListener;
import com.lxj.xpopup.util.XPopupUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class PartShadowContainer extends FrameLayout {
    private OnClickOutsideListener listener;
    public ArrayList<Rect> notDismissArea;
    public BasePopupView popupView;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f44957x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f44958y;

    public PartShadowContainer(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View childAt = getChildAt(0);
        int[] iArr = new int[2];
        childAt.getLocationInWindow(iArr);
        int i7 = iArr[0];
        if (!XPopupUtils.isInRect(motionEvent.getRawX(), motionEvent.getRawY(), new Rect(i7, iArr[1], childAt.getMeasuredWidth() + i7, iArr[1] + childAt.getMeasuredHeight()))) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f44957x = motionEvent.getX();
                this.f44958y = motionEvent.getY();
            } else if (action == 1 || action == 2 || action == 3) {
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f44957x, 2.0d) + Math.pow(motionEvent.getY() - this.f44958y, 2.0d))) < ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    ArrayList<Rect> arrayList = this.notDismissArea;
                    if (arrayList == null || arrayList.isEmpty()) {
                        OnClickOutsideListener onClickOutsideListener = this.listener;
                        if (onClickOutsideListener != null) {
                            onClickOutsideListener.onClickOutside();
                        }
                    } else {
                        Iterator<Rect> it = this.notDismissArea.iterator();
                        while (it.hasNext()) {
                            if (XPopupUtils.isInRect(motionEvent.getRawX(), motionEvent.getRawY(), it.next())) {
                            }
                        }
                        OnClickOutsideListener onClickOutsideListener2 = this.listener;
                        if (onClickOutsideListener2 != null) {
                            onClickOutsideListener2.onClickOutside();
                        }
                    }
                }
                this.f44957x = 0.0f;
                this.f44958y = 0.0f;
            }
        }
        return true;
    }

    public void setOnClickOutsideListener(OnClickOutsideListener onClickOutsideListener) {
        this.listener = onClickOutsideListener;
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
