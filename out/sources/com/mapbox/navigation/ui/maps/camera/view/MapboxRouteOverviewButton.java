package com.mapbox.navigation.ui.maps.camera.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.StyleRes;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.ui.maps.R;
import com.mapbox.navigation.ui.resources.databinding.ExtendableButtonLayoutBinding;
import com.mapbox.navigation.ui.utils.internal.ExtendableButtonHelper;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u001a\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00102\b\b\u0001\u0010\u001a\u001a\u00020\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/view/MapboxRouteOverviewButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/mapbox/navigation/ui/resources/databinding/ExtendableButtonLayoutBinding;", "helper", "Lcom/mapbox/navigation/ui/utils/internal/ExtendableButtonHelper;", "applyAttributes", "", "typedArray", "Landroid/content/res/TypedArray;", "initAttributes", "showTextAndExtend", "duration", "", "text", "", "updateStyle", TtmlNode.TAG_STYLE, "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxRouteOverviewButton extends ConstraintLayout {

    @NotNull
    private final ExtendableButtonLayoutBinding binding;

    @NotNull
    private final ExtendableButtonHelper helper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxRouteOverviewButton(@NotNull Context context) {
        super(context);
        Intrinsics.j(context, "context");
        ExtendableButtonLayoutBinding extendableButtonLayoutBindingInflate = ExtendableButtonLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(extendableButtonLayoutBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = extendableButtonLayoutBindingInflate;
        AppCompatTextView appCompatTextView = extendableButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView, "binding.buttonText");
        this.helper = new ExtendableButtonHelper(appCompatTextView, getContext().getResources().getDimensionPixelSize(R.dimen.mapbox_button_size), getContext().getResources().getDimension(R.dimen.mapbox_routeOverviewButton_minExtendedWidth));
    }

    private final void applyAttributes(TypedArray typedArray) {
        this.binding.buttonIcon.setImageDrawable(typedArray.getDrawable(R.styleable.MapboxRouteOverviewButton_overviewButtonDrawable));
        Drawable drawable = typedArray.getDrawable(R.styleable.MapboxRouteOverviewButton_overviewButtonBackground);
        if (drawable != null) {
            this.binding.buttonIcon.setBackground(drawable);
            this.binding.buttonText.setBackground(drawable);
        }
        ColorStateList colorStateList = typedArray.getColorStateList(R.styleable.MapboxRouteOverviewButton_overviewButtonTextColor);
        if (colorStateList == null) {
            return;
        }
        this.binding.buttonText.setTextColor(colorStateList);
    }

    private final void initAttributes(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.MapboxRouteOverviewButton, 0, R.style.MapboxStyleRouteOverview);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…leRouteOverview\n        )");
        applyAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void showTextAndExtend$default(MapboxRouteOverviewButton mapboxRouteOverviewButton, long j7, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = mapboxRouteOverviewButton.getContext().getString(R.string.mapbox_route_overview);
            Intrinsics.i(str, "fun showTextAndExtend(\n …duration)\n        }\n    }");
        }
        mapboxRouteOverviewButton.showTextAndExtend(j7, str);
    }

    @JvmOverloads
    public final void showTextAndExtend(long j7) {
        showTextAndExtend$default(this, j7, null, 2, null);
    }

    public final void updateStyle(@StyleRes int style) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(style, R.styleable.MapboxRouteOverviewButton);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…eOverviewButton\n        )");
        applyAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    @JvmOverloads
    public final void showTextAndExtend(long duration, @NotNull String text) {
        Intrinsics.j(text, "text");
        if (this.helper.getIsAnimationRunning()) {
            return;
        }
        this.helper.showTextAndExtend(text, duration);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxRouteOverviewButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        ExtendableButtonLayoutBinding extendableButtonLayoutBindingInflate = ExtendableButtonLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(extendableButtonLayoutBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = extendableButtonLayoutBindingInflate;
        AppCompatTextView appCompatTextView = extendableButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView, "binding.buttonText");
        this.helper = new ExtendableButtonHelper(appCompatTextView, getContext().getResources().getDimensionPixelSize(R.dimen.mapbox_button_size), getContext().getResources().getDimension(R.dimen.mapbox_routeOverviewButton_minExtendedWidth));
        initAttributes(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxRouteOverviewButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        ExtendableButtonLayoutBinding extendableButtonLayoutBindingInflate = ExtendableButtonLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(extendableButtonLayoutBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = extendableButtonLayoutBindingInflate;
        AppCompatTextView appCompatTextView = extendableButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView, "binding.buttonText");
        this.helper = new ExtendableButtonHelper(appCompatTextView, getContext().getResources().getDimensionPixelSize(R.dimen.mapbox_button_size), getContext().getResources().getDimension(R.dimen.mapbox_routeOverviewButton_minExtendedWidth));
        initAttributes(attributeSet);
    }
}
