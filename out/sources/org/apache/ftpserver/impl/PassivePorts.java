package org.apache.ftpserver.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes8.dex */
public class PassivePorts {
    private static final int MAX_PORT = 65535;
    private static final Integer MAX_PORT_INTEGER = 65535;
    private boolean checkIfBound;
    private List<Integer> freeList;
    private a log;
    private String passivePortsString;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Random f59273r;
    private Set<Integer> usedList;

    public PassivePorts(String str, boolean z6) {
        this(parse(str), z6);
        this.passivePortsString = str;
    }

    private static void addPort(Set<Integer> set, Integer num) {
        set.add(num);
    }

    private boolean checkPortUnbound(int i7) throws Throwable {
        if (!this.checkIfBound || i7 == 0) {
            return true;
        }
        ServerSocket serverSocket = null;
        try {
            ServerSocket serverSocket2 = new ServerSocket(i7);
            try {
                serverSocket2.setReuseAddress(true);
                try {
                    serverSocket2.close();
                    return true;
                } catch (IOException unused) {
                    return false;
                }
            } catch (IOException unused2) {
                serverSocket = serverSocket2;
                if (serverSocket != null) {
                    try {
                        serverSocket.close();
                    } catch (IOException unused3) {
                    }
                }
                return false;
            } catch (Throwable th) {
                th = th;
                serverSocket = serverSocket2;
                if (serverSocket != null) {
                    try {
                        serverSocket.close();
                    } catch (IOException unused4) {
                        return false;
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void fillRange(Set<Integer> set, Integer num, Integer num2) {
        for (int iIntValue = num.intValue(); iIntValue <= num2.intValue(); iIntValue++) {
            addPort(set, Integer.valueOf(iIntValue));
        }
    }

    private static Set<Integer> parse(String str) {
        boolean z6;
        Integer num;
        HashSet hashSet = new HashSet();
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",;-", true);
        loop0: while (true) {
            z6 = false;
            num = 1;
            while (true) {
                if (!stringTokenizer.hasMoreTokens()) {
                    break loop0;
                }
                String strTrim = stringTokenizer.nextToken().trim();
                if (",".equals(strTrim) || ";".equals(strTrim)) {
                    break;
                }
                if ("-".equals(strTrim)) {
                    z6 = true;
                } else if (strTrim.length() != 0) {
                    Integer numValueOf = Integer.valueOf(strTrim);
                    verifyPort(numValueOf.intValue());
                    if (z6) {
                        fillRange(hashSet, num, numValueOf);
                        z6 = false;
                    }
                    addPort(hashSet, numValueOf);
                    num = numValueOf;
                }
            }
            if (z6) {
                fillRange(hashSet, num, MAX_PORT_INTEGER);
            }
        }
        if (z6) {
            fillRange(hashSet, num, MAX_PORT_INTEGER);
        }
        return hashSet;
    }

    private static void verifyPort(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Port can not be negative: " + i7);
        }
        if (i7 <= 65535) {
            return;
        }
        throw new IllegalArgumentException("Port too large: " + i7);
    }

    public synchronized void releasePort(int i7) {
        if (i7 != 0) {
            try {
                if (this.usedList.remove(Integer.valueOf(i7))) {
                    this.freeList.add(Integer.valueOf(i7));
                } else {
                    this.log.w("Releasing unreserved passive port: " + i7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized int reserveNextPort() {
        ArrayList arrayList = new ArrayList(this.freeList);
        while (arrayList.size() > 0) {
            int iNextInt = this.f59273r.nextInt(arrayList.size());
            Integer num = (Integer) arrayList.get(iNextInt);
            if (num.intValue() == 0) {
                return 0;
            }
            if (checkPortUnbound(num.intValue())) {
                this.freeList.remove(num);
                this.usedList.add(num);
                return num.intValue();
            }
            arrayList.remove(iNextInt);
            this.log.w("Passive port in use by another process: " + num);
        }
        return -1;
    }

    public String toString() {
        String str = this.passivePortsString;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Integer> it = this.freeList.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    public PassivePorts(Set<Integer> set, boolean z6) {
        this.log = b.i(PassivePorts.class);
        this.f59273r = new Random();
        if (set != null) {
            if (set.isEmpty()) {
                set = new HashSet<>();
                set.add(0);
            }
            this.freeList = new ArrayList(set);
            this.usedList = new HashSet(set.size());
            this.checkIfBound = z6;
            return;
        }
        throw new NullPointerException("passivePorts can not be null");
    }
}
