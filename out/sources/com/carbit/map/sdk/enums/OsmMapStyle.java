package com.carbit.map.sdk.enums;

import kotlin.Metadata;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/carbit/map/sdk/enums/OsmMapStyle;", "", EasyDriveProp.VALUE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEFAULT", "CARBIT", "STREET", "OUTDOOR", "OUTDOOR_ONLINE", "BASIC", "BRIGHT", "POSITRON", "DARK", "TERRAIN", "SATELLITE", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum OsmMapStyle {
    DEFAULT("style/osm_style.json"),
    CARBIT("style/carbit_style.json"),
    STREET("style/street.json"),
    OUTDOOR("style/outdoor.json"),
    OUTDOOR_ONLINE("style/outdoor_online.json"),
    BASIC("style/basic.json"),
    BRIGHT("style/bright.json"),
    POSITRON("style/positron.json"),
    DARK("style/carbit_dark_style.json"),
    TERRAIN("style/terrain.json"),
    SATELLITE("style/satellite.json");


    @NotNull
    private final String value;

    OsmMapStyle(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
