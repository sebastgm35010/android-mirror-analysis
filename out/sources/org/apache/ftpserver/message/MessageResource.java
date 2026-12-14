package org.apache.ftpserver.message;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface MessageResource {
    List<String> getAvailableLanguages();

    String getMessage(int i7, String str, String str2);

    Map<String, String> getMessages(String str);
}
