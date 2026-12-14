package net.easyconn.carman.utils;

import com.google.gson.reflect.TypeToken;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.model.VMAppWhiteListEntity;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.mirror.MirrorGoogleCard;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R6\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lnet/easyconn/carman/utils/VMAppWhiteListUtil;", "", "()V", "VMAPPWHITELIST", "", "getVMAPPWHITELIST", "()Ljava/lang/String;", EasyDriveProp.VALUE, "", "Lnet/easyconn/carman/common/httpapi/model/VMAppWhiteListEntity;", "appWhiteList", "getAppWhiteList", "()Ljava/util/List;", "setAppWhiteList", "(Ljava/util/List;)V", com.umeng.ccg.a.B, "", "module_ec_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VMAppWhiteListUtil {

    @NotNull
    public static final VMAppWhiteListUtil INSTANCE = new VMAppWhiteListUtil();

    @NotNull
    private static final String VMAPPWHITELIST = "KEY_VM_APP_WHITE_LIST";

    @Nullable
    private static List<VMAppWhiteListEntity> appWhiteList;

    private VMAppWhiteListUtil() {
    }

    @Nullable
    public final List<VMAppWhiteListEntity> getAppWhiteList() {
        List<VMAppWhiteListEntity> list = appWhiteList;
        if (list != null) {
            return list;
        }
        String string = SpUtil.getString(net.easyconn.carman.common.base.x.a(), VMAPPWHITELIST, "");
        Intrinsics.i(string, "getString(...)");
        return (List) GsonUtils.fromJson(string, new TypeToken<List<? extends VMAppWhiteListEntity>>() { // from class: net.easyconn.carman.utils.VMAppWhiteListUtil$appWhiteList$1
        }.getType());
    }

    @NotNull
    public final String getVMAPPWHITELIST() {
        return VMAPPWHITELIST;
    }

    public final void mock() {
        setAppWhiteList(kotlin.collections.f.g(new VMAppWhiteListEntity("Google Maps", MirrorGoogleCard.PACKAGE_NAME, "https://gimg2.baidu.com/image_search/src=http%3A%2F%2Fstatic.cnbetacdn.com%2Farticle%2F2020%2F0206%2Fc540e5681545273.png&refer=http%3A%2F%2Fstatic.cnbetacdn.com&app=2002&size=f9999,10000&q=a80&n=0&g=0n&fmt=jpeg?sec=1648621822&t=899d726e4c3d066edb293fbd07793c95", 0)));
    }

    public final void setAppWhiteList(@Nullable List<VMAppWhiteListEntity> list) {
        if (list != null) {
            SpUtil.put(net.easyconn.carman.common.base.x.a(), VMAPPWHITELIST, GsonUtils.toJson(list));
        }
        appWhiteList = list;
    }
}
