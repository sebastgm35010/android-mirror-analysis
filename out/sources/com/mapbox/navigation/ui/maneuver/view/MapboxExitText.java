package com.mapbox.navigation.ui.maneuver.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.StyleRes;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.common.location.LiveTrackingClientLifecycleMode;
import com.mapbox.navigation.ui.maneuver.R;
import com.mapbox.navigation.ui.maneuver.model.ExitNumberComponentNode;
import com.mapbox.navigation.ui.maneuver.model.MapboxExitProperties;
import com.mapbox.navigation.utils.internal.android.BitmapExKt;
import com.mapbox.navigation.utils.internal.android.DrawableExKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014J&\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0007J\u0016\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\tJ\u0010\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\u000eJ\u0010\u0010!\u001a\u00020\u00182\b\b\u0001\u0010\"\u001a\u00020\tJ\u0010\u0010#\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\fH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxExitText;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "exitBackground", "Landroid/graphics/drawable/Drawable;", "exitProperties", "Lcom/mapbox/navigation/ui/maneuver/model/MapboxExitProperties;", "leftDrawable", "rightDrawable", "getFallbackExitText", "", "exit", "Lcom/mapbox/navigation/ui/maneuver/model/ExitNumberComponentNode;", "getViewAsBitmap", "Landroid/graphics/Bitmap;", "setExit", "", "modifier", "setExitStyle", LiveTrackingClientLifecycleMode.BACKGROUND, "styleExitWith", "bitmap", "drawableHeight", "updateExitProperties", "properties", "updateTextAppearance", TtmlNode.TAG_STYLE, "adjustDrawableHeight", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxExitText extends AppCompatTextView {

    @Nullable
    private Drawable exitBackground;

    @Nullable
    private MapboxExitProperties exitProperties;

    @Nullable
    private Drawable leftDrawable;

    @Nullable
    private Drawable rightDrawable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxExitText(@NotNull Context context) {
        super(context);
        Intrinsics.j(context, "context");
        this.leftDrawable = ContextCompat.getDrawable(getContext(), R.drawable.mapbox_ic_exit_arrow_left_mutcd);
        this.rightDrawable = ContextCompat.getDrawable(getContext(), R.drawable.mapbox_ic_exit_arrow_right_mutcd);
        this.exitBackground = ContextCompat.getDrawable(getContext(), R.drawable.mapbox_exit_board_background);
    }

    private final Drawable adjustDrawableHeight(Drawable drawable) {
        Bitmap bitmap = drawable == null ? null : DrawableExKt.toBitmap(drawable, getLineHeight(), getLineHeight(), Bitmap.Config.ARGB_8888);
        if (bitmap == null) {
            return null;
        }
        Resources resources = getContext().getResources();
        Intrinsics.i(resources, "context.resources");
        return BitmapExKt.toDrawable(bitmap, resources);
    }

    private final String getFallbackExitText(ExitNumberComponentNode exit, MapboxExitProperties exitProperties) {
        if (exitProperties instanceof MapboxExitProperties.PropertiesMutcd) {
            if (!exitProperties.getShouldFallbackWithDrawable()) {
                return exitProperties.getShouldFallbackWithText() ? Intrinsics.s("Exit ", exit.getText()) : exit.getText();
            }
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, adjustDrawableHeight(ContextCompat.getDrawable(getContext(), exitProperties.getFallbackDrawable())), (Drawable) null);
            return exit.getText();
        }
        if (!(exitProperties instanceof MapboxExitProperties.PropertiesVienna)) {
            throw new NoWhenBranchMatchedException();
        }
        if (!exitProperties.getShouldFallbackWithDrawable()) {
            return exitProperties.getShouldFallbackWithText() ? Intrinsics.s("Exit ", exit.getText()) : exit.getText();
        }
        setCompoundDrawablesWithIntrinsicBounds(adjustDrawableHeight(ContextCompat.getDrawable(getContext(), exitProperties.getFallbackDrawable())), (Drawable) null, (Drawable) null, (Drawable) null);
        return exit.getText();
    }

    @NotNull
    public final Bitmap getViewAsBitmap() {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        measure(iMakeMeasureSpec, iMakeMeasureSpec);
        layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.i(bitmapCreateBitmap, "createBitmap(measuredWid… Bitmap.Config.ARGB_8888)");
        bitmapCreateBitmap.eraseColor(0);
        draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public final void setExit(@Nullable String modifier, @NotNull ExitNumberComponentNode exit) {
        String fallbackExitText;
        Drawable drawableAdjustDrawableHeight;
        Drawable drawableAdjustDrawableHeight2;
        Intrinsics.j(exit, "exit");
        if (Intrinsics.e(modifier, "left")) {
            MapboxExitProperties mapboxExitProperties = this.exitProperties;
            Integer numValueOf = mapboxExitProperties == null ? null : Integer.valueOf(mapboxExitProperties.getExitLeftDrawable());
            if (numValueOf != null) {
                drawableAdjustDrawableHeight2 = adjustDrawableHeight(ContextCompat.getDrawable(getContext(), numValueOf.intValue()));
            } else {
                drawableAdjustDrawableHeight2 = null;
            }
            if (drawableAdjustDrawableHeight2 == null) {
                drawableAdjustDrawableHeight2 = adjustDrawableHeight(this.leftDrawable);
            }
            setCompoundDrawablesWithIntrinsicBounds(drawableAdjustDrawableHeight2, (Drawable) null, (Drawable) null, (Drawable) null);
            fallbackExitText = exit.getText();
        } else if (Intrinsics.e(modifier, "right")) {
            MapboxExitProperties mapboxExitProperties2 = this.exitProperties;
            Integer numValueOf2 = mapboxExitProperties2 == null ? null : Integer.valueOf(mapboxExitProperties2.getExitRightDrawable());
            if (numValueOf2 != null) {
                drawableAdjustDrawableHeight = adjustDrawableHeight(ContextCompat.getDrawable(getContext(), numValueOf2.intValue()));
            } else {
                drawableAdjustDrawableHeight = null;
            }
            if (drawableAdjustDrawableHeight == null) {
                drawableAdjustDrawableHeight = adjustDrawableHeight(this.rightDrawable);
            }
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableAdjustDrawableHeight, (Drawable) null);
            fallbackExitText = exit.getText();
        } else {
            MapboxExitProperties mapboxExitProperties3 = this.exitProperties;
            if (mapboxExitProperties3 == null) {
                setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.rightDrawable, (Drawable) null);
                fallbackExitText = exit.getText();
            } else {
                Intrinsics.g(mapboxExitProperties3);
                fallbackExitText = getFallbackExitText(exit, mapboxExitProperties3);
            }
        }
        setText(fallbackExitText);
        setBackground(this.exitBackground);
    }

    @Deprecated(message = "The API is incapable of rendering exit icons specific to countries following VIENNA convention. It also cannot handle fallback in case the modifier value from banner component is neither left nor right.", replaceWith = @ReplaceWith(expression = "updateExitProperties", imports = {}))
    public final void setExitStyle(@Nullable Drawable background, @Nullable Drawable leftDrawable, @Nullable Drawable rightDrawable) {
        this.exitBackground = background;
        this.leftDrawable = leftDrawable;
        this.rightDrawable = rightDrawable;
    }

    @NotNull
    public final Drawable styleExitWith(@NotNull Bitmap bitmap, int drawableHeight) {
        Intrinsics.j(bitmap, "bitmap");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), bitmap);
        bitmapDrawable.setBounds(0, 0, (int) ((((double) drawableHeight) * ((double) bitmap.getWidth())) / ((double) bitmap.getHeight())), drawableHeight);
        return bitmapDrawable;
    }

    public final void updateExitProperties(@Nullable MapboxExitProperties properties) {
        this.exitProperties = properties;
        if (properties != null) {
            this.exitBackground = ContextCompat.getDrawable(getContext(), properties.getExitBackground());
        }
    }

    public final void updateTextAppearance(@StyleRes int style) {
        TextViewCompat.setTextAppearance(this, style);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxExitText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxExitText(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        this.leftDrawable = ContextCompat.getDrawable(getContext(), R.drawable.mapbox_ic_exit_arrow_left_mutcd);
        this.rightDrawable = ContextCompat.getDrawable(getContext(), R.drawable.mapbox_ic_exit_arrow_right_mutcd);
        this.exitBackground = ContextCompat.getDrawable(getContext(), R.drawable.mapbox_exit_board_background);
    }
}
