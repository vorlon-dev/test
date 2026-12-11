package p000;

import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: renamed from: uz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2896uz extends AbstractC3067yz {

    /* JADX INFO: renamed from: a */
    public boolean f17373a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2938vz f17374b;

    public C2896uz(C2938vz c2938vz) {
        this.f17374b = c2938vz;
    }

    @Override // p000.AbstractC3067yz
    /* JADX INFO: renamed from: a */
    public final void mo10540a() {
        this.f17374b.f17993c.request(1);
    }

    @Override // p000.AbstractC2583nz
    public final void onClose(j64 j64Var, fl2 fl2Var) {
        jd1.m6401A(!this.f17373a, "ClientCall already closed");
        boolean zM6332f = j64Var.m6332f();
        C2938vz c2938vz = this.f17374b;
        ArrayBlockingQueue arrayBlockingQueue = c2938vz.f17991a;
        if (zM6332f) {
            arrayBlockingQueue.add(c2938vz);
        } else {
            arrayBlockingQueue.add(new m64(j64Var, fl2Var));
        }
        this.f17373a = true;
    }

    @Override // p000.AbstractC2583nz
    public final void onMessage(Object obj) {
        jd1.m6401A(!this.f17373a, "ClientCall already closed");
        this.f17374b.f17991a.add(obj);
    }

    @Override // p000.AbstractC2583nz
    public final void onHeaders(fl2 fl2Var) {
    }
}
