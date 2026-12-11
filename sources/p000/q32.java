package p000;

import java.util.List;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.C2428c;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class q32 extends o32 {

    /* JADX INFO: renamed from: j */
    public final C2428c f13827j;

    /* JADX INFO: renamed from: k */
    public final List f13828k;

    /* JADX INFO: renamed from: l */
    public final int f13829l;

    /* JADX INFO: renamed from: m */
    public int f13830m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q32(f22 f22Var, C2428c c2428c) {
        super(f22Var, c2428c, (String) null, 12);
        f22Var.getClass();
        this.f13827j = c2428c;
        List listM4386b1 = h10.m4386b1(c2428c.f9378a.keySet());
        this.f13828k = listM4386b1;
        this.f13829l = listM4386b1.size() * 2;
        this.f13830m = -1;
    }

    @Override // p000.o32, p000.AbstractC3069z0
    /* JADX INFO: renamed from: E */
    public final AbstractC2427b mo6239E(String str) {
        str.getClass();
        if (this.f13830m % 2 != 0) {
            return (AbstractC2427b) jh2.m6504J(this.f13827j, str);
        }
        vw1 vw1Var = s22.f15139a;
        return new c32(str, true);
    }

    @Override // p000.o32, p000.AbstractC3069z0
    /* JADX INFO: renamed from: Q */
    public final String mo7949Q(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return (String) this.f13828k.get(i / 2);
    }

    @Override // p000.o32, p000.AbstractC3069z0
    /* JADX INFO: renamed from: S */
    public final AbstractC2427b mo6240S() {
        return this.f13827j;
    }

    @Override // p000.o32
    /* JADX INFO: renamed from: X */
    public final C2428c mo6240S() {
        return this.f13827j;
    }

    @Override // p000.o32, p000.AbstractC3069z0, p000.p50
    /* JADX INFO: renamed from: b */
    public final void mo3015b(ww3 ww3Var) {
        ww3Var.getClass();
    }

    @Override // p000.o32, p000.p50
    /* JADX INFO: renamed from: v */
    public final int mo6241v(ww3 ww3Var) {
        ww3Var.getClass();
        int i = this.f13830m;
        if (i >= this.f13829l - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.f13830m = i2;
        return i2;
    }
}
