package com.mapbox.maps.extension.style.model;

import com.mapbox.maps.MapboxExperimental;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.utils.ExpectedUtilsKt;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/maps/extension/style/model/ModelExtensionImpl;", "Lcom/mapbox/maps/extension/style/StyleContract$StyleModelExtension;", "builder", "Lcom/mapbox/maps/extension/style/model/ModelExtensionImpl$Builder;", "(Lcom/mapbox/maps/extension/style/model/ModelExtensionImpl$Builder;)V", "bindTo", "", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "Builder", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@MapboxExperimental
public final class ModelExtensionImpl implements StyleContract.StyleModelExtension {

    @NotNull
    private final Builder builder;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/mapbox/maps/extension/style/model/ModelExtensionImpl$Builder;", "", "modelId", "", "(Ljava/lang/String;)V", "getModelId", "()Ljava/lang/String;", ModelSourceWrapper.URL, "getUri$extension_style_publicRelease", "setUri$extension_style_publicRelease", "build", "Lcom/mapbox/maps/extension/style/model/ModelExtensionImpl;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @MapboxExperimental
    public static final class Builder {

        @NotNull
        private final String modelId;

        @NotNull
        private String uri;

        public Builder(@NotNull String modelId) {
            Intrinsics.j(modelId, "modelId");
            this.modelId = modelId;
            this.uri = "";
        }

        @NotNull
        public final ModelExtensionImpl build() {
            if (this.uri.length() != 0) {
                return new ModelExtensionImpl(this);
            }
            throw new IllegalStateException("3D Model extension requires model uri input.");
        }

        @NotNull
        public final String getModelId() {
            return this.modelId;
        }

        @NotNull
        /* JADX INFO: renamed from: getUri$extension_style_publicRelease, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        public final void setUri$extension_style_publicRelease(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            this.uri = str;
        }

        @NotNull
        public final Builder uri(@NotNull String uri) {
            Intrinsics.j(uri, "uri");
            setUri$extension_style_publicRelease(uri);
            return this;
        }
    }

    public ModelExtensionImpl(@NotNull Builder builder) {
        Intrinsics.j(builder, "builder");
        this.builder = builder;
    }

    @Override // com.mapbox.maps.extension.style.StyleContract.StyleModelExtension
    public void bindTo(@NotNull StyleInterface delegate) {
        Intrinsics.j(delegate, "delegate");
        ExpectedUtilsKt.check(delegate.addStyleModel(this.builder.getModelId(), this.builder.getUri()));
    }
}
