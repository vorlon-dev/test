package p000;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class wq2 extends i92 {
    @Override // p000.i92
    /* JADX INFO: renamed from: h */
    public void mo4868h(Object obj) {
        i92.m4861a("setValue");
        this.f7066g++;
        this.f7064e = obj;
        m4863c(null);
    }

    /* JADX INFO: renamed from: i */
    public final void m11054i(Object obj) {
        boolean z;
        synchronized (this.f7060a) {
            z = this.f7065f == i92.f7059k;
            this.f7065f = obj;
        }
        if (z) {
            C2652pd c2652pdM8829F = C2652pd.m8829F();
            RunnableC0022af runnableC0022af = this.f7069j;
            fk0 fk0Var = c2652pdM8829F.f13340o;
            if (fk0Var.f5112q == null) {
                synchronized (fk0Var.f5110o) {
                    try {
                        if (fk0Var.f5112q == null) {
                            fk0Var.f5112q = fk0.m3660F(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            fk0Var.f5112q.post(runnableC0022af);
        }
    }
}
