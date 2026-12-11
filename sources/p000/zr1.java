package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zr1 extends wr1 {

    /* JADX INFO: renamed from: d */
    public final rr2 f20711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr1() {
        super(4);
        rr2 rr2Var = rr2.f14961b;
        this.f20711d = rr2Var;
    }

    @Override // p000.wr1, p000.ar1
    /* JADX INFO: renamed from: a */
    public final ar1 mo1211a(Object obj) {
        super.mo1211a(obj);
        return this;
    }

    @Override // p000.wr1
    /* JADX INFO: renamed from: g */
    public final wr1 mo1211a(Object obj) {
        super.mo1211a(obj);
        return this;
    }

    @Override // p000.wr1
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ xr1 mo11059h() {
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public final cn3 m12032i() {
        cn3 cn3Var;
        Object[] objArrCopyOf = this.f20677a;
        int i = this.f20678b;
        rr2 rr2Var = this.f20711d;
        if (i == 0) {
            cn3Var = rr2.f14961b != rr2Var ? new cn3(um3.f17079e, rr2Var) : cn3.f2363w;
        } else {
            yk3.m11646g(i, objArrCopyOf);
            Arrays.sort(objArrCopyOf, 0, i, rr2Var);
            int i2 = 1;
            for (int i3 = 1; i3 < i; i3++) {
                Object obj = objArrCopyOf[i3];
                if (rr2Var.compare(obj, objArrCopyOf[i2 - 1]) != 0) {
                    objArrCopyOf[i2] = obj;
                    i2++;
                }
            }
            Arrays.fill(objArrCopyOf, i2, i, (Object) null);
            if (i2 < objArrCopyOf.length / 2) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i2);
            }
            cn3Var = new cn3(ir1.m5731h(i2, objArrCopyOf), rr2Var);
        }
        this.f20678b = cn3Var.f2364v.size();
        this.f20679c = true;
        return cn3Var;
    }
}
