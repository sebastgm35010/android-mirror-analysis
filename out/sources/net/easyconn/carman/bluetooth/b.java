package net.easyconn.carman.bluetooth;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f53946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f53947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f53948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f53949d;

    public enum a {
        WRC("wrc"),
        TPMS("tpms"),
        DMA("dma"),
        HUD("hud");

        private String value;

        a(String str) {
            this.value = str;
        }

        public String f() {
            return this.value;
        }
    }

    void a(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.equals(a.WRC.value)) {
                this.f53946a = true;
            } else if (str.equals(a.TPMS.value)) {
                this.f53947b = true;
            } else if (str.equals(a.DMA.value)) {
                this.f53949d = true;
            } else if (str.equals(a.HUD.value)) {
                this.f53948c = true;
            }
        }
    }

    public boolean b() {
        return this.f53948c;
    }

    public boolean c() {
        return this.f53946a || this.f53949d || this.f53947b || this.f53948c;
    }

    public boolean d() {
        return this.f53946a;
    }
}
