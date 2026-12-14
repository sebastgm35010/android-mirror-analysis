package h4;

import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class s extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f47855h = "ECP_C2P_ENABLE_DOWNLOAD_PHONE_AUDIO";

    public s(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 65568;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d4  */
    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        String str = (this.f57079c.c() == null || this.f57079c.d() <= 0) ? "" : new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        String str2 = f47855h;
        L.d(str2, "receive:" + str);
        if (str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                boolean z11 = jSONObject.getBoolean("tts");
                boolean z12 = jSONObject.getBoolean("vr");
                boolean z13 = jSONObject.getBoolean("talkie");
                boolean z14 = jSONObject.getBoolean(EasyDriveProp.MUSIC);
                net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this.f57081e).m();
                boolean zV0 = b0VarM.v0();
                boolean z15 = true;
                boolean zOptBoolean = jSONObject.optBoolean("autoChangeToBT", true);
                if (BuildConfigBridge.getImpl().isVivo() || BuildConfigBridge.getImpl().isCPlus()) {
                    L.d(str2, "vivo or c+ channel, keep the original settings");
                } else {
                    if (!zV0) {
                        if (BuildConfigBridge.getImpl().isStand()) {
                            z6 = false;
                            z8 = false;
                            z9 = false;
                            z10 = false;
                            z7 = zOptBoolean;
                        } else {
                            if (net.easyconn.carman.common.base.o0.z().k()) {
                                ChannelUtil.isForceMusicToBluetooth(this.f57081e);
                            } else {
                                if (ChannelUtil.isAPFUChannel(this.f57081e)) {
                                    z15 = zOptBoolean;
                                } else if (zOptBoolean || b0VarM.t0()) {
                                    z13 = false;
                                    z14 = false;
                                }
                                z8 = z12;
                                z9 = z13;
                                z10 = z14;
                                z7 = z15;
                                if (ChannelUtil.isForceTTSToBluetooth(this.f57081e)) {
                                    z6 = false;
                                } else {
                                    z6 = z11;
                                }
                            }
                            z13 = false;
                            z14 = false;
                            z15 = false;
                            z8 = z12;
                            z9 = z13;
                            z10 = z14;
                            z7 = z15;
                            if (ChannelUtil.isForceTTSToBluetooth(this.f57081e)) {
                                z6 = false;
                            } else {
                                z6 = z11;
                            }
                        }
                    }
                    SpUtil.put(this.f57081e, "KEY_QQ_MUSIC_IS_ENABLE_BY_EC", Boolean.valueOf(!z10));
                    SpUtil.put(this.f57081e, "KEY_MUSIC_IS_ENABLE_BY_EC", Boolean.valueOf(zV0));
                    this.f57083g.S(z6, z8, z9, z10, z7);
                }
                z6 = z11;
                z7 = zOptBoolean;
                z8 = z12;
                z9 = z13;
                z10 = z14;
                SpUtil.put(this.f57081e, "KEY_QQ_MUSIC_IS_ENABLE_BY_EC", Boolean.valueOf(!z10));
                SpUtil.put(this.f57081e, "KEY_MUSIC_IS_ENABLE_BY_EC", Boolean.valueOf(zV0));
                this.f57083g.S(z6, z8, z9, z10, z7);
            } catch (Exception e7) {
                L.e(f47855h, e7);
                this.f57082f = e7;
                return C.RATE_UNSET_INT;
            }
        }
        return 0;
    }
}
