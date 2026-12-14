package com.jaygoo.widget;

import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes5.dex */
public class VerticalSeekBar extends SeekBar {
    private int indicatorTextOrientation;
    VerticalRangeSeekBar verticalSeekBar;

    public VerticalSeekBar(RangeSeekBar rangeSeekBar, AttributeSet attributeSet, boolean z6) {
        super(rangeSeekBar, attributeSet, z6);
        initAttrs(attributeSet);
        this.verticalSeekBar = (VerticalRangeSeekBar) rangeSeekBar;
    }

    private void initAttrs(AttributeSet attributeSet) {
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.VerticalRangeSeekBar);
            this.indicatorTextOrientation = typedArrayObtainStyledAttributes.getInt(R.styleable.VerticalRangeSeekBar_rsb_indicator_text_orientation, 1);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    protected void drawVerticalIndicator(Canvas canvas, Paint paint, String str) {
        paint.setTextSize(getIndicatorTextSize());
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(getIndicatorBackgroundColor());
        int i7 = 0;
        paint.getTextBounds(str, 0, str.length(), this.indicatorTextRect);
        int iHeight = this.indicatorTextRect.height() + getIndicatorPaddingLeft() + getIndicatorPaddingRight();
        if (getIndicatorWidth() > iHeight) {
            iHeight = getIndicatorWidth();
        }
        int iWidth = this.indicatorTextRect.width() + getIndicatorPaddingTop() + getIndicatorPaddingBottom();
        if (getIndicatorHeight() > iWidth) {
            iWidth = getIndicatorHeight();
        }
        Rect rect = this.indicatorRect;
        rect.left = (this.scaleThumbWidth / 2) - (iHeight / 2);
        rect.top = ((this.bottom - iWidth) - this.scaleThumbHeight) - getIndicatorMargin();
        Rect rect2 = this.indicatorRect;
        rect2.right = rect2.left + iHeight;
        int i8 = rect2.top + iWidth;
        rect2.bottom = i8;
        if (this.indicatorBitmap == null) {
            int i9 = this.scaleThumbWidth / 2;
            int indicatorArrowSize = i9 - getIndicatorArrowSize();
            int indicatorArrowSize2 = i8 - getIndicatorArrowSize();
            int indicatorArrowSize3 = getIndicatorArrowSize() + i9;
            this.indicatorArrowPath.reset();
            this.indicatorArrowPath.moveTo(i9, i8);
            float f7 = indicatorArrowSize;
            float f8 = indicatorArrowSize2;
            this.indicatorArrowPath.lineTo(f7, f8);
            this.indicatorArrowPath.lineTo(indicatorArrowSize3, f8);
            this.indicatorArrowPath.close();
            canvas.drawPath(this.indicatorArrowPath, paint);
            this.indicatorRect.bottom -= getIndicatorArrowSize();
            this.indicatorRect.top -= getIndicatorArrowSize();
        }
        int iDp2px = Utils.dp2px(getContext(), 1.0f);
        int iWidth2 = (((this.indicatorRect.width() / 2) - ((int) (this.rangeSeekBar.getProgressWidth() * this.currPercent))) - this.rangeSeekBar.getProgressLeft()) + iDp2px;
        int iWidth3 = (((this.indicatorRect.width() / 2) - ((int) (this.rangeSeekBar.getProgressWidth() * (1.0f - this.currPercent)))) - this.rangeSeekBar.getProgressPaddingRight()) + iDp2px;
        if (iWidth2 > 0) {
            Rect rect3 = this.indicatorRect;
            rect3.left += iWidth2;
            rect3.right += iWidth2;
        } else if (iWidth3 > 0) {
            Rect rect4 = this.indicatorRect;
            rect4.left -= iWidth3;
            rect4.right -= iWidth3;
        }
        Bitmap bitmap = this.indicatorBitmap;
        if (bitmap != null) {
            Utils.drawBitmap(canvas, paint, bitmap, this.indicatorRect);
        } else if (getIndicatorRadius() > 0.0f) {
            canvas.drawRoundRect(new RectF(this.indicatorRect), getIndicatorRadius(), getIndicatorRadius(), paint);
        } else {
            canvas.drawRect(this.indicatorRect, paint);
        }
        Rect rect5 = this.indicatorRect;
        int iWidth4 = ((rect5.left + ((rect5.width() - this.indicatorTextRect.width()) / 2)) + getIndicatorPaddingLeft()) - getIndicatorPaddingRight();
        Rect rect6 = this.indicatorRect;
        int iHeight2 = ((rect6.bottom - ((rect6.height() - this.indicatorTextRect.height()) / 2)) + getIndicatorPaddingTop()) - getIndicatorPaddingBottom();
        paint.setColor(getIndicatorTextColor());
        float f9 = iWidth4;
        float fWidth = (this.indicatorTextRect.width() / 2.0f) + f9;
        float f10 = iHeight2;
        float fHeight = f10 - (this.indicatorTextRect.height() / 2.0f);
        if (this.indicatorTextOrientation == 1) {
            if (this.verticalSeekBar.getOrientation() == 1) {
                i7 = 90;
            } else if (this.verticalSeekBar.getOrientation() == 2) {
                i7 = -90;
            }
        }
        if (i7 != 0) {
            canvas.rotate(i7, fWidth, fHeight);
        }
        canvas.drawText(str, f9, f10, paint);
        if (i7 != 0) {
            canvas.rotate(-i7, fWidth, fHeight);
        }
    }

    public int getIndicatorTextOrientation() {
        return this.indicatorTextOrientation;
    }

    @Override // com.jaygoo.widget.SeekBar
    protected void onDrawIndicator(Canvas canvas, Paint paint, String str) {
        if (str == null) {
            return;
        }
        if (this.indicatorTextOrientation == 1) {
            drawVerticalIndicator(canvas, paint, str);
        } else {
            super.onDrawIndicator(canvas, paint, str);
        }
    }

    public void setIndicatorTextOrientation(int i7) {
        this.indicatorTextOrientation = i7;
    }
}
