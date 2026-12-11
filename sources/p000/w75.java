package p000;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w75 extends AbstractC2439kx {

    /* JADX INFO: renamed from: e */
    public static final Map f18134e;

    /* JADX INFO: renamed from: d */
    public final eg6 f18135d;

    static {
        EnumMap enumMap = new EnumMap(eg6.class);
        for (eg6 eg6Var : eg6.values()) {
            w75[] w75VarArr = new w75[10];
            for (int i = 0; i < 10; i++) {
                w75VarArr[i] = new w75(i, eg6Var, kg6.f9197e);
            }
            enumMap.put(eg6Var, w75VarArr);
        }
        f18134e = Collections.unmodifiableMap(enumMap);
    }

    public w75(int i, eg6 eg6Var, kg6 kg6Var) {
        super(kg6Var, i);
        w95.m10912G(eg6Var, "format char");
        this.f18135d = eg6Var;
        if (kg6Var.m6765a()) {
            return;
        }
        int i2 = eg6Var.f4385a;
        i2 = kg6Var.m6767c() ? i2 & 65503 : i2;
        StringBuilder sb = new StringBuilder("%");
        kg6Var.m6768d(sb);
        sb.append((char) i2);
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: F */
    public final void mo6946F(br0 br0Var, Object obj) {
        br0Var.m1609e(obj, this.f18135d, (kg6) this.f9514c);
    }
}
