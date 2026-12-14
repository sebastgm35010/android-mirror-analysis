package l2;

import android.content.Context;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.utils.SpUtil;
import rx.Observable;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.functions.Action1;
import rx.internal.util.RxThreadFactory;
import rx.plugins.RxJavaHooks;
import rx.plugins.RxJavaSchedulersHook;

/* JADX INFO: loaded from: classes7.dex */
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static j f53279c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f53280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Subscription f53281b;

    class a implements Action1 {
        a() {
        }

        @Override // rx.functions.Action1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void call(Long l6) {
            if (j.this.f()) {
                if (j.this.f53280a != null) {
                    Iterator it = j.this.f53280a.iterator();
                    while (it.hasNext()) {
                        ((x1.b) it.next()).homeModelChange(2);
                    }
                    return;
                }
                return;
            }
            if (j.this.f53280a != null) {
                Iterator it2 = j.this.f53280a.iterator();
                while (it2.hasNext()) {
                    ((x1.b) it2.next()).homeModelChange(1);
                }
            }
        }
    }

    private j() {
    }

    public static synchronized j c() {
        try {
            if (f53279c == null) {
                f53279c = new j();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f53279c;
    }

    private Observable e() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        return Observable.interval(3600 - ((calendar.get(12) * 60) + calendar.get(13)), 3600L, TimeUnit.SECONDS, RxJavaHooks.onNewThreadScheduler(RxJavaSchedulersHook.createNewThreadScheduler(new RxThreadFactory("TimerMapNightMode ")))).observeOn(AndroidSchedulers.mainThread());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        Calendar calendar = Calendar.getInstance(Locale.getDefault());
        calendar.setTime(new Date());
        int i7 = calendar.get(2);
        int i8 = calendar.get(11);
        if (i7 < 4 || i7 > 8) {
            return i8 >= 18 || i8 < 7;
        }
        return i8 >= 19 || i8 < 6;
    }

    private void i() {
        Subscription subscription = this.f53281b;
        if (subscription != null) {
            if (!subscription.isUnsubscribed()) {
                this.f53281b.unsubscribe();
            }
            this.f53281b = null;
        }
    }

    public int d(Context context) {
        int i7 = SpUtil.getInt(context, "sp_home_theme_model", 0);
        if (i7 != 0) {
            return i7;
        }
        return f() ? 2 : 1;
    }

    public void g(Context context, x1.b bVar) {
        if (this.f53280a == null) {
            this.f53280a = new ArrayList();
        }
        this.f53280a.add(bVar);
    }

    public void h(Context context) {
        int i7 = SpUtil.getInt(context, "sp_home_theme_model", 0);
        if (i7 == 0) {
            i();
            if (this.f53281b == null) {
                if (f()) {
                    List list = this.f53280a;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((x1.b) it.next()).homeModelChange(2);
                        }
                    }
                } else {
                    List list2 = this.f53280a;
                    if (list2 != null) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            ((x1.b) it2.next()).homeModelChange(1);
                        }
                    }
                }
                this.f53281b = e().subscribe(new a());
                return;
            }
            return;
        }
        if (i7 == 1) {
            i();
            List list3 = this.f53280a;
            if (list3 != null) {
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    ((x1.b) it3.next()).homeModelChange(1);
                }
                return;
            }
            return;
        }
        if (i7 == 2) {
            i();
            List list4 = this.f53280a;
            if (list4 != null) {
                Iterator it4 = list4.iterator();
                while (it4.hasNext()) {
                    ((x1.b) it4.next()).homeModelChange(2);
                }
            }
        }
    }
}
