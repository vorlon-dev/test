package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p000.f72;
import p000.u62;
import p000.vx3;
import p000.w62;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class LifecycleService extends Service implements f72 {
    private final vx3 dispatcher = new vx3(this);

    @Override // p000.f72
    public w62 getLifecycle() {
        return this.dispatcher.f17936a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        intent.getClass();
        vx3 vx3Var = this.dispatcher;
        vx3Var.getClass();
        vx3Var.m10750a(u62.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        vx3 vx3Var = this.dispatcher;
        vx3Var.getClass();
        vx3Var.m10750a(u62.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        vx3 vx3Var = this.dispatcher;
        vx3Var.getClass();
        vx3Var.m10750a(u62.ON_STOP);
        vx3Var.m10750a(u62.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        vx3 vx3Var = this.dispatcher;
        vx3Var.getClass();
        vx3Var.m10750a(u62.ON_START);
        super.onStart(intent, i);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }
}
