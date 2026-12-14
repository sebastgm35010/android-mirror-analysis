package com.google.android.libraries.navigation.internal.kz;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
final class af implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ag f28113a;

    public af(ag agVar) {
        this.f28113a = agVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i7 = message.what;
        if (i7 == 0) {
            synchronized (this.f28113a.f28114f) {
                try {
                    ac acVar = (ac) message.obj;
                    ae aeVar = (ae) this.f28113a.f28114f.get(acVar);
                    if (aeVar != null && aeVar.b()) {
                        if (aeVar.f28108c) {
                            aeVar.f28112g.f28116h.removeMessages(1, aeVar.f28110e);
                            ag agVar = aeVar.f28112g;
                            agVar.f28117i.a(agVar.f28115g, aeVar);
                            aeVar.f28108c = false;
                            aeVar.f28107b = 2;
                        }
                        this.f28113a.f28114f.remove(acVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i7 != 1) {
            return false;
        }
        synchronized (this.f28113a.f28114f) {
            try {
                ac acVar2 = (ac) message.obj;
                ae aeVar2 = (ae) this.f28113a.f28114f.get(acVar2);
                if (aeVar2 != null && aeVar2.f28107b == 3) {
                    new Exception();
                    ComponentName componentName = aeVar2.f28111f;
                    if (componentName == null) {
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = acVar2.f28097c;
                        ba.j(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    aeVar2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
