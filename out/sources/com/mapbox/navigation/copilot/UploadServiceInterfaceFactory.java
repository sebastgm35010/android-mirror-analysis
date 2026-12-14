package com.mapbox.navigation.copilot;

import com.mapbox.common.UploadServiceFactory;
import com.mapbox.common.UploadServiceInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/copilot/UploadServiceInterfaceFactory;", "", "()V", "retrieveUploadServiceInterface", "Lcom/mapbox/common/UploadServiceInterface;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UploadServiceInterfaceFactory {

    @NotNull
    public static final UploadServiceInterfaceFactory INSTANCE = new UploadServiceInterfaceFactory();

    private UploadServiceInterfaceFactory() {
    }

    @NotNull
    public final UploadServiceInterface retrieveUploadServiceInterface() {
        UploadServiceInterface uploadServiceFactory = UploadServiceFactory.getInstance();
        Intrinsics.i(uploadServiceFactory, "getInstance()");
        return uploadServiceFactory;
    }
}
