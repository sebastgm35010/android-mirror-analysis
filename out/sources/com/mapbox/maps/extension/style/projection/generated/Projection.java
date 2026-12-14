package com.mapbox.maps.extension.style.projection.generated;

import androidx.annotation.UiThread;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.layers.properties.PropertyValue;
import com.mapbox.maps.extension.style.layers.properties.generated.ProjectionName;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0014\u0010\u0014\u001a\u00020\u00132\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002J\u0014\u0010\u0016\u001a\u00020\u00132\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR2\u0010\r\u001a&\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000ej\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mapbox/maps/extension/style/projection/generated/Projection;", "Lcom/mapbox/maps/extension/style/StyleContract$StyleProjectionExtension;", "name", "Lcom/mapbox/maps/extension/style/layers/properties/generated/ProjectionName;", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/ProjectionName;)V", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "getDelegate$extension_style_publicRelease", "()Lcom/mapbox/maps/extension/style/StyleInterface;", "setDelegate$extension_style_publicRelease", "(Lcom/mapbox/maps/extension/style/StyleInterface;)V", "getName", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/ProjectionName;", "properties", "Ljava/util/HashMap;", "", "Lcom/mapbox/maps/extension/style/layers/properties/PropertyValue;", "Lkotlin/collections/HashMap;", "bindTo", "", "setProperty", "property", "updateProperty", "propertyValue", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class Projection implements StyleContract.StyleProjectionExtension {

    @Nullable
    private StyleInterface delegate;

    @NotNull
    private final ProjectionName name;

    @NotNull
    private final HashMap<String, PropertyValue<?>> properties;

    public Projection(@NotNull ProjectionName name) {
        Intrinsics.j(name, "name");
        this.name = name;
        this.properties = new HashMap<>();
        setProperty(new PropertyValue<>("name", name));
    }

    private final void setProperty(PropertyValue<?> property) {
        this.properties.put(property.getPropertyName(), property);
        updateProperty(property);
    }

    private final void updateProperty(PropertyValue<?> propertyValue) {
        String error;
        StyleInterface styleInterface = this.delegate;
        Expected<String, None> styleProjectionProperty = styleInterface == null ? null : styleInterface.setStyleProjectionProperty(propertyValue.getPropertyName(), propertyValue.getValue());
        if (styleProjectionProperty != null && (error = styleProjectionProperty.getError()) != null) {
            throw new MapboxStyleException(Intrinsics.s("Set projection property failed: ", error));
        }
    }

    @Override // com.mapbox.maps.extension.style.StyleContract.StyleProjectionExtension
    public void bindTo(@NotNull StyleInterface delegate) {
        Intrinsics.j(delegate, "delegate");
        this.delegate = delegate;
        HashMap map = new HashMap();
        for (Map.Entry<String, PropertyValue<?>> entry : this.properties.entrySet()) {
            map.put(entry.getKey(), entry.getValue().getValue());
        }
        Expected<String, None> styleProjection = delegate.setStyleProjection(new Value((HashMap<String, Value>) map));
        Intrinsics.i(styleProjection, "delegate.setStyleProject…(Value(projectionParams))");
        String error = styleProjection.getError();
        if (error != null) {
            throw new MapboxStyleException(Intrinsics.s("Set projection failed: ", error));
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getDelegate$extension_style_publicRelease, reason: from getter */
    public final StyleInterface getDelegate() {
        return this.delegate;
    }

    @NotNull
    public final ProjectionName getName() {
        return this.name;
    }

    public final void setDelegate$extension_style_publicRelease(@Nullable StyleInterface styleInterface) {
        this.delegate = styleInterface;
    }
}
