package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: rz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2770rz extends AbstractRunnableC0521cf {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f15088c = 1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f15089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2770rz(lx4 lx4Var) {
        super(((C2854tz) lx4Var.f10257d).f16617e, 2);
        this.f15089d = lx4Var;
    }

    @Override // p000.AbstractRunnableC0521cf
    /* JADX INFO: renamed from: c */
    public final void mo1939c() {
        List list;
        switch (this.f15088c) {
            case 0:
                lx4 lx4Var = (lx4) this.f15089d;
                ha3.m4460c();
                try {
                    ha3.m4458a();
                    ha3.f6472a.getClass();
                    if (((j64) lx4Var.f10256c) == null) {
                        try {
                            ((AbstractC2583nz) lx4Var.f10255b).onReady();
                        } catch (Throwable th) {
                            j64 j64VarM6334h = j64.f8218f.m6333g(th).m6334h("Failed to call onReady.");
                            lx4Var.f10256c = j64VarM6334h;
                            ((C2854tz) lx4Var.f10257d).f16621i.mo1517f(j64VarM6334h);
                        }
                        break;
                    }
                    ha3.f6472a.getClass();
                    return;
                } catch (Throwable th2) {
                    try {
                        ha3.f6472a.getClass();
                        break;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            case 1:
                ((ag2) this.f15089d).m360c();
                return;
            default:
                zk0 zk0Var = (zk0) this.f15089d;
                zk0Var.getClass();
                List arrayList = new ArrayList();
                while (true) {
                    synchronized (zk0Var) {
                        try {
                            if (zk0Var.f20594c.isEmpty()) {
                                zk0Var.f20594c = null;
                                zk0Var.f20593b = true;
                                return;
                            } else {
                                list = zk0Var.f20594c;
                                zk0Var.f20594c = arrayList;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    list.clear();
                    arrayList = list;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2770rz(ag2 ag2Var, zk0 zk0Var) {
        super(ag2Var.f285c, 2);
        this.f15089d = zk0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2770rz(ag2 ag2Var, l80 l80Var) {
        super(l80Var, 2);
        this.f15089d = ag2Var;
    }
}
