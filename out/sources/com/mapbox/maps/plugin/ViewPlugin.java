package com.mapbox.maps.plugin;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\rJ\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/mapbox/maps/plugin/ViewPlugin;", "Lcom/mapbox/maps/plugin/MapPlugin;", "bind", "Landroid/view/View;", "mapView", "Landroid/widget/FrameLayout;", "attrs", "Landroid/util/AttributeSet;", "pixelRatio", "", "onPluginView", "", "view", "Initializer", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ViewPlugin extends MapPlugin {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void cleanup(@NotNull ViewPlugin viewPlugin) {
            Intrinsics.j(viewPlugin, "this");
            MapPlugin.DefaultImpls.cleanup(viewPlugin);
        }

        public static void initialize(@NotNull ViewPlugin viewPlugin) {
            Intrinsics.j(viewPlugin, "this");
            MapPlugin.DefaultImpls.initialize(viewPlugin);
        }

        public static void onDelegateProvider(@NotNull ViewPlugin viewPlugin, @NotNull MapDelegateProvider delegateProvider) {
            Intrinsics.j(viewPlugin, "this");
            Intrinsics.j(delegateProvider, "delegateProvider");
            MapPlugin.DefaultImpls.onDelegateProvider(viewPlugin, delegateProvider);
        }

        public static void onPluginView(@NotNull ViewPlugin viewPlugin, @NotNull View view) {
            Intrinsics.j(viewPlugin, "this");
            Intrinsics.j(view, "view");
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mapbox/maps/plugin/ViewPlugin$Initializer;", "", "context", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "attributes", "Landroid/content/res/TypedArray;", "pixelRatio", "", "(Ljava/lang/ref/WeakReference;Landroid/content/res/TypedArray;F)V", "getAttributes", "()Landroid/content/res/TypedArray;", "getContext", "()Ljava/lang/ref/WeakReference;", "getPixelRatio", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Initializer {

        @NotNull
        private final TypedArray attributes;

        @NotNull
        private final WeakReference<Context> context;
        private final float pixelRatio;

        public Initializer(@NotNull WeakReference<Context> context, @NotNull TypedArray attributes, float f7) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attributes, "attributes");
            this.context = context;
            this.attributes = attributes;
            this.pixelRatio = f7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Initializer copy$default(Initializer initializer, WeakReference weakReference, TypedArray typedArray, float f7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                weakReference = initializer.context;
            }
            if ((i7 & 2) != 0) {
                typedArray = initializer.attributes;
            }
            if ((i7 & 4) != 0) {
                f7 = initializer.pixelRatio;
            }
            return initializer.copy(weakReference, typedArray, f7);
        }

        @NotNull
        public final WeakReference<Context> component1() {
            return this.context;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TypedArray getAttributes() {
            return this.attributes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getPixelRatio() {
            return this.pixelRatio;
        }

        @NotNull
        public final Initializer copy(@NotNull WeakReference<Context> context, @NotNull TypedArray attributes, float pixelRatio) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attributes, "attributes");
            return new Initializer(context, attributes, pixelRatio);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initializer)) {
                return false;
            }
            Initializer initializer = (Initializer) other;
            return Intrinsics.e(this.context, initializer.context) && Intrinsics.e(this.attributes, initializer.attributes) && Intrinsics.e(Float.valueOf(this.pixelRatio), Float.valueOf(initializer.pixelRatio));
        }

        @NotNull
        public final TypedArray getAttributes() {
            return this.attributes;
        }

        @NotNull
        public final WeakReference<Context> getContext() {
            return this.context;
        }

        public final float getPixelRatio() {
            return this.pixelRatio;
        }

        public int hashCode() {
            return (((this.context.hashCode() * 31) + this.attributes.hashCode()) * 31) + Float.hashCode(this.pixelRatio);
        }

        @NotNull
        public String toString() {
            return "Initializer(context=" + this.context + ", attributes=" + this.attributes + ", pixelRatio=" + this.pixelRatio + ')';
        }
    }

    @NotNull
    View bind(@NotNull FrameLayout mapView, @Nullable AttributeSet attrs, float pixelRatio);

    void onPluginView(@NotNull View view);
}
