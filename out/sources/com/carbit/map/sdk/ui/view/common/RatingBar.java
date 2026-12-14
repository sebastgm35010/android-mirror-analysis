package com.carbit.map.sdk.ui.view.common;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.icu.math.BigDecimal;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class RatingBar extends LinearLayout implements View.OnClickListener {
    private OnRatingChangeListener onRatingChangeListener;
    private float selectStarValue;
    private int starCount;
    private Drawable starEmptyDrawable;
    private Drawable starFillDrawable;
    private Drawable starHalfDrawable;
    private float starImageSize;
    private int starPadding;
    private StepSize stepSize;

    public interface OnRatingChangeListener {
        void onRatingChange(float f7);
    }

    public enum StepSize {
        Half(0),
        Full(1);

        int step;

        StepSize(int i7) {
            this.step = i7;
        }

        public static StepSize fromStep(int i7) {
            for (StepSize stepSize : values()) {
                if (stepSize.step == i7) {
                    return stepSize;
                }
            }
            throw new IllegalArgumentException();
        }
    }

    public RatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RatingBar);
        this.starImageSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.RatingBar_starImageSize, 20.0f);
        this.starPadding = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.RatingBar_starPadding, 0.0f);
        this.selectStarValue = typedArrayObtainStyledAttributes.getFloat(R.styleable.RatingBar_curSelectValue, 1.0f);
        this.stepSize = StepSize.fromStep(typedArrayObtainStyledAttributes.getInt(R.styleable.RatingBar_stepSize, 1));
        this.starCount = typedArrayObtainStyledAttributes.getInteger(R.styleable.RatingBar_allStarsCount, 5);
        this.starEmptyDrawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.RatingBar_starEmpty);
        this.starFillDrawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.RatingBar_starFill);
        this.starHalfDrawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.RatingBar_starHalf);
        float f7 = context.getResources().getDisplayMetrics().density;
        typedArrayObtainStyledAttributes.recycle();
        for (int i7 = 0; i7 < this.starCount; i7++) {
            ImageView starImageView = getStarImageView();
            starImageView.setImageDrawable(this.starEmptyDrawable);
            addView(starImageView);
        }
        setStar(this.selectStarValue);
    }

    private float caculateStarsValue(float f7) {
        float f8 = this.starImageSize + this.starPadding;
        return this.stepSize == StepSize.Half ? (Math.round((f7 * 2.0f) / f8) / 2.0f) + 0.5f : Math.round(f7 / f8);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Math.round(this.starImageSize), Math.round(this.starImageSize));
        layoutParams.setMargins(0, 0, Math.round(this.starPadding), 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageDrawable(this.starEmptyDrawable);
        imageView.setMinimumWidth(10);
        imageView.setMaxHeight(10);
        return imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View rootView = getRootView();
        if (rootView == null || !(rootView instanceof ViewGroup) || !isClickable()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0 && action != 2) {
            return true;
        }
        setStar(caculateStarsValue(motionEvent.getX()));
        return true;
    }

    public void setOnRatingChangedListener(OnRatingChangeListener onRatingChangeListener) {
        this.onRatingChangeListener = onRatingChangeListener;
    }

    @TargetApi(24)
    public void setStar(float f7) {
        if (this.selectStarValue == f7) {
            return;
        }
        int i7 = this.starCount;
        if (f7 >= i7) {
            f7 = i7;
        }
        if (f7 <= 0.0f) {
            f7 = 0.0f;
        }
        Log.i("leeTest-------->", "rating = " + f7);
        OnRatingChangeListener onRatingChangeListener = this.onRatingChangeListener;
        if (onRatingChangeListener != null) {
            onRatingChangeListener.onRatingChange(f7);
        }
        this.selectStarValue = f7;
        int i8 = (int) f7;
        float fFloatValue = new BigDecimal(Float.toString(f7)).subtract(new BigDecimal(Integer.toString(i8))).floatValue();
        for (int i9 = 0; i9 < i8; i9++) {
            ((ImageView) getChildAt(i9)).setImageDrawable(this.starFillDrawable);
        }
        for (int i10 = i8; i10 < this.starCount; i10++) {
            ((ImageView) getChildAt(i10)).setImageDrawable(this.starEmptyDrawable);
        }
        if (fFloatValue > 0.0f) {
            ((ImageView) getChildAt(i8)).setImageDrawable(this.starHalfDrawable);
        }
    }

    public void setStarEmptyDrawable(Drawable drawable) {
        this.starEmptyDrawable = drawable;
    }

    public void setStarFillDrawable(Drawable drawable) {
        this.starFillDrawable = drawable;
    }

    public void setStarHalfDrawable(Drawable drawable) {
        this.starHalfDrawable = drawable;
    }

    public void setStarImageSize(float f7) {
        this.starImageSize = f7;
    }

    public void setStepSize(StepSize stepSize) {
        this.stepSize = stepSize;
    }
}
