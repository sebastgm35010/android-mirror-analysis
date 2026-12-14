package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.lxj.xpopup.util.XPopupUtils;

/* JADX INFO: loaded from: classes5.dex */
public class BubbleLayout extends FrameLayout {
    public int arrowOffset;
    boolean isLookPositionCenter;
    private int mArrowDownLeftRadius;
    private int mArrowDownRightRadius;
    private int mArrowTopLeftRadius;
    private int mArrowTopRightRadius;
    private int mBottom;
    private int mBubbleBgRes;
    private int mBubbleBorderColor;
    private Paint mBubbleBorderPaint;
    private int mBubbleBorderSize;
    private int mBubbleColor;
    private Bitmap mBubbleImageBg;
    private Paint mBubbleImageBgBeforePaint;
    private RectF mBubbleImageBgDstRectF;
    private Paint mBubbleImageBgPaint;
    private Rect mBubbleImageBgSrcRect;
    private int mBubblePadding;
    private int mBubbleRadius;
    private int mHeight;
    private int mLDR;
    private int mLTR;
    private int mLeft;
    private Look mLook;
    public int mLookLength;
    public int mLookPosition;
    public int mLookWidth;
    private Paint mPaint;
    private Path mPath;
    private int mRDR;
    private int mRTR;
    private int mRight;
    private int mShadowColor;
    private int mShadowRadius;
    private int mShadowX;
    private int mShadowY;
    private int mTop;
    private int mWidth;

    /* JADX INFO: renamed from: com.lxj.xpopup.widget.BubbleLayout$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look;

        static {
            int[] iArr = new int[Look.values().length];
            $SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look = iArr;
            try {
                iArr[Look.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[Look.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[Look.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[Look.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum Look {
        LEFT(1),
        TOP(2),
        RIGHT(3),
        BOTTOM(4);

        int value;

        Look(int i7) {
            this.value = i7;
        }

        public static Look getType(int i7) {
            Look look = BOTTOM;
            if (i7 == 1) {
                return LEFT;
            }
            if (i7 != 2) {
                return i7 != 3 ? look : RIGHT;
            }
            return TOP;
        }
    }

    public BubbleLayout(Context context) {
        this(context, null);
    }

    private void initAttr() {
        this.mLook = Look.BOTTOM;
        this.mLookPosition = 0;
        this.mLookWidth = XPopupUtils.dp2px(getContext(), 10.0f);
        this.mLookLength = XPopupUtils.dp2px(getContext(), 9.0f);
        this.mShadowRadius = 0;
        this.mShadowX = 0;
        this.mShadowY = 0;
        this.mBubbleRadius = XPopupUtils.dp2px(getContext(), 8.0f);
        this.mLTR = -1;
        this.mRTR = -1;
        this.mRDR = -1;
        this.mLDR = -1;
        this.mArrowTopLeftRadius = XPopupUtils.dp2px(getContext(), 1.0f);
        this.mArrowTopRightRadius = XPopupUtils.dp2px(getContext(), 1.0f);
        this.mArrowDownLeftRadius = XPopupUtils.dp2px(getContext(), 1.0f);
        this.mArrowDownRightRadius = XPopupUtils.dp2px(getContext(), 1.0f);
        this.mBubblePadding = XPopupUtils.dp2px(getContext(), 0.0f);
        this.mShadowColor = -12303292;
        this.mBubbleColor = Color.parseColor("#3b3c3d");
        this.mBubbleBorderColor = 0;
        this.mBubbleBorderSize = 0;
    }

    private void initData() {
        int i7;
        int i8;
        initPadding();
        if (this.isLookPositionCenter) {
            Look look = this.mLook;
            if (look == Look.LEFT || look == Look.RIGHT) {
                i7 = this.mHeight / 2;
                i8 = this.mLookLength;
            } else {
                i7 = this.mWidth / 2;
                i8 = this.mLookWidth;
            }
            this.mLookPosition = i7 - (i8 / 2);
        }
        this.mLookPosition += this.arrowOffset;
        this.mPaint.setShadowLayer(this.mShadowRadius, this.mShadowX, this.mShadowY, this.mShadowColor);
        this.mBubbleBorderPaint.setColor(this.mBubbleBorderColor);
        this.mBubbleBorderPaint.setStrokeWidth(this.mBubbleBorderSize);
        this.mBubbleBorderPaint.setStyle(Paint.Style.STROKE);
        int i9 = this.mShadowRadius;
        int i10 = this.mShadowX;
        int i11 = (i10 < 0 ? -i10 : 0) + i9;
        Look look2 = this.mLook;
        this.mLeft = i11 + (look2 == Look.LEFT ? this.mLookLength : 0);
        int i12 = this.mShadowY;
        this.mTop = (i12 < 0 ? -i12 : 0) + i9 + (look2 == Look.TOP ? this.mLookLength : 0);
        this.mRight = ((this.mWidth - i9) + (i10 > 0 ? -i10 : 0)) - (look2 == Look.RIGHT ? this.mLookLength : 0);
        this.mBottom = ((this.mHeight - i9) + (i12 > 0 ? -i12 : 0)) - (look2 == Look.BOTTOM ? this.mLookLength : 0);
        this.mPaint.setColor(this.mBubbleColor);
        this.mPath.reset();
        int i13 = this.mLookPosition;
        int i14 = this.mLookLength + i13;
        int i15 = this.mBottom;
        if (i14 > i15) {
            i13 = i15 - this.mLookWidth;
        }
        int iMax = Math.max(i13, this.mShadowRadius);
        int i16 = this.mLookPosition;
        int i17 = this.mLookLength + i16;
        int i18 = this.mRight;
        if (i17 > i18) {
            i16 = i18 - this.mLookWidth;
        }
        int iMax2 = Math.max(i16, this.mShadowRadius);
        int i19 = AnonymousClass1.$SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[this.mLook.ordinal()];
        if (i19 == 1) {
            int ldr = getLDR();
            int i20 = this.mArrowDownRightRadius;
            if (iMax2 >= ldr + i20) {
                this.mPath.moveTo(iMax2 - i20, this.mBottom);
                Path path = this.mPath;
                int i21 = this.mArrowDownRightRadius;
                int i22 = this.mLookWidth;
                float f7 = ((i22 / 2.0f) - this.mArrowTopRightRadius) + i21;
                int i23 = this.mLookLength;
                path.rCubicTo(i21, 0.0f, f7, i23, (i22 / 2.0f) + i21, i23);
            } else {
                this.mPath.moveTo(iMax2 + (this.mLookWidth / 2.0f), this.mBottom + this.mLookLength);
            }
            int i24 = this.mLookWidth + iMax2;
            int rdr = this.mRight - getRDR();
            int i25 = this.mArrowDownLeftRadius;
            if (i24 < rdr - i25) {
                Path path2 = this.mPath;
                float f8 = this.mArrowTopLeftRadius;
                int i26 = this.mLookWidth;
                int i27 = this.mLookLength;
                path2.rCubicTo(f8, 0.0f, i26 / 2.0f, -i27, (i26 / 2.0f) + i25, -i27);
                this.mPath.lineTo(this.mRight - getRDR(), this.mBottom);
            }
            Path path3 = this.mPath;
            int i28 = this.mRight;
            int i29 = this.mBottom;
            path3.quadTo(i28, i29, i28, i29 - getRDR());
            this.mPath.lineTo(this.mRight, this.mTop + getRTR());
            Path path4 = this.mPath;
            int i30 = this.mRight;
            path4.quadTo(i30, this.mTop, i30 - getRTR(), this.mTop);
            this.mPath.lineTo(this.mLeft + getLTR(), this.mTop);
            Path path5 = this.mPath;
            int i31 = this.mLeft;
            int i32 = this.mTop;
            path5.quadTo(i31, i32, i31, i32 + getLTR());
            this.mPath.lineTo(this.mLeft, this.mBottom - getLDR());
            if (iMax2 >= getLDR() + this.mArrowDownRightRadius) {
                Path path6 = this.mPath;
                int i33 = this.mLeft;
                path6.quadTo(i33, this.mBottom, i33 + getLDR(), this.mBottom);
            } else {
                Path path7 = this.mPath;
                float f9 = this.mLeft;
                int i34 = this.mBottom;
                path7.quadTo(f9, i34, iMax2 + (this.mLookWidth / 2.0f), i34 + this.mLookLength);
            }
        } else if (i19 == 2) {
            int ltr = getLTR();
            int i35 = this.mArrowDownLeftRadius;
            if (iMax2 >= ltr + i35) {
                this.mPath.moveTo(iMax2 - i35, this.mTop);
                Path path8 = this.mPath;
                int i36 = this.mArrowDownLeftRadius;
                int i37 = this.mLookWidth;
                float f10 = ((i37 / 2.0f) - this.mArrowTopLeftRadius) + i36;
                int i38 = this.mLookLength;
                path8.rCubicTo(i36, 0.0f, f10, -i38, (i37 / 2.0f) + i36, -i38);
            } else {
                this.mPath.moveTo(iMax2 + (this.mLookWidth / 2.0f), this.mTop - this.mLookLength);
            }
            int i39 = this.mLookWidth + iMax2;
            int rtr = this.mRight - getRTR();
            int i40 = this.mArrowDownRightRadius;
            if (i39 < rtr - i40) {
                Path path9 = this.mPath;
                float f11 = this.mArrowTopRightRadius;
                int i41 = this.mLookWidth;
                int i42 = this.mLookLength;
                path9.rCubicTo(f11, 0.0f, i41 / 2.0f, i42, (i41 / 2.0f) + i40, i42);
                this.mPath.lineTo(this.mRight - getRTR(), this.mTop);
            }
            Path path10 = this.mPath;
            int i43 = this.mRight;
            int i44 = this.mTop;
            path10.quadTo(i43, i44, i43, i44 + getRTR());
            this.mPath.lineTo(this.mRight, this.mBottom - getRDR());
            Path path11 = this.mPath;
            int i45 = this.mRight;
            path11.quadTo(i45, this.mBottom, i45 - getRDR(), this.mBottom);
            this.mPath.lineTo(this.mLeft + getLDR(), this.mBottom);
            Path path12 = this.mPath;
            int i46 = this.mLeft;
            int i47 = this.mBottom;
            path12.quadTo(i46, i47, i46, i47 - getLDR());
            this.mPath.lineTo(this.mLeft, this.mTop + getLTR());
            if (iMax2 >= getLTR() + this.mArrowDownLeftRadius) {
                Path path13 = this.mPath;
                int i48 = this.mLeft;
                path13.quadTo(i48, this.mTop, i48 + getLTR(), this.mTop);
            } else {
                Path path14 = this.mPath;
                float f12 = this.mLeft;
                int i49 = this.mTop;
                path14.quadTo(f12, i49, iMax2 + (this.mLookWidth / 2.0f), i49 - this.mLookLength);
            }
        } else if (i19 == 3) {
            int ltr2 = getLTR();
            int i50 = this.mArrowDownRightRadius;
            if (iMax >= ltr2 + i50) {
                this.mPath.moveTo(this.mLeft, iMax - i50);
                Path path15 = this.mPath;
                int i51 = this.mArrowDownRightRadius;
                int i52 = this.mLookLength;
                int i53 = this.mLookWidth;
                path15.rCubicTo(0.0f, i51, -i52, ((i53 / 2.0f) - this.mArrowTopRightRadius) + i51, -i52, (i53 / 2.0f) + i51);
            } else {
                this.mPath.moveTo(this.mLeft - this.mLookLength, iMax + (this.mLookWidth / 2.0f));
            }
            int i54 = this.mLookWidth + iMax;
            int ldr2 = this.mBottom - getLDR();
            int i55 = this.mArrowDownLeftRadius;
            if (i54 < ldr2 - i55) {
                Path path16 = this.mPath;
                float f13 = this.mArrowTopLeftRadius;
                int i56 = this.mLookLength;
                int i57 = this.mLookWidth;
                path16.rCubicTo(0.0f, f13, i56, i57 / 2.0f, i56, (i57 / 2.0f) + i55);
                this.mPath.lineTo(this.mLeft, this.mBottom - getLDR());
            }
            Path path17 = this.mPath;
            int i58 = this.mLeft;
            path17.quadTo(i58, this.mBottom, i58 + getLDR(), this.mBottom);
            this.mPath.lineTo(this.mRight - getRDR(), this.mBottom);
            Path path18 = this.mPath;
            int i59 = this.mRight;
            int i60 = this.mBottom;
            path18.quadTo(i59, i60, i59, i60 - getRDR());
            this.mPath.lineTo(this.mRight, this.mTop + getRTR());
            Path path19 = this.mPath;
            int i61 = this.mRight;
            path19.quadTo(i61, this.mTop, i61 - getRTR(), this.mTop);
            this.mPath.lineTo(this.mLeft + getLTR(), this.mTop);
            if (iMax >= getLTR() + this.mArrowDownRightRadius) {
                Path path20 = this.mPath;
                int i62 = this.mLeft;
                int i63 = this.mTop;
                path20.quadTo(i62, i63, i62, i63 + getLTR());
            } else {
                Path path21 = this.mPath;
                int i64 = this.mLeft;
                path21.quadTo(i64, this.mTop, i64 - this.mLookLength, iMax + (this.mLookWidth / 2.0f));
            }
        } else if (i19 == 4) {
            int rtr2 = getRTR();
            int i65 = this.mArrowDownLeftRadius;
            if (iMax >= rtr2 + i65) {
                this.mPath.moveTo(this.mRight, iMax - i65);
                Path path22 = this.mPath;
                int i66 = this.mArrowDownLeftRadius;
                int i67 = this.mLookLength;
                int i68 = this.mLookWidth;
                path22.rCubicTo(0.0f, i66, i67, ((i68 / 2.0f) - this.mArrowTopLeftRadius) + i66, i67, (i68 / 2.0f) + i66);
            } else {
                this.mPath.moveTo(this.mRight + this.mLookLength, iMax + (this.mLookWidth / 2.0f));
            }
            int i69 = this.mLookWidth + iMax;
            int rdr2 = this.mBottom - getRDR();
            int i70 = this.mArrowDownRightRadius;
            if (i69 < rdr2 - i70) {
                Path path23 = this.mPath;
                float f14 = this.mArrowTopRightRadius;
                int i71 = this.mLookLength;
                int i72 = this.mLookWidth;
                path23.rCubicTo(0.0f, f14, -i71, i72 / 2.0f, -i71, (i72 / 2.0f) + i70);
                this.mPath.lineTo(this.mRight, this.mBottom - getRDR());
            }
            Path path24 = this.mPath;
            int i73 = this.mRight;
            path24.quadTo(i73, this.mBottom, i73 - getRDR(), this.mBottom);
            this.mPath.lineTo(this.mLeft + getLDR(), this.mBottom);
            Path path25 = this.mPath;
            int i74 = this.mLeft;
            int i75 = this.mBottom;
            path25.quadTo(i74, i75, i74, i75 - getLDR());
            this.mPath.lineTo(this.mLeft, this.mTop + getLTR());
            Path path26 = this.mPath;
            int i76 = this.mLeft;
            path26.quadTo(i76, this.mTop, i76 + getLTR(), this.mTop);
            this.mPath.lineTo(this.mRight - getRTR(), this.mTop);
            if (iMax >= getRTR() + this.mArrowDownLeftRadius) {
                Path path27 = this.mPath;
                int i77 = this.mRight;
                int i78 = this.mTop;
                path27.quadTo(i77, i78, i77, i78 + getRTR());
            } else {
                Path path28 = this.mPath;
                int i79 = this.mRight;
                path28.quadTo(i79, this.mTop, i79 + this.mLookLength, iMax + (this.mLookWidth / 2.0f));
            }
        }
        this.mPath.close();
    }

    public int getArrowDownLeftRadius() {
        return this.mArrowDownLeftRadius;
    }

    public int getArrowDownRightRadius() {
        return this.mArrowDownRightRadius;
    }

    public int getArrowTopLeftRadius() {
        return this.mArrowTopLeftRadius;
    }

    public int getArrowTopRightRadius() {
        return this.mArrowTopRightRadius;
    }

    public int getBubbleColor() {
        return this.mBubbleColor;
    }

    public int getBubbleRadius() {
        return this.mBubbleRadius;
    }

    public int getLDR() {
        int i7 = this.mLDR;
        return i7 == -1 ? this.mBubbleRadius : i7;
    }

    public int getLTR() {
        int i7 = this.mLTR;
        return i7 == -1 ? this.mBubbleRadius : i7;
    }

    public Look getLook() {
        return this.mLook;
    }

    public int getLookLength() {
        return this.mLookLength;
    }

    public int getLookPosition() {
        return this.mLookPosition;
    }

    public int getLookWidth() {
        return this.mLookWidth;
    }

    public Paint getPaint() {
        return this.mPaint;
    }

    public Path getPath() {
        return this.mPath;
    }

    public int getRDR() {
        int i7 = this.mRDR;
        return i7 == -1 ? this.mBubbleRadius : i7;
    }

    public int getRTR() {
        int i7 = this.mRTR;
        return i7 == -1 ? this.mBubbleRadius : i7;
    }

    public int getShadowColor() {
        return this.mShadowColor;
    }

    public int getShadowRadius() {
        return this.mShadowRadius;
    }

    public int getShadowX() {
        return this.mShadowX;
    }

    public int getShadowY() {
        return this.mShadowY;
    }

    public void initPadding() {
        int i7 = this.mBubblePadding + this.mShadowRadius;
        int i8 = AnonymousClass1.$SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[this.mLook.ordinal()];
        if (i8 == 1) {
            setPadding(i7, i7, this.mShadowX + i7, this.mLookLength + i7 + this.mShadowY);
            return;
        }
        if (i8 == 2) {
            setPadding(i7, this.mLookLength + i7, this.mShadowX + i7, this.mShadowY + i7);
        } else if (i8 == 3) {
            setPadding(this.mLookLength + i7, i7, this.mShadowX + i7, this.mShadowY + i7);
        } else {
            if (i8 != 4) {
                return;
            }
            setPadding(i7, i7, this.mLookLength + i7 + this.mShadowX, this.mShadowY + i7);
        }
    }

    @Override // android.view.View
    public void invalidate() {
        initData();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.mPath, this.mPaint);
        if (this.mBubbleImageBg != null) {
            this.mPath.computeBounds(this.mBubbleImageBgDstRectF, true);
            int iSaveLayer = canvas.saveLayer(this.mBubbleImageBgDstRectF, null, 31);
            canvas.drawPath(this.mPath, this.mBubbleImageBgBeforePaint);
            float fWidth = this.mBubbleImageBgDstRectF.width() / this.mBubbleImageBgDstRectF.height();
            if (fWidth > (this.mBubbleImageBg.getWidth() * 1.0f) / this.mBubbleImageBg.getHeight()) {
                int height = (int) ((this.mBubbleImageBg.getHeight() - (this.mBubbleImageBg.getWidth() / fWidth)) / 2.0f);
                this.mBubbleImageBgSrcRect.set(0, height, this.mBubbleImageBg.getWidth(), ((int) (this.mBubbleImageBg.getWidth() / fWidth)) + height);
            } else {
                int width = (int) ((this.mBubbleImageBg.getWidth() - (this.mBubbleImageBg.getHeight() * fWidth)) / 2.0f);
                this.mBubbleImageBgSrcRect.set(width, 0, ((int) (this.mBubbleImageBg.getHeight() * fWidth)) + width, this.mBubbleImageBg.getHeight());
            }
            canvas.drawBitmap(this.mBubbleImageBg, this.mBubbleImageBgSrcRect, this.mBubbleImageBgDstRectF, this.mBubbleImageBgPaint);
            canvas.restoreToCount(iSaveLayer);
        }
        if (this.mBubbleBorderSize != 0) {
            canvas.drawPath(this.mPath, this.mBubbleBorderPaint);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.mLookPosition = bundle.getInt("mLookPosition");
        this.mLookWidth = bundle.getInt("mLookWidth");
        this.mLookLength = bundle.getInt("mLookLength");
        this.mShadowColor = bundle.getInt("mShadowColor");
        this.mShadowRadius = bundle.getInt("mShadowRadius");
        this.mShadowX = bundle.getInt("mShadowX");
        this.mShadowY = bundle.getInt("mShadowY");
        this.mBubbleRadius = bundle.getInt("mBubbleRadius");
        this.mLTR = bundle.getInt("mLTR");
        this.mRTR = bundle.getInt("mRTR");
        this.mRDR = bundle.getInt("mRDR");
        this.mLDR = bundle.getInt("mLDR");
        this.mBubblePadding = bundle.getInt("mBubblePadding");
        this.mArrowTopLeftRadius = bundle.getInt("mArrowTopLeftRadius");
        this.mArrowTopRightRadius = bundle.getInt("mArrowTopRightRadius");
        this.mArrowDownLeftRadius = bundle.getInt("mArrowDownLeftRadius");
        this.mArrowDownRightRadius = bundle.getInt("mArrowDownRightRadius");
        this.mWidth = bundle.getInt("mWidth");
        this.mHeight = bundle.getInt("mHeight");
        this.mLeft = bundle.getInt("mLeft");
        this.mTop = bundle.getInt("mTop");
        this.mRight = bundle.getInt("mRight");
        this.mBottom = bundle.getInt("mBottom");
        int i7 = bundle.getInt("mBubbleBgRes");
        this.mBubbleBgRes = i7;
        if (i7 != -1) {
            this.mBubbleImageBg = BitmapFactory.decodeResource(getResources(), this.mBubbleBgRes);
        }
        this.mBubbleBorderSize = bundle.getInt("mBubbleBorderSize");
        this.mBubbleBorderColor = bundle.getInt("mBubbleBorderColor");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mLookPosition", this.mLookPosition);
        bundle.putInt("mLookWidth", this.mLookWidth);
        bundle.putInt("mLookLength", this.mLookLength);
        bundle.putInt("mShadowColor", this.mShadowColor);
        bundle.putInt("mShadowRadius", this.mShadowRadius);
        bundle.putInt("mShadowX", this.mShadowX);
        bundle.putInt("mShadowY", this.mShadowY);
        bundle.putInt("mBubbleRadius", this.mBubbleRadius);
        bundle.putInt("mLTR", this.mLTR);
        bundle.putInt("mRTR", this.mRTR);
        bundle.putInt("mRDR", this.mRDR);
        bundle.putInt("mLDR", this.mLDR);
        bundle.putInt("mBubblePadding", this.mBubblePadding);
        bundle.putInt("mArrowTopLeftRadius", this.mArrowTopLeftRadius);
        bundle.putInt("mArrowTopRightRadius", this.mArrowTopRightRadius);
        bundle.putInt("mArrowDownLeftRadius", this.mArrowDownLeftRadius);
        bundle.putInt("mArrowDownRightRadius", this.mArrowDownRightRadius);
        bundle.putInt("mWidth", this.mWidth);
        bundle.putInt("mHeight", this.mHeight);
        bundle.putInt("mLeft", this.mLeft);
        bundle.putInt("mTop", this.mTop);
        bundle.putInt("mRight", this.mRight);
        bundle.putInt("mBottom", this.mBottom);
        bundle.putInt("mBubbleBgRes", this.mBubbleBgRes);
        bundle.putInt("mBubbleBorderColor", this.mBubbleBorderColor);
        bundle.putInt("mBubbleBorderSize", this.mBubbleBorderSize);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.mWidth = i7;
        this.mHeight = i8;
        initData();
    }

    @Override // android.view.View
    public void postInvalidate() {
        initData();
        super.postInvalidate();
    }

    public void setArrowDownLeftRadius(int i7) {
        this.mArrowDownLeftRadius = i7;
    }

    public void setArrowDownRightRadius(int i7) {
        this.mArrowDownRightRadius = i7;
    }

    public void setArrowRadius(int i7) {
        setArrowDownLeftRadius(i7);
        setArrowDownRightRadius(i7);
        setArrowTopLeftRadius(i7);
        setArrowTopRightRadius(i7);
    }

    public void setArrowTopLeftRadius(int i7) {
        this.mArrowTopLeftRadius = i7;
    }

    public void setArrowTopRightRadius(int i7) {
        this.mArrowTopRightRadius = i7;
    }

    public void setBubbleBorderColor(int i7) {
        this.mBubbleBorderColor = i7;
    }

    public void setBubbleBorderSize(int i7) {
        this.mBubbleBorderSize = i7;
    }

    public void setBubbleColor(int i7) {
        this.mBubbleColor = i7;
    }

    public void setBubbleImageBg(Bitmap bitmap) {
        this.mBubbleImageBg = bitmap;
    }

    public void setBubbleImageBgRes(int i7) {
        this.mBubbleImageBg = BitmapFactory.decodeResource(getResources(), i7);
    }

    public void setBubblePadding(int i7) {
        this.mBubblePadding = i7;
    }

    public void setBubbleRadius(int i7) {
        this.mBubbleRadius = i7;
    }

    public void setLDR(int i7) {
        this.mLDR = i7;
    }

    public void setLTR(int i7) {
        this.mLTR = i7;
    }

    public void setLook(Look look) {
        this.mLook = look;
        initPadding();
    }

    public void setLookLength(int i7) {
        this.mLookLength = i7;
        initPadding();
    }

    public void setLookPosition(int i7) {
        this.mLookPosition = i7;
    }

    public void setLookPositionCenter(boolean z6) {
        this.isLookPositionCenter = z6;
    }

    public void setLookWidth(int i7) {
        this.mLookWidth = i7;
    }

    public void setRDR(int i7) {
        this.mRDR = i7;
    }

    public void setRTR(int i7) {
        this.mRTR = i7;
    }

    public void setShadowColor(int i7) {
        this.mShadowColor = i7;
    }

    public void setShadowRadius(int i7) {
        this.mShadowRadius = i7;
    }

    public void setShadowX(int i7) {
        this.mShadowX = i7;
    }

    public void setShadowY(int i7) {
        this.mShadowY = i7;
    }

    public BubbleLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mLDR = -1;
        this.mBubbleBgRes = -1;
        this.mBubbleImageBg = null;
        this.mBubbleImageBgDstRectF = new RectF();
        this.mBubbleImageBgSrcRect = new Rect();
        this.mBubbleImageBgPaint = new Paint(5);
        this.mBubbleImageBgBeforePaint = new Paint(5);
        this.mBubbleBorderColor = ViewCompat.MEASURED_STATE_MASK;
        this.mBubbleBorderSize = 0;
        this.mBubbleBorderPaint = new Paint(5);
        this.arrowOffset = 0;
        setLayerType(1, null);
        setWillNotDraw(false);
        initAttr();
        Paint paint = new Paint(5);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mPath = new Path();
        this.mBubbleImageBgPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }
}
