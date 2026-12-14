package com.jaygoo.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RangeSeekBar extends View {
    private static final int MIN_INTERCEPT_DISTANCE = 100;
    public static final int SEEKBAR_MODE_RANGE = 2;
    public static final int SEEKBAR_MODE_SINGLE = 1;
    public static final int TICK_MARK_GRAVITY_CENTER = 1;
    public static final int TICK_MARK_GRAVITY_LEFT = 0;
    public static final int TICK_MARK_GRAVITY_RIGHT = 2;
    public static final int TRICK_MARK_MODE_NUMBER = 0;
    public static final int TRICK_MARK_MODE_OTHER = 1;
    private OnRangeChangedListener callback;
    SeekBar currTouchSB;
    private boolean enableThumbOverlap;
    private int gravity;
    private boolean isEnable;
    boolean isScaleThumb;
    SeekBar leftSB;
    private float maxProgress;
    private float minInterval;
    private float minProgress;
    Paint paint;
    Bitmap progressBitmap;
    private int progressBottom;
    private int progressColor;
    Bitmap progressDefaultBitmap;
    private int progressDefaultColor;
    private int progressDefaultDrawableId;
    RectF progressDefaultDstRect;
    private int progressDrawableId;
    RectF progressDstRect;
    private int progressHeight;
    private int progressLeft;
    private int progressPaddingRight;
    private float progressRadius;
    private int progressRight;
    Rect progressSrcRect;
    private int progressTop;
    private int progressWidth;
    float reservePercent;
    SeekBar rightSB;
    private int seekBarMode;
    RectF stepDivRect;
    private int steps;
    private boolean stepsAutoBonding;
    List<Bitmap> stepsBitmaps;
    private int stepsColor;
    private int stepsDrawableId;
    private float stepsHeight;
    private float stepsRadius;
    private float stepsWidth;
    private int tickMarkGravity;
    private int tickMarkInRangeTextColor;
    private int tickMarkLayoutGravity;
    private int tickMarkMode;
    private CharSequence[] tickMarkTextArray;
    private int tickMarkTextColor;
    private int tickMarkTextMargin;
    Rect tickMarkTextRect;
    private int tickMarkTextSize;
    float touchDownX;
    float touchDownY;

    public static class Gravity {
        public static final int BOTTOM = 1;
        public static final int CENTER = 2;
        public static final int TOP = 0;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GravityDef {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SeekBarModeDef {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TickMarkGravityDef {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TickMarkLayoutGravityDef {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TickMarkModeDef {
    }

    public RangeSeekBar(Context context) {
        this(context, null);
    }

    private void changeThumbActivateState(boolean z6) {
        SeekBar seekBar;
        if (!z6 || (seekBar = this.currTouchSB) == null) {
            this.leftSB.setActivate(false);
            if (this.seekBarMode == 2) {
                this.rightSB.setActivate(false);
                return;
            }
            return;
        }
        SeekBar seekBar2 = this.leftSB;
        boolean z7 = seekBar == seekBar2;
        seekBar2.setActivate(z7);
        if (this.seekBarMode == 2) {
            this.rightSB.setActivate(!z7);
        }
    }

    private void initAttrs(AttributeSet attributeSet) {
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.RangeSeekBar);
            this.seekBarMode = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeSeekBar_rsb_mode, 2);
            this.minProgress = typedArrayObtainStyledAttributes.getFloat(R.styleable.RangeSeekBar_rsb_min, 0.0f);
            this.maxProgress = typedArrayObtainStyledAttributes.getFloat(R.styleable.RangeSeekBar_rsb_max, 100.0f);
            this.minInterval = typedArrayObtainStyledAttributes.getFloat(R.styleable.RangeSeekBar_rsb_min_interval, 0.0f);
            this.gravity = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeSeekBar_rsb_gravity, 0);
            this.progressColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeSeekBar_rsb_progress_color, -11806366);
            this.progressRadius = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_progress_radius, -1.0f);
            this.progressDefaultColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeSeekBar_rsb_progress_default_color, -2631721);
            this.progressDrawableId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RangeSeekBar_rsb_progress_drawable, 0);
            this.progressDefaultDrawableId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RangeSeekBar_rsb_progress_drawable_default, 0);
            this.progressHeight = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_progress_height, Utils.dp2px(getContext(), 2.0f));
            this.tickMarkMode = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeSeekBar_rsb_tick_mark_mode, 0);
            this.tickMarkGravity = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeSeekBar_rsb_tick_mark_gravity, 1);
            this.tickMarkLayoutGravity = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeSeekBar_rsb_tick_mark_layout_gravity, 0);
            this.tickMarkTextArray = typedArrayObtainStyledAttributes.getTextArray(R.styleable.RangeSeekBar_rsb_tick_mark_text_array);
            this.tickMarkTextMargin = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_tick_mark_text_margin, Utils.dp2px(getContext(), 7.0f));
            this.tickMarkTextSize = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_tick_mark_text_size, Utils.dp2px(getContext(), 12.0f));
            this.tickMarkTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeSeekBar_rsb_tick_mark_text_color, this.progressDefaultColor);
            this.tickMarkInRangeTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeSeekBar_rsb_tick_mark_text_color, this.progressColor);
            this.steps = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeSeekBar_rsb_steps, 0);
            this.stepsColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeSeekBar_rsb_step_color, -6447715);
            this.stepsRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_step_radius, 0.0f);
            this.stepsWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_step_width, 0.0f);
            this.stepsHeight = typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_step_height, 0.0f);
            this.stepsDrawableId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RangeSeekBar_rsb_step_drawable, 0);
            this.stepsAutoBonding = typedArrayObtainStyledAttributes.getBoolean(R.styleable.RangeSeekBar_rsb_step_auto_bonding, true);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    private void initPaint() {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.progressDefaultColor);
        this.paint.setTextSize(this.tickMarkTextSize);
    }

    private void initProgressBitmap() {
        if (this.progressBitmap == null) {
            this.progressBitmap = Utils.drawableToBitmap(getContext(), this.progressWidth, this.progressHeight, this.progressDrawableId);
        }
        if (this.progressDefaultBitmap == null) {
            this.progressDefaultBitmap = Utils.drawableToBitmap(getContext(), this.progressWidth, this.progressHeight, this.progressDefaultDrawableId);
        }
    }

    private void initSeekBar(AttributeSet attributeSet) {
        this.leftSB = new SeekBar(this, attributeSet, true);
        SeekBar seekBar = new SeekBar(this, attributeSet, false);
        this.rightSB = seekBar;
        seekBar.setVisible(this.seekBarMode != 1);
    }

    private void initStepsBitmap() {
        if (verifyStepsMode() && this.stepsDrawableId != 0 && this.stepsBitmaps.isEmpty()) {
            Bitmap bitmapDrawableToBitmap = Utils.drawableToBitmap(getContext(), (int) this.stepsWidth, (int) this.stepsHeight, this.stepsDrawableId);
            for (int i7 = 0; i7 <= this.steps; i7++) {
                this.stepsBitmaps.add(bitmapDrawableToBitmap);
            }
        }
    }

    private void resetCurrentSeekBarThumb() {
        SeekBar seekBar = this.currTouchSB;
        if (seekBar == null || seekBar.getThumbScaleRatio() <= 1.0f || !this.isScaleThumb) {
            return;
        }
        this.isScaleThumb = false;
        this.currTouchSB.resetThumb();
    }

    private void scaleCurrentSeekBarThumb() {
        SeekBar seekBar = this.currTouchSB;
        if (seekBar == null || seekBar.getThumbScaleRatio() <= 1.0f || this.isScaleThumb) {
            return;
        }
        this.isScaleThumb = true;
        this.currTouchSB.scaleThumb();
    }

    private boolean verifyStepsMode() {
        return this.steps >= 1 && this.stepsHeight > 0.0f && this.stepsWidth > 0.0f;
    }

    protected float calculateCurrentSeekBarPercent(float f7) {
        float f8 = 0.0f;
        if (this.currTouchSB == null) {
            return 0.0f;
        }
        float progressLeft = ((f7 - getProgressLeft()) * 1.0f) / this.progressWidth;
        if (f7 >= getProgressLeft()) {
            f8 = f7 > ((float) getProgressRight()) ? 1.0f : progressLeft;
        }
        if (this.seekBarMode != 2) {
            return f8;
        }
        SeekBar seekBar = this.currTouchSB;
        SeekBar seekBar2 = this.leftSB;
        if (seekBar == seekBar2) {
            float f9 = this.rightSB.currPercent;
            float f10 = this.reservePercent;
            return f8 > f9 - f10 ? f9 - f10 : f8;
        }
        if (seekBar != this.rightSB) {
            return f8;
        }
        float f11 = seekBar2.currPercent;
        float f12 = this.reservePercent;
        return f8 < f11 + f12 ? f11 + f12 : f8;
    }

    protected float getEventX(MotionEvent motionEvent) {
        return motionEvent.getX();
    }

    protected float getEventY(MotionEvent motionEvent) {
        return motionEvent.getY();
    }

    public int getGravity() {
        return this.gravity;
    }

    public SeekBar getLeftSeekBar() {
        return this.leftSB;
    }

    public float getMaxProgress() {
        return this.maxProgress;
    }

    public float getMinInterval() {
        return this.minInterval;
    }

    public float getMinProgress() {
        return this.minProgress;
    }

    public int getProgressBottom() {
        return this.progressBottom;
    }

    public int getProgressColor() {
        return this.progressColor;
    }

    public int getProgressDefaultColor() {
        return this.progressDefaultColor;
    }

    public int getProgressDefaultDrawableId() {
        return this.progressDefaultDrawableId;
    }

    public int getProgressDrawableId() {
        return this.progressDrawableId;
    }

    public int getProgressHeight() {
        return this.progressHeight;
    }

    public int getProgressLeft() {
        return this.progressLeft;
    }

    public int getProgressPaddingRight() {
        return this.progressPaddingRight;
    }

    public float getProgressRadius() {
        return this.progressRadius;
    }

    public int getProgressRight() {
        return this.progressRight;
    }

    public int getProgressTop() {
        return this.progressTop;
    }

    public int getProgressWidth() {
        return this.progressWidth;
    }

    public SeekBarState[] getRangeSeekBarState() {
        SeekBarState seekBarState = new SeekBarState();
        float progress = this.leftSB.getProgress();
        seekBarState.value = progress;
        seekBarState.indicatorText = String.valueOf(progress);
        if (Utils.compareFloat(seekBarState.value, this.minProgress) == 0) {
            seekBarState.isMin = true;
        } else if (Utils.compareFloat(seekBarState.value, this.maxProgress) == 0) {
            seekBarState.isMax = true;
        }
        SeekBarState seekBarState2 = new SeekBarState();
        if (this.seekBarMode == 2) {
            float progress2 = this.rightSB.getProgress();
            seekBarState2.value = progress2;
            seekBarState2.indicatorText = String.valueOf(progress2);
            if (Utils.compareFloat(this.rightSB.currPercent, this.minProgress) == 0) {
                seekBarState2.isMin = true;
            } else if (Utils.compareFloat(this.rightSB.currPercent, this.maxProgress) == 0) {
                seekBarState2.isMax = true;
            }
        }
        return new SeekBarState[]{seekBarState, seekBarState2};
    }

    protected float getRawHeight() {
        if (this.seekBarMode == 1) {
            float rawHeight = this.leftSB.getRawHeight();
            if (this.tickMarkLayoutGravity != 1 || this.tickMarkTextArray == null) {
                return rawHeight;
            }
            return (rawHeight - (this.leftSB.getThumbScaleHeight() / 2.0f)) + (this.progressHeight / 2.0f) + Math.max((this.leftSB.getThumbScaleHeight() - this.progressHeight) / 2.0f, getTickMarkRawHeight());
        }
        float fMax = Math.max(this.leftSB.getRawHeight(), this.rightSB.getRawHeight());
        if (this.tickMarkLayoutGravity != 1 || this.tickMarkTextArray == null) {
            return fMax;
        }
        float fMax2 = Math.max(this.leftSB.getThumbScaleHeight(), this.rightSB.getThumbScaleHeight());
        return (fMax - (fMax2 / 2.0f)) + (this.progressHeight / 2.0f) + Math.max((fMax2 - this.progressHeight) / 2.0f, getTickMarkRawHeight());
    }

    public SeekBar getRightSeekBar() {
        return this.rightSB;
    }

    public int getSeekBarMode() {
        return this.seekBarMode;
    }

    public int getSteps() {
        return this.steps;
    }

    public List<Bitmap> getStepsBitmaps() {
        return this.stepsBitmaps;
    }

    public int getStepsColor() {
        return this.stepsColor;
    }

    public int getStepsDrawableId() {
        return this.stepsDrawableId;
    }

    public float getStepsHeight() {
        return this.stepsHeight;
    }

    public float getStepsRadius() {
        return this.stepsRadius;
    }

    public float getStepsWidth() {
        return this.stepsWidth;
    }

    public int getTickMarkGravity() {
        return this.tickMarkGravity;
    }

    public int getTickMarkInRangeTextColor() {
        return this.tickMarkInRangeTextColor;
    }

    public int getTickMarkLayoutGravity() {
        return this.tickMarkLayoutGravity;
    }

    public int getTickMarkMode() {
        return this.tickMarkMode;
    }

    protected int getTickMarkRawHeight() {
        CharSequence[] charSequenceArr = this.tickMarkTextArray;
        if (charSequenceArr == null || charSequenceArr.length <= 0) {
            return 0;
        }
        return this.tickMarkTextMargin + Utils.measureText(String.valueOf(charSequenceArr[0]), this.tickMarkTextSize).height() + 3;
    }

    public CharSequence[] getTickMarkTextArray() {
        return this.tickMarkTextArray;
    }

    public int getTickMarkTextColor() {
        return this.tickMarkTextColor;
    }

    public int getTickMarkTextMargin() {
        return this.tickMarkTextMargin;
    }

    public int getTickMarkTextSize() {
        return this.tickMarkTextSize;
    }

    public boolean isEnableThumbOverlap() {
        return this.enableThumbOverlap;
    }

    public boolean isStepsAutoBonding() {
        return this.stepsAutoBonding;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        onDrawTickMark(canvas, this.paint);
        onDrawProgressBar(canvas, this.paint);
        onDrawSteps(canvas, this.paint);
        onDrawSeekBar(canvas);
    }

    protected void onDrawProgressBar(Canvas canvas, Paint paint) {
        if (Utils.verifyBitmap(this.progressDefaultBitmap)) {
            canvas.drawBitmap(this.progressDefaultBitmap, (Rect) null, this.progressDefaultDstRect, paint);
        } else {
            paint.setColor(this.progressDefaultColor);
            RectF rectF = this.progressDefaultDstRect;
            float f7 = this.progressRadius;
            canvas.drawRoundRect(rectF, f7, f7, paint);
        }
        if (this.seekBarMode == 2) {
            this.progressDstRect.top = getProgressTop();
            RectF rectF2 = this.progressDstRect;
            SeekBar seekBar = this.leftSB;
            rectF2.left = seekBar.left + (seekBar.getThumbScaleWidth() / 2.0f) + (this.progressWidth * this.leftSB.currPercent);
            RectF rectF3 = this.progressDstRect;
            SeekBar seekBar2 = this.rightSB;
            rectF3.right = seekBar2.left + (seekBar2.getThumbScaleWidth() / 2.0f) + (this.progressWidth * this.rightSB.currPercent);
            this.progressDstRect.bottom = getProgressBottom();
        } else {
            this.progressDstRect.top = getProgressTop();
            RectF rectF4 = this.progressDstRect;
            SeekBar seekBar3 = this.leftSB;
            rectF4.left = seekBar3.left + (seekBar3.getThumbScaleWidth() / 2.0f);
            RectF rectF5 = this.progressDstRect;
            SeekBar seekBar4 = this.leftSB;
            rectF5.right = seekBar4.left + (seekBar4.getThumbScaleWidth() / 2.0f) + (this.progressWidth * this.leftSB.currPercent);
            this.progressDstRect.bottom = getProgressBottom();
        }
        if (!Utils.verifyBitmap(this.progressBitmap)) {
            paint.setColor(this.progressColor);
            RectF rectF6 = this.progressDstRect;
            float f8 = this.progressRadius;
            canvas.drawRoundRect(rectF6, f8, f8, paint);
            return;
        }
        Rect rect = this.progressSrcRect;
        rect.top = 0;
        rect.bottom = this.progressBitmap.getHeight();
        int width = this.progressBitmap.getWidth();
        if (this.seekBarMode == 2) {
            Rect rect2 = this.progressSrcRect;
            float f9 = width;
            rect2.left = (int) (this.leftSB.currPercent * f9);
            rect2.right = (int) (f9 * this.rightSB.currPercent);
        } else {
            Rect rect3 = this.progressSrcRect;
            rect3.left = 0;
            rect3.right = (int) (width * this.leftSB.currPercent);
        }
        canvas.drawBitmap(this.progressBitmap, this.progressSrcRect, this.progressDstRect, (Paint) null);
    }

    protected void onDrawSeekBar(Canvas canvas) {
        if (this.leftSB.getIndicatorShowMode() == 3) {
            this.leftSB.setShowIndicatorEnable(true);
        }
        this.leftSB.draw(canvas);
        if (this.seekBarMode == 2) {
            if (this.rightSB.getIndicatorShowMode() == 3) {
                this.rightSB.setShowIndicatorEnable(true);
            }
            this.rightSB.draw(canvas);
        }
    }

    protected void onDrawSteps(Canvas canvas, Paint paint) {
        if (verifyStepsMode()) {
            int progressWidth = getProgressWidth() / this.steps;
            float progressHeight = (this.stepsHeight - getProgressHeight()) / 2.0f;
            for (int i7 = 0; i7 <= this.steps; i7++) {
                float progressLeft = (getProgressLeft() + (i7 * progressWidth)) - (this.stepsWidth / 2.0f);
                this.stepDivRect.set(progressLeft, getProgressTop() - progressHeight, this.stepsWidth + progressLeft, getProgressBottom() + progressHeight);
                if (this.stepsBitmaps.isEmpty() || this.stepsBitmaps.size() <= i7) {
                    paint.setColor(this.stepsColor);
                    RectF rectF = this.stepDivRect;
                    float f7 = this.stepsRadius;
                    canvas.drawRoundRect(rectF, f7, f7, paint);
                } else {
                    canvas.drawBitmap(this.stepsBitmaps.get(i7), (Rect) null, this.stepDivRect, paint);
                }
            }
        }
    }

    protected void onDrawTickMark(Canvas canvas, Paint paint) {
        float fWidth;
        int progressLeft;
        CharSequence[] charSequenceArr = this.tickMarkTextArray;
        if (charSequenceArr == null) {
            return;
        }
        int length = this.progressWidth / (charSequenceArr.length - 1);
        int i7 = 0;
        while (true) {
            CharSequence[] charSequenceArr2 = this.tickMarkTextArray;
            if (i7 >= charSequenceArr2.length) {
                return;
            }
            String string = charSequenceArr2[i7].toString();
            if (!TextUtils.isEmpty(string)) {
                paint.getTextBounds(string, 0, string.length(), this.tickMarkTextRect);
                paint.setColor(this.tickMarkTextColor);
                if (this.tickMarkMode == 1) {
                    int i8 = this.tickMarkGravity;
                    if (i8 == 2) {
                        progressLeft = (getProgressLeft() + (i7 * length)) - this.tickMarkTextRect.width();
                    } else if (i8 == 1) {
                        fWidth = (getProgressLeft() + (i7 * length)) - (this.tickMarkTextRect.width() / 2.0f);
                    } else {
                        progressLeft = getProgressLeft() + (i7 * length);
                    }
                    fWidth = progressLeft;
                } else {
                    float f7 = Utils.parseFloat(string);
                    SeekBarState[] rangeSeekBarState = getRangeSeekBarState();
                    if (Utils.compareFloat(f7, rangeSeekBarState[0].value) != -1 && Utils.compareFloat(f7, rangeSeekBarState[1].value) != 1 && this.seekBarMode == 2) {
                        paint.setColor(this.tickMarkInRangeTextColor);
                    }
                    float progressLeft2 = getProgressLeft();
                    float f8 = this.progressWidth;
                    float f9 = this.minProgress;
                    fWidth = (progressLeft2 + ((f8 * (f7 - f9)) / (this.maxProgress - f9))) - (this.tickMarkTextRect.width() / 2.0f);
                }
                canvas.drawText(string, fWidth, this.tickMarkLayoutGravity == 0 ? getProgressTop() - this.tickMarkTextMargin : getProgressBottom() + this.tickMarkTextMargin + this.tickMarkTextRect.height(), paint);
            }
            i7++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        float rawHeight;
        int iMakeMeasureSpec;
        float rawHeight2;
        float fMax;
        int size = View.MeasureSpec.getSize(i8);
        int mode = View.MeasureSpec.getMode(i8);
        if (mode == 1073741824) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        } else if (mode == Integer.MIN_VALUE && (getParent() instanceof ViewGroup) && size == -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((ViewGroup) getParent()).getMeasuredHeight(), Integer.MIN_VALUE);
        } else {
            if (this.gravity == 2) {
                if (this.tickMarkTextArray == null || this.tickMarkLayoutGravity != 1) {
                    rawHeight2 = getRawHeight();
                    fMax = Math.max(this.leftSB.getThumbScaleHeight(), this.rightSB.getThumbScaleHeight()) / 2.0f;
                } else {
                    rawHeight2 = getRawHeight();
                    fMax = getTickMarkRawHeight();
                }
                rawHeight = (rawHeight2 - fMax) * 2.0f;
            } else {
                rawHeight = getRawHeight();
            }
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) rawHeight, 1073741824);
        }
        super.onMeasure(i7, iMakeMeasureSpec);
    }

    protected void onMeasureProgress(int i7, int i8) {
        int paddingBottom = (i8 - getPaddingBottom()) - getPaddingTop();
        if (i8 <= 0) {
            return;
        }
        int i9 = this.gravity;
        if (i9 == 0) {
            float fMax = (this.leftSB.getIndicatorShowMode() == 1 && this.rightSB.getIndicatorShowMode() == 1) ? 0.0f : Math.max(this.leftSB.getIndicatorRawHeight(), this.rightSB.getIndicatorRawHeight());
            float fMax2 = Math.max(this.leftSB.getThumbScaleHeight(), this.rightSB.getThumbScaleHeight());
            int i10 = this.progressHeight;
            float f7 = fMax2 - (i10 / 2.0f);
            this.progressTop = (int) (((f7 - i10) / 2.0f) + fMax);
            if (this.tickMarkTextArray != null && this.tickMarkLayoutGravity == 0) {
                this.progressTop = (int) Math.max(getTickMarkRawHeight(), fMax + ((f7 - this.progressHeight) / 2.0f));
            }
            this.progressBottom = this.progressTop + this.progressHeight;
        } else if (i9 == 1) {
            if (this.tickMarkTextArray == null || this.tickMarkLayoutGravity != 1) {
                this.progressBottom = (int) ((paddingBottom - (Math.max(this.leftSB.getThumbScaleHeight(), this.rightSB.getThumbScaleHeight()) / 2.0f)) + (this.progressHeight / 2.0f));
            } else {
                this.progressBottom = paddingBottom - getTickMarkRawHeight();
            }
            this.progressTop = this.progressBottom - this.progressHeight;
        } else {
            int i11 = this.progressHeight;
            int i12 = (paddingBottom - i11) / 2;
            this.progressTop = i12;
            this.progressBottom = i12 + i11;
        }
        int iMax = ((int) Math.max(this.leftSB.getThumbScaleWidth(), this.rightSB.getThumbScaleWidth())) / 2;
        this.progressLeft = getPaddingLeft() + iMax;
        int paddingRight = (i7 - iMax) - getPaddingRight();
        this.progressRight = paddingRight;
        this.progressWidth = paddingRight - this.progressLeft;
        this.progressDefaultDstRect.set(getProgressLeft(), getProgressTop(), getProgressRight(), getProgressBottom());
        this.progressPaddingRight = i7 - this.progressRight;
        if (this.progressRadius <= 0.0f) {
            this.progressRadius = (int) ((getProgressBottom() - getProgressTop()) * 0.45f);
        }
        initProgressBitmap();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        try {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            setRange(savedState.minValue, savedState.maxValue, savedState.rangeInterval);
            setProgress(savedState.currSelectedMin, savedState.currSelectedMax);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.minValue = this.minProgress;
        savedState.maxValue = this.maxProgress;
        savedState.rangeInterval = this.minInterval;
        SeekBarState[] rangeSeekBarState = getRangeSeekBarState();
        savedState.currSelectedMin = rangeSeekBarState[0].value;
        savedState.currSelectedMax = rangeSeekBarState[1].value;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        onMeasureProgress(i7, i8);
        setRange(this.minProgress, this.maxProgress, this.minInterval);
        int progressBottom = (getProgressBottom() + getProgressTop()) / 2;
        this.leftSB.onSizeChanged(getProgressLeft(), progressBottom);
        if (this.seekBarMode == 2) {
            this.rightSB.onSizeChanged(getProgressLeft(), progressBottom);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.isEnable) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.touchDownX = getEventX(motionEvent);
            this.touchDownY = getEventY(motionEvent);
            if (this.seekBarMode != 2) {
                this.currTouchSB = this.leftSB;
                scaleCurrentSeekBarThumb();
            } else if (this.rightSB.currPercent >= 1.0f && this.leftSB.collide(getEventX(motionEvent), getEventY(motionEvent))) {
                this.currTouchSB = this.leftSB;
                scaleCurrentSeekBarThumb();
            } else if (this.rightSB.collide(getEventX(motionEvent), getEventY(motionEvent))) {
                this.currTouchSB = this.rightSB;
                scaleCurrentSeekBarThumb();
            } else {
                float progressLeft = ((this.touchDownX - getProgressLeft()) * 1.0f) / this.progressWidth;
                if (Math.abs(this.leftSB.currPercent - progressLeft) < Math.abs(this.rightSB.currPercent - progressLeft)) {
                    this.currTouchSB = this.leftSB;
                } else {
                    this.currTouchSB = this.rightSB;
                }
                this.currTouchSB.slide(calculateCurrentSeekBarPercent(this.touchDownX));
            }
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            OnRangeChangedListener onRangeChangedListener = this.callback;
            if (onRangeChangedListener != null) {
                onRangeChangedListener.onStartTrackingTouch(this, this.currTouchSB == this.leftSB);
            }
            changeThumbActivateState(true);
            return true;
        }
        if (action == 1) {
            if (verifyStepsMode() && this.stepsAutoBonding) {
                float fCalculateCurrentSeekBarPercent = calculateCurrentSeekBarPercent(getEventX(motionEvent));
                float f7 = 1.0f / this.steps;
                this.currTouchSB.slide(new BigDecimal(fCalculateCurrentSeekBarPercent / f7).setScale(0, RoundingMode.HALF_UP).intValue() * f7);
            }
            if (this.seekBarMode == 2) {
                this.rightSB.setShowIndicatorEnable(false);
            }
            this.leftSB.setShowIndicatorEnable(false);
            this.currTouchSB.materialRestore();
            resetCurrentSeekBarThumb();
            if (this.callback != null) {
                SeekBarState[] rangeSeekBarState = getRangeSeekBarState();
                this.callback.onRangeChanged(this, rangeSeekBarState[0].value, rangeSeekBarState[1].value, false);
            }
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            OnRangeChangedListener onRangeChangedListener2 = this.callback;
            if (onRangeChangedListener2 != null) {
                onRangeChangedListener2.onStopTrackingTouch(this, this.currTouchSB == this.leftSB);
            }
            changeThumbActivateState(false);
        } else if (action == 2) {
            float eventX = getEventX(motionEvent);
            if (this.seekBarMode == 2 && this.leftSB.currPercent == this.rightSB.currPercent) {
                this.currTouchSB.materialRestore();
                OnRangeChangedListener onRangeChangedListener3 = this.callback;
                if (onRangeChangedListener3 != null) {
                    onRangeChangedListener3.onStopTrackingTouch(this, this.currTouchSB == this.leftSB);
                }
                if (eventX - this.touchDownX > 0.0f) {
                    SeekBar seekBar = this.currTouchSB;
                    if (seekBar != this.rightSB) {
                        seekBar.setShowIndicatorEnable(false);
                        resetCurrentSeekBarThumb();
                        this.currTouchSB = this.rightSB;
                    }
                } else {
                    SeekBar seekBar2 = this.currTouchSB;
                    if (seekBar2 != this.leftSB) {
                        seekBar2.setShowIndicatorEnable(false);
                        resetCurrentSeekBarThumb();
                        this.currTouchSB = this.leftSB;
                    }
                }
                OnRangeChangedListener onRangeChangedListener4 = this.callback;
                if (onRangeChangedListener4 != null) {
                    onRangeChangedListener4.onStartTrackingTouch(this, this.currTouchSB == this.leftSB);
                }
            }
            scaleCurrentSeekBarThumb();
            SeekBar seekBar3 = this.currTouchSB;
            float f8 = seekBar3.material;
            seekBar3.material = f8 < 1.0f ? 0.1f + f8 : 1.0f;
            this.touchDownX = eventX;
            seekBar3.slide(calculateCurrentSeekBarPercent(eventX));
            this.currTouchSB.setShowIndicatorEnable(true);
            if (this.callback != null) {
                SeekBarState[] rangeSeekBarState2 = getRangeSeekBarState();
                this.callback.onRangeChanged(this, rangeSeekBarState2[0].value, rangeSeekBarState2[1].value, true);
            }
            invalidate();
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            changeThumbActivateState(true);
        } else if (action == 3) {
            if (this.seekBarMode == 2) {
                this.rightSB.setShowIndicatorEnable(false);
            }
            SeekBar seekBar4 = this.currTouchSB;
            if (seekBar4 == this.leftSB || seekBar4 == this.rightSB) {
                resetCurrentSeekBarThumb();
            }
            this.leftSB.setShowIndicatorEnable(false);
            if (this.callback != null) {
                SeekBarState[] rangeSeekBarState3 = getRangeSeekBarState();
                this.callback.onRangeChanged(this, rangeSeekBarState3[0].value, rangeSeekBarState3[1].value, false);
            }
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            changeThumbActivateState(false);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setEnableThumbOverlap(boolean z6) {
        this.enableThumbOverlap = z6;
    }

    @Override // android.view.View
    public void setEnabled(boolean z6) {
        super.setEnabled(z6);
        this.isEnable = z6;
    }

    public void setGravity(int i7) {
        this.gravity = i7;
    }

    public void setIndicatorText(String str) {
        this.leftSB.setIndicatorText(str);
        if (this.seekBarMode == 2) {
            this.rightSB.setIndicatorText(str);
        }
    }

    public void setIndicatorTextDecimalFormat(String str) {
        this.leftSB.setIndicatorTextDecimalFormat(str);
        if (this.seekBarMode == 2) {
            this.rightSB.setIndicatorTextDecimalFormat(str);
        }
    }

    public void setIndicatorTextStringFormat(String str) {
        this.leftSB.setIndicatorTextStringFormat(str);
        if (this.seekBarMode == 2) {
            this.rightSB.setIndicatorTextStringFormat(str);
        }
    }

    public void setOnRangeChangedListener(OnRangeChangedListener onRangeChangedListener) {
        this.callback = onRangeChangedListener;
    }

    public void setProgress(float f7) {
        setProgress(f7, this.maxProgress);
    }

    public void setProgressBottom(int i7) {
        this.progressBottom = i7;
    }

    public void setProgressColor(@ColorInt int i7, @ColorInt int i8) {
        this.progressDefaultColor = i7;
        this.progressColor = i8;
    }

    public void setProgressDefaultColor(@ColorInt int i7) {
        this.progressDefaultColor = i7;
    }

    public void setProgressDefaultDrawableId(@DrawableRes int i7) {
        this.progressDefaultDrawableId = i7;
        this.progressDefaultBitmap = null;
        initProgressBitmap();
    }

    public void setProgressDrawableId(@DrawableRes int i7) {
        this.progressDrawableId = i7;
        this.progressBitmap = null;
        initProgressBitmap();
    }

    public void setProgressHeight(int i7) {
        this.progressHeight = i7;
    }

    public void setProgressLeft(int i7) {
        this.progressLeft = i7;
    }

    public void setProgressRadius(float f7) {
        this.progressRadius = f7;
    }

    public void setProgressRight(int i7) {
        this.progressRight = i7;
    }

    public void setProgressTop(int i7) {
        this.progressTop = i7;
    }

    public void setProgressWidth(int i7) {
        this.progressWidth = i7;
    }

    public void setRange(float f7, float f8) {
        setRange(f7, f8, this.minInterval);
    }

    public void setSeekBarMode(int i7) {
        this.seekBarMode = i7;
        this.rightSB.setVisible(i7 != 1);
    }

    public void setSteps(int i7) {
        this.steps = i7;
    }

    public void setStepsAutoBonding(boolean z6) {
        this.stepsAutoBonding = z6;
    }

    public void setStepsBitmaps(List<Bitmap> list) {
        if (list == null || list.isEmpty() || list.size() <= this.steps) {
            throw new IllegalArgumentException("stepsBitmaps must > steps !");
        }
        this.stepsBitmaps.clear();
        this.stepsBitmaps.addAll(list);
    }

    public void setStepsColor(@ColorInt int i7) {
        this.stepsColor = i7;
    }

    public void setStepsDrawable(List<Integer> list) {
        if (list == null || list.isEmpty() || list.size() <= this.steps) {
            throw new IllegalArgumentException("stepsDrawableIds must > steps !");
        }
        if (!verifyStepsMode()) {
            throw new IllegalArgumentException("stepsWidth must > 0, stepsHeight must > 0,steps must > 0 First!!");
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            arrayList.add(Utils.drawableToBitmap(getContext(), (int) this.stepsWidth, (int) this.stepsHeight, list.get(i7).intValue()));
        }
        setStepsBitmaps(arrayList);
    }

    public void setStepsDrawableId(@DrawableRes int i7) {
        this.stepsBitmaps.clear();
        this.stepsDrawableId = i7;
        initStepsBitmap();
    }

    public void setStepsHeight(float f7) {
        this.stepsHeight = f7;
    }

    public void setStepsRadius(float f7) {
        this.stepsRadius = f7;
    }

    public void setStepsWidth(float f7) {
        this.stepsWidth = f7;
    }

    public void setTickMarkGravity(int i7) {
        this.tickMarkGravity = i7;
    }

    public void setTickMarkInRangeTextColor(@ColorInt int i7) {
        this.tickMarkInRangeTextColor = i7;
    }

    public void setTickMarkLayoutGravity(int i7) {
        this.tickMarkLayoutGravity = i7;
    }

    public void setTickMarkMode(int i7) {
        this.tickMarkMode = i7;
    }

    public void setTickMarkTextArray(CharSequence[] charSequenceArr) {
        this.tickMarkTextArray = charSequenceArr;
    }

    public void setTickMarkTextColor(@ColorInt int i7) {
        this.tickMarkTextColor = i7;
    }

    public void setTickMarkTextMargin(int i7) {
        this.tickMarkTextMargin = i7;
    }

    public void setTickMarkTextSize(int i7) {
        this.tickMarkTextSize = i7;
    }

    public void setTypeface(Typeface typeface) {
        this.paint.setTypeface(typeface);
    }

    public RangeSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isEnable = true;
        this.isScaleThumb = false;
        this.paint = new Paint();
        this.progressDefaultDstRect = new RectF();
        this.progressDstRect = new RectF();
        this.progressSrcRect = new Rect();
        this.stepDivRect = new RectF();
        this.tickMarkTextRect = new Rect();
        this.stepsBitmaps = new ArrayList();
        initAttrs(attributeSet);
        initPaint();
        initSeekBar(attributeSet);
        initStepsBitmap();
    }

    public void setProgress(float f7, float f8) {
        float fMin = Math.min(f7, f8);
        float fMax = Math.max(fMin, f8);
        float f9 = fMax - fMin;
        float f10 = this.minInterval;
        if (f9 < f10) {
            fMin = fMax - f10;
        }
        float f11 = this.minProgress;
        if (fMin < f11) {
            throw new IllegalArgumentException("setProgress() min < (preset min - offsetValue) . #min:" + fMin + " #preset min:" + fMax);
        }
        float f12 = this.maxProgress;
        if (fMax > f12) {
            throw new IllegalArgumentException("setProgress() max > (preset max - offsetValue) . #max:" + fMax + " #preset max:" + fMax);
        }
        float f13 = f12 - f11;
        this.leftSB.currPercent = Math.abs(fMin - f11) / f13;
        if (this.seekBarMode == 2) {
            this.rightSB.currPercent = Math.abs(fMax - this.minProgress) / f13;
        }
        OnRangeChangedListener onRangeChangedListener = this.callback;
        if (onRangeChangedListener != null) {
            onRangeChangedListener.onRangeChanged(this, fMin, fMax, false);
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    public void setRange(float f7, float f8, float f9) {
        float f10;
        if (f8 <= f7) {
            throw new IllegalArgumentException("setRange() max must be greater than min ! #max:" + f8 + " #min:" + f7);
        }
        if (f9 < 0.0f) {
            throw new IllegalArgumentException("setRange() interval must be greater than zero ! #minInterval:" + f9);
        }
        float f11 = f8 - f7;
        if (f9 >= f11) {
            throw new IllegalArgumentException("setRange() interval must be less than (max - min) ! #minInterval:" + f9 + " #max - min:" + f11);
        }
        this.maxProgress = f8;
        this.minProgress = f7;
        this.minInterval = f9;
        float f12 = f9 / f11;
        this.reservePercent = f12;
        if (this.seekBarMode == 2) {
            SeekBar seekBar = this.leftSB;
            float f13 = seekBar.currPercent;
            if (f13 + f12 <= 1.0f) {
                float f14 = f13 + f12;
                SeekBar seekBar2 = this.rightSB;
                if (f14 > seekBar2.currPercent) {
                    seekBar2.currPercent = f13 + f12;
                } else {
                    f10 = this.rightSB.currPercent;
                    if (f10 - f12 >= 0.0f && f10 - f12 < f13) {
                        seekBar.currPercent = f10 - f12;
                    }
                }
            } else {
                f10 = this.rightSB.currPercent;
                if (f10 - f12 >= 0.0f) {
                    seekBar.currPercent = f10 - f12;
                }
            }
        }
        invalidate();
    }

    public void setProgressColor(@ColorInt int i7) {
        this.progressColor = i7;
    }
}
