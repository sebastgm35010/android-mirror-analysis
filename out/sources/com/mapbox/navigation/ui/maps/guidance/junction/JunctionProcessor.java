package com.mapbox.navigation.ui.maps.guidance.junction;

import android.graphics.Bitmap;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.ResourceData;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadResult;
import com.mapbox.common.ResourceLoadStatus;
import com.mapbox.navigation.ui.maps.guidance.junction.JunctionProcessor;
import com.mapbox.navigation.ui.maps.guidance.junction.api.MapboxRasterToBitmapParser;
import com.mapbox.navigation.ui.utils.internal.extensions.BannerInstructionExKt;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoadRequest;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001c\u0010\u0012\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0002J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionProcessor;", "", "()V", "getJunctionUrl", "", "bannerInstructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "isJunctionAvailable", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult;", "instruction", "prepareRequest", "url", UMModuleRegister.PROCESS, "action", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionAction;", "processRaster", "raster", "", "processResponse", "response", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/common/ResourceLoadError;", "Lcom/mapbox/common/ResourceLoadResult;", "findJunctionUrl", "", "Lcom/mapbox/api/directions/v5/models/BannerComponents;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class JunctionProcessor {

    @NotNull
    public static final JunctionProcessor INSTANCE = new JunctionProcessor();

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResourceLoadStatus.values().length];
            iArr[ResourceLoadStatus.AVAILABLE.ordinal()] = 1;
            iArr[ResourceLoadStatus.UNAUTHORIZED.ordinal()] = 2;
            iArr[ResourceLoadStatus.NOT_FOUND.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private JunctionProcessor() {
    }

    private final String findJunctionUrl(List<? extends BannerComponents> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            BannerComponents bannerComponents = (BannerComponents) next;
            if (Intrinsics.e(bannerComponents.type(), BannerComponents.GUIDANCE_VIEW) && (Intrinsics.e(bannerComponents.subType(), BannerComponents.JCT) || Intrinsics.e(bannerComponents.subType(), BannerComponents.SAPA) || Intrinsics.e(bannerComponents.subType(), BannerComponents.CITYREAL) || Intrinsics.e(bannerComponents.subType(), BannerComponents.AFTERTOLL) || Intrinsics.e(bannerComponents.subType(), BannerComponents.TOLLBRANCH) || Intrinsics.e(bannerComponents.subType(), "exit") || Intrinsics.e(bannerComponents.subType(), BannerComponents.EXPRESSWAY_ENTRANCE))) {
                break;
            }
        }
        BannerComponents bannerComponents2 = (BannerComponents) next;
        if (bannerComponents2 == null) {
            return null;
        }
        return bannerComponents2.imageUrl();
    }

    private final String getJunctionUrl(BannerInstructions bannerInstructions) {
        List<BannerComponents> bannerComponents = BannerInstructionExKt.getBannerComponents(bannerInstructions);
        if (bannerComponents == null) {
            return null;
        }
        return findJunctionUrl(bannerComponents);
    }

    private final JunctionResult isJunctionAvailable(BannerInstructions instruction) {
        String junctionUrl = getJunctionUrl(instruction);
        JunctionResult.JunctionAvailable junctionAvailable = junctionUrl != null ? new JunctionResult.JunctionAvailable(junctionUrl) : null;
        return junctionAvailable == null ? JunctionResult.JunctionUnavailable.INSTANCE : junctionAvailable;
    }

    private final JunctionResult prepareRequest(String url) {
        return new JunctionResult.JunctionRequest(new ResourceLoadRequest(url));
    }

    private final JunctionResult processRaster(byte[] raster) {
        Object objFold = MapboxRasterToBitmapParser.parse(raster).fold(new Expected.Transformer() { // from class: v.a
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return JunctionProcessor.m2107processRaster$lambda4((String) obj);
            }
        }, new Expected.Transformer() { // from class: v.b
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return JunctionProcessor.m2108processRaster$lambda5((Bitmap) obj);
            }
        });
        Intrinsics.i(objFold, "parse(raster).fold(\n    …)\n            }\n        )");
        return (JunctionResult) objFold;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processRaster$lambda-4, reason: not valid java name */
    public static final JunctionResult.JunctionBitmap m2107processRaster$lambda4(String error) {
        Intrinsics.j(error, "error");
        return new JunctionResult.JunctionBitmap.Failure(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processRaster$lambda-5, reason: not valid java name */
    public static final JunctionResult.JunctionBitmap m2108processRaster$lambda5(Bitmap value) {
        Intrinsics.j(value, "value");
        return new JunctionResult.JunctionBitmap.Success(value);
    }

    private final JunctionResult processResponse(Expected<ResourceLoadError, ResourceLoadResult> response) {
        Object objFold = response.fold(new Expected.Transformer() { // from class: v.c
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return JunctionProcessor.m2109processResponse$lambda2((ResourceLoadError) obj);
            }
        }, new Expected.Transformer() { // from class: v.d
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return JunctionProcessor.m2110processResponse$lambda3((ResourceLoadResult) obj);
            }
        });
        Intrinsics.i(objFold, "response.fold(\n         …}\n            }\n        )");
        return (JunctionResult) objFold;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processResponse$lambda-2, reason: not valid java name */
    public static final JunctionResult.JunctionRaster m2109processResponse$lambda2(ResourceLoadError error) {
        Intrinsics.j(error, "error");
        return new JunctionResult.JunctionRaster.Failure(error.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processResponse$lambda-3, reason: not valid java name */
    public static final JunctionResult.JunctionRaster m2110processResponse$lambda3(ResourceLoadResult responseData) {
        Intrinsics.j(responseData, "responseData");
        int i7 = WhenMappings.$EnumSwitchMapping$0[responseData.getStatus().ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                return i7 != 3 ? new JunctionResult.JunctionRaster.Failure("Unknown error") : new JunctionResult.JunctionRaster.Failure("Resource is missing");
            }
            return new JunctionResult.JunctionRaster.Failure("Your token cannot access this resource, contact support");
        }
        ResourceData data = responseData.getData();
        byte[] data2 = data == null ? null : data.getData();
        if (data2 == null) {
            data2 = new byte[0];
        }
        return data2.length == 0 ? JunctionResult.JunctionRaster.Empty.INSTANCE : new JunctionResult.JunctionRaster.Success(data2);
    }

    @NotNull
    public final JunctionResult process(@NotNull JunctionAction action) {
        Intrinsics.j(action, "action");
        if (action instanceof JunctionAction.CheckJunctionAvailability) {
            return isJunctionAvailable(((JunctionAction.CheckJunctionAvailability) action).getInstructions());
        }
        if (action instanceof JunctionAction.PrepareJunctionRequest) {
            return prepareRequest(((JunctionAction.PrepareJunctionRequest) action).getJunctionUrl());
        }
        if (action instanceof JunctionAction.ProcessJunctionResponse) {
            return processResponse(((JunctionAction.ProcessJunctionResponse) action).getResponse());
        }
        if (action instanceof JunctionAction.ParseRasterToBitmap) {
            return processRaster(((JunctionAction.ParseRasterToBitmap) action).getData());
        }
        throw new NoWhenBranchMatchedException();
    }
}
