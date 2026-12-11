package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qe0 implements ServiceConnection {
    private Context mApplicationContext;

    public Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(ComponentName componentName, le0 le0Var);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        sk1 sk1Var;
        if (this.mApplicationContext == null) {
            C0522cg.m1953m("Custom Tabs Service connected before an applicationcontext has been provided.");
            return;
        }
        int i = rk1.f14831a;
        if (iBinder == null) {
            sk1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(sk1.f15500i);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof sk1)) {
                qk1 qk1Var = new qk1();
                qk1Var.f14223a = iBinder;
                sk1Var = qk1Var;
            } else {
                sk1Var = (sk1) iInterfaceQueryLocalInterface;
            }
        }
        onCustomTabsServiceConnected(componentName, new pe0(sk1Var, componentName));
    }

    public void setApplicationContext(Context context) {
        this.mApplicationContext = context;
    }
}
