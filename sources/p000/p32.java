package p000;

import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.C2426a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class p32 extends AbstractC3069z0 {

    /* JADX INFO: renamed from: f */
    public final C2426a f13105f;

    /* JADX INFO: renamed from: g */
    public final int f13106g;

    /* JADX INFO: renamed from: h */
    public int f13107h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p32(f22 f22Var, C2426a c2426a) {
        super(f22Var, null);
        f22Var.getClass();
        this.f13105f = c2426a;
        this.f13106g = c2426a.f9377a.size();
        this.f13107h = -1;
    }

    @Override // p000.AbstractC3069z0
    /* JADX INFO: renamed from: E */
    public final AbstractC2427b mo6239E(String str) {
        str.getClass();
        return (AbstractC2427b) this.f13105f.f9377a.get(Integer.parseInt(str));
    }

    @Override // p000.AbstractC3069z0
    /* JADX INFO: renamed from: Q */
    public final String mo7949Q(ww3 ww3Var, int i) {
        ww3Var.getClass();
        return String.valueOf(i);
    }

    @Override // p000.AbstractC3069z0
    /* JADX INFO: renamed from: S */
    public final AbstractC2427b mo6240S() {
        return this.f13105f;
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: v */
    public final int mo6241v(ww3 ww3Var) {
        ww3Var.getClass();
        int i = this.f13107h;
        if (i >= this.f13106g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.f13107h = i2;
        return i2;
    }
}
