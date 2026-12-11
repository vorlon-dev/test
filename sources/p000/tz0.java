package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tz0 implements qw3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16629a;

    /* JADX INFO: renamed from: b */
    public final Object f16630b;

    /* JADX INFO: renamed from: c */
    public final n91 f16631c;

    public tz0(qw3 qw3Var, n91 n91Var, int i) {
        this.f16629a = i;
        switch (i) {
            case 1:
                qw3Var.getClass();
                n91Var.getClass();
                this.f16630b = qw3Var;
                this.f16631c = n91Var;
                break;
            default:
                n91Var.getClass();
                this.f16630b = qw3Var;
                this.f16631c = n91Var;
                break;
        }
    }

    @Override // p000.qw3
    public final Iterator iterator() {
        switch (this.f16629a) {
            case 0:
                return new sz0(this);
            case 1:
                return new ik4(this);
            default:
                return new mb1(this);
        }
    }

    public tz0(l91 l91Var, n91 n91Var) {
        this.f16629a = 2;
        n91Var.getClass();
        this.f16630b = l91Var;
        this.f16631c = n91Var;
    }
}
