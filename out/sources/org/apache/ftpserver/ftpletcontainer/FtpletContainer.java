package org.apache.ftpserver.ftpletcontainer;

import java.util.Map;
import org.apache.ftpserver.ftplet.Ftplet;

/* JADX INFO: loaded from: classes8.dex */
public interface FtpletContainer extends Ftplet {
    Ftplet getFtplet(String str);

    Map<String, Ftplet> getFtplets();
}
