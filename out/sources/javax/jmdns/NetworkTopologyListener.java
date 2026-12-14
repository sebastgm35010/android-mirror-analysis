package javax.jmdns;

import java.util.EventListener;

/* JADX INFO: loaded from: classes7.dex */
public interface NetworkTopologyListener extends EventListener {
    void inetAddressAdded(NetworkTopologyEvent networkTopologyEvent);

    void inetAddressRemoved(NetworkTopologyEvent networkTopologyEvent);
}
