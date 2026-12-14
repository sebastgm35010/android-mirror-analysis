package com.carbit.group.callback;

import android.app.Application;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public class Error {
    private static final String CODE_PREFIX = "group_error_code_";

    public static class Code {
        public static final int AUTHORIZE_FAILED = -1;
        public static final int BAD_PASSWD_FORMAT = -107;
        public static final int ERROR_EXCEPTION = -20003;
        public static final int ERROR_SOCKET_DISCONNECT = -20002;
        public static final int INNER_SERVER_ERROR = -999;
        public static final int INVALID_ROOM_ID = -5;
        public static final int MISS_DESTINATION_DISTRICT = -65;
        public static final int MISS_DESTINATION_LOCATION = -32;
        public static final int MISS_DESTINATION_NAME = -33;
        public static final int NEED_ROOM_PASSWD = -106;
        public static final int NOT_IN_THE_ROOM = -8;
        public static final int OK = 0;
        public static final int OVER_MAX_ROOM_NUM = -10;
        public static final int OVER_MAX_USER_NUM = -11;
        public static final int PARAM_MISSING = -17;
        public static final int PARAM_NOT_CORRECT = -18;
        public static final int ROOM_NAME_ERROR = -104;
        public static final int ROOM_PASSWD_ISWRONG = -109;
        public static final int TOKEN_INVALID = 1015;
        public static final int UNAUTHORIZED = -2;
        public static final int USER_ID_NULL = -208;
        public static final int WEB_SOCKET_SERVER_BUSY = -300;
        public static final int WEB_SOCKET_SERVER_ID_ERROR = -301;
    }

    @Nullable
    public static String getMessage(Application application, int i7) {
        if (application == null) {
            return null;
        }
        String string = Integer.toString(i7);
        if (i7 < 0) {
            string = string.replace("-", FileUtils.FILE_EXTENSION_SEPARATOR);
        }
        Resources resources = application.getResources();
        int identifier = resources.getIdentifier(CODE_PREFIX + string, TypedValues.Custom.S_STRING, application.getPackageName());
        if (identifier > 0) {
            return resources.getString(identifier);
        }
        return null;
    }
}
