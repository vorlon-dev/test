package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class to5 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final int f16308a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC3053yn f16309b;

    public to5(AbstractC3053yn abstractC3053yn, int i) {
        this.f16309b = abstractC3053yn;
        this.f16308a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i;
        int i2;
        AbstractC3053yn abstractC3053yn = this.f16309b;
        if (iBinder == null) {
            synchronized (abstractC3053yn.f19864l) {
                i = abstractC3053yn.f19871s;
            }
            if (i == 3) {
                abstractC3053yn.f19850A = true;
                i2 = 5;
            } else {
                i2 = 4;
            }
            ek5 ek5Var = abstractC3053yn.f19863k;
            ek5Var.sendMessage(ek5Var.obtainMessage(i2, abstractC3053yn.f19852C.get(), 16));
            return;
        }
        synchronized (abstractC3053yn.f19865m) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC3053yn.f19866n = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof h65)) ? new h65(iBinder) : (h65) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC3053yn abstractC3053yn2 = this.f16309b;
        int i3 = this.f16308a;
        abstractC3053yn2.getClass();
        vq5 vq5Var = new vq5(abstractC3053yn2, 0, null);
        ek5 ek5Var2 = abstractC3053yn2.f19863k;
        ek5Var2.sendMessage(ek5Var2.obtainMessage(7, i3, -1, vq5Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC3053yn abstractC3053yn = this.f16309b;
        synchronized (abstractC3053yn.f19865m) {
            abstractC3053yn.f19866n = null;
        }
        AbstractC3053yn abstractC3053yn2 = this.f16309b;
        int i = this.f16308a;
        ek5 ek5Var = abstractC3053yn2.f19863k;
        ek5Var.sendMessage(ek5Var.obtainMessage(6, i, 1));
    }
}
