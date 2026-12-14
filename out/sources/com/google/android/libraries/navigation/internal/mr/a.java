package com.google.android.libraries.navigation.internal.mr;

import android.content.Context;
import com.google.android.libraries.navigation.internal.mk.bg;
import com.google.android.libraries.navigation.internal.mk.bl;
import com.google.android.libraries.navigation.internal.mk.bm;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends bm {
    public a(Context context, bg bgVar) {
        super(context, bgVar);
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bm, com.google.android.libraries.navigation.internal.mk.ax
    protected final bl g() {
        return new bl();
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bm
    protected void q(List list) {
        list.add(new d(this));
        super.q(list);
    }
}
