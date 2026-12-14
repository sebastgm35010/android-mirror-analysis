package org.apache.mina.filter.logging;

import i6.c;
import java.net.InetSocketAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.mina.core.filterchain.IoFilterEvent;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.util.CommonEventFilter;

/* JADX INFO: loaded from: classes8.dex */
public class MdcInjectionFilter extends CommonEventFilter {
    private static final AttributeKey CONTEXT_KEY = new AttributeKey(MdcInjectionFilter.class, "context");
    private ThreadLocal<Integer> callDepth;
    private EnumSet<MdcKey> mdcKeys;

    public enum MdcKey {
        handlerClass,
        remoteAddress,
        localAddress,
        remoteIp,
        remotePort,
        localIp,
        localPort
    }

    public MdcInjectionFilter(EnumSet<MdcKey> enumSet) {
        this.callDepth = new ThreadLocal<Integer>() { // from class: org.apache.mina.filter.logging.MdcInjectionFilter.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public Integer initialValue() {
                return 0;
            }
        };
        this.mdcKeys = enumSet.clone();
    }

    private Map<String, String> getAndFillContext(IoSession ioSession) {
        Map<String, String> context = getContext(ioSession);
        if (context.isEmpty()) {
            fillContext(ioSession, context);
        }
        return context;
    }

    private static Map<String, String> getContext(IoSession ioSession) {
        Object obj = CONTEXT_KEY;
        Map<String, String> map = (Map) ioSession.getAttribute(obj);
        if (map != null) {
            return map;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        ioSession.setAttribute(obj, concurrentHashMap);
        return concurrentHashMap;
    }

    public static String getProperty(IoSession ioSession, String str) {
        if (str == null) {
            throw new IllegalArgumentException("key should not be null");
        }
        String str2 = getContext(ioSession).get(str);
        return str2 != null ? str2 : c.b(str);
    }

    public static void removeProperty(IoSession ioSession, String str) {
        if (str == null) {
            throw new IllegalArgumentException("key should not be null");
        }
        getContext(ioSession).remove(str);
        c.e(str);
    }

    public static void setProperty(IoSession ioSession, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("key should not be null");
        }
        if (str2 == null) {
            removeProperty(ioSession, str);
        }
        getContext(ioSession).put(str, str2);
        c.d(str, str2);
    }

    protected void fillContext(IoSession ioSession, Map<String, String> map) {
        EnumSet<MdcKey> enumSet = this.mdcKeys;
        MdcKey mdcKey = MdcKey.handlerClass;
        if (enumSet.contains(mdcKey)) {
            map.put(mdcKey.name(), ioSession.getHandler().getClass().getName());
        }
        EnumSet<MdcKey> enumSet2 = this.mdcKeys;
        MdcKey mdcKey2 = MdcKey.remoteAddress;
        if (enumSet2.contains(mdcKey2)) {
            map.put(mdcKey2.name(), ioSession.getRemoteAddress().toString());
        }
        EnumSet<MdcKey> enumSet3 = this.mdcKeys;
        MdcKey mdcKey3 = MdcKey.localAddress;
        if (enumSet3.contains(mdcKey3)) {
            map.put(mdcKey3.name(), ioSession.getLocalAddress().toString());
        }
        if (ioSession.getTransportMetadata().getAddressType() == InetSocketAddress.class) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) ioSession.getRemoteAddress();
            InetSocketAddress inetSocketAddress2 = (InetSocketAddress) ioSession.getLocalAddress();
            EnumSet<MdcKey> enumSet4 = this.mdcKeys;
            MdcKey mdcKey4 = MdcKey.remoteIp;
            if (enumSet4.contains(mdcKey4)) {
                map.put(mdcKey4.name(), inetSocketAddress.getAddress().getHostAddress());
            }
            EnumSet<MdcKey> enumSet5 = this.mdcKeys;
            MdcKey mdcKey5 = MdcKey.remotePort;
            if (enumSet5.contains(mdcKey5)) {
                map.put(mdcKey5.name(), String.valueOf(inetSocketAddress.getPort()));
            }
            EnumSet<MdcKey> enumSet6 = this.mdcKeys;
            MdcKey mdcKey6 = MdcKey.localIp;
            if (enumSet6.contains(mdcKey6)) {
                map.put(mdcKey6.name(), inetSocketAddress2.getAddress().getHostAddress());
            }
            EnumSet<MdcKey> enumSet7 = this.mdcKeys;
            MdcKey mdcKey7 = MdcKey.localPort;
            if (enumSet7.contains(mdcKey7)) {
                map.put(mdcKey7.name(), String.valueOf(inetSocketAddress2.getPort()));
            }
        }
    }

    @Override // org.apache.mina.filter.util.CommonEventFilter
    protected void filter(IoFilterEvent ioFilterEvent) throws Exception {
        Integer num = this.callDepth.get();
        int iIntValue = num.intValue();
        this.callDepth.set(Integer.valueOf(iIntValue + 1));
        Map<String, String> andFillContext = getAndFillContext(ioFilterEvent.getSession());
        if (iIntValue == 0) {
            for (Map.Entry<String, String> entry : andFillContext.entrySet()) {
                c.d(entry.getKey(), entry.getValue());
            }
        }
        try {
            ioFilterEvent.fire();
        } finally {
            if (iIntValue == 0) {
                Iterator<String> it = andFillContext.keySet().iterator();
                while (it.hasNext()) {
                    c.e(it.next());
                }
                this.callDepth.remove();
            } else {
                this.callDepth.set(num);
            }
        }
    }

    public MdcInjectionFilter(MdcKey... mdcKeyArr) {
        this.callDepth = new ThreadLocal<Integer>() { // from class: org.apache.mina.filter.logging.MdcInjectionFilter.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public Integer initialValue() {
                return 0;
            }
        };
        this.mdcKeys = EnumSet.copyOf((Collection) new HashSet(Arrays.asList(mdcKeyArr)));
    }

    public MdcInjectionFilter() {
        this.callDepth = new ThreadLocal<Integer>() { // from class: org.apache.mina.filter.logging.MdcInjectionFilter.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public Integer initialValue() {
                return 0;
            }
        };
        this.mdcKeys = EnumSet.allOf(MdcKey.class);
    }
}
