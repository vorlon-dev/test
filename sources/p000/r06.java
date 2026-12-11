package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r06 implements ServiceConnection, InterfaceC2879un, InterfaceC2925vn {

    /* JADX INFO: renamed from: a */
    public volatile boolean f14506a;

    /* JADX INFO: renamed from: b */
    public volatile ur5 f14507b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ a16 f14508c;

    public r06(a16 a16Var) {
        this.f14508c = a16Var;
    }

    @Override // p000.InterfaceC2925vn
    /* JADX INFO: renamed from: b */
    public final void mo4283b(n60 n60Var) {
        a16 a16Var = this.f14508c;
        au5 au5Var = ((gu5) a16Var.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1245T();
        cs5 cs5Var = ((gu5) a16Var.f19021a).f6170f;
        if (cs5Var == null || !cs5Var.f10211b) {
            cs5Var = null;
        }
        if (cs5Var != null) {
            cs5Var.f3244C.m12036b(n60Var, "Service connection failed");
        }
        synchronized (this) {
            this.f14506a = false;
            this.f14507b = null;
        }
        au5 au5Var2 = ((gu5) this.f14508c.f19021a).f6171v;
        gu5.m4323m(au5Var2);
        au5Var2.m1249X(new xx5(this, n60Var, 4));
    }

    @Override // p000.InterfaceC2879un
    /* JADX INFO: renamed from: c */
    public final void mo6872c(int i) {
        gu5 gu5Var = (gu5) this.f14508c.f19021a;
        au5 au5Var = gu5Var.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1245T();
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3243B.m12035a("Service connection suspended");
        au5 au5Var2 = gu5Var.f6171v;
        gu5.m4323m(au5Var2);
        au5Var2.m1249X(new k35(this, 6));
    }

    @Override // p000.InterfaceC2879un
    public final void onConnected() {
        au5 au5Var = ((gu5) this.f14508c.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1245T();
        synchronized (this) {
            try {
                lh0.m7228k(this.f14507b);
                zq5 zq5Var = (zq5) this.f14507b.m11717m();
                au5 au5Var2 = ((gu5) this.f14508c.f19021a).f6171v;
                gu5.m4323m(au5Var2);
                au5Var2.m1249X(new f06(this, zq5Var, 1));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f14507b = null;
                this.f14506a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        au5 au5Var = ((gu5) this.f14508c.f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1245T();
        synchronized (this) {
            int i = 0;
            if (iBinder == null) {
                this.f14506a = false;
                cs5 cs5Var = ((gu5) this.f14508c.f19021a).f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12035a("Service connected with null binder");
                return;
            }
            zq5 uq5Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    uq5Var = iInterfaceQueryLocalInterface instanceof zq5 ? (zq5) iInterfaceQueryLocalInterface : new uq5(iBinder);
                    cs5 cs5Var2 = ((gu5) this.f14508c.f19021a).f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3244C.m12035a("Bound to IMeasurementService interface");
                } else {
                    cs5 cs5Var3 = ((gu5) this.f14508c.f19021a).f6170f;
                    gu5.m4323m(cs5Var3);
                    cs5Var3.f3248f.m12036b(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                cs5 cs5Var4 = ((gu5) this.f14508c.f19021a).f6170f;
                gu5.m4323m(cs5Var4);
                cs5Var4.f3248f.m12035a("Service connect failed to get IMeasurementService");
            }
            if (uq5Var == null) {
                this.f14506a = false;
                try {
                    r60 r60VarM9466b = r60.m9466b();
                    a16 a16Var = this.f14508c;
                    r60VarM9466b.m9468c(((gu5) a16Var.f19021a).f6165a, a16Var.f28c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                au5 au5Var2 = ((gu5) this.f14508c.f19021a).f6171v;
                gu5.m4323m(au5Var2);
                au5Var2.m1249X(new f06(this, uq5Var, i));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        gu5 gu5Var = (gu5) this.f14508c.f19021a;
        au5 au5Var = gu5Var.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1245T();
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3243B.m12035a("Service disconnected");
        au5 au5Var2 = gu5Var.f6171v;
        gu5.m4323m(au5Var2);
        au5Var2.m1249X(new xx5(this, componentName, 2));
    }
}
