package p000;

/* JADX INFO: renamed from: pb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2650pb extends b61 {

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ C2952wb f13296y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ C3085zb f13297z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2650pb(C3085zb c3085zb, C3085zb c3085zb2, C2952wb c2952wb) {
        super(c3085zb2);
        this.f13297z = c3085zb;
        this.f13296y = c2952wb;
    }

    @Override // p000.b61
    /* JADX INFO: renamed from: b */
    public final h24 mo1334b() {
        return this.f13296y;
    }

    @Override // p000.b61
    /* JADX INFO: renamed from: c */
    public final boolean mo1335c() {
        C3085zb c3085zb = this.f13297z;
        if (c3085zb.getInternalPopup().mo9788a()) {
            return true;
        }
        c3085zb.f20410f.mo9796k(c3085zb.getTextDirection(), c3085zb.getTextAlignment());
        return true;
    }
}
