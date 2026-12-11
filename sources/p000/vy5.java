package p000;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vy5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17987a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f17988b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17989c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f17990d;

    public vy5(zy5 zy5Var, oy5 oy5Var, long j) {
        this.f17989c = oy5Var;
        this.f17988b = j;
        Objects.requireNonNull(zy5Var);
        this.f17990d = zy5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f17987a;
        Object obj = this.f17990d;
        long j = this.f17988b;
        Object obj2 = this.f17989c;
        switch (i) {
            case 0:
                zy5 zy5Var = (zy5) obj;
                zy5Var.m12127X((oy5) obj2, false, j);
                zy5Var.f20853e = null;
                a16 a16VarM4331p = ((gu5) zy5Var.f19021a).m4331p();
                a16VarM4331p.mo1242N();
                a16VarM4331p.m11056P();
                a16VarM4331p.m104c0(new xx5(a16VarM4331p, (oy5) null));
                break;
            default:
                ((k35) obj2).run();
                um2 um2Var = (um2) obj;
                um2Var.getClass();
                ql4 ql4Var = new ql4(Executors.callable(this, null));
                sm2 sm2Var = new sm2(ql4Var, um2Var.f17078b.schedule(ql4Var, j, TimeUnit.MINUTES));
                sm2Var.mo2193a(new k35(sm2Var, 10), vm0.f17763a);
                break;
        }
    }

    public vy5(b56 b56Var, k35 k35Var, um2 um2Var, long j) {
        this.f17989c = k35Var;
        this.f17990d = um2Var;
        this.f17988b = j;
    }
}
