package net.easyconn.carman.mirror.vm;

import java.util.Comparator;
import java.util.List;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;

/* JADX INFO: loaded from: classes7.dex */
public class c implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f56095b;

    public c(List list) {
        this.f56095b = list;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(WhiteAndBlackAppListResponse.AppListBean appListBean, WhiteAndBlackAppListResponse.AppListBean appListBean2) {
        boolean zContains = this.f56095b.contains(appListBean);
        boolean zContains2 = this.f56095b.contains(appListBean2);
        if (zContains && zContains2) {
            return Integer.compare(this.f56095b.indexOf(appListBean), this.f56095b.indexOf(appListBean2));
        }
        if (zContains) {
            return -1;
        }
        return zContains2 ? 1 : 0;
    }
}
