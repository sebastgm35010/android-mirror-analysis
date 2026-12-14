package com.mapbox.maps.plugin.attribution;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.mapbox.maps.plugin.attribution.generated.AttributionAttributeParser;
import com.mapbox.maps.plugin.attribution.generated.AttributionSettings;
import com.mapbox.maps.plugin.attribution.generated.AttributionSettingsBase;
import com.mapbox.maps.plugin.delegates.MapAttributionDelegate;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0014J\"\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0014H\u0016J\b\u0010 \u001a\u00020\u0016H\u0016J\u0012\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0018H\u0016J\b\u0010(\u001a\u00020\u0016H\u0016J\u0010\u0010)\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/mapbox/maps/plugin/attribution/AttributionViewPlugin;", "Lcom/mapbox/maps/plugin/attribution/AttributionPlugin;", "Lcom/mapbox/maps/plugin/attribution/generated/AttributionSettingsBase;", "Landroid/view/View$OnClickListener;", "viewImplProvider", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcom/mapbox/maps/plugin/attribution/AttributionViewImpl;", "(Lkotlin/jvm/functions/Function1;)V", "attributionView", "Lcom/mapbox/maps/plugin/attribution/AttributionView;", "dialogManager", "Lcom/mapbox/maps/plugin/attribution/AttributionDialogManager;", "internalSettings", "Lcom/mapbox/maps/plugin/attribution/generated/AttributionSettings;", "getInternalSettings", "()Lcom/mapbox/maps/plugin/attribution/generated/AttributionSettings;", "setInternalSettings", "(Lcom/mapbox/maps/plugin/attribution/generated/AttributionSettings;)V", "mapAttributionDelegate", "Lcom/mapbox/maps/plugin/delegates/MapAttributionDelegate;", "applySettings", "", "bind", "Landroid/view/View;", "mapView", "Landroid/widget/FrameLayout;", "attrs", "Landroid/util/AttributeSet;", "pixelRatio", "", "getMapAttributionDelegate", "initialize", "onClick", bc.aK, "onDelegateProvider", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "onPluginView", "view", "onStop", "setCustomAttributionDialogManager", "plugin-attribution_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class AttributionViewPlugin extends AttributionSettingsBase implements AttributionPlugin, View.OnClickListener {
    private AttributionView attributionView;
    private AttributionDialogManager dialogManager;

    @NotNull
    private AttributionSettings internalSettings;
    private MapAttributionDelegate mapAttributionDelegate;

    @NotNull
    private final Function1<Context, AttributionViewImpl> viewImplProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public AttributionViewPlugin() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.mapbox.maps.plugin.attribution.generated.AttributionSettingsBase
    protected void applySettings() {
        AttributionView attributionView = this.attributionView;
        AttributionView attributionView2 = null;
        if (attributionView == null) {
            Intrinsics.B("attributionView");
            attributionView = null;
        }
        attributionView.setGravity(getInternalSettings().getPosition());
        AttributionView attributionView3 = this.attributionView;
        if (attributionView3 == null) {
            Intrinsics.B("attributionView");
            attributionView3 = null;
        }
        attributionView3.setEnable(getInternalSettings().getEnabled());
        AttributionView attributionView4 = this.attributionView;
        if (attributionView4 == null) {
            Intrinsics.B("attributionView");
            attributionView4 = null;
        }
        attributionView4.setIconColor(getInternalSettings().getIconColor());
        AttributionView attributionView5 = this.attributionView;
        if (attributionView5 == null) {
            Intrinsics.B("attributionView");
            attributionView5 = null;
        }
        attributionView5.setAttributionMargins((int) getInternalSettings().getMarginLeft(), (int) getInternalSettings().getMarginTop(), (int) getInternalSettings().getMarginRight(), (int) getInternalSettings().getMarginBottom());
        AttributionView attributionView6 = this.attributionView;
        if (attributionView6 == null) {
            Intrinsics.B("attributionView");
        } else {
            attributionView2 = attributionView6;
        }
        attributionView2.requestLayout();
    }

    @Override // com.mapbox.maps.plugin.ViewPlugin
    @NotNull
    public View bind(@NotNull FrameLayout mapView, @Nullable AttributeSet attrs, float pixelRatio) {
        Intrinsics.j(mapView, "mapView");
        AttributionAttributeParser attributionAttributeParser = AttributionAttributeParser.INSTANCE;
        Context context = mapView.getContext();
        Intrinsics.i(context, "mapView.context");
        setInternalSettings(attributionAttributeParser.parseAttributionSettings(context, attrs, pixelRatio));
        Context context2 = mapView.getContext();
        Intrinsics.i(context2, "mapView.context");
        this.dialogManager = new AttributionDialogManagerImpl(context2);
        Function1<Context, AttributionViewImpl> function1 = this.viewImplProvider;
        Context context3 = mapView.getContext();
        Intrinsics.i(context3, "mapView.context");
        return (View) function1.invoke(context3);
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void cleanup() {
        AttributionPlugin.DefaultImpls.cleanup(this);
    }

    @Override // com.mapbox.maps.plugin.attribution.generated.AttributionSettingsBase
    @NotNull
    protected AttributionSettings getInternalSettings() {
        return this.internalSettings;
    }

    @Override // com.mapbox.maps.plugin.attribution.AttributionPlugin
    @NotNull
    public MapAttributionDelegate getMapAttributionDelegate() {
        MapAttributionDelegate mapAttributionDelegate = this.mapAttributionDelegate;
        if (mapAttributionDelegate != null) {
            return mapAttributionDelegate;
        }
        Intrinsics.B("mapAttributionDelegate");
        return null;
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void initialize() {
        applySettings();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v6) {
        if (getInternalSettings().getClickable()) {
            AttributionDialogManager attributionDialogManager = this.dialogManager;
            MapAttributionDelegate mapAttributionDelegate = null;
            if (attributionDialogManager == null) {
                Intrinsics.B("dialogManager");
                attributionDialogManager = null;
            }
            MapAttributionDelegate mapAttributionDelegate2 = this.mapAttributionDelegate;
            if (mapAttributionDelegate2 == null) {
                Intrinsics.B("mapAttributionDelegate");
            } else {
                mapAttributionDelegate = mapAttributionDelegate2;
            }
            attributionDialogManager.showAttribution(mapAttributionDelegate);
        }
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void onDelegateProvider(@NotNull MapDelegateProvider delegateProvider) {
        Intrinsics.j(delegateProvider, "delegateProvider");
        this.mapAttributionDelegate = delegateProvider.getMapAttributionDelegate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mapbox.maps.plugin.ViewPlugin
    public void onPluginView(@NotNull View view) {
        Intrinsics.j(view, "view");
        AttributionView attributionView = view instanceof AttributionView ? (AttributionView) view : null;
        if (attributionView == null) {
            throw new IllegalArgumentException("The provided view needs to implement AttributionView");
        }
        this.attributionView = attributionView;
        attributionView.setViewOnClickListener(this);
    }

    @Override // com.mapbox.maps.plugin.LifecyclePlugin
    public void onStart() {
        AttributionPlugin.DefaultImpls.onStart(this);
    }

    @Override // com.mapbox.maps.plugin.LifecyclePlugin
    public void onStop() {
        AttributionDialogManager attributionDialogManager = this.dialogManager;
        if (attributionDialogManager == null) {
            Intrinsics.B("dialogManager");
            attributionDialogManager = null;
        }
        attributionDialogManager.onStop();
    }

    @Override // com.mapbox.maps.plugin.attribution.AttributionPlugin
    public void setCustomAttributionDialogManager(@NotNull AttributionDialogManager dialogManager) {
        Intrinsics.j(dialogManager, "dialogManager");
        this.dialogManager = dialogManager;
    }

    @Override // com.mapbox.maps.plugin.attribution.generated.AttributionSettingsBase
    protected void setInternalSettings(@NotNull AttributionSettings attributionSettings) {
        Intrinsics.j(attributionSettings, "<set-?>");
        this.internalSettings = attributionSettings;
    }

    public /* synthetic */ AttributionViewPlugin(Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new Function1<Context, AttributionViewImpl>() { // from class: com.mapbox.maps.plugin.attribution.AttributionViewPlugin.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final AttributionViewImpl invoke(@NotNull Context it) {
                Intrinsics.j(it, "it");
                return new AttributionViewImpl(it, null, 0, 6, null);
            }
        } : function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AttributionViewPlugin(@NotNull Function1<? super Context, AttributionViewImpl> viewImplProvider) {
        Intrinsics.j(viewImplProvider, "viewImplProvider");
        this.viewImplProvider = viewImplProvider;
        this.internalSettings = new AttributionSettings(false, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, false, 255, null);
    }
}
