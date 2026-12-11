package okhttp3.internal.connection;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Platform;
import p000.C0522cg;
import p000.ba0;
import p000.m60;
import p000.nr0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RealConnectionPool {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final int f12388a;

    /* JADX INFO: renamed from: b */
    public final ConnectionListener f12389b;

    /* JADX INFO: renamed from: c */
    public final long f12390c;

    /* JADX INFO: renamed from: d */
    public volatile Map f12391d = nr0.f11321a;

    /* JADX INFO: renamed from: e */
    public final TaskQueue f12392e;

    /* JADX INFO: renamed from: f */
    public final RealConnectionPool$cleanupTask$1 f12393f;

    /* JADX INFO: renamed from: g */
    public final ConcurrentLinkedQueue f12394g;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class AddressState {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    static {
        AtomicReferenceFieldUpdater.newUpdater(RealConnectionPool.class, Map.class, "d");
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [okhttp3.internal.connection.RealConnectionPool$cleanupTask$1] */
    public RealConnectionPool(TaskRunner taskRunner, int i, long j, TimeUnit timeUnit, ConnectionListener connectionListener, m60 m60Var) {
        this.f12388a = i;
        this.f12389b = connectionListener;
        this.f12390c = timeUnit.toNanos(j);
        this.f12392e = taskRunner.m8319d();
        final String strM10665r = vc4.m10665r(new StringBuilder(), _UtilJvmKt.f12195b, " ConnectionPool connection closer");
        this.f12393f = new Task(strM10665r) { // from class: okhttp3.internal.connection.RealConnectionPool$cleanupTask$1
            @Override // okhttp3.internal.concurrent.Task
            /* JADX INFO: renamed from: a */
            public final long mo8306a() {
                RealConnectionPool realConnectionPool = this.f12395e;
                long jNanoTime = System.nanoTime();
                Map map = realConnectionPool.f12391d;
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((RealConnectionPool.AddressState) it.next()).getClass();
                }
                Iterator it2 = realConnectionPool.f12394g.iterator();
                it2.getClass();
                while (it2.hasNext()) {
                    RealConnection realConnection = (RealConnection) it2.next();
                    if (((RealConnectionPool.AddressState) map.get(realConnection.f12379d.f12177a)) != null) {
                        synchronized (realConnection) {
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
                long j2 = (jNanoTime - realConnectionPool.f12390c) + 1;
                Iterator it3 = realConnectionPool.f12394g.iterator();
                it3.getClass();
                int i2 = 0;
                long j3 = Long.MAX_VALUE;
                RealConnection realConnection2 = null;
                RealConnection realConnection3 = null;
                int i3 = 0;
                while (it3.hasNext()) {
                    RealConnection realConnection4 = (RealConnection) it3.next();
                    realConnection4.getClass();
                    synchronized (realConnection4) {
                        if (realConnectionPool.m8394a(realConnection4, jNanoTime) > 0) {
                            i3++;
                        } else {
                            int i4 = i3;
                            long j4 = realConnection4.f12376J;
                            if (j4 < j2) {
                                j2 = j4;
                                realConnection2 = realConnection4;
                            }
                            if (((RealConnectionPool.AddressState) map.get(realConnection4.f12379d.f12177a)) != null) {
                                throw null;
                            }
                            i2++;
                            if (j4 < j3) {
                                j3 = j4;
                                realConnection3 = realConnection4;
                            }
                            i3 = i4;
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                    jNanoTime = jNanoTime;
                }
                long j5 = jNanoTime;
                int i5 = i3;
                if (realConnection2 == null) {
                    if (i2 > realConnectionPool.f12388a) {
                        j2 = j3;
                        realConnection2 = realConnection3;
                    } else {
                        realConnection2 = null;
                        j2 = -1;
                    }
                }
                if (realConnection2 == null) {
                    if (realConnection3 != null) {
                        return (j3 + realConnectionPool.f12390c) - j5;
                    }
                    if (i5 > 0) {
                        return realConnectionPool.f12390c;
                    }
                    return -1L;
                }
                synchronized (realConnection2) {
                    if (!realConnection2.f12375I.isEmpty()) {
                        return 0L;
                    }
                    if (realConnection2.f12376J != j2) {
                        return 0L;
                    }
                    realConnection2.f12369C = true;
                    realConnectionPool.f12394g.remove(realConnection2);
                    RealConnectionPool.AddressState addressState = (RealConnectionPool.AddressState) map.get(realConnection2.f12379d.f12177a);
                    if (addressState != null) {
                        realConnectionPool.m8395b(addressState);
                        throw null;
                    }
                    _UtilJvmKt.m8275c(realConnection2.f12381f);
                    if (realConnectionPool.f12394g.isEmpty()) {
                        realConnectionPool.f12392e.m8311a();
                    }
                    return 0L;
                }
            }
        };
        this.f12394g = new ConcurrentLinkedQueue();
        if (j > 0) {
            return;
        }
        C0522cg.m1951k(ba0.m1372k(j, "keepAliveDuration <= 0: "));
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m8394a(RealConnection realConnection, long j) {
        TimeZone timeZone = _UtilJvmKt.f12194a;
        ArrayList arrayList = realConnection.f12375I;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + realConnection.f12379d.f12177a.f11911i + " was leaked. Did you forget to close a response body?";
                Platform.Companion.getClass();
                Platform.f12639a.mo8495k(((RealCall.CallReference) reference).f12365a, str);
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    realConnection.f12376J = j - this.f12390c;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    /* JADX INFO: renamed from: b */
    public final void m8395b(final AddressState addressState) {
        addressState.getClass();
        final String strM10665r = vc4.m10665r(new StringBuilder(), _UtilJvmKt.f12195b, " ConnectionPool connection opener");
        new Task(this, strM10665r) { // from class: okhttp3.internal.connection.RealConnectionPool$scheduleOpener$1
            @Override // okhttp3.internal.concurrent.Task
            /* JADX INFO: renamed from: a */
            public final long mo8306a() {
                RealConnectionPool.Companion companion = RealConnectionPool.Companion;
                addressState.getClass();
                throw null;
            }
        };
        throw null;
    }
}
