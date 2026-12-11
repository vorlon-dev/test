package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class un5 extends ip5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f17095e = 2;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f17096f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ String f17097v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ boolean f17098w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ qp5 f17099x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ Object f17100y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un5(qp5 qp5Var, String str, String str2, Object obj, boolean z) {
        super(qp5Var, true);
        this.f17096f = str;
        this.f17097v = str2;
        this.f17100y = obj;
        this.f17098w = z;
        Objects.requireNonNull(qp5Var);
        this.f17099x = qp5Var;
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: a */
    public final void mo1197a() {
        switch (this.f17095e) {
            case 0:
                qm5 qm5Var = this.f17099x.f14316f;
                lh0.m7228k(qm5Var);
                qm5Var.setUserProperty(this.f17096f, this.f17097v, new o13(this.f17100y), this.f17098w, this.f7461a);
                break;
            case 1:
                qm5 qm5Var2 = this.f17099x.f14316f;
                lh0.m7228k(qm5Var2);
                qm5Var2.getUserProperties(this.f17096f, this.f17097v, this.f17098w, (mm5) this.f17100y);
                break;
            default:
                long j = this.f7461a;
                long j2 = this.f7462b;
                qm5 qm5Var3 = this.f17099x.f14316f;
                lh0.m7228k(qm5Var3);
                qm5Var3.logEventWithElapsedTime(this.f17096f, this.f17097v, (Bundle) this.f17100y, this.f17098w, true, j, j2);
                break;
        }
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: b */
    public void mo5729b() {
        switch (this.f17095e) {
            case 1:
                ((mm5) this.f17100y).mo7538J(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un5(qp5 qp5Var, String str, String str2, Bundle bundle, boolean z) {
        super(qp5Var, true);
        this.f17096f = str;
        this.f17097v = str2;
        this.f17100y = bundle;
        this.f17098w = z;
        this.f17099x = qp5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un5(qp5 qp5Var, String str, String str2, boolean z, mm5 mm5Var) {
        super(qp5Var, true);
        this.f17096f = str;
        this.f17097v = str2;
        this.f17098w = z;
        this.f17100y = mm5Var;
        this.f17099x = qp5Var;
    }
}
