package com.mapbox.search.ui.view.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.transition.TransitionManager;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.extenstion.ContextKt;
import com.mapbox.search.ui.utils.extenstion.DrawableKt;
import com.mapbox.search.ui.utils.extenstion.TextViewKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u001a\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u001a\u0010\u0017\u001a\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\u0016R\u0012\u0010\r\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mapbox/search/ui/view/common/MapboxSdkButtonWithIcon;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "iconTintColor", "Ljava/lang/Integer;", "textView", "Landroid/widget/TextView;", "init", "", "setIcon", "resId", "animate", "", "setText", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSdkButtonWithIcon extends FrameLayout {

    @Nullable
    private Integer iconTintColor;
    private TextView textView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxSdkButtonWithIcon(@NotNull Context context) {
        this(context, null);
        Intrinsics.j(context, "context");
    }

    private final void init(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        TextView textView = new TextView(context, attrs);
        this.textView = textView;
        textView.setId(R.id.mapbox_sdk_button_text_view);
        TextView textView2 = this.textView;
        if (textView2 == null) {
            Intrinsics.B("textView");
            textView2 = null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        Unit unit = Unit.f48771a;
        textView2.setLayoutParams(layoutParams);
        TextView textView3 = this.textView;
        if (textView3 == null) {
            Intrinsics.B("textView");
            textView3 = null;
        }
        addView(textView3);
        int[] MapboxSdkButtonWithIcon = R.styleable.MapboxSdkButtonWithIcon;
        Intrinsics.i(MapboxSdkButtonWithIcon, "MapboxSdkButtonWithIcon");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, MapboxSdkButtonWithIcon, defStyleAttr, defStyleRes);
        Intrinsics.i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(set, attrs, defStyleAttr, defStyleRes)");
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.MapboxSdkButtonWithIcon_drawableTintCompat)) {
            this.iconTintColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MapboxSdkButtonWithIcon_drawableTintCompat, -1));
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MapboxSdkButtonWithIcon_iconSrc);
            if (drawable != null) {
                TextView textView4 = this.textView;
                if (textView4 == null) {
                    Intrinsics.B("textView");
                    textView4 = null;
                }
                Integer num = this.iconTintColor;
                Intrinsics.g(num);
                TextViewKt.setCompoundDrawableStartWithIntrinsicBounds(textView4, DrawableKt.setTintCompat$default(drawable, num.intValue(), null, 2, null));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void setIcon$default(MapboxSdkButtonWithIcon mapboxSdkButtonWithIcon, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z6 = true;
        }
        mapboxSdkButtonWithIcon.setIcon(i7, z6);
    }

    public static /* synthetic */ void setText$default(MapboxSdkButtonWithIcon mapboxSdkButtonWithIcon, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z6 = true;
        }
        mapboxSdkButtonWithIcon.setText(i7, z6);
    }

    public final void setIcon(@DrawableRes int resId, boolean animate) {
        if (animate) {
            TransitionManager.beginDelayedTransition(this);
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        Drawable drawableCompat = ContextKt.getDrawableCompat(context, resId);
        TextView textView = null;
        if (drawableCompat == null) {
            drawableCompat = null;
        } else {
            Integer num = this.iconTintColor;
            if (num != null) {
                drawableCompat = DrawableKt.setTintCompat$default(drawableCompat, num.intValue(), null, 2, null);
            }
        }
        TextView textView2 = this.textView;
        if (textView2 == null) {
            Intrinsics.B("textView");
        } else {
            textView = textView2;
        }
        TextViewKt.setCompoundDrawableStartWithIntrinsicBounds(textView, drawableCompat);
    }

    public final void setText(@StringRes int resId, boolean animate) {
        if (animate) {
            TransitionManager.beginDelayedTransition(this);
        }
        TextView textView = this.textView;
        if (textView == null) {
            Intrinsics.B("textView");
            textView = null;
        }
        textView.setText(resId);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxSdkButtonWithIcon(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxSdkButtonWithIcon(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        init(context, attributeSet, i7, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxSdkButtonWithIcon(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        Intrinsics.j(context, "context");
        init(context, attributeSet, i7, i8);
    }
}
