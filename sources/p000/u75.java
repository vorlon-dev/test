package p000;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u75 extends AbstractC2439kx {

    /* JADX INFO: renamed from: d */
    public final t75 f16826d;

    public u75(kg6 kg6Var, int i, t75 t75Var) {
        super(kg6Var, i);
        this.f16826d = t75Var;
        StringBuilder sb = new StringBuilder("%");
        kg6Var.m6768d(sb);
        sb.append(true != kg6Var.m6767c() ? 't' : 'T');
        sb.append(t75Var.f15932a);
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: F */
    public final void mo6946F(br0 br0Var, Object obj) {
        kg6 kg6Var = (kg6) this.f9514c;
        StringBuilder sb = (StringBuilder) br0Var.f1685g;
        boolean z = obj instanceof Date;
        t75 t75Var = this.f16826d;
        if (z || (obj instanceof Calendar) || (obj instanceof Long)) {
            StringBuilder sb2 = new StringBuilder("%");
            kg6Var.m6768d(sb2);
            sb2.append(true != kg6Var.m6767c() ? 't' : 'T');
            sb2.append(t75Var.f15932a);
            sb.append(String.format(og6.f11815a, sb2.toString(), obj));
            return;
        }
        char c = t75Var.f15932a;
        StringBuilder sb3 = new StringBuilder(String.valueOf(c).length() + 2);
        sb3.append("%t");
        sb3.append(c);
        br0.m1604h(sb, sb3.toString(), obj);
    }
}
