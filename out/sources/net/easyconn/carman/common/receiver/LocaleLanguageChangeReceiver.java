package net.easyconn.carman.common.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class LocaleLanguageChangeReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Set f55060a = new HashSet();

    public interface a {
        void languageChanged();
    }

    private void a() {
        for (a aVar : f55060a) {
            if (aVar != null) {
                aVar.languageChanged();
            }
        }
    }

    public static void b(a aVar) {
        if (aVar != null) {
            f55060a.add(aVar);
        }
    }

    public static void c(a aVar) {
        if (aVar != null) {
            f55060a.remove(aVar);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.intent.action.LOCALE_CHANGED".equals(intent.getAction())) {
            a();
        }
    }
}
