package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class t10 extends u10 {
    public t10(at0... at0VarArr) {
        List listAsList = Arrays.asList(at0VarArr);
        int i = this.f16662c;
        ArrayList arrayList = this.f16660a;
        if (i > 1) {
            arrayList.add(new s10(listAsList));
        } else {
            arrayList.addAll(listAsList);
        }
        m10228g();
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: b */
    public final boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        for (int i = 0; i < this.f16662c; i++) {
            if (((at0) this.f16661b.get(i)).mo1228b(gq0Var, gq0Var2)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: c */
    public final boolean mo1229c(gq0 gq0Var, j62 j62Var) {
        for (int i = 0; i < this.f16662c; i++) {
            if (((at0) this.f16661b.get(i)).mo1229c(gq0Var, j62Var)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return j74.m6351j(", ", this.f16660a);
    }
}
