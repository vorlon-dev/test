package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xn5 extends ip5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19086e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f19087f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ String f19088v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ qp5 f19089w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ Object f19090x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn5(qp5 qp5Var, tn5 tn5Var, String str, String str2) {
        super(qp5Var, true);
        this.f19086e = 2;
        this.f19090x = tn5Var;
        this.f19087f = str;
        this.f19088v = str2;
        Objects.requireNonNull(qp5Var);
        this.f19089w = qp5Var;
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: a */
    public final void mo1197a() {
        switch (this.f19086e) {
            case 0:
                qm5 qm5Var = this.f19089w.f14316f;
                lh0.m7228k(qm5Var);
                qm5Var.clearConditionalUserProperty(this.f19087f, this.f19088v, (Bundle) this.f19090x);
                break;
            case 1:
                qm5 qm5Var2 = this.f19089w.f14316f;
                lh0.m7228k(qm5Var2);
                qm5Var2.getConditionalUserProperties(this.f19087f, this.f19088v, (mm5) this.f19090x);
                break;
            default:
                qm5 qm5Var3 = this.f19089w.f14316f;
                lh0.m7228k(qm5Var3);
                qm5Var3.setCurrentScreenByScionActivityInfo((tn5) this.f19090x, this.f19087f, this.f19088v, this.f7461a);
                break;
        }
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: b */
    public void mo5729b() {
        switch (this.f19086e) {
            case 1:
                ((mm5) this.f19090x).mo7538J(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn5(qp5 qp5Var, String str, String str2, Object obj, int i) {
        super(qp5Var, true);
        this.f19086e = i;
        this.f19087f = str;
        this.f19088v = str2;
        this.f19090x = obj;
        this.f19089w = qp5Var;
    }
}
