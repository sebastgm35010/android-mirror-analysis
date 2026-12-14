package net.easyconn.carman.common.stats.other;

import java.util.concurrent.TimeUnit;
import net.easyconn.carman.utils.L;
import rx.Observable;
import rx.functions.Action1;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: classes7.dex */
public class OtherUtils {
    private static final String TAG = "OtherUtils";
    private static OtherUtils utils;

    private OtherUtils() {
    }

    public static synchronized OtherUtils get() {
        try {
            if (utils == null) {
                utils = new OtherUtils();
            }
        } catch (Throwable th) {
            throw th;
        }
        return utils;
    }

    public void doAction() {
        Observable.interval(10L, TimeUnit.SECONDS).observeOn(Schedulers.io()).subscribe(new Action1<Long>() { // from class: net.easyconn.carman.common.stats.other.OtherUtils.1
            @Override // rx.functions.Action1
            public void call(Long l6) {
                L.e(OtherUtils.TAG, "-----------------" + System.currentTimeMillis());
            }
        });
    }
}
