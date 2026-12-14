package com.mapbox.search.ui.view.common;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.extenstion.ContextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB+\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/mapbox/search/ui/view/common/MapboxSdkProgressBar;", "Landroid/widget/ProgressBar;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSdkProgressBar extends ProgressBar {
    public MapboxSdkProgressBar(@Nullable Context context) {
        super(context);
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        Integer numResolveAttr = ContextKt.resolveAttr(context2, R.attr.mapboxSearchSdkProgressColor);
        if (numResolveAttr == null) {
            Context context3 = getContext();
            Intrinsics.i(context3, "context");
            numResolveAttr = ContextKt.resolveAttr(context3, R.attr.mapboxSearchSdkPrimaryAccentColor);
            if (numResolveAttr == null) {
                throw new IllegalStateException("Couldn't resolve attribute one of the following attributes: \"mapboxSearchSdkProgressColor\", \"mapboxSearchSdkPrimaryAccentColor\"!".toString());
            }
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(numResolveAttr.intValue());
        Intrinsics.i(colorStateListValueOf, "valueOf(progressColor)");
        setProgressTintList(colorStateListValueOf);
        setIndeterminateTintList(colorStateListValueOf);
    }

    public MapboxSdkProgressBar(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        Integer numResolveAttr = ContextKt.resolveAttr(context2, R.attr.mapboxSearchSdkProgressColor);
        if (numResolveAttr == null) {
            Context context3 = getContext();
            Intrinsics.i(context3, "context");
            numResolveAttr = ContextKt.resolveAttr(context3, R.attr.mapboxSearchSdkPrimaryAccentColor);
            if (numResolveAttr == null) {
                throw new IllegalStateException("Couldn't resolve attribute one of the following attributes: \"mapboxSearchSdkProgressColor\", \"mapboxSearchSdkPrimaryAccentColor\"!".toString());
            }
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(numResolveAttr.intValue());
        Intrinsics.i(colorStateListValueOf, "valueOf(progressColor)");
        setProgressTintList(colorStateListValueOf);
        setIndeterminateTintList(colorStateListValueOf);
    }

    public MapboxSdkProgressBar(@Nullable Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        Integer numResolveAttr = ContextKt.resolveAttr(context2, R.attr.mapboxSearchSdkProgressColor);
        if (numResolveAttr == null) {
            Context context3 = getContext();
            Intrinsics.i(context3, "context");
            numResolveAttr = ContextKt.resolveAttr(context3, R.attr.mapboxSearchSdkPrimaryAccentColor);
            if (numResolveAttr == null) {
                throw new IllegalStateException("Couldn't resolve attribute one of the following attributes: \"mapboxSearchSdkProgressColor\", \"mapboxSearchSdkPrimaryAccentColor\"!".toString());
            }
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(numResolveAttr.intValue());
        Intrinsics.i(colorStateListValueOf, "valueOf(progressColor)");
        setProgressTintList(colorStateListValueOf);
        setIndeterminateTintList(colorStateListValueOf);
    }

    public MapboxSdkProgressBar(@Nullable Context context, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        Integer numResolveAttr = ContextKt.resolveAttr(context2, R.attr.mapboxSearchSdkProgressColor);
        if (numResolveAttr == null) {
            Context context3 = getContext();
            Intrinsics.i(context3, "context");
            numResolveAttr = ContextKt.resolveAttr(context3, R.attr.mapboxSearchSdkPrimaryAccentColor);
            if (numResolveAttr == null) {
                throw new IllegalStateException("Couldn't resolve attribute one of the following attributes: \"mapboxSearchSdkProgressColor\", \"mapboxSearchSdkPrimaryAccentColor\"!".toString());
            }
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(numResolveAttr.intValue());
        Intrinsics.i(colorStateListValueOf, "valueOf(progressColor)");
        setProgressTintList(colorStateListValueOf);
        setIndeterminateTintList(colorStateListValueOf);
    }
}
