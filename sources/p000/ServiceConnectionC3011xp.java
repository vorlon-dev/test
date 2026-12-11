package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: xp */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC3011xp implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public boolean f19101a = false;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f19102b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: a */
    public final IBinder m11356a() throws TimeoutException {
        lh0.m7227j("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f19101a) {
            C0522cg.m1953m("Cannot call get on this connection more than once");
            return null;
        }
        this.f19101a = true;
        IBinder iBinder = (IBinder) this.f19102b.poll(10000L, TimeUnit.MILLISECONDS);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f19102b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
