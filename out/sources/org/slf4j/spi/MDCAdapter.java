package org.slf4j.spi;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface MDCAdapter {
    void a(String str, String str2);

    Map b();

    String get(String str);

    void remove(String str);
}
