package com.google.android.libraries.navigation.internal.we;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f38220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f38221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f38222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f38223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f38224e;

    public n(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5) {
        this.f38220a = aVar;
        this.f38221b = aVar2;
        this.f38222c = aVar3;
        this.f38223d = aVar4;
        this.f38224e = aVar5;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) ((com.google.android.libraries.navigation.internal.ael.g) this.f38220a).f18183a;
        com.google.android.libraries.navigation.internal.aee.w wVarB = m.b();
        com.google.android.libraries.navigation.internal.aee.w wVarB2 = v.b();
        TransportRuntime.initialize(context);
        TransportFactory transportFactoryNewFactory = TransportRuntime.getInstance().newFactory("cct");
        Transport transport = transportFactoryNewFactory.getTransport(wVarB.f16284l, com.google.android.libraries.navigation.internal.adh.x.class, Encoding.of("proto"), new Transformer() { // from class: com.google.android.libraries.navigation.internal.we.h
            @Override // com.google.android.datatransport.Transformer
            public final Object apply(Object obj) {
                return ((com.google.android.libraries.navigation.internal.adh.x) obj).B();
            }
        });
        Transport transport2 = transportFactoryNewFactory.getTransport(wVarB2.f16284l, com.google.android.libraries.navigation.internal.adh.x.class, Encoding.of("proto"), new Transformer() { // from class: com.google.android.libraries.navigation.internal.we.h
            @Override // com.google.android.datatransport.Transformer
            public final Object apply(Object obj) {
                return ((com.google.android.libraries.navigation.internal.adh.x) obj).B();
            }
        });
        Encoding encodingOf = Encoding.of("proto");
        Transformer transformer = new Transformer() { // from class: com.google.android.libraries.navigation.internal.we.h
            @Override // com.google.android.datatransport.Transformer
            public final Object apply(Object obj) {
                return ((com.google.android.libraries.navigation.internal.adh.x) obj).B();
            }
        };
        String strB = t.b();
        Transport transport3 = transportFactoryNewFactory.getTransport(strB, com.google.android.libraries.navigation.internal.adh.x.class, encodingOf, transformer);
        Encoding encodingOf2 = Encoding.of("proto");
        Transformer transformer2 = new Transformer() { // from class: com.google.android.libraries.navigation.internal.we.i
            @Override // com.google.android.datatransport.Transformer
            public final Object apply(Object obj) {
                return ((com.google.android.libraries.navigation.internal.adr.h) obj).m();
            }
        };
        String strB2 = q.b();
        return ez.n(wVarB.f16284l, transport, wVarB2.f16284l, transport2, strB, transport3, strB2, transportFactoryNewFactory.getTransport(strB2, com.google.android.libraries.navigation.internal.adr.h.class, encodingOf2, transformer2));
    }
}
