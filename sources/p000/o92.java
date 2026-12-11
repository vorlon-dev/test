package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o92 {

    /* JADX INFO: renamed from: b */
    public static final C2956wf f11669b = new C2956wf("internal:health-checking-config");

    /* JADX INFO: renamed from: c */
    public static final sn5 f11670c = new sn5(19);

    /* JADX INFO: renamed from: d */
    public static final C2956wf f11671d = new C2956wf("internal:has-health-check-producer-listener");

    /* JADX INFO: renamed from: e */
    public static final C2956wf f11672e = new C2956wf("io.grpc.IS_PETIOLE_POLICY");

    /* JADX INFO: renamed from: a */
    public int f11673a;

    /* JADX INFO: renamed from: a */
    public j64 mo4461a(l92 l92Var) {
        List list = l92Var.f9740a;
        if (!list.isEmpty() || mo8010b()) {
            int i = this.f11673a;
            this.f11673a = i + 1;
            if (i == 0) {
                mo6502d(l92Var);
            }
            this.f11673a = 0;
            return j64.f8217e;
        }
        j64 j64VarM6334h = j64.f8227o.m6334h("NameResolver returned no usable address. addrs=" + list + ", attrs=" + l92Var.f9741b);
        mo4462c(j64VarM6334h);
        return j64VarM6334h;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo8010b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo4462c(j64 j64Var);

    /* JADX INFO: renamed from: d */
    public void mo6502d(l92 l92Var) {
        int i = this.f11673a;
        this.f11673a = i + 1;
        if (i == 0) {
            mo4461a(l92Var);
        }
        this.f11673a = 0;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo4464f();

    /* JADX INFO: renamed from: e */
    public void mo4463e() {
    }
}
