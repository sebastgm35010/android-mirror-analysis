package o3;

import net.easyconn.carman.ble.model.PacketCommand;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static a a() {
        return a.b((byte) 80, new byte[0]);
    }

    public static a b(byte[] bArr) {
        return a.b(PacketCommand.COMMAND_EC_BTP_NOTIFY_AP_INFO, bArr);
    }

    public static a c(Long l6) {
        return a.b((byte) 1, t3.f.e(l6.longValue()));
    }

    public static a d(byte[] bArr) {
        return a.b((byte) 49, bArr);
    }
}
