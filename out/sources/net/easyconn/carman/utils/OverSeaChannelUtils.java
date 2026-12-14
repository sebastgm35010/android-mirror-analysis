package net.easyconn.carman.utils;

/* JADX INFO: loaded from: classes8.dex */
public class OverSeaChannelUtils {
    private static boolean isGoalChannel(String str, String str2) {
        if (str2 == null) {
            return false;
        }
        return str2.equals(str);
    }

    public static boolean isNBJLChannel(String str) {
        return isGoalChannel(str, "49601");
    }
}
