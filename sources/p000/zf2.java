package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zf2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20481a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bg2 f20482b;

    public /* synthetic */ zf2(bg2 bg2Var, int i) {
        this.f20481a = i;
        this.f20482b = bg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        switch (this.f20481a) {
            case 0:
                bg2 bg2Var = this.f20482b;
                eg2 eg2Var = bg2Var.f1519d;
                AtomicReference atomicReference = bg2Var.f1516a;
                if (eg2Var.f4319B == null) {
                    if (atomicReference.get() == eg2.f4316j0) {
                        atomicReference.set(null);
                    }
                    bg2Var.f1519d.f4323F.m1700q(eg2.f4313g0);
                    return;
                }
                return;
            case 1:
                if (this.f20482b.f1516a.get() == eg2.f4316j0) {
                    this.f20482b.f1516a.set(null);
                }
                LinkedHashSet linkedHashSet = this.f20482b.f1519d.f4319B;
                if (linkedHashSet != null) {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        ((ag2) it.next()).cancel("Channel is forcefully shutdown", null);
                    }
                }
                by3 by3Var = this.f20482b.f1519d.f4323F;
                j64 j64Var = eg2.f4312f0;
                by3Var.m1700q(j64Var);
                synchronized (by3Var.f1863a) {
                    arrayList = new ArrayList((HashSet) by3Var.f1864b);
                    break;
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((j00) it2.next()).mo1517f(j64Var);
                }
                ((eg2) by3Var.f1866d).f4322E.mo1997d(j64Var);
                return;
            default:
                this.f20482b.f1519d.m3394r();
                return;
        }
    }
}
