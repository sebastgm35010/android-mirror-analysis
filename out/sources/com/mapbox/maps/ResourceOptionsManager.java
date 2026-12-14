package com.mapbox.maps;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.spotify.android.appremote.api.ContentApi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u001f\u0010\u0011\u001a\u00020\u00122\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0018"}, d2 = {"Lcom/mapbox/maps/ResourceOptionsManager;", "", "resourceOptions", "Lcom/mapbox/maps/ResourceOptions;", "(Lcom/mapbox/maps/ResourceOptions;)V", "getResourceOptions", "()Lcom/mapbox/maps/ResourceOptions;", "setResourceOptions", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "update", "", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/ResourceOptions$Builder;", "Lkotlin/ExtensionFunctionType;", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ResourceOptionsManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: default, reason: not valid java name */
    @Nullable
    private static ResourceOptionsManager f1323default;

    @NotNull
    private ResourceOptions resourceOptions;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\u000eR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/maps/ResourceOptionsManager$Companion;", "", "()V", ContentApi.ContentType.DEFAULT, "Lcom/mapbox/maps/ResourceOptionsManager;", "destroyDefault", "", "getDefault", "context", "Landroid/content/Context;", "defaultToken", "", "getTokenResId", "", "getTokenResId$sdk_publicRelease", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ResourceOptionsManager getDefault$default(Companion companion, Context context, String str, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                str = null;
            }
            return companion.getDefault(context, str);
        }

        public final void destroyDefault() {
            ResourceOptionsManager.f1323default = null;
        }

        @NotNull
        public final synchronized ResourceOptionsManager getDefault(@NotNull Context context, @Nullable final String defaultToken) {
            Intrinsics.j(context, "context");
            if (defaultToken != null) {
                ResourceOptionsManager resourceOptionsManager = ResourceOptionsManager.f1323default;
                if (resourceOptionsManager != null) {
                    resourceOptionsManager.update(new Function1<ResourceOptions.Builder, Unit>() { // from class: com.mapbox.maps.ResourceOptionsManager$Companion$getDefault$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((ResourceOptions.Builder) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull ResourceOptions.Builder update) {
                            Intrinsics.j(update, "$this$update");
                            update.accessToken(defaultToken);
                        }
                    });
                    return resourceOptionsManager;
                }
                ResourceOptions resourceOptionsBuild = MapInitOptionsKt.applyDefaultParams(new ResourceOptions.Builder(), context).accessToken(defaultToken).build();
                Intrinsics.i(resourceOptionsBuild, "builder.build()");
                ResourceOptionsManager resourceOptionsManager2 = new ResourceOptionsManager(resourceOptionsBuild);
                ResourceOptionsManager.f1323default = resourceOptionsManager2;
                return resourceOptionsManager2;
            }
            ResourceOptionsManager resourceOptionsManager3 = ResourceOptionsManager.f1323default;
            if (resourceOptionsManager3 != null) {
                return resourceOptionsManager3;
            }
            if (getTokenResId$sdk_publicRelease(context) == 0) {
                throw new MapboxConfigurationException();
            }
            ResourceOptions resourceOptionsBuild2 = MapInitOptionsKt.applyDefaultParams(new ResourceOptions.Builder(), context).build();
            Intrinsics.i(resourceOptionsBuild2, "builder.build()");
            ResourceOptionsManager resourceOptionsManager4 = new ResourceOptionsManager(resourceOptionsBuild2);
            ResourceOptionsManager.f1323default = resourceOptionsManager4;
            return resourceOptionsManager4;
        }

        public final int getTokenResId$sdk_publicRelease(@NotNull Context context) {
            Intrinsics.j(context, "context");
            return context.getResources().getIdentifier(MapboxConstants.MAPBOX_ACCESS_TOKEN_RESOURCE_NAME, TypedValues.Custom.S_STRING, context.getPackageName());
        }

        private Companion() {
        }
    }

    public ResourceOptionsManager(@NotNull ResourceOptions resourceOptions) {
        Intrinsics.j(resourceOptions, "resourceOptions");
        this.resourceOptions = resourceOptions;
    }

    public static /* synthetic */ ResourceOptionsManager copy$default(ResourceOptionsManager resourceOptionsManager, ResourceOptions resourceOptions, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            resourceOptions = resourceOptionsManager.resourceOptions;
        }
        return resourceOptionsManager.copy(resourceOptions);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResourceOptions getResourceOptions() {
        return this.resourceOptions;
    }

    @NotNull
    public final ResourceOptionsManager copy(@NotNull ResourceOptions resourceOptions) {
        Intrinsics.j(resourceOptions, "resourceOptions");
        return new ResourceOptionsManager(resourceOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ResourceOptionsManager) && Intrinsics.e(this.resourceOptions, ((ResourceOptionsManager) other).resourceOptions);
    }

    @NotNull
    public final ResourceOptions getResourceOptions() {
        return this.resourceOptions;
    }

    public int hashCode() {
        return this.resourceOptions.hashCode();
    }

    public final void setResourceOptions(@NotNull ResourceOptions resourceOptions) {
        Intrinsics.j(resourceOptions, "<set-?>");
        this.resourceOptions = resourceOptions;
    }

    @NotNull
    public String toString() {
        return "ResourceOptionsManager(resourceOptions=" + this.resourceOptions + ')';
    }

    public final void update(@NotNull Function1<? super ResourceOptions.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        ResourceOptions.Builder builder = this.resourceOptions.toBuilder();
        block.invoke(builder);
        ResourceOptions resourceOptionsBuild = builder.build();
        Intrinsics.i(resourceOptionsBuild, "resourceOptions.toBuilder().apply(block).build()");
        this.resourceOptions = resourceOptionsBuild;
    }
}
