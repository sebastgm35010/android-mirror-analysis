package com.carbit.group.core.socket.request;

import android.app.Application;
import android.location.Location;
import com.carbit.group.bean.socket.ReportLocationResponse;
import com.carbit.group.core.LogUtil;
import com.carbit.group.core.socket.RespCallback;
import com.carbit.group.core.socket.SocketRequest;
import com.carbit.group.geohash.GeoHash;
import com.google.android.exoplayer2.util.MimeTypes;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/carbit/group/core/socket/request/ReportLocationRequest;", "Lcom/carbit/group/core/socket/SocketRequest;", "Lcom/carbit/group/bean/socket/ReportLocationResponse;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "callback", "Lcom/carbit/group/core/socket/RespCallback;", "(Landroid/app/Application;Lcom/carbit/group/core/socket/RespCallback;)V", EasyDriveProp.LOC, "Landroid/location/Location;", "getLocation", "()Landroid/location/Location;", "setLocation", "(Landroid/location/Location;)V", "getRequestJson", "Lorg/json/JSONObject;", "onResponse", "", "json", "requestEvent", "", "responseEvent", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReportLocationRequest extends SocketRequest<ReportLocationResponse> {

    @Nullable
    private Location location;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportLocationRequest(@NotNull Application application, @NotNull RespCallback<ReportLocationResponse> callback) {
        super(application, callback);
        Intrinsics.j(application, "application");
        Intrinsics.j(callback, "callback");
    }

    @Nullable
    public final Location getLocation() {
        return this.location;
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    @NotNull
    public JSONObject getRequestJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            Location location = getLocation();
            if (location != null) {
                jSONObject.put("l", GeoHash.getGeoHash(location.getLatitude(), location.getLongitude()));
                jSONObject.put("d", Float.valueOf(location.getBearing()));
                jSONObject.put(bc.aH, Float.valueOf(location.getSpeed()));
            }
        } catch (Exception e7) {
            LogUtil.INSTANCE.stack(requestEvent(), e7);
        }
        return jSONObject;
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    public void onResponse(@NotNull JSONObject json) {
        Intrinsics.j(json, "json");
        getCallback().onResponse(new ReportLocationResponse());
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    @NotNull
    public String requestEvent() {
        return EasyDriveProp.LOC;
    }

    @Override // com.carbit.group.core.socket.SocketRequest
    @NotNull
    public String responseEvent() {
        return "";
    }

    public final void setLocation(@Nullable Location location) {
        this.location = location;
    }
}
