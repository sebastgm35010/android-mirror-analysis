package net.easyconn.carman.utils;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import net.easyconn.carman.common.httpapi.HttpConstants;

/* JADX INFO: loaded from: classes8.dex */
public class HardCodecUtil {

    @Nullable
    private static Map<String, Object> mCodecParams;
    private static boolean mNeedLimit;
    private static int mOutLevel;

    static {
        boolean z6 = SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "hard_code_limit", false);
        mNeedLimit = z6;
        if (z6) {
            setCodecParams();
        }
    }

    @Nullable
    public static Map<String, Object> getCodecParams() {
        return mCodecParams;
    }

    public static int getOutLevel() {
        return mOutLevel;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    private static int getProfileLevel(byte[] bArr) {
        int i7;
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i8 = 0;
        while (true) {
            if (i8 >= bArr.length - 4) {
                i7 = -1;
                break;
            }
            byte b7 = bArr[i8];
            if (b7 == 0 && bArr[i8 + 1] == 0 && bArr[i8 + 2] == 0 && bArr[i8 + 3] == 1) {
                i7 = i8 + 4;
                if (bArr[i7] == 103) {
                    break;
                }
                if (i8 >= bArr.length - 3) {
                }
                i8++;
            } else {
                if (i8 >= bArr.length - 3 && b7 == 0 && bArr[i8 + 1] == 0 && bArr[i8 + 2] == 1) {
                    i7 = i8 + 3;
                    if (bArr[i7] == 103) {
                        break;
                    }
                }
                i8++;
            }
        }
        if (i7 == -1) {
            L.d("HardCodecUtil", "未找到SPS数据");
            return 0;
        }
        int i9 = bArr[i7 + 1] & 255;
        int i10 = bArr[i7 + 3] & 255;
        L.d("HardCodecUtil", "sps result->spsStart: " + i7 + ", profileIdc: " + i9 + ", levelIdc: " + i10 + ", cost: " + (SystemClock.uptimeMillis() - jUptimeMillis));
        return i10;
    }

    public static boolean isNeedResetCodec(byte[] bArr) {
        int profileLevel = getProfileLevel(bArr);
        if (mNeedLimit) {
            return false;
        }
        if (profileLevel <= 42) {
            L.d("HardCodecUtil", "no need to add limit");
            return false;
        }
        mNeedLimit = true;
        SpUtil.put(net.easyconn.carman.common.base.x.a(), "hard_code_limit", Boolean.TRUE);
        setCodecParams();
        return true;
    }

    private static void setCodecParams() {
        L.d("HardCodecUtil", "setCodecParams");
        mCodecParams = new HashMap();
        mCodecParams.put(HttpConstants.LEVEL, 8192);
    }

    public static void setOutLevel(int i7) {
        mOutLevel = i7;
    }
}
