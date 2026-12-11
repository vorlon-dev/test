package p000;

import androidx.appcompat.widget.ActionMenuView;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class l50 implements a23, vj3, dk2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9677a;

    /* JADX INFO: renamed from: b */
    public boolean f9678b;

    /* JADX INFO: renamed from: c */
    public Object f9679c;

    public l50(j55 j55Var, gr3 gr3Var) {
        this.f9677a = 1;
        this.f9678b = false;
        this.f9679c = gr3Var;
    }

    /* JADX INFO: renamed from: a */
    public void m7093a() {
        this.f9678b = false;
    }

    /* JADX INFO: renamed from: b */
    public void mo7094b(byte b) {
        ((uy1) this.f9679c).writeLong(b);
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: c */
    public void mo3127c(kj2 kj2Var, boolean z) {
        C2643p5 c2643p5;
        fj4 fj4Var = (fj4) this.f9679c;
        if (this.f9678b) {
            return;
        }
        this.f9678b = true;
        ActionMenuView actionMenuView = fj4Var.f5089a.f7248a.f594a;
        if (actionMenuView != null && (c2643p5 = actionMenuView.f549I) != null) {
            c2643p5.m8737j();
            C2509m5 c2509m5 = c2643p5.f13148I;
            if (c2509m5 != null && c2509m5.m11633b()) {
                c2509m5.f19796i.dismiss();
            }
        }
        fj4Var.f5090b.onPanelClosed(108, kj2Var);
        this.f9678b = false;
    }

    @Override // p000.vj3
    /* JADX INFO: renamed from: d */
    public void mo6987d(uj3 uj3Var, int i) {
        StringBuilder sb = (StringBuilder) this.f9679c;
        if (this.f9678b) {
            this.f9678b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    /* JADX INFO: renamed from: e */
    public void m7095e(char c) {
        ((uy1) this.f9679c).mo4284e(c);
    }

    /* JADX INFO: renamed from: f */
    public void mo7096f(int i) {
        ((uy1) this.f9679c).writeLong(i);
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: g */
    public boolean mo3128g(kj2 kj2Var) {
        ((fj4) this.f9679c).f5090b.onMenuOpened(108, kj2Var);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public void mo7097h(long j) {
        ((uy1) this.f9679c).writeLong(j);
    }

    /* JADX INFO: renamed from: i */
    public void mo7098i(short s) {
        ((uy1) this.f9679c).writeLong(s);
    }

    /* JADX INFO: renamed from: j */
    public void mo7099j(String str) {
        str.getClass();
        ((uy1) this.f9679c).mo4285h(str);
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: l */
    public void mo121l(Object obj) {
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((gr3) this.f9679c).f6099b;
        signInHubActivity.setResult(signInHubActivity.f2412d, signInHubActivity.f2413e);
        signInHubActivity.finish();
        this.f9678b = true;
    }

    public String toString() {
        switch (this.f9677a) {
            case 1:
                return ((gr3) this.f9679c).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ l50(Object obj, int i) {
        this.f9677a = i;
        this.f9679c = obj;
        this.f9678b = true;
    }

    public /* synthetic */ l50() {
        this.f9677a = 4;
    }

    public l50(fj4 fj4Var) {
        this.f9677a = 3;
        this.f9679c = fj4Var;
    }

    /* JADX INFO: renamed from: k */
    public void m7100k() {
    }

    /* JADX INFO: renamed from: m */
    public void m7101m() {
    }
}
