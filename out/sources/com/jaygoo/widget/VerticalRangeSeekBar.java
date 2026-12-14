package com.jaygoo.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class VerticalRangeSeekBar extends RangeSeekBar {
    public static final int DIRECTION_LEFT = 1;
    public static final int DIRECTION_RIGHT = 2;
    public static final int TEXT_DIRECTION_HORIZONTAL = 2;
    public static final int TEXT_DIRECTION_VERTICAL = 1;
    private int maxTickMarkWidth;
    private int orientation;
    private int tickMarkDirection;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DirectionDef {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TextDirectionDef {
    }

    public VerticalRangeSeekBar(Context context) {
        this(context, null);
    }

    private void initAttrs(AttributeSet attributeSet) {
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.VerticalRangeSeekBar);
            this.orientation = typedArrayObtainStyledAttributes.getInt(R.styleable.VerticalRangeSeekBar_rsb_orientation, 1);
            this.tickMarkDirection = typedArrayObtainStyledAttributes.getInt(R.styleable.VerticalRangeSeekBar_rsb_tick_mark_orientation, 1);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    protected float getEventX(MotionEvent motionEvent) {
        return this.orientation == 1 ? getHeight() - motionEvent.getY() : motionEvent.getY();
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    protected float getEventY(MotionEvent motionEvent) {
        return this.orientation == 1 ? motionEvent.getX() : (-motionEvent.getX()) + getWidth();
    }

    public int getOrientation() {
        return this.orientation;
    }

    public int getTickMarkDirection() {
        return this.tickMarkDirection;
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    protected int getTickMarkRawHeight() {
        int tickMarkTextMargin;
        int i7;
        if (this.maxTickMarkWidth > 0) {
            tickMarkTextMargin = getTickMarkTextMargin();
            i7 = this.maxTickMarkWidth;
        } else {
            if (getTickMarkTextArray() == null || getTickMarkTextArray().length <= 0) {
                return 0;
            }
            int length = getTickMarkTextArray().length;
            this.maxTickMarkWidth = Utils.measureText(String.valueOf(getTickMarkTextArray()[0]), getTickMarkTextSize()).width();
            for (int i8 = 1; i8 < length; i8++) {
                int iWidth = Utils.measureText(String.valueOf(getTickMarkTextArray()[i8]), getTickMarkTextSize()).width();
                if (this.maxTickMarkWidth < iWidth) {
                    this.maxTickMarkWidth = iWidth;
                }
            }
            tickMarkTextMargin = getTickMarkTextMargin();
            i7 = this.maxTickMarkWidth;
        }
        return tickMarkTextMargin + i7;
    }

    protected void initSeekBar(AttributeSet attributeSet) {
        this.leftSB = new VerticalSeekBar(this, attributeSet, true);
        VerticalSeekBar verticalSeekBar = new VerticalSeekBar(this, attributeSet, false);
        this.rightSB = verticalSeekBar;
        verticalSeekBar.setVisible(getSeekBarMode() != 1);
    }

    @Override // com.jaygoo.widget.RangeSeekBar, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.orientation == 1) {
            canvas.rotate(-90.0f);
            canvas.translate(-getHeight(), 0.0f);
        } else {
            canvas.rotate(90.0f);
            canvas.translate(0.0f, -getWidth());
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x010c  */
    @Override // com.jaygoo.widget.RangeSeekBar
    protected void onDrawTickMark(Canvas canvas, Paint paint) {
        float progressLeft;
        int i7;
        int progressLeft2;
        if (getTickMarkTextArray() != null) {
            int length = getTickMarkTextArray().length;
            int progressWidth = getProgressWidth() / (length - 1);
            for (int i8 = 0; i8 < length; i8++) {
                String string = getTickMarkTextArray()[i8].toString();
                if (!TextUtils.isEmpty(string)) {
                    paint.getTextBounds(string, 0, string.length(), this.tickMarkTextRect);
                    paint.setColor(getTickMarkTextColor());
                    if (getTickMarkMode() == 1) {
                        if (getTickMarkGravity() == 2) {
                            progressLeft2 = (getProgressLeft() + (i8 * progressWidth)) - this.tickMarkTextRect.width();
                        } else if (getTickMarkGravity() == 1) {
                            progressLeft = (getProgressLeft() + (i8 * progressWidth)) - (this.tickMarkTextRect.width() / 2.0f);
                        } else {
                            progressLeft2 = getProgressLeft() + (i8 * progressWidth);
                        }
                        progressLeft = progressLeft2;
                    } else {
                        float f7 = Utils.parseFloat(string);
                        SeekBarState[] rangeSeekBarState = getRangeSeekBarState();
                        if (Utils.compareFloat(f7, rangeSeekBarState[0].value) != -1 && Utils.compareFloat(f7, rangeSeekBarState[1].value) != 1 && getSeekBarMode() == 2) {
                            paint.setColor(getTickMarkInRangeTextColor());
                        }
                        progressLeft = (getProgressLeft() + ((getProgressWidth() * (f7 - getMinProgress())) / (getMaxProgress() - getMinProgress()))) - (this.tickMarkTextRect.width() / 2.0f);
                    }
                    float progressTop = getTickMarkLayoutGravity() == 0 ? getProgressTop() - getTickMarkTextMargin() : getProgressBottom() + getTickMarkTextMargin() + this.tickMarkTextRect.height();
                    float fWidth = (this.tickMarkTextRect.width() / 2.0f) + progressLeft;
                    float fHeight = progressTop - (this.tickMarkTextRect.height() / 2.0f);
                    if (this.tickMarkDirection != 1) {
                        i7 = 0;
                    } else {
                        int i9 = this.orientation;
                        if (i9 == 1) {
                            i7 = 90;
                        } else if (i9 == 2) {
                            i7 = -90;
                        } else {
                            i7 = 0;
                        }
                    }
                    if (i7 != 0) {
                        canvas.rotate(i7, fWidth, fHeight);
                    }
                    canvas.drawText(string, progressLeft, progressTop, paint);
                    if (i7 != 0) {
                        canvas.rotate(-i7, fWidth, fHeight);
                    }
                }
            }
        }
    }

    @Override // com.jaygoo.widget.RangeSeekBar, android.view.View
    protected void onMeasure(int i7, int i8) {
        int iMakeMeasureSpec;
        int size = View.MeasureSpec.getSize(i7);
        int mode = View.MeasureSpec.getMode(i7);
        if (mode == 1073741824) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        } else if (mode == Integer.MIN_VALUE && (getParent() instanceof ViewGroup) && size == -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((ViewGroup) getParent()).getMeasuredHeight(), Integer.MIN_VALUE);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getGravity() == 2 ? (getProgressTop() * 2) + getProgressHeight() : (int) getRawHeight(), 1073741824);
        }
        super.onMeasure(iMakeMeasureSpec, i8);
    }

    @Override // com.jaygoo.widget.RangeSeekBar, android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i8, i7, i10, i9);
    }

    public void setOrientation(int i7) {
        this.orientation = i7;
    }

    public void setTickMarkDirection(int i7) {
        this.tickMarkDirection = i7;
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    public void setTickMarkTextArray(CharSequence[] charSequenceArr) {
        super.setTickMarkTextArray(charSequenceArr);
        this.maxTickMarkWidth = 0;
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    public void setTickMarkTextSize(int i7) {
        super.setTickMarkTextSize(i7);
        this.maxTickMarkWidth = 0;
    }

    public VerticalRangeSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.orientation = 1;
        this.tickMarkDirection = 1;
        initAttrs(attributeSet);
        initSeekBar(attributeSet);
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    public VerticalSeekBar getLeftSeekBar() {
        return (VerticalSeekBar) this.leftSB;
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    public VerticalSeekBar getRightSeekBar() {
        return (VerticalSeekBar) this.rightSB;
    }
}
