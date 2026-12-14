package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMRTLog;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class am implements ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<Integer> f45923a;

    public am(Set<Integer> set) {
        this.f45923a = null;
        this.f45923a = new HashSet(set);
    }

    @Override // com.umeng.analytics.pro.ac
    public boolean a() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i7 = 7;
            int i8 = calendar.get(7) - 1;
            if (i8 != 0) {
                i7 = i8;
            }
            Set<Integer> set = this.f45923a;
            if (set != null && set.contains(Integer.valueOf(i7))) {
                return true;
            }
            String str = "";
            Iterator<Integer> it = this.f45923a.iterator();
            while (it.hasNext()) {
                str = str + it.next() + ",";
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "WeekOn skipped. day of week: " + i7 + "; config: " + str);
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.umeng.analytics.pro.ac
    public boolean b() {
        return !a();
    }

    @Override // com.umeng.analytics.pro.ac
    public long c() {
        return 0L;
    }
}
