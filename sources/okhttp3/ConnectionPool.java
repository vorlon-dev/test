package okhttp3;

import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import okhttp3.Address;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.ConnectionListener;
import okhttp3.internal.connection.ConnectionUser;
import okhttp3.internal.connection.FastFallbackExchangeFinder;
import okhttp3.internal.connection.ForceConnectRoutePlanner;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.connection.RealRoutePlanner;
import okhttp3.internal.connection.RouteDatabase;
import p000.da1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ConnectionPool {

    /* JADX INFO: renamed from: a */
    public final RealConnectionPool f11980a;

    /* JADX WARN: Type inference failed for: r3v3, types: [m60] */
    public ConnectionPool(int i, int i2, int i3, int i4, int i5, TaskRunner taskRunner, RouteDatabase routeDatabase, boolean z, boolean z2) {
        int i6 = (i5 & 1) != 0 ? 5 : 10;
        final TaskRunner taskRunner2 = (i5 & 8) != 0 ? TaskRunner.f12275A : taskRunner;
        if ((i5 & 16) != 0) {
            ConnectionListener.Companion.getClass();
        }
        final int i7 = (i5 & 32) != 0 ? 10000 : i;
        final int i8 = (i5 & 64) != 0 ? 10000 : i2;
        final int i9 = (i5 & 128) != 0 ? 10000 : i3;
        final int i10 = (i5 & 256) != 0 ? 10000 : i4;
        final int i11 = (i5 & 512) == 0 ? 0 : 10000;
        final boolean z3 = (i5 & 1024) != 0 ? true : z;
        final boolean z4 = (i5 & 2048) != 0 ? true : z2;
        final RouteDatabase routeDatabase2 = (i5 & 4096) != 0 ? new RouteDatabase() : routeDatabase;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        timeUnit.getClass();
        taskRunner2.getClass();
        this.f11980a = new RealConnectionPool(taskRunner2, i6, 5L, timeUnit, ConnectionListener.f12317a, new da1() { // from class: m60
            @Override // p000.da1
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                RealConnectionPool realConnectionPool = (RealConnectionPool) obj;
                Address address = (Address) obj2;
                ConnectionUser connectionUser = (ConnectionUser) obj3;
                realConnectionPool.getClass();
                address.getClass();
                connectionUser.getClass();
                TaskRunner taskRunner3 = taskRunner2;
                return new FastFallbackExchangeFinder(new ForceConnectRoutePlanner(new RealRoutePlanner(taskRunner3, realConnectionPool, i7, i8, i9, i10, i11, z3, z4, address, routeDatabase2, connectionUser)), taskRunner3);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m8183a() {
        RealConnectionPool realConnectionPool = this.f11980a;
        Iterator it = realConnectionPool.f12394g.iterator();
        it.getClass();
        while (true) {
            Socket socket = null;
            if (!it.hasNext()) {
                break;
            }
            RealConnection realConnection = (RealConnection) it.next();
            realConnection.getClass();
            synchronized (realConnection) {
                if (realConnection.f12375I.isEmpty()) {
                    it.remove();
                    realConnection.f12369C = true;
                    socket = realConnection.f12381f;
                }
            }
            if (socket != null) {
                _UtilJvmKt.m8275c(socket);
            }
        }
        if (realConnectionPool.f12394g.isEmpty()) {
            realConnectionPool.f12392e.m8311a();
        }
        Iterator it2 = realConnectionPool.f12391d.values().iterator();
        if (it2.hasNext()) {
            realConnectionPool.m8395b((RealConnectionPool.AddressState) it2.next());
            throw null;
        }
    }
}
