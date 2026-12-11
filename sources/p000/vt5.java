package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vt5 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: a */
    public final long f17861a;

    /* JADX INFO: renamed from: b */
    public final boolean f17862b;

    /* JADX INFO: renamed from: c */
    public final String f17863c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ au5 f17864d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt5(au5 au5Var, Callable callable, boolean z) {
        super(callable);
        this.f17864d = au5Var;
        long andIncrement = au5.f1102z.getAndIncrement();
        this.f17861a = andIncrement;
        this.f17863c = "Task exception on worker thread";
        this.f17862b = z;
        if (andIncrement == Long.MAX_VALUE) {
            cs5 cs5Var = ((gu5) au5Var.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        vt5 vt5Var = (vt5) obj;
        boolean z = vt5Var.f17862b;
        boolean z2 = this.f17862b;
        if (z2 != z) {
            return !z2 ? 1 : -1;
        }
        long j = vt5Var.f17861a;
        long j2 = this.f17861a;
        if (j2 < j) {
            return -1;
        }
        if (j2 > j) {
            return 1;
        }
        cs5 cs5Var = ((gu5) this.f17864d.f19021a).f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3249v.m12036b(Long.valueOf(j2), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        cs5 cs5Var = ((gu5) this.f17864d.f19021a).f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3248f.m12036b(th, this.f17863c);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt5(au5 au5Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.f17864d = au5Var;
        long andIncrement = au5.f1102z.getAndIncrement();
        this.f17861a = andIncrement;
        this.f17863c = str;
        this.f17862b = z;
        if (andIncrement == Long.MAX_VALUE) {
            cs5 cs5Var = ((gu5) au5Var.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Tasks index overflow");
        }
    }
}
