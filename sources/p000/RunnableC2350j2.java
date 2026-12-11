package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: j2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC2350j2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8114a;

    /* JADX INFO: renamed from: b */
    public final int f8115b;

    /* JADX INFO: renamed from: c */
    public final Object f8116c;

    public RunnableC2350j2(List list, int i, Throwable th) {
        this.f8114a = 2;
        t93.m9972g(list, "initCallbacks cannot be null");
        this.f8116c = new ArrayList(list);
        this.f8115b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8114a;
        boolean z = true;
        int i2 = 0;
        int i3 = this.f8115b;
        Object obj = this.f8116c;
        switch (i) {
            case 0:
                g23 g23Var = (g23) obj;
                try {
                    ha3.m4460c();
                    try {
                        ds1 ds1Var = ha3.f6472a;
                        ds1Var.getClass();
                        lk2 lk2Var = g23Var.f5536a;
                        lk2Var.getClass();
                        if (i3 <= 0) {
                            z = false;
                        }
                        jd1.m6443o(z, "numMessages must be > 0");
                        if (!lk2Var.isClosed()) {
                            lk2Var.f10006B += (long) i3;
                            lk2Var.m7260b();
                            break;
                        }
                        ds1Var.getClass();
                        return;
                    } catch (Throwable th) {
                        try {
                            ha3.f6472a.getClass();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    g23Var.m4000f(th3);
                    return;
                }
            case 1:
                ((ag2) obj).f288f.request(i3);
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                if (i3 != 1) {
                    while (i2 < size) {
                        ((oq0) arrayList.get(i2)).getClass();
                        i2++;
                    }
                    return;
                } else {
                    while (i2 < size) {
                        ((oq0) arrayList.get(i2)).mo3437a();
                        i2++;
                    }
                    return;
                }
            default:
                ((l35) obj).m7075d(i3);
                return;
        }
    }

    public /* synthetic */ RunnableC2350j2(Object obj, int i, int i2) {
        this.f8114a = i2;
        this.f8116c = obj;
        this.f8115b = i;
    }
}
