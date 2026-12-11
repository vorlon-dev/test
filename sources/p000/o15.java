package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o15 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ p15 f11539a;

    public /* synthetic */ o15(p15 p15Var) {
        this.f11539a = p15Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        p15 p15Var = this.f11539a;
        p15Var.f13072b.m6233b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        p15Var.m8718a().post(new m15(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        p15 p15Var = this.f11539a;
        p15Var.f13072b.m6233b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        p15Var.m8718a().post(new n15(this, 0));
    }
}
