package javax.jmdns.impl;

import i6.a;
import i6.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;

/* JADX INFO: loaded from: classes7.dex */
public class DNSCache extends ConcurrentHashMap<String, ArrayList<DNSEntry>> {
    private static a logger = b.i(DNSCache.class);
    private static final long serialVersionUID = 3024739453186759259L;

    public DNSCache() {
        this(1024);
    }

    private ArrayList<? extends DNSEntry> _getDNSEntryList(String str) {
        return get(str != null ? str.toLowerCase() : null);
    }

    public boolean addDNSEntry(DNSEntry dNSEntry) {
        if (dNSEntry == null) {
            return false;
        }
        ArrayList<DNSEntry> arrayList = get(dNSEntry.getKey());
        if (arrayList == null) {
            putIfAbsent(dNSEntry.getKey(), new ArrayList(3));
            arrayList = get(dNSEntry.getKey());
        }
        synchronized (arrayList) {
            arrayList.add(dNSEntry);
        }
        return true;
    }

    public Collection<DNSEntry> allValues() {
        ArrayList arrayList = new ArrayList();
        for (ArrayList<DNSEntry> arrayList2 : values()) {
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    @Override // java.util.AbstractMap
    protected Object clone() throws CloneNotSupportedException {
        return new DNSCache(this);
    }

    public DNSEntry getDNSEntry(DNSEntry dNSEntry) {
        ArrayList<? extends DNSEntry> arrayList_getDNSEntryList;
        DNSEntry dNSEntry2 = null;
        if (dNSEntry != null && (arrayList_getDNSEntryList = _getDNSEntryList(dNSEntry.getKey())) != null) {
            synchronized (arrayList_getDNSEntryList) {
                try {
                    for (DNSEntry dNSEntry3 : arrayList_getDNSEntryList) {
                        if (dNSEntry3.isSameEntry(dNSEntry)) {
                            dNSEntry2 = dNSEntry3;
                            break;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dNSEntry2;
    }

    public Collection<? extends DNSEntry> getDNSEntryList(String str) {
        ArrayList arrayList;
        ArrayList<? extends DNSEntry> arrayList_getDNSEntryList = _getDNSEntryList(str);
        if (arrayList_getDNSEntryList == null) {
            return Collections.emptyList();
        }
        synchronized (arrayList_getDNSEntryList) {
            arrayList = new ArrayList(arrayList_getDNSEntryList);
        }
        return arrayList;
    }

    public void logCachedContent() {
        if (logger.s()) {
            logger.v("Cached DNSEntries: {}", toString());
        }
    }

    public boolean removeDNSEntry(DNSEntry dNSEntry) {
        boolean zRemove = false;
        if (dNSEntry != null) {
            ArrayList<DNSEntry> arrayList = get(dNSEntry.getKey());
            if (arrayList != null) {
                synchronized (arrayList) {
                    zRemove = arrayList.remove(dNSEntry);
                }
            }
            if (zRemove && arrayList.isEmpty()) {
                remove(dNSEntry.getKey());
            }
        }
        return zRemove;
    }

    public boolean replaceDNSEntry(DNSEntry dNSEntry, DNSEntry dNSEntry2) {
        if (dNSEntry == null || dNSEntry2 == null || !dNSEntry.getKey().equals(dNSEntry2.getKey())) {
            return false;
        }
        ArrayList<DNSEntry> arrayList = get(dNSEntry.getKey());
        if (arrayList == null) {
            putIfAbsent(dNSEntry.getKey(), new ArrayList(3));
            arrayList = get(dNSEntry.getKey());
        }
        synchronized (arrayList) {
            arrayList.remove(dNSEntry2);
            arrayList.add(dNSEntry);
        }
        return true;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap
    public synchronized String toString() {
        StringBuilder sb;
        try {
            sb = new StringBuilder(2000);
            sb.append("\n\t---- cache ----");
            for (Map.Entry<String, ArrayList<DNSEntry>> entry : entrySet()) {
                sb.append("\n\n\t\tname '");
                sb.append(entry.getKey());
                sb.append('\'');
                ArrayList<DNSEntry> value = entry.getValue();
                if (value == null || value.isEmpty()) {
                    sb.append(" : no entries");
                } else {
                    synchronized (value) {
                        try {
                            for (DNSEntry dNSEntry : value) {
                                sb.append("\n\t\t\t");
                                sb.append(dNSEntry.toString());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sb.toString();
    }

    public DNSCache(DNSCache dNSCache) {
        this(dNSCache != null ? dNSCache.size() : 1024);
        if (dNSCache != null) {
            putAll(dNSCache);
        }
    }

    public DNSCache(int i7) {
        super(i7);
    }

    public DNSEntry getDNSEntry(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass) {
        ArrayList<? extends DNSEntry> arrayList_getDNSEntryList = _getDNSEntryList(str);
        DNSEntry dNSEntry = null;
        if (arrayList_getDNSEntryList != null) {
            synchronized (arrayList_getDNSEntryList) {
                try {
                    for (DNSEntry dNSEntry2 : arrayList_getDNSEntryList) {
                        if (dNSEntry2.matchRecordType(dNSRecordType) && dNSEntry2.matchRecordClass(dNSRecordClass)) {
                            dNSEntry = dNSEntry2;
                            break;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dNSEntry;
    }

    public Collection<? extends DNSEntry> getDNSEntryList(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass) {
        ArrayList arrayList;
        ArrayList<? extends DNSEntry> arrayList_getDNSEntryList = _getDNSEntryList(str);
        if (arrayList_getDNSEntryList != null) {
            synchronized (arrayList_getDNSEntryList) {
                try {
                    arrayList = new ArrayList(arrayList_getDNSEntryList);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        DNSEntry dNSEntry = (DNSEntry) it.next();
                        if (!dNSEntry.matchRecordType(dNSRecordType) || !dNSEntry.matchRecordClass(dNSRecordClass)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }
}
