package com.google.android.libraries.navigation.internal.mk;

import android.view.View;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.IdentityHashMap;
import java.util.Map;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
public final class cn implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f28829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f28830b;

    public static final cn a(View view) {
        cn cnVar = (cn) view.getTag(R.drawable.abc_ic_menu_share_mtrl_alpha);
        if (cnVar != null) {
            return cnVar;
        }
        boolean zIsLongClickable = view.isLongClickable();
        cn cnVar2 = new cn();
        view.setOnClickListener(cnVar2);
        view.setOnLongClickListener(cnVar2);
        view.setTag(R.drawable.abc_ic_menu_share_mtrl_alpha, cnVar2);
        if (zIsLongClickable) {
            return cnVar2;
        }
        view.setLongClickable(false);
        return cnVar2;
    }

    public final void b(bq bqVar, View.OnClickListener onClickListener) {
        if (onClickListener != null) {
            if (this.f28829a == null) {
                this.f28829a = new IdentityHashMap();
            }
            this.f28829a.put(bqVar, onClickListener);
        } else {
            Map map = this.f28829a;
            if (map != null) {
                map.remove(bqVar);
            }
        }
    }

    public final void c(bq bqVar, View.OnLongClickListener onLongClickListener) {
        if (onLongClickListener != null) {
            if (this.f28830b == null) {
                this.f28830b = new IdentityHashMap();
            }
            this.f28830b.put(bqVar, onLongClickListener);
        } else {
            Map map = this.f28830b;
            if (map != null) {
                map.remove(bqVar);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Map map = this.f28829a;
        if (map == null) {
            return;
        }
        er erVarO = er.o(map.values());
        int size = erVarO.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((View.OnClickListener) erVarO.get(i7)).onClick(view);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Map map = this.f28830b;
        if (map == null) {
            return false;
        }
        er erVarO = er.o(map.values());
        int size = erVarO.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((View.OnLongClickListener) erVarO.get(i7)).onLongClick(view);
        }
        return !erVarO.isEmpty();
    }
}
