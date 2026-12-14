package com.jaygoo.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes5.dex */
public class SeekBar {
    public static final int INDICATOR_ALWAYS_HIDE = 1;
    public static final int INDICATOR_ALWAYS_SHOW = 3;
    public static final int INDICATOR_ALWAYS_SHOW_AFTER_TOUCH = 2;
    public static final int INDICATOR_SHOW_WHEN_TOUCH = 0;
    public static final int MATCH_PARENT = -2;
    public static final int WRAP_CONTENT = -1;
    ValueAnimator anim;
    int bottom;
    float currPercent;
    private int indicatorArrowSize;
    private int indicatorBackgroundColor;
    Bitmap indicatorBitmap;
    private int indicatorDrawableId;
    private int indicatorHeight;
    private int indicatorMargin;
    private int indicatorPaddingBottom;
    private int indicatorPaddingLeft;
    private int indicatorPaddingRight;
    private int indicatorPaddingTop;
    private float indicatorRadius;
    private int indicatorShowMode;
    private int indicatorTextColor;
    DecimalFormat indicatorTextDecimalFormat;
    private int indicatorTextSize;
    String indicatorTextStringFormat;
    private int indicatorWidth;
    boolean isLeft;
    private boolean isShowIndicator;
    int left;
    RangeSeekBar rangeSeekBar;
    int right;
    int scaleThumbHeight;
    int scaleThumbWidth;
    Bitmap thumbBitmap;
    private int thumbDrawableId;
    private int thumbHeight;
    Bitmap thumbInactivatedBitmap;
    private int thumbInactivatedDrawableId;
    float thumbScaleRatio;
    private int thumbWidth;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    int f44941top;
    String userText2Draw;
    float material = 0.0f;
    boolean isActivate = false;
    boolean isVisible = true;
    Path indicatorArrowPath = new Path();
    Rect indicatorTextRect = new Rect();
    Rect indicatorRect = new Rect();
    Paint paint = new Paint(1);

    public @interface IndicatorModeDef {
    }

    public SeekBar(RangeSeekBar rangeSeekBar, AttributeSet attributeSet, boolean z6) {
        this.rangeSeekBar = rangeSeekBar;
        this.isLeft = z6;
        initAttrs(attributeSet);
        initBitmap();
        initVariables();
    }

    private void initAttrs(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.RangeSeekBar);
        if (typedArrayObtainStyledAttributes == null) {
            return;
        }
        this.indicatorMargin = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_indicator_margin, 0.0f);
        this.indicatorDrawableId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RangeSeekBar_rsb_indicator_drawable, 0);
        this.indicatorShowMode = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeSeekBar_rsb_indicator_show_mode, 1);
        this.indicatorHeight = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.RangeSeekBar_rsb_indicator_height, -1);
        this.indicatorWidth = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.RangeSeekBar_rsb_indicator_width, -1);
        this.indicatorTextSize = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_indicator_text_size, Utils.dp2px(getContext(), 14.0f));
        this.indicatorTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeSeekBar_rsb_indicator_text_color, -1);
        this.indicatorBackgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeSeekBar_rsb_indicator_background_color, ContextCompat.getColor(getContext(), R.color.colorAccent));
        this.indicatorPaddingLeft = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_indicator_padding_left, 0.0f);
        this.indicatorPaddingRight = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_indicator_padding_right, 0.0f);
        this.indicatorPaddingTop = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_indicator_padding_top, 0.0f);
        this.indicatorPaddingBottom = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_indicator_padding_bottom, 0.0f);
        this.indicatorArrowSize = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_indicator_arrow_size, 0.0f);
        this.thumbDrawableId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RangeSeekBar_rsb_thumb_drawable, R.drawable.rsb_default_thumb);
        this.thumbInactivatedDrawableId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.RangeSeekBar_rsb_thumb_inactivated_drawable, 0);
        this.thumbWidth = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_thumb_width, Utils.dp2px(getContext(), 26.0f));
        this.thumbHeight = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_thumb_height, Utils.dp2px(getContext(), 26.0f));
        this.thumbScaleRatio = typedArrayObtainStyledAttributes.getFloat(R.styleable.RangeSeekBar_rsb_thumb_scale_ratio, 1.0f);
        this.indicatorRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeSeekBar_rsb_indicator_radius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initBitmap() {
        setIndicatorDrawableId(this.indicatorDrawableId);
        setThumbDrawableId(this.thumbDrawableId, this.thumbWidth, this.thumbHeight);
        setThumbInactivatedDrawableId(this.thumbInactivatedDrawableId, this.thumbWidth, this.thumbHeight);
    }

    protected boolean collide(float f7, float f8) {
        int progressWidth = (int) (this.rangeSeekBar.getProgressWidth() * this.currPercent);
        return f7 > ((float) (this.left + progressWidth)) && f7 < ((float) (this.right + progressWidth)) && f8 > ((float) this.f44941top) && f8 < ((float) this.bottom);
    }

    protected void draw(Canvas canvas) {
        if (this.isVisible) {
            int progressWidth = (int) (this.rangeSeekBar.getProgressWidth() * this.currPercent);
            canvas.save();
            canvas.translate(progressWidth, 0.0f);
            canvas.translate(this.left, 0.0f);
            if (this.isShowIndicator) {
                onDrawIndicator(canvas, this.paint, formatCurrentIndicatorText(this.userText2Draw));
            }
            onDrawThumb(canvas);
            canvas.restore();
        }
    }

    protected String formatCurrentIndicatorText(String str) {
        SeekBarState[] rangeSeekBarState = this.rangeSeekBar.getRangeSeekBarState();
        if (TextUtils.isEmpty(str)) {
            if (this.isLeft) {
                DecimalFormat decimalFormat = this.indicatorTextDecimalFormat;
                str = decimalFormat != null ? decimalFormat.format(rangeSeekBarState[0].value) : rangeSeekBarState[0].indicatorText;
            } else {
                DecimalFormat decimalFormat2 = this.indicatorTextDecimalFormat;
                str = decimalFormat2 != null ? decimalFormat2.format(rangeSeekBarState[1].value) : rangeSeekBarState[1].indicatorText;
            }
        }
        String str2 = this.indicatorTextStringFormat;
        return str2 != null ? String.format(str2, str) : str;
    }

    protected boolean getActivate() {
        return this.isActivate;
    }

    public Context getContext() {
        return this.rangeSeekBar.getContext();
    }

    public int getIndicatorArrowSize() {
        return this.indicatorArrowSize;
    }

    public int getIndicatorBackgroundColor() {
        return this.indicatorBackgroundColor;
    }

    public int getIndicatorDrawableId() {
        return this.indicatorDrawableId;
    }

    public int getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public int getIndicatorMargin() {
        return this.indicatorMargin;
    }

    public int getIndicatorPaddingBottom() {
        return this.indicatorPaddingBottom;
    }

    public int getIndicatorPaddingLeft() {
        return this.indicatorPaddingLeft;
    }

    public int getIndicatorPaddingRight() {
        return this.indicatorPaddingRight;
    }

    public int getIndicatorPaddingTop() {
        return this.indicatorPaddingTop;
    }

    public float getIndicatorRadius() {
        return this.indicatorRadius;
    }

    public int getIndicatorRawHeight() {
        int i7;
        int iHeight = this.indicatorHeight;
        if (iHeight > 0) {
            if (this.indicatorBitmap != null) {
                i7 = this.indicatorMargin;
            } else {
                iHeight += this.indicatorArrowSize;
                i7 = this.indicatorMargin;
            }
        } else if (this.indicatorBitmap != null) {
            iHeight = Utils.measureText("8", this.indicatorTextSize).height() + this.indicatorPaddingTop + this.indicatorPaddingBottom;
            i7 = this.indicatorMargin;
        } else {
            iHeight = Utils.measureText("8", this.indicatorTextSize).height() + this.indicatorPaddingTop + this.indicatorPaddingBottom + this.indicatorMargin;
            i7 = this.indicatorArrowSize;
        }
        return iHeight + i7;
    }

    public int getIndicatorShowMode() {
        return this.indicatorShowMode;
    }

    public int getIndicatorTextColor() {
        return this.indicatorTextColor;
    }

    public DecimalFormat getIndicatorTextDecimalFormat() {
        return this.indicatorTextDecimalFormat;
    }

    public int getIndicatorTextSize() {
        return this.indicatorTextSize;
    }

    public int getIndicatorWidth() {
        return this.indicatorWidth;
    }

    public float getProgress() {
        return this.rangeSeekBar.getMinProgress() + ((this.rangeSeekBar.getMaxProgress() - this.rangeSeekBar.getMinProgress()) * this.currPercent);
    }

    public float getRawHeight() {
        return getIndicatorHeight() + getIndicatorArrowSize() + getIndicatorMargin() + getThumbScaleHeight();
    }

    public Resources getResources() {
        if (getContext() != null) {
            return getContext().getResources();
        }
        return null;
    }

    public int getThumbDrawableId() {
        return this.thumbDrawableId;
    }

    public int getThumbHeight() {
        return this.thumbHeight;
    }

    public int getThumbInactivatedDrawableId() {
        return this.thumbInactivatedDrawableId;
    }

    public float getThumbScaleHeight() {
        return this.thumbHeight * this.thumbScaleRatio;
    }

    public float getThumbScaleRatio() {
        return this.thumbScaleRatio;
    }

    public float getThumbScaleWidth() {
        return this.thumbWidth * this.thumbScaleRatio;
    }

    public int getThumbWidth() {
        return this.thumbWidth;
    }

    protected void initVariables() {
        this.scaleThumbWidth = this.thumbWidth;
        this.scaleThumbHeight = this.thumbHeight;
        if (this.indicatorHeight == -1) {
            this.indicatorHeight = Utils.measureText("8", this.indicatorTextSize).height() + this.indicatorPaddingTop + this.indicatorPaddingBottom;
        }
        if (this.indicatorArrowSize <= 0) {
            this.indicatorArrowSize = this.thumbWidth / 4;
        }
    }

    public boolean isShowIndicator() {
        return this.isShowIndicator;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public void materialRestore() {
        ValueAnimator valueAnimator = this.anim;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.material, 0.0f);
        this.anim = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.jaygoo.widget.SeekBar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                SeekBar.this.material = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                RangeSeekBar rangeSeekBar = SeekBar.this.rangeSeekBar;
                if (rangeSeekBar != null) {
                    rangeSeekBar.invalidate();
                }
            }
        });
        this.anim.addListener(new AnimatorListenerAdapter() { // from class: com.jaygoo.widget.SeekBar.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SeekBar seekBar = SeekBar.this;
                seekBar.material = 0.0f;
                RangeSeekBar rangeSeekBar = seekBar.rangeSeekBar;
                if (rangeSeekBar != null) {
                    rangeSeekBar.invalidate();
                }
            }
        });
        this.anim.start();
    }

    protected void onDrawIndicator(Canvas canvas, Paint paint, String str) {
        int iWidth;
        int iHeight;
        if (str == null) {
            return;
        }
        paint.setTextSize(this.indicatorTextSize);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.indicatorBackgroundColor);
        paint.getTextBounds(str, 0, str.length(), this.indicatorTextRect);
        int iWidth2 = this.indicatorTextRect.width() + this.indicatorPaddingLeft + this.indicatorPaddingRight;
        int i7 = this.indicatorWidth;
        if (i7 > iWidth2) {
            iWidth2 = i7;
        }
        int iHeight2 = this.indicatorTextRect.height() + this.indicatorPaddingTop + this.indicatorPaddingBottom;
        int i8 = this.indicatorHeight;
        if (i8 > iHeight2) {
            iHeight2 = i8;
        }
        Rect rect = this.indicatorRect;
        int i9 = this.scaleThumbWidth;
        int i10 = (int) ((i9 / 2.0f) - (iWidth2 / 2.0f));
        rect.left = i10;
        int i11 = ((this.bottom - iHeight2) - this.scaleThumbHeight) - this.indicatorMargin;
        rect.top = i11;
        rect.right = i10 + iWidth2;
        int i12 = i11 + iHeight2;
        rect.bottom = i12;
        if (this.indicatorBitmap == null) {
            int i13 = i9 / 2;
            int i14 = this.indicatorArrowSize;
            this.indicatorArrowPath.reset();
            this.indicatorArrowPath.moveTo(i13, i12);
            float f7 = i12 - i14;
            this.indicatorArrowPath.lineTo(i13 - i14, f7);
            this.indicatorArrowPath.lineTo(i14 + i13, f7);
            this.indicatorArrowPath.close();
            canvas.drawPath(this.indicatorArrowPath, paint);
            Rect rect2 = this.indicatorRect;
            int i15 = rect2.bottom;
            int i16 = this.indicatorArrowSize;
            rect2.bottom = i15 - i16;
            rect2.top -= i16;
        }
        int iDp2px = Utils.dp2px(getContext(), 1.0f);
        int iWidth3 = (((this.indicatorRect.width() / 2) - ((int) (this.rangeSeekBar.getProgressWidth() * this.currPercent))) - this.rangeSeekBar.getProgressLeft()) + iDp2px;
        int iWidth4 = (((this.indicatorRect.width() / 2) - ((int) (this.rangeSeekBar.getProgressWidth() * (1.0f - this.currPercent)))) - this.rangeSeekBar.getProgressPaddingRight()) + iDp2px;
        if (iWidth3 > 0) {
            Rect rect3 = this.indicatorRect;
            rect3.left += iWidth3;
            rect3.right += iWidth3;
        } else if (iWidth4 > 0) {
            Rect rect4 = this.indicatorRect;
            rect4.left -= iWidth4;
            rect4.right -= iWidth4;
        }
        Bitmap bitmap = this.indicatorBitmap;
        if (bitmap != null) {
            Utils.drawBitmap(canvas, paint, bitmap, this.indicatorRect);
        } else if (this.indicatorRadius > 0.0f) {
            RectF rectF = new RectF(this.indicatorRect);
            float f8 = this.indicatorRadius;
            canvas.drawRoundRect(rectF, f8, f8, paint);
        } else {
            canvas.drawRect(this.indicatorRect, paint);
        }
        int i17 = this.indicatorPaddingLeft;
        if (i17 > 0) {
            iWidth = this.indicatorRect.left + i17;
        } else {
            int i18 = this.indicatorPaddingRight;
            if (i18 > 0) {
                iWidth = (this.indicatorRect.right - i18) - this.indicatorTextRect.width();
            } else {
                iWidth = ((iWidth2 - this.indicatorTextRect.width()) / 2) + this.indicatorRect.left;
            }
        }
        if (this.indicatorPaddingTop > 0) {
            iHeight = this.indicatorRect.top + this.indicatorTextRect.height() + this.indicatorPaddingTop;
        } else {
            iHeight = this.indicatorPaddingBottom > 0 ? (this.indicatorRect.bottom - this.indicatorTextRect.height()) - this.indicatorPaddingBottom : (this.indicatorRect.bottom - ((iHeight2 - this.indicatorTextRect.height()) / 2)) + 1;
        }
        paint.setColor(this.indicatorTextColor);
        canvas.drawText(str, iWidth, iHeight, paint);
    }

    protected void onDrawThumb(Canvas canvas) {
        Bitmap bitmap = this.thumbInactivatedBitmap;
        if (bitmap != null && !this.isActivate) {
            canvas.drawBitmap(bitmap, 0.0f, this.rangeSeekBar.getProgressTop() + ((this.rangeSeekBar.getProgressHeight() - this.scaleThumbHeight) / 2.0f), (Paint) null);
            return;
        }
        Bitmap bitmap2 = this.thumbBitmap;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, this.rangeSeekBar.getProgressTop() + ((this.rangeSeekBar.getProgressHeight() - this.scaleThumbHeight) / 2.0f), (Paint) null);
        }
    }

    protected void onSizeChanged(int i7, int i8) {
        initVariables();
        initBitmap();
        float f7 = i7;
        this.left = (int) (f7 - (getThumbScaleWidth() / 2.0f));
        this.right = (int) (f7 + (getThumbScaleWidth() / 2.0f));
        this.f44941top = i8 - (getThumbHeight() / 2);
        this.bottom = i8 + (getThumbHeight() / 2);
    }

    public void resetThumb() {
        this.scaleThumbWidth = getThumbWidth();
        this.scaleThumbHeight = getThumbHeight();
        int progressBottom = this.rangeSeekBar.getProgressBottom();
        int i7 = this.scaleThumbHeight;
        this.f44941top = progressBottom - (i7 / 2);
        this.bottom = progressBottom + (i7 / 2);
        setThumbDrawableId(this.thumbDrawableId, this.scaleThumbWidth, i7);
    }

    public void scaleThumb() {
        this.scaleThumbWidth = (int) getThumbScaleWidth();
        this.scaleThumbHeight = (int) getThumbScaleHeight();
        int progressBottom = this.rangeSeekBar.getProgressBottom();
        int i7 = this.scaleThumbHeight;
        this.f44941top = progressBottom - (i7 / 2);
        this.bottom = progressBottom + (i7 / 2);
        setThumbDrawableId(this.thumbDrawableId, this.scaleThumbWidth, i7);
    }

    protected void setActivate(boolean z6) {
        this.isActivate = z6;
    }

    public void setIndicatorArrowSize(int i7) {
        this.indicatorArrowSize = i7;
    }

    public void setIndicatorBackgroundColor(@ColorInt int i7) {
        this.indicatorBackgroundColor = i7;
    }

    public void setIndicatorDrawableId(@DrawableRes int i7) {
        if (i7 != 0) {
            this.indicatorDrawableId = i7;
            this.indicatorBitmap = BitmapFactory.decodeResource(getResources(), i7);
        }
    }

    public void setIndicatorHeight(int i7) {
        this.indicatorHeight = i7;
    }

    public void setIndicatorMargin(int i7) {
        this.indicatorMargin = i7;
    }

    public void setIndicatorPaddingBottom(int i7) {
        this.indicatorPaddingBottom = i7;
    }

    public void setIndicatorPaddingLeft(int i7) {
        this.indicatorPaddingLeft = i7;
    }

    public void setIndicatorPaddingRight(int i7) {
        this.indicatorPaddingRight = i7;
    }

    public void setIndicatorPaddingTop(int i7) {
        this.indicatorPaddingTop = i7;
    }

    public void setIndicatorRadius(float f7) {
        this.indicatorRadius = f7;
    }

    public void setIndicatorShowMode(@IndicatorModeDef int i7) {
        this.indicatorShowMode = i7;
    }

    public void setIndicatorText(String str) {
        this.userText2Draw = str;
    }

    public void setIndicatorTextColor(@ColorInt int i7) {
        this.indicatorTextColor = i7;
    }

    public void setIndicatorTextDecimalFormat(String str) {
        this.indicatorTextDecimalFormat = new DecimalFormat(str);
    }

    public void setIndicatorTextSize(int i7) {
        this.indicatorTextSize = i7;
    }

    public void setIndicatorTextStringFormat(String str) {
        this.indicatorTextStringFormat = str;
    }

    public void setIndicatorWidth(int i7) {
        this.indicatorWidth = i7;
    }

    protected void setShowIndicatorEnable(boolean z6) {
        int i7 = this.indicatorShowMode;
        if (i7 == 0) {
            this.isShowIndicator = z6;
            return;
        }
        if (i7 == 1) {
            this.isShowIndicator = false;
        } else if (i7 == 2 || i7 == 3) {
            this.isShowIndicator = true;
        }
    }

    public void setThumbDrawableId(@DrawableRes int i7, int i8, int i9) {
        if (i7 == 0 || getResources() == null || i8 <= 0 || i9 <= 0) {
            return;
        }
        this.thumbDrawableId = i7;
        this.thumbBitmap = Utils.drawableToBitmap(i8, i9, getResources().getDrawable(i7, null));
    }

    public void setThumbHeight(int i7) {
        this.thumbHeight = i7;
    }

    public void setThumbInactivatedDrawableId(@DrawableRes int i7, int i8, int i9) {
        if (i7 == 0 || getResources() == null) {
            return;
        }
        this.thumbInactivatedDrawableId = i7;
        this.thumbInactivatedBitmap = Utils.drawableToBitmap(i8, i9, getResources().getDrawable(i7, null));
    }

    public void setThumbWidth(int i7) {
        this.thumbWidth = i7;
    }

    public void setTypeface(Typeface typeface) {
        this.paint.setTypeface(typeface);
    }

    public void setVisible(boolean z6) {
        this.isVisible = z6;
    }

    public void showIndicator(boolean z6) {
        this.isShowIndicator = z6;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005 A[PHI: r0
  0x0005: PHI (r0v2 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0003, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    protected void slide(float f7) {
        float f8 = 0.0f;
        if (f7 < 0.0f) {
            f7 = f8;
        } else {
            f8 = 1.0f;
            if (f7 > 1.0f) {
                f7 = f8;
            }
        }
        this.currPercent = f7;
    }

    public void setThumbDrawableId(@DrawableRes int i7) {
        if (this.thumbWidth > 0 && this.thumbHeight > 0) {
            if (i7 == 0 || getResources() == null) {
                return;
            }
            this.thumbDrawableId = i7;
            this.thumbBitmap = Utils.drawableToBitmap(this.thumbWidth, this.thumbHeight, getResources().getDrawable(i7, null));
            return;
        }
        throw new IllegalArgumentException("please set thumbWidth and thumbHeight first!");
    }
}
