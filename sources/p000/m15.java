package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m15 extends k25 {

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ IBinder f10308v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ o15 f10309w;

    public m15(o15 o15Var, IBinder iBinder) {
        this.f10309w = o15Var;
        this.f10308v = iBinder;
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: b */
    public final void mo2141b() {
        p15 p15Var = this.f10309w.f11539a;
        p15Var.f13084n = (IInterface) p15Var.f13079i.mo2139a(this.f10308v);
        j25 j25Var = p15Var.f13072b;
        j25Var.m6233b("linkToDeath", new Object[0]);
        try {
            p15Var.f13084n.asBinder().linkToDeath(p15Var.f13081k, 0);
        } catch (RemoteException e) {
            j25Var.m6232a(e, "linkToDeath failed", new Object[0]);
        }
        p15Var.f13077g = false;
        Iterator it = p15Var.f13074d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        p15Var.f13074d.clear();
    }
}
