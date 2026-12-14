package i2;

import com.spotify.android.appremote.api.ContentApi;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import net.easyconn.carman.mirror.PalaceGridItemSpotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public enum c {
    NONE("none"),
    MAPBOX("mapbox"),
    MAPBOX_TRACK("mapbox_track"),
    MAPBOX_GROUP("mapbox_group"),
    NAVI("navi"),
    SPOTIFY(PalaceGridItemSpotify.KEY_SPOTIFY),
    RADIO_MUSIC("radio_music"),
    MUSIC(EasyDriveProp.MUSIC),
    QQ_MUSIC("qq_music"),
    WECHAT("wechat"),
    SCHEDULEMANAGER("schedulemanager"),
    XMLY_MUSIC("xmly_music"),
    PHONE(PalaceGridItemLocal.KEY_PHONE),
    YOUTOBE("youtobe"),
    SETTING(PalaceGridItemLocal.KEY_SETTING),
    OTA("ota"),
    MANAGER_APP("manager_app"),
    IM("im"),
    APP("app"),
    LOGO("logo"),
    CONTROL("control"),
    DRIVE_ASSIST("drive_assist"),
    DRIVING_RECORD("driving record"),
    TO_CUSTOM("toc"),
    CAR_DESKTOP("car_desktop"),
    GOOGLE_MAP("google_map"),
    MEMBER_CENTER("member_center"),
    DEFAULT(ContentApi.ContentType.DEFAULT),
    VM("vm");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());

    @NotNull
    private final String value;

    c(String str) {
        this.value = str;
    }

    public final String g() {
        return this.value;
    }
}
