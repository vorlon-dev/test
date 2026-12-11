package p000;

import kotlinx.serialization.json.AbstractC2427b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j32 extends AbstractC3069z0 {

    /* JADX INFO: renamed from: f */
    public final AbstractC2427b f8141f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j32(f22 f22Var, AbstractC2427b abstractC2427b, String str) {
        super(f22Var, str);
        f22Var.getClass();
        abstractC2427b.getClass();
        this.f8141f = abstractC2427b;
        this.f20182a.add("primitive");
    }

    @Override // p000.AbstractC3069z0
    /* JADX INFO: renamed from: E */
    public final AbstractC2427b mo6239E(String str) {
        str.getClass();
        if (str == "primitive") {
            return this.f8141f;
        }
        C0522cg.m1952l("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // p000.AbstractC3069z0
    /* JADX INFO: renamed from: S */
    public final AbstractC2427b mo6240S() {
        return this.f8141f;
    }

    @Override // p000.p50
    /* JADX INFO: renamed from: v */
    public final int mo6241v(ww3 ww3Var) {
        ww3Var.getClass();
        return 0;
    }
}
