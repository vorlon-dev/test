package p000;

/* JADX INFO: renamed from: sd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2787sd extends e82 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f15366b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2787sd(ww3 ww3Var, int i) {
        super(ww3Var);
        this.f15366b = i;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: h */
    public final String mo356h() {
        switch (this.f15366b) {
            case 0:
                return "kotlin.Array";
            case 1:
                return "kotlin.collections.ArrayList";
            case 2:
                return "kotlin.collections.HashSet";
            default:
                return "kotlin.collections.LinkedHashSet";
        }
    }
}
