package p008j$.time.zone;

import java.security.AccessController;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p008j$.sun.security.action.C2226a;

/* JADX INFO: renamed from: j$.time.zone.h */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2340h {

    /* JADX INFO: renamed from: b */
    public static final CopyOnWriteArrayList f8073b;

    /* JADX INFO: renamed from: c */
    public static final ConcurrentMap f8074c;

    /* JADX INFO: renamed from: d */
    public static volatile Set f8075d;

    /* JADX INFO: renamed from: a */
    public final Set f8076a;

    static {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        f8073b = copyOnWriteArrayList;
        f8074c = new ConcurrentHashMap(512, 0.75f, 2);
        ArrayList arrayList = new ArrayList();
        AccessController.doPrivileged(new C2226a(arrayList));
        copyOnWriteArrayList.addAll(arrayList);
    }

    public C2340h() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : TimeZone.getAvailableIDs()) {
            linkedHashSet.add(str);
        }
        this.f8076a = Collections.unmodifiableSet(linkedHashSet);
    }

    /* JADX INFO: renamed from: a */
    public static C2338f m6211a(String str) {
        Objects.requireNonNull(str, "zoneId");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f8074c;
        C2340h c2340h = (C2340h) concurrentHashMap.get(str);
        if (c2340h == null) {
            if (concurrentHashMap.isEmpty()) {
                throw new C2339g("No time-zone data files registered");
            }
            throw new C2339g("Unknown time-zone ID: ".concat(str));
        }
        if (c2340h.f8076a.contains(str)) {
            return new C2338f(TimeZone.getTimeZone(str));
        }
        throw new C2339g("Not a built-in time zone: ".concat(str));
    }

    /* JADX INFO: renamed from: b */
    public static void m6212b(C2340h c2340h) {
        Objects.requireNonNull(c2340h, "provider");
        synchronized (C2340h.class) {
            try {
                for (String str : c2340h.f8076a) {
                    Objects.requireNonNull(str, "zoneId");
                    if (((C2340h) ((ConcurrentHashMap) f8074c).putIfAbsent(str, c2340h)) != null) {
                        throw new C2339g("Unable to register zone as one already registered with that ID: " + str + ", currently loading from provider: " + c2340h);
                    }
                }
                f8075d = Collections.unmodifiableSet(new HashSet(((ConcurrentHashMap) f8074c).keySet()));
            } catch (Throwable th) {
                throw th;
            }
        }
        f8073b.add(c2340h);
    }
}
