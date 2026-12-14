package x4;

import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.base.BaseActivity;
import rx.Observable;
import rx.android.schedulers.AndroidSchedulers;

/* JADX INFO: loaded from: classes8.dex */
public class a implements w4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BaseActivity f60825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC0380a f60826b;

    /* JADX INFO: renamed from: x4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0380a {
    }

    public a(BaseActivity baseActivity) {
        this.f60825a = baseActivity;
    }

    @Override // y4.a
    public Observable a() {
        return Observable.interval(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread());
    }

    public void b(InterfaceC0380a interfaceC0380a) {
        this.f60826b = interfaceC0380a;
    }
}
