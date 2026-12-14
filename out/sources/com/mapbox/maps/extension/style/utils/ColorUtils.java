package com.mapbox.maps.extension.style.utils;

import android.graphics.Color;
import android.util.Log;
import androidx.annotation.ColorInt;
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\bJ\u0010\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0006J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/maps/extension/style/utils/ColorUtils;", "", "()V", "TAG", "", "colorIntToRgbaExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "color", "", "colorToGlRgbaArray", "", "colorToRgbaArray", "colorToRgbaString", "rgbaExpressionToColorInt", EasyDriveProp.VALUE, "(Lcom/mapbox/maps/extension/style/expressions/generated/Expression;)Ljava/lang/Integer;", "rgbaExpressionToColorString", "rgbaToColor", "(Ljava/lang/String;)Ljava/lang/Integer;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ColorUtils {

    @NotNull
    public static final ColorUtils INSTANCE = new ColorUtils();

    @NotNull
    private static final String TAG = "ColorUtils";

    private ColorUtils() {
    }

    @NotNull
    public final Expression colorIntToRgbaExpression(@ColorInt final int color) {
        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.US);
        if (numberInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.text.DecimalFormat");
        }
        DecimalFormat decimalFormat = (DecimalFormat) numberInstance;
        decimalFormat.applyPattern("#.###");
        final String str = decimalFormat.format(((double) ((color >> 24) & 255)) / 255.0d);
        return ExpressionDslKt.rgba(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.maps.extension.style.utils.ColorUtils.colorIntToRgbaExpression.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder rgba) {
                Intrinsics.j(rgba, "$this$rgba");
                rgba.literal((color >> 16) & 255);
                rgba.literal((color >> 8) & 255);
                rgba.literal(color & 255);
                String alpha = str;
                Intrinsics.i(alpha, "alpha");
                rgba.literal(Double.parseDouble(alpha));
            }
        });
    }

    @NotNull
    public final float[] colorToGlRgbaArray(@ColorInt int color) {
        return new float[]{((color >> 16) & 255) / 255.0f, ((color >> 8) & 255) / 255.0f, (color & 255) / 255.0f, ((color >> 24) & 255) / 255.0f};
    }

    @NotNull
    public final float[] colorToRgbaArray(@ColorInt int color) {
        return new float[]{(color >> 16) & 255, (color >> 8) & 255, color & 255, ((color >> 24) & 255) / 255.0f};
    }

    @NotNull
    public final String colorToRgbaString(@ColorInt int color) {
        Locale locale = Locale.US;
        NumberFormat numberInstance = NumberFormat.getNumberInstance(locale);
        if (numberInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.text.DecimalFormat");
        }
        DecimalFormat decimalFormat = (DecimalFormat) numberInstance;
        decimalFormat.applyPattern("#.###");
        String str = decimalFormat.format(((double) ((color >> 24) & 255)) / 255.0d);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
        String str2 = String.format(locale, "rgba(%d, %d, %d, %s)", Arrays.copyOf(new Object[]{Integer.valueOf((color >> 16) & 255), Integer.valueOf((color >> 8) & 255), Integer.valueOf(color & 255), str}, 4));
        Intrinsics.i(str2, "java.lang.String.format(locale, format, *args)");
        return str2;
    }

    @ColorInt
    @Nullable
    public final Integer rgbaExpressionToColorInt(@NotNull Expression value) {
        Intrinsics.j(value, "value");
        Matcher matcher = Pattern.compile("\\[?\\s*rgba?\\s*,?\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,?\\s*(\\d+\\.?\\d*)?\\s*\\]").matcher(value.toString());
        if (matcher.matches() && matcher.groupCount() == 3) {
            String strGroup = matcher.group(1);
            Intrinsics.i(strGroup, "m.group(1)");
            int i7 = (int) Float.parseFloat(strGroup);
            String strGroup2 = matcher.group(2);
            Intrinsics.i(strGroup2, "m.group(2)");
            int i8 = (int) Float.parseFloat(strGroup2);
            String strGroup3 = matcher.group(3);
            Intrinsics.i(strGroup3, "m.group(3)");
            return Integer.valueOf(Color.rgb(i7, i8, (int) Float.parseFloat(strGroup3)));
        }
        if (!matcher.matches() || matcher.groupCount() != 4) {
            return Integer.valueOf(Log.e(TAG, "Not a valid rgb/rgba value"));
        }
        String strGroup4 = matcher.group(4);
        Intrinsics.i(strGroup4, "m.group(4)");
        int i9 = (int) (Float.parseFloat(strGroup4) * 255);
        String strGroup5 = matcher.group(1);
        Intrinsics.i(strGroup5, "m.group(1)");
        int i10 = (int) Float.parseFloat(strGroup5);
        String strGroup6 = matcher.group(2);
        Intrinsics.i(strGroup6, "m.group(2)");
        int i11 = (int) Float.parseFloat(strGroup6);
        String strGroup7 = matcher.group(3);
        Intrinsics.i(strGroup7, "m.group(3)");
        return Integer.valueOf(Color.argb(i9, i10, i11, (int) Float.parseFloat(strGroup7)));
    }

    @Nullable
    public final String rgbaExpressionToColorString(@NotNull Expression value) {
        Intrinsics.j(value, "value");
        Matcher matcher = Pattern.compile("\\[?\\s*rgba?\\s*,?\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,?\\s*(\\d+\\.?\\d*)?\\s*\\]").matcher(value.toString());
        if (matcher.matches() && matcher.groupCount() == 3) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            Locale locale = Locale.US;
            String strGroup = matcher.group(1);
            Intrinsics.i(strGroup, "m.group(1)");
            Integer numValueOf = Integer.valueOf((int) Float.parseFloat(strGroup));
            String strGroup2 = matcher.group(2);
            Intrinsics.i(strGroup2, "m.group(2)");
            Integer numValueOf2 = Integer.valueOf((int) Float.parseFloat(strGroup2));
            String strGroup3 = matcher.group(3);
            Intrinsics.i(strGroup3, "m.group(3)");
            String str = String.format(locale, "rgba(%d, %d, %d, 1)", Arrays.copyOf(new Object[]{numValueOf, numValueOf2, Integer.valueOf((int) Float.parseFloat(strGroup3))}, 3));
            Intrinsics.i(str, "java.lang.String.format(locale, format, *args)");
            return str;
        }
        if (!matcher.matches() || matcher.groupCount() != 4) {
            Log.e(TAG, "Not a valid rgb/rgba value");
            return null;
        }
        Locale locale2 = Locale.US;
        NumberFormat numberInstance = NumberFormat.getNumberInstance(locale2);
        if (numberInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.text.DecimalFormat");
        }
        DecimalFormat decimalFormat = (DecimalFormat) numberInstance;
        decimalFormat.applyPattern("#.###");
        String strGroup4 = matcher.group(4);
        Intrinsics.i(strGroup4, "m.group(4)");
        String str2 = decimalFormat.format(Float.valueOf(Float.parseFloat(strGroup4)));
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.f49125a;
        String strGroup5 = matcher.group(1);
        Intrinsics.i(strGroup5, "m.group(1)");
        Integer numValueOf3 = Integer.valueOf((int) Float.parseFloat(strGroup5));
        String strGroup6 = matcher.group(2);
        Intrinsics.i(strGroup6, "m.group(2)");
        Integer numValueOf4 = Integer.valueOf((int) Float.parseFloat(strGroup6));
        String strGroup7 = matcher.group(3);
        Intrinsics.i(strGroup7, "m.group(3)");
        String str3 = String.format(locale2, "rgba(%d, %d, %d, %s)", Arrays.copyOf(new Object[]{numValueOf3, numValueOf4, Integer.valueOf((int) Float.parseFloat(strGroup7)), str2}, 4));
        Intrinsics.i(str3, "java.lang.String.format(locale, format, *args)");
        return str3;
    }

    @ColorInt
    @Nullable
    public final Integer rgbaToColor(@NotNull String value) {
        Intrinsics.j(value, "value");
        Matcher matcher = Pattern.compile("rgba?\\s*\\(\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,?\\s*(\\d+\\.?\\d*)?\\s*\\)").matcher(value);
        if (matcher.matches() && matcher.groupCount() == 3) {
            String strGroup = matcher.group(1);
            Intrinsics.i(strGroup, "m.group(1)");
            int i7 = (int) Float.parseFloat(strGroup);
            String strGroup2 = matcher.group(2);
            Intrinsics.i(strGroup2, "m.group(2)");
            int i8 = (int) Float.parseFloat(strGroup2);
            String strGroup3 = matcher.group(3);
            Intrinsics.i(strGroup3, "m.group(3)");
            return Integer.valueOf(Color.rgb(i7, i8, (int) Float.parseFloat(strGroup3)));
        }
        if (!matcher.matches() || matcher.groupCount() != 4) {
            return Integer.valueOf(Log.e(TAG, "Not a valid rgb/rgba value"));
        }
        String strGroup4 = matcher.group(4);
        Intrinsics.i(strGroup4, "m.group(4)");
        int i9 = (int) (Float.parseFloat(strGroup4) * 255);
        String strGroup5 = matcher.group(1);
        Intrinsics.i(strGroup5, "m.group(1)");
        int i10 = (int) Float.parseFloat(strGroup5);
        String strGroup6 = matcher.group(2);
        Intrinsics.i(strGroup6, "m.group(2)");
        int i11 = (int) Float.parseFloat(strGroup6);
        String strGroup7 = matcher.group(3);
        Intrinsics.i(strGroup7, "m.group(3)");
        return Integer.valueOf(Color.argb(i9, i10, i11, (int) Float.parseFloat(strGroup7)));
    }
}
