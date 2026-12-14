package com.airbnb.lottie.animation.content;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RoundedCornersContent implements ShapeModifierContent, BaseKeyframeAnimation.AnimationListener {
    private static final float ROUNDED_CORNER_MAGIC_NUMBER = 0.5519f;
    private final LottieDrawable lottieDrawable;
    private final String name;
    private final BaseKeyframeAnimation<Float, Float> roundedCorners;

    @Nullable
    private ShapeData shapeData;

    public RoundedCornersContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RoundedCorners roundedCorners) {
        this.lottieDrawable = lottieDrawable;
        this.name = roundedCorners.getName();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation = roundedCorners.getCornerRadius().createAnimation();
        this.roundedCorners = baseKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseKeyframeAnimationCreateAnimation.addUpdateListener(this);
    }

    private static int floorDiv(int i7, int i8) {
        int i9 = i7 / i8;
        return ((i7 ^ i8) >= 0 || i8 * i9 == i7) ? i9 : i9 - 1;
    }

    private static int floorMod(int i7, int i8) {
        return i7 - (floorDiv(i7, i8) * i8);
    }

    @NonNull
    private ShapeData getShapeData(ShapeData shapeData) {
        List<CubicCurveData> curves = shapeData.getCurves();
        boolean zIsClosed = shapeData.isClosed();
        int size = curves.size() - 1;
        int i7 = 0;
        while (size >= 0) {
            CubicCurveData cubicCurveData = curves.get(size);
            CubicCurveData cubicCurveData2 = curves.get(floorMod(size - 1, curves.size()));
            PointF vertex = (size != 0 || zIsClosed) ? cubicCurveData2.getVertex() : shapeData.getInitialPoint();
            i7 = (((size != 0 || zIsClosed) ? cubicCurveData2.getControlPoint2() : vertex).equals(vertex) && cubicCurveData.getControlPoint1().equals(vertex) && !(!shapeData.isClosed() && size == 0 && size == curves.size() - 1)) ? i7 + 2 : i7 + 1;
            size--;
        }
        ShapeData shapeData2 = this.shapeData;
        if (shapeData2 == null || shapeData2.getCurves().size() != i7) {
            ArrayList arrayList = new ArrayList(i7);
            for (int i8 = 0; i8 < i7; i8++) {
                arrayList.add(new CubicCurveData());
            }
            this.shapeData = new ShapeData(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.shapeData.setClosed(zIsClosed);
        return this.shapeData;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    public BaseKeyframeAnimation<Float, Float> getRoundedCorners() {
        return this.roundedCorners;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    @Override // com.airbnb.lottie.animation.content.ShapeModifierContent
    public ShapeData modifyShape(ShapeData shapeData) {
        boolean z6;
        List<CubicCurveData> curves = shapeData.getCurves();
        if (curves.size() <= 2) {
            return shapeData;
        }
        float fFloatValue = this.roundedCorners.getValue().floatValue();
        if (fFloatValue == 0.0f) {
            return shapeData;
        }
        ShapeData shapeData2 = getShapeData(shapeData);
        shapeData2.setInitialPoint(shapeData.getInitialPoint().x, shapeData.getInitialPoint().y);
        List<CubicCurveData> curves2 = shapeData2.getCurves();
        boolean zIsClosed = shapeData.isClosed();
        int i7 = 0;
        int i8 = 0;
        while (i7 < curves.size()) {
            CubicCurveData cubicCurveData = curves.get(i7);
            CubicCurveData cubicCurveData2 = curves.get(floorMod(i7 - 1, curves.size()));
            CubicCurveData cubicCurveData3 = curves.get(floorMod(i7 - 2, curves.size()));
            PointF vertex = (i7 != 0 || zIsClosed) ? cubicCurveData2.getVertex() : shapeData.getInitialPoint();
            PointF controlPoint2 = (i7 != 0 || zIsClosed) ? cubicCurveData2.getControlPoint2() : vertex;
            PointF controlPoint1 = cubicCurveData.getControlPoint1();
            PointF vertex2 = cubicCurveData3.getVertex();
            PointF vertex3 = cubicCurveData.getVertex();
            if (!shapeData.isClosed() && i7 == 0) {
                z6 = i7 == curves.size() + (-1);
            }
            if (controlPoint2.equals(vertex) && controlPoint1.equals(vertex) && !z6) {
                float f7 = vertex.x;
                float f8 = f7 - vertex2.x;
                float f9 = vertex.y;
                float f10 = f9 - vertex2.y;
                float f11 = vertex3.x - f7;
                float f12 = vertex3.y - f9;
                float fHypot = (float) Math.hypot(f8, f10);
                float fHypot2 = (float) Math.hypot(f11, f12);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f13 = vertex.x;
                float f14 = ((vertex2.x - f13) * fMin) + f13;
                float f15 = vertex.y;
                float f16 = ((vertex2.y - f15) * fMin) + f15;
                float f17 = ((vertex3.x - f13) * fMin2) + f13;
                float f18 = ((vertex3.y - f15) * fMin2) + f15;
                float f19 = f14 - ((f14 - f13) * ROUNDED_CORNER_MAGIC_NUMBER);
                float f20 = f16 - ((f16 - f15) * ROUNDED_CORNER_MAGIC_NUMBER);
                float f21 = f17 - ((f17 - f13) * ROUNDED_CORNER_MAGIC_NUMBER);
                float f22 = f18 - ((f18 - f15) * ROUNDED_CORNER_MAGIC_NUMBER);
                CubicCurveData cubicCurveData4 = curves2.get(floorMod(i8 - 1, curves2.size()));
                CubicCurveData cubicCurveData5 = curves2.get(i8);
                cubicCurveData4.setControlPoint2(f14, f16);
                cubicCurveData4.setVertex(f14, f16);
                if (i7 == 0) {
                    shapeData2.setInitialPoint(f14, f16);
                }
                cubicCurveData5.setControlPoint1(f19, f20);
                CubicCurveData cubicCurveData6 = curves2.get(i8 + 1);
                cubicCurveData5.setControlPoint2(f21, f22);
                cubicCurveData5.setVertex(f17, f18);
                cubicCurveData6.setControlPoint1(f17, f18);
                i8 += 2;
            } else {
                CubicCurveData cubicCurveData7 = curves2.get(floorMod(i8 - 1, curves2.size()));
                CubicCurveData cubicCurveData8 = curves2.get(i8);
                cubicCurveData7.setControlPoint2(cubicCurveData2.getControlPoint2().x, cubicCurveData2.getControlPoint2().y);
                cubicCurveData7.setVertex(cubicCurveData2.getVertex().x, cubicCurveData2.getVertex().y);
                cubicCurveData8.setControlPoint1(cubicCurveData.getControlPoint1().x, cubicCurveData.getControlPoint1().y);
                i8++;
            }
            i7++;
            curves = curves;
        }
        return shapeData2;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
    }
}
