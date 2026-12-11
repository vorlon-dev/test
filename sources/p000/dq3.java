package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dq3 extends nz1 {

    /* JADX INFO: renamed from: A */
    public final jq3 f3863A;

    /* JADX INFO: renamed from: B */
    public long f3864B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ uf2 f3865C;

    public dq3(uf2 uf2Var, jq3 jq3Var) {
        this.f3865C = uf2Var;
        this.f3863A = jq3Var;
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: E */
    public final void mo3154E(long j) {
        if (this.f3865C.f16976o.f6085f != null) {
            return;
        }
        synchronized (this.f3865C.f16970i) {
            try {
                if (this.f3865C.f16976o.f6085f == null) {
                    jq3 jq3Var = this.f3863A;
                    if (!jq3Var.f8623b) {
                        long j2 = this.f3864B + j;
                        this.f3864B = j2;
                        uf2 uf2Var = this.f3865C;
                        long j3 = uf2Var.f16981t;
                        if (j2 <= j3) {
                            return;
                        }
                        if (j2 > uf2Var.f16972k) {
                            jq3Var.f8624c = true;
                        } else {
                            long jAddAndGet = ((AtomicLong) uf2Var.f16971j.f9110b).addAndGet(j2 - j3);
                            uf2 uf2Var2 = this.f3865C;
                            uf2Var2.f16981t = this.f3864B;
                            if (jAddAndGet > uf2Var2.f16973l) {
                                this.f3863A.f8624c = true;
                            }
                        }
                        jq3 jq3Var2 = this.f3863A;
                        vp3 vp3VarM10383o = jq3Var2.f8624c ? this.f3865C.m10383o(jq3Var2) : null;
                        if (vp3VarM10383o != null) {
                            vp3VarM10383o.run();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
