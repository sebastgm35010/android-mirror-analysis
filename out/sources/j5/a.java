package j5;

import java.util.List;
import net.easyconn.carman.thirdapp.entity.AppInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    void i(List list);

    void onPackageAdd(AppInfo appInfo);

    void onPackageRemove(AppInfo appInfo);

    /* JADX INFO: renamed from: j5.a$a, reason: collision with other inner class name */
    public static class C0227a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AppInfo f48547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f48548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Boolean f48549d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f48550e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f48551f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f48552g;

        public C0227a(AppInfo appInfo, boolean z6, Integer num) {
            this.f48546a = 1;
            this.f48552g = false;
            this.f48547b = appInfo;
            this.f48548c = z6;
            this.f48549d = Boolean.valueOf(z6);
            this.f48550e = num;
            this.f48551f = appInfo.getIs_landscape_srceen();
        }

        public C0227a(int i7) {
            this.f48552g = false;
            this.f48546a = i7;
            this.f48549d = Boolean.FALSE;
        }

        public C0227a(AppInfo appInfo) {
            this.f48546a = 1;
            this.f48552g = false;
            this.f48547b = appInfo;
            this.f48551f = appInfo.getIs_landscape_srceen();
            this.f48549d = Boolean.FALSE;
            this.f48552g = true;
        }
    }
}
