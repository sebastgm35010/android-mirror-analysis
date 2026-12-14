package com.carbit.map.sdk.utils;

import com.carbit.map.sdk.CarbitMapSDK;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.MD5Utils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/carbit/map/sdk/utils/IDGenerator;", "", "()V", "id", "", "getId", "()Ljava/lang/String;", "shortYMDHMS", "getShortYMDHMS", "generatorId", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IDGenerator {

    @NotNull
    public static final IDGenerator INSTANCE = new IDGenerator();

    private IDGenerator() {
    }

    private final String generatorId() {
        String strMd5 = MD5Utils.Md5(Intrinsics.s(CarbitMapSDK.INSTANCE.getDeviceId(), getShortYMDHMS()));
        Intrinsics.i(strMd5, "Md5(CarbitMapSDK.deviceId + shortYMDHMS)");
        return strMd5;
    }

    private final String getShortYMDHMS() {
        String str = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        Intrinsics.i(str, "SimpleDateFormat(\"yyyyMMddHHmmss\").format(Date())");
        return str;
    }

    @NotNull
    public final String getId() {
        return generatorId();
    }
}
