package com.carbit.base.ui.binding_adapter;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.databinding.BindingAdapter;
import com.mapbox.common.location.LiveTrackingClientLifecycleMode;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class BackgroundBindingAdapter {
    private static final int INVALID = 0;
    private static final String TAG = "Background";
    private static final int[] TMP_PADDING = new int[4];

    @Target({ElementType.PARAMETER, ElementType.FIELD})
    @Retention(RetentionPolicy.SOURCE)
    @interface DP {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GradientType {
        public static final int LINEAR = 0;
        public static final int RADIAL = 1;
        public static final int SWEEP = 2;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Orientation {
        public static final int BL_TR = 5;
        public static final int BOTTOM_TOP = 4;
        public static final int BR_TL = 3;
        public static final int LEFT_RIGHT = 6;
        public static final int RIGHT_LEFT = 2;
        public static final int TL_BR = 7;
        public static final int TOP_BOTTOM = 0;
        public static final int TR_BL = 1;
    }

    public static class ProxyDrawable extends StateListDrawable {
        private Drawable originDrawable;

        @Override // android.graphics.drawable.StateListDrawable
        public void addState(int[] iArr, Drawable drawable) {
            if (iArr != null && iArr.length == 1 && iArr[0] == 0) {
                this.originDrawable = drawable;
            }
            super.addState(iArr, drawable);
        }

        Drawable getOriginDrawable() {
            return this.originDrawable;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ShapeMode {
        public static final int LINE = 2;
        public static final int OVAL = 1;
        public static final int RECTANGLE = 0;
        public static final int RING = 3;
    }

    public static Drawable create(int i7, @ColorInt Integer num, @ColorInt int i8, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, @ColorInt Integer num2, @ColorInt Integer num3, @ColorInt Integer num4, int i9, int i10, Float f15, Float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25, float f26, float f27) {
        if (i7 == 0 && num == null && i8 == 0 && f7 == 0.0f && f8 == 0.0f && f9 == 0.0f && f10 == 0.0f && f11 == 0.0f && f12 == 0.0f && f13 == 0.0f && f14 == 0.0f && num2 == null && num3 == null && num4 == null && i9 == 0 && i10 == 0 && f15 == null && f16 == null && f17 == 0.0f && f18 == 0.0f && f19 == 0.0f && f20 == 0.0f && f21 == 0.0f && f22 == 0.0f && f23 == 0.0f) {
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (num2 != null && num4 != null) {
            gradientDrawable.setColors(num3 != null ? new int[]{num2.intValue(), num3.intValue(), num4.intValue()} : new int[]{num2.intValue(), num4.intValue()});
            gradientDrawable.setOrientation(mapOrientation(i9));
            gradientDrawable.setGradientType(i10);
            if (i10 == 1) {
                gradientDrawable.setGradientCenter(f15 == null ? 0.5f : f15.floatValue(), f16 != null ? f16.floatValue() : 0.5f);
                gradientDrawable.setGradientRadius(float2int(f17));
            }
        } else if (num != null) {
            gradientDrawable.setColor(num.intValue());
        }
        gradientDrawable.setShape(validShapeMode(i7));
        if (i7 == 3) {
            setRingValue(gradientDrawable, Float.valueOf(f24), Float.valueOf(f25), Float.valueOf(f26), Float.valueOf(f27));
        }
        if (f7 > 0.0f) {
            gradientDrawable.setStroke(float2int(f7), i8, float2int(f8), float2int(f9));
        }
        if (f10 <= 0.0f) {
            gradientDrawable.setCornerRadii(new float[]{float2int(f11), float2int(f11), float2int(f13), float2int(f13), float2int(f14), float2int(f14), float2int(f12), float2int(f12)});
        } else {
            gradientDrawable.setCornerRadius(float2int(f10));
        }
        if (f18 > 0.0f && f19 > 0.0f) {
            gradientDrawable.setSize(float2int(f18), float2int(f19));
        }
        return (f20 == 0.0f && f21 == 0.0f && f22 == 0.0f && f23 == 0.0f) ? gradientDrawable : new InsetDrawable((Drawable) gradientDrawable, float2int(f20), float2int(f21), float2int(f22), float2int(f23));
    }

    private static int float2int(float f7) {
        return (int) f7;
    }

    private static GradientDrawable.Orientation mapOrientation(int i7) {
        switch (i7) {
            case 0:
                return GradientDrawable.Orientation.TOP_BOTTOM;
            case 1:
                return GradientDrawable.Orientation.TR_BL;
            case 2:
                return GradientDrawable.Orientation.RIGHT_LEFT;
            case 3:
                return GradientDrawable.Orientation.BR_TL;
            case 4:
                return GradientDrawable.Orientation.BOTTOM_TOP;
            case 5:
                return GradientDrawable.Orientation.BL_TR;
            case 6:
                return GradientDrawable.Orientation.LEFT_RIGHT;
            case 7:
                return GradientDrawable.Orientation.TL_BR;
            default:
                return GradientDrawable.Orientation.TOP_BOTTOM;
        }
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    private static void setRingValue(GradientDrawable gradientDrawable, Float f7, Float f8, Float f9, Float f10) {
        try {
            Field declaredField = gradientDrawable.getClass().getDeclaredField("mGradientState");
            declaredField.setAccessible(true);
            Class<?> cls = declaredField.get(gradientDrawable).getClass();
            Field declaredField2 = cls.getDeclaredField("mUseLevelForShape");
            declaredField2.setAccessible(true);
            declaredField2.setBoolean(declaredField.get(gradientDrawable), false);
            if (f7 != null) {
                Field declaredField3 = cls.getDeclaredField("mThickness");
                declaredField3.setAccessible(true);
                declaredField3.setInt(declaredField.get(gradientDrawable), float2int(f7.floatValue()));
            }
            if (f8 != null) {
                Field declaredField4 = cls.getDeclaredField("mThicknessRatio");
                declaredField4.setAccessible(true);
                declaredField4.setFloat(declaredField.get(gradientDrawable), float2int(f8.floatValue()));
            }
            if (f9 != null) {
                Field declaredField5 = cls.getDeclaredField("mInnerRadius");
                declaredField5.setAccessible(true);
                declaredField5.setInt(declaredField.get(gradientDrawable), float2int(f9.floatValue()));
            }
            if (f10 != null) {
                Field declaredField6 = cls.getDeclaredField("mInnerRadiusRatio");
                declaredField6.setAccessible(true);
                declaredField6.setFloat(declaredField.get(gradientDrawable), float2int(f10.floatValue()));
            }
        } catch (IllegalAccessException e7) {
            e = e7;
            e.printStackTrace();
        } catch (NoSuchFieldException e8) {
            e = e8;
            e.printStackTrace();
        }
    }

    @BindingAdapter(requireAll = false, value = {"background_shapeMode", "background_solidColor", "background_strokeColor", "background_strokeWidth", "background_strokeDash", "background_strokeDashGap", "background_radius", "background_radiusLT", "background_radiusLB", "background_radiusRT", "background_radiusRB", "background_startColor", "background_centerColor", "background_endColor", "background_orientation", "background_gradientType", "background_radialCenterX", "background_radialCenterY", "background_radialRadius", "background_width", "background_height", "background_marginLeft", "background_marginTop", "background_marginRight", "background_marginBottom", "background_ringThickness", "background_ringThicknessRatio", "background_ringInnerRadius", "background_ringInnerRadiusRatio", "background_checked_shapeMode", "background_checked_solidColor", "background_checked_strokeColor", "background_checked_strokeWidth", "background_checked_strokeDash", "background_checked_strokeDashGap", "background_checked_radius", "background_checked_radiusLT", "background_checked_radiusLB", "background_checked_radiusRT", "background_checked_radiusRB", "background_checked_startColor", "background_checked_centerColor", "background_checked_endColor", "background_checked_orientation", "background_checked_gradientType", "background_checked_radialCenterX", "background_checked_radialCenterY", "background_checked_radialRadius", "background_checked_width", "background_checked_height", "background_checked_marginLeft", "background_checked_marginTop", "background_checked_marginRight", "background_checked_marginBottom", "background_checked_ringThickness", "background_checked_ringThicknessRatio", "background_checked_ringInnerRadius", "background_checked_ringInnerRadiusRatio", "background_checkable_shapeMode", "background_checkable_solidColor", "background_checkable_strokeColor", "background_checkable_strokeWidth", "background_checkable_strokeDash", "background_checkable_strokeDashGap", "background_checkable_radius", "background_checkable_radiusLT", "background_checkable_radiusLB", "background_checkable_radiusRT", "background_checkable_radiusRB", "background_checkable_startColor", "background_checkable_centerColor", "background_checkable_endColor", "background_checkable_orientation", "background_checkable_gradientType", "background_checkable_radialCenterX", "background_checkable_radialCenterY", "background_checkable_radialRadius", "background_checkable_width", "background_checkable_height", "background_checkable_marginLeft", "background_checkable_marginTop", "background_checkable_marginRight", "background_checkable_marginBottom", "background_checkable_ringThickness", "background_checkable_ringThicknessRatio", "background_checkable_ringInnerRadius", "background_checkable_ringInnerRadiusRatio", "background_enabled_shapeMode", "background_enabled_solidColor", "background_enabled_strokeColor", "background_enabled_strokeWidth", "background_enabled_strokeDash", "background_enabled_strokeDashGap", "background_enabled_radius", "background_enabled_radiusLT", "background_enabled_radiusLB", "background_enabled_radiusRT", "background_enabled_radiusRB", "background_enabled_startColor", "background_enabled_centerColor", "background_enabled_endColor", "background_enabled_orientation", "background_enabled_gradientType", "background_enabled_radialCenterX", "background_enabled_radialCenterY", "background_enabled_radialRadius", "background_enabled_width", "background_enabled_height", "background_enabled_marginLeft", "background_enabled_marginTop", "background_enabled_marginRight", "background_enabled_marginBottom", "background_enabled_ringThickness", "background_enabled_ringThicknessRatio", "background_enabled_ringInnerRadius", "background_enabled_ringInnerRadiusRatio", "background_focused_shapeMode", "background_focused_solidColor", "background_focused_strokeColor", "background_focused_strokeWidth", "background_focused_strokeDash", "background_focused_strokeDashGap", "background_focused_radius", "background_focused_radiusLT", "background_focused_radiusLB", "background_focused_radiusRT", "background_focused_radiusRB", "background_focused_startColor", "background_focused_centerColor", "background_focused_endColor", "background_focused_orientation", "background_focused_gradientType", "background_focused_radialCenterX", "background_focused_radialCenterY", "background_focused_radialRadius", "background_focused_width", "background_focused_height", "background_focused_marginLeft", "background_focused_marginTop", "background_focused_marginRight", "background_focused_marginBottom", "background_focused_ringThickness", "background_focused_ringThicknessRatio", "background_focused_ringInnerRadius", "background_focused_ringInnerRadiusRatio", "background_pressed_shapeMode", "background_pressed_solidColor", "background_pressed_strokeColor", "background_pressed_strokeWidth", "background_pressed_strokeDash", "background_pressed_strokeDashGap", "background_pressed_radius", "background_pressed_radiusLT", "background_pressed_radiusLB", "background_pressed_radiusRT", "background_pressed_radiusRB", "background_pressed_startColor", "background_pressed_centerColor", "background_pressed_endColor", "background_pressed_orientation", "background_pressed_gradientType", "background_pressed_radialCenterX", "background_pressed_radialCenterY", "background_pressed_radialRadius", "background_pressed_width", "background_pressed_height", "background_pressed_marginLeft", "background_pressed_marginTop", "background_pressed_marginRight", "background_pressed_marginBottom", "background_pressed_ringThickness", "background_pressed_ringThicknessRatio", "background_pressed_ringInnerRadius", "background_pressed_ringInnerRadiusRatio", "background_selected_shapeMode", "background_selected_solidColor", "background_selected_strokeColor", "background_selected_strokeWidth", "background_selected_strokeDash", "background_selected_strokeDashGap", "background_selected_radius", "background_selected_radiusLT", "background_selected_radiusLB", "background_selected_radiusRT", "background_selected_radiusRB", "background_selected_startColor", "background_selected_centerColor", "background_selected_endColor", "background_selected_orientation", "background_selected_gradientType", "background_selected_radialCenterX", "background_selected_radialCenterY", "background_selected_radialRadius", "background_selected_width", "background_selected_height", "background_selected_marginLeft", "background_selected_marginTop", "background_selected_marginRight", "background_selected_marginBottom", "background_selected_ringThickness", "background_selected_ringThicknessRatio", "background_selected_ringInnerRadius", "background_selected_ringInnerRadiusRatio", LiveTrackingClientLifecycleMode.BACKGROUND, "background_checked", "background_checkable", "background_enabled", "background_focused", "background_pressed", "background_selected"})
    public static void setViewBackground(View view, int i7, @ColorInt Integer num, @ColorInt int i8, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, @ColorInt Integer num2, @ColorInt Integer num3, @ColorInt Integer num4, int i9, int i10, Float f15, Float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25, float f26, float f27, int i11, @ColorInt Integer num5, @ColorInt int i12, float f28, float f29, float f30, float f31, float f32, float f33, float f34, float f35, @ColorInt Integer num6, @ColorInt Integer num7, @ColorInt Integer num8, int i13, int i14, Float f36, Float f37, float f38, float f39, float f40, float f41, float f42, float f43, float f44, float f45, float f46, float f47, float f48, int i15, @ColorInt Integer num9, @ColorInt int i16, float f49, float f50, float f51, float f52, float f53, float f54, float f55, float f56, @ColorInt Integer num10, @ColorInt Integer num11, @ColorInt Integer num12, int i17, int i18, Float f57, Float f58, float f59, float f60, float f61, float f62, float f63, float f64, float f65, float f66, float f67, float f68, float f69, int i19, @ColorInt Integer num13, @ColorInt int i20, float f70, float f71, float f72, float f73, float f74, float f75, float f76, float f77, @ColorInt Integer num14, @ColorInt Integer num15, @ColorInt Integer num16, int i21, int i22, Float f78, Float f79, float f80, float f81, float f82, float f83, float f84, float f85, float f86, float f87, float f88, float f89, float f90, int i23, @ColorInt Integer num17, @ColorInt int i24, float f91, float f92, float f93, float f94, float f95, float f96, float f97, float f98, @ColorInt Integer num18, @ColorInt Integer num19, @ColorInt Integer num20, int i25, int i26, Float f99, Float f100, float f101, float f102, float f103, float f104, float f105, float f106, float f107, float f108, float f109, float f110, float f111, int i27, @ColorInt Integer num21, @ColorInt int i28, float f112, float f113, float f114, float f115, float f116, float f117, float f118, float f119, @ColorInt Integer num22, @ColorInt Integer num23, @ColorInt Integer num24, int i29, int i30, Float f120, Float f121, float f122, float f123, float f124, float f125, float f126, float f127, float f128, float f129, float f130, float f131, float f132, int i31, @ColorInt Integer num25, @ColorInt int i32, float f133, float f134, float f135, float f136, float f137, float f138, float f139, float f140, @ColorInt Integer num26, @ColorInt Integer num27, @ColorInt Integer num28, int i33, int i34, Float f141, Float f142, float f143, float f144, float f145, float f146, float f147, float f148, float f149, float f150, float f151, float f152, float f153, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6, Drawable drawable7) {
        boolean z6;
        int i35;
        boolean z7;
        Drawable drawableCreate = drawable != null ? drawable : create(i7, num, i8, f7, f8, f9, f10, f11, f12, f13, f14, num2, num3, num4, i9, i10, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27);
        if (drawableCreate != null) {
            i35 = 1;
            z6 = false;
        } else {
            z6 = true;
            i35 = 0;
        }
        Drawable drawableCreate2 = drawable2 != null ? drawable2 : create(i11, num5, i12, f28, f29, f30, f31, f32, f33, f34, f35, num6, num7, num8, i13, i14, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48);
        if (drawableCreate2 != null) {
            i35++;
        }
        Drawable drawableCreate3 = drawable3 != null ? drawable3 : create(i15, num9, i16, f49, f50, f51, f52, f53, f54, f55, f56, num10, num11, num12, i17, i18, f57, f58, f59, f60, f61, f62, f63, f64, f65, f66, f67, f68, f69);
        if (drawableCreate3 != null) {
            i35++;
        }
        Drawable drawableCreate4 = drawable4 != null ? drawable4 : create(i19, num13, i20, f70, f71, f72, f73, f74, f75, f76, f77, num14, num15, num16, i21, i22, f78, f79, f80, f81, f82, f83, f84, f85, f86, f87, f88, f89, f90);
        if (drawableCreate4 != null) {
            i35++;
        }
        Drawable drawableCreate5 = drawable5 != null ? drawable5 : create(i23, num17, i24, f91, f92, f93, f94, f95, f96, f97, f98, num18, num19, num20, i25, i26, f99, f100, f101, f102, f103, f104, f105, f106, f107, f108, f109, f110, f111);
        if (drawableCreate5 != null) {
            i35++;
        }
        Drawable drawableCreate6 = drawable6 != null ? drawable6 : create(i27, num21, i28, f112, f113, f114, f115, f116, f117, f118, f119, num22, num23, num24, i29, i30, f120, f121, f122, f123, f124, f125, f126, f127, f128, f129, f130, f131, f132);
        if (drawableCreate6 != null) {
            i35++;
        }
        Drawable drawableCreate7 = drawable7 != null ? drawable7 : create(i31, num25, i32, f133, f134, f135, f136, f137, f138, f139, f140, num26, num27, num28, i33, i34, f141, f142, f143, f144, f145, f146, f147, f148, f149, f150, f151, f152, f153);
        if (drawableCreate7 != null) {
            i35++;
        }
        if (i35 < 1) {
            return;
        }
        if (z6 || i35 == 1) {
            int[] iArr = TMP_PADDING;
            iArr[0] = view.getPaddingLeft();
            iArr[1] = view.getPaddingTop();
            iArr[2] = view.getPaddingRight();
            iArr[3] = view.getPaddingBottom();
            z7 = true;
        } else {
            z7 = false;
        }
        if (i35 != 1 || z6) {
            ProxyDrawable proxyDrawable = new ProxyDrawable();
            if (drawableCreate2 != null) {
                proxyDrawable.addState(new int[]{R.attr.state_checked}, drawableCreate2);
            }
            if (drawableCreate3 != null) {
                proxyDrawable.addState(new int[]{R.attr.state_checkable}, drawableCreate3);
            }
            if (drawableCreate4 != null) {
                if (drawableCreate6 != null) {
                    proxyDrawable.addState(new int[]{R.attr.state_enabled, -16842919}, drawableCreate4);
                } else {
                    proxyDrawable.addState(new int[]{R.attr.state_enabled}, drawableCreate4);
                }
            }
            if (drawableCreate5 != null) {
                proxyDrawable.addState(new int[]{R.attr.state_focused}, drawableCreate5);
            }
            if (drawableCreate6 != null) {
                proxyDrawable.addState(new int[]{R.attr.state_pressed}, drawableCreate6);
            }
            if (drawableCreate7 != null) {
                proxyDrawable.addState(new int[]{R.attr.state_selected}, drawableCreate7);
            }
            if (drawableCreate != null) {
                proxyDrawable.addState(new int[]{0}, drawableCreate);
            } else {
                Drawable background = view.getBackground();
                if (background != null) {
                    if (background instanceof ProxyDrawable) {
                        background = ((ProxyDrawable) background).getOriginDrawable();
                    }
                    proxyDrawable.addState(new int[]{0}, background);
                }
            }
            view.setBackground(proxyDrawable);
        } else {
            view.setBackground(drawableCreate);
        }
        if (z7) {
            int[] iArr2 = TMP_PADDING;
            view.setPadding(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
        }
    }

    private static int validShapeMode(int i7) {
        if (i7 > 3 || i7 < 0) {
            return 0;
        }
        return i7;
    }
}
