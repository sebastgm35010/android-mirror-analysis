package com.carbit.map.sdk.enums;

import com.caverock.androidsvg.SVGParser;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import kotlin.Metadata;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lcom/carbit/map/sdk/enums/OsmLanguage;", "", EasyDriveProp.VALUE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Arabic", "German", "English", "Esperanto", "Spanish", "Persian", "French", "Hebrew", "Indonesian", "Italian", "Japanese", "Korean", "Dutch", "Norwegian", "Portuguese", "Russian", "Thai", "Turkish", "Ukrainian", "Vietnamese", "Chinese", "Chinese_T", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum OsmLanguage {
    Arabic(V6Worldview.ARGENTINA),
    German("de"),
    English("en"),
    Esperanto("eo"),
    Spanish("es"),
    Persian("fa"),
    French("fr"),
    Hebrew("he"),
    Indonesian("id"),
    Italian("it"),
    Japanese("ja"),
    Korean("ko"),
    Dutch("nl"),
    Norwegian(SVGParser.XML_STYLESHEET_ATTR_ALTERNATE_NO),
    Portuguese("pt"),
    Russian(V6Worldview.RUSSIA),
    Thai("th"),
    Turkish(V6Worldview.TURKEY),
    Ukrainian("uk"),
    Vietnamese("vi"),
    Chinese("zh-Hans"),
    Chinese_T("zh-Hant");


    @NotNull
    private final String value;

    OsmLanguage(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
