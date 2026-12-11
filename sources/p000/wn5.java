package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wn5 extends ip5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f18477e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bundle f18478f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ qp5 f18479v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn5(qp5 qp5Var, Bundle bundle, int i) {
        super(qp5Var, true);
        this.f18477e = i;
        switch (i) {
            case 1:
                this.f18478f = bundle;
                Objects.requireNonNull(qp5Var);
                this.f18479v = qp5Var;
                super(qp5Var, true);
                break;
            case 2:
                this.f18478f = bundle;
                Objects.requireNonNull(qp5Var);
                this.f18479v = qp5Var;
                super(qp5Var, true);
                break;
            default:
                this.f18478f = bundle;
                this.f18479v = qp5Var;
                break;
        }
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: a */
    public final void mo1197a() {
        switch (this.f18477e) {
            case 0:
                qm5 qm5Var = this.f18479v.f14316f;
                lh0.m7228k(qm5Var);
                qm5Var.setConditionalUserProperty(this.f18478f, this.f7461a);
                break;
            case 1:
                qm5 qm5Var2 = this.f18479v.f14316f;
                lh0.m7228k(qm5Var2);
                qm5Var2.setConsentThirdParty(this.f18478f, this.f7461a);
                break;
            default:
                qm5 qm5Var3 = this.f18479v.f14316f;
                lh0.m7228k(qm5Var3);
                qm5Var3.setDefaultEventParameters(this.f18478f);
                break;
        }
    }
}
