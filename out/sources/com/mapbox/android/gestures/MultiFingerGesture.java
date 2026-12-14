package com.mapbox.android.gestures;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
@UiThread
public abstract class MultiFingerGesture<L> extends BaseGesture<L> {
    private static final int DEFAULT_REQUIRED_FINGERS_COUNT = 2;
    private static final float PRESSURE_THRESHOLD = 0.67f;
    private DisplayMetrics displayMetrics;
    private final float edgeSlop;
    private PointF focalPoint;
    private final PermittedActionsGuard permittedActionsGuard;
    final List<Integer> pointerIdList;
    final HashMap<PointerDistancePair, MultiFingerDistancesObject> pointersDistanceMap;
    private float spanThreshold;

    public MultiFingerGesture(Context context, AndroidGesturesManager androidGesturesManager) {
        super(context, androidGesturesManager);
        this.permittedActionsGuard = new PermittedActionsGuard();
        this.pointerIdList = new ArrayList();
        this.pointersDistanceMap = new HashMap<>();
        this.focalPoint = new PointF();
        this.edgeSlop = ViewConfiguration.get(context).getScaledEdgeSlop();
        queryDisplayMetrics();
    }

    private void calculateDistances() {
        this.pointersDistanceMap.clear();
        int i7 = 0;
        while (i7 < this.pointerIdList.size() - 1) {
            int i8 = i7 + 1;
            for (int i9 = i8; i9 < this.pointerIdList.size(); i9++) {
                Integer num = this.pointerIdList.get(i7);
                int iIntValue = num.intValue();
                Integer num2 = this.pointerIdList.get(i9);
                int iIntValue2 = num2.intValue();
                float x6 = getPreviousEvent().getX(getPreviousEvent().findPointerIndex(iIntValue));
                float y6 = getPreviousEvent().getY(getPreviousEvent().findPointerIndex(iIntValue));
                this.pointersDistanceMap.put(new PointerDistancePair(num, num2), new MultiFingerDistancesObject(getPreviousEvent().getX(getPreviousEvent().findPointerIndex(iIntValue2)) - x6, getPreviousEvent().getY(getPreviousEvent().findPointerIndex(iIntValue2)) - y6, getCurrentEvent().getX(getCurrentEvent().findPointerIndex(iIntValue2)) - getCurrentEvent().getX(getCurrentEvent().findPointerIndex(iIntValue)), getCurrentEvent().getY(getCurrentEvent().findPointerIndex(iIntValue2)) - getCurrentEvent().getY(getCurrentEvent().findPointerIndex(iIntValue))));
            }
            i7 = i8;
        }
    }

    private boolean checkSpanBelowThreshold() {
        Iterator<MultiFingerDistancesObject> it = this.pointersDistanceMap.values().iterator();
        while (it.hasNext()) {
            if (it.next().getCurrFingersDiffXY() < this.spanThreshold) {
                return true;
            }
        }
        return false;
    }

    private boolean isMissingPointers(MotionEvent motionEvent) {
        Iterator<Integer> it = this.pointerIdList.iterator();
        while (it.hasNext()) {
            if (motionEvent.findPointerIndex(it.next().intValue()) == -1) {
                return true;
            }
        }
        return false;
    }

    private void queryDisplayMetrics() {
        if (this.windowManager == null) {
            this.displayMetrics = this.context.getResources().getDisplayMetrics();
        } else {
            this.displayMetrics = new DisplayMetrics();
            this.windowManager.getDefaultDisplay().getRealMetrics(this.displayMetrics);
        }
    }

    private void updatePointerList(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 || actionMasked == 5) {
            this.pointerIdList.add(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
        } else if (actionMasked == 1 || actionMasked == 6) {
            this.pointerIdList.remove(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
        }
    }

    private boolean verifyPointers(int i7, int i8) {
        return i7 != i8 && i7 >= 0 && i8 >= 0 && i7 < getPointersCount() && i8 < getPointersCount();
    }

    @Override // com.mapbox.android.gestures.BaseGesture
    protected boolean analyzeEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            queryDisplayMetrics();
        }
        boolean z6 = this.permittedActionsGuard.isMissingActions(actionMasked, motionEvent.getPointerCount(), this.pointerIdList.size()) || (actionMasked == 2 && isMissingPointers(motionEvent));
        if (z6) {
            if (this instanceof ProgressiveGesture) {
                ProgressiveGesture progressiveGesture = (ProgressiveGesture) this;
                if (progressiveGesture.isInProgress()) {
                    progressiveGesture.gestureStopped();
                }
            }
            this.pointerIdList.clear();
            this.pointersDistanceMap.clear();
        }
        if (!z6 || actionMasked == 0) {
            updatePointerList(motionEvent);
        }
        this.focalPoint = Utils.determineFocalPoint(motionEvent);
        if (z6) {
            Log.w("MultiFingerGesture", "Some MotionEvents were not passed to the library or events from different view trees are merged.");
            return false;
        }
        if (actionMasked == 2 && this.pointerIdList.size() >= getRequiredPointersCount() && checkPressure()) {
            calculateDistances();
            if (!isSloppyGesture()) {
                return analyzeMovement();
            }
        }
        return false;
    }

    protected boolean analyzeMovement() {
        return false;
    }

    @Override // com.mapbox.android.gestures.BaseGesture
    protected boolean canExecute(int i7) {
        return super.canExecute(i7) && !isSloppyGesture();
    }

    boolean checkPressure() {
        return getCurrentEvent().getPressure() / getPreviousEvent().getPressure() > PRESSURE_THRESHOLD;
    }

    public float getCurrentSpan(int i7, int i8) {
        if (verifyPointers(i7, i8)) {
            return this.pointersDistanceMap.get(new PointerDistancePair(this.pointerIdList.get(i7), this.pointerIdList.get(i8))).getCurrFingersDiffXY();
        }
        throw new NoSuchElementException("There is no such pair of pointers!");
    }

    public float getCurrentSpanX(int i7, int i8) {
        if (verifyPointers(i7, i8)) {
            return Math.abs(this.pointersDistanceMap.get(new PointerDistancePair(this.pointerIdList.get(i7), this.pointerIdList.get(i8))).getCurrFingersDiffX());
        }
        throw new NoSuchElementException("There is no such pair of pointers!");
    }

    public float getCurrentSpanY(int i7, int i8) {
        if (verifyPointers(i7, i8)) {
            return Math.abs(this.pointersDistanceMap.get(new PointerDistancePair(this.pointerIdList.get(i7), this.pointerIdList.get(i8))).getCurrFingersDiffY());
        }
        throw new NoSuchElementException("There is no such pair of pointers!");
    }

    public PointF getFocalPoint() {
        return this.focalPoint;
    }

    public int getPointersCount() {
        return this.pointerIdList.size();
    }

    public float getPreviousSpan(int i7, int i8) {
        if (verifyPointers(i7, i8)) {
            return this.pointersDistanceMap.get(new PointerDistancePair(this.pointerIdList.get(i7), this.pointerIdList.get(i8))).getPrevFingersDiffXY();
        }
        throw new NoSuchElementException("There is no such pair of pointers!");
    }

    public float getPreviousSpanX(int i7, int i8) {
        if (verifyPointers(i7, i8)) {
            return Math.abs(this.pointersDistanceMap.get(new PointerDistancePair(this.pointerIdList.get(i7), this.pointerIdList.get(i8))).getPrevFingersDiffX());
        }
        throw new NoSuchElementException("There is no such pair of pointers!");
    }

    public float getPreviousSpanY(int i7, int i8) {
        if (verifyPointers(i7, i8)) {
            return Math.abs(this.pointersDistanceMap.get(new PointerDistancePair(this.pointerIdList.get(i7), this.pointerIdList.get(i8))).getPrevFingersDiffY());
        }
        throw new NoSuchElementException("There is no such pair of pointers!");
    }

    protected int getRequiredPointersCount() {
        return 2;
    }

    public float getSpanThreshold() {
        return this.spanThreshold;
    }

    protected boolean isSloppyGesture() {
        DisplayMetrics displayMetrics = this.displayMetrics;
        float f7 = displayMetrics.widthPixels;
        float f8 = this.edgeSlop;
        float f9 = f7 - f8;
        float f10 = displayMetrics.heightPixels - f8;
        Iterator<Integer> it = this.pointerIdList.iterator();
        while (it.hasNext()) {
            int iFindPointerIndex = getCurrentEvent().findPointerIndex(it.next().intValue());
            float rawX = Utils.getRawX(getCurrentEvent(), iFindPointerIndex);
            float rawY = Utils.getRawY(getCurrentEvent(), iFindPointerIndex);
            if (rawX < f8 || rawY < f8 || rawX > f9 || rawY > f10) {
                return true;
            }
        }
        return checkSpanBelowThreshold();
    }

    protected void reset() {
    }

    public void setSpanThreshold(float f7) {
        this.spanThreshold = f7;
    }

    public void setSpanThresholdResource(@DimenRes int i7) {
        setSpanThreshold(this.context.getResources().getDimension(i7));
    }
}
