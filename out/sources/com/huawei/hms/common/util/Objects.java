package com.huawei.hms.common.util;

import com.huawei.hms.common.Preconditions;
import com.huawei.hms.framework.common.ContainerUtils;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class Objects {

    public static final class ToStringHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f43100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f43101b;

        private ToStringHelper(Object obj) {
            this.f43101b = Preconditions.checkNotNull(obj);
            this.f43100a = new ArrayList();
        }

        public final ToStringHelper add(String str, Object obj) {
            String str2 = (String) Preconditions.checkNotNull(str);
            String strValueOf = String.valueOf(obj);
            this.f43100a.add(str2 + ContainerUtils.KEY_VALUE_DELIMITER + strValueOf);
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f43101b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f43100a.size();
            for (int i7 = 0; i7 < size; i7++) {
                sb.append(this.f43100a.get(i7));
                if (i7 < size - 1) {
                    sb.append(SearchAddress.SEPARATOR);
                }
            }
            sb.append('}');
            return sb.toString();
        }

        /* synthetic */ ToStringHelper(Object obj, byte b7) {
            this(obj);
        }
    }

    private Objects() {
        throw new AssertionError("illegal argument");
    }

    public static boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(obj, (byte) 0);
    }
}
