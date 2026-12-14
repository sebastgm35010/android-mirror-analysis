package net.easyconn.carman.ec;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f55201c = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FragmentManager f55202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f55203b = new C0283a();

    /* JADX INFO: renamed from: net.easyconn.carman.ec.a$a, reason: collision with other inner class name */
    class C0283a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ProjectionPermissionFragment f55204a;

        C0283a() {
        }

        @Override // net.easyconn.carman.ec.a.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized ProjectionPermissionFragment get() {
            try {
                if (this.f55204a == null) {
                    this.f55204a = a.this.d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f55204a;
        }

        @Override // net.easyconn.carman.ec.a.c
        public synchronized void release() {
            this.f55204a = null;
        }
    }

    class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f55206a;

        b(d dVar) {
            this.f55206a = dVar;
        }

        @Override // net.easyconn.carman.ec.a.d
        public void a(int i7, Intent intent) {
            a.this.e();
            this.f55206a.a(i7, intent);
        }

        @Override // net.easyconn.carman.ec.a.d
        public void onError(String str) {
            a.this.e();
            this.f55206a.onError(str);
        }
    }

    interface c {
        Object get();

        void release();
    }

    public interface d {
        void a(int i7, Intent intent);

        void onError(String str);
    }

    public a(FragmentActivity fragmentActivity) {
        this.f55202a = fragmentActivity.getSupportFragmentManager();
    }

    private ProjectionPermissionFragment c() {
        return (ProjectionPermissionFragment) this.f55202a.findFragmentByTag(f55201c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ProjectionPermissionFragment d() {
        try {
            ProjectionPermissionFragment projectionPermissionFragmentC = c();
            if (projectionPermissionFragmentC != null) {
                return projectionPermissionFragmentC;
            }
            ProjectionPermissionFragment projectionPermissionFragment = new ProjectionPermissionFragment();
            this.f55202a.beginTransaction().add(projectionPermissionFragment, f55201c).commitNow();
            return projectionPermissionFragment;
        } catch (Exception e7) {
            L.e(f55201c, e7);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            ProjectionPermissionFragment projectionPermissionFragmentC = c();
            if (projectionPermissionFragmentC != null && projectionPermissionFragmentC.isAdded()) {
                this.f55202a.beginTransaction().remove(projectionPermissionFragmentC).commitNow();
            }
        } catch (Exception e7) {
            L.e(f55201c, e7);
        }
        this.f55203b.release();
    }

    public void f(d dVar) {
        ProjectionPermissionFragment projectionPermissionFragment = (ProjectionPermissionFragment) this.f55203b.get();
        if (projectionPermissionFragment == null) {
            L.e(f55201c, "requestMediaProjectionPermission fragment == null");
        } else {
            projectionPermissionFragment.O(new b(dVar));
        }
    }
}
