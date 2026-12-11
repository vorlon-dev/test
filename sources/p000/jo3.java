package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jo3 extends o52 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ko3.C2423a f8591a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo3(ko3.C2423a c2423a) {
        super(2);
        this.f8591a = c2423a;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Boolean bool = (Boolean) obj2;
        ko3.C2423a c2423a = this.f8591a;
        fh1 fh1Var = c2423a.f9373f;
        if (c2423a.m6884b()) {
            ((qa3) c2423a.f9374g.f9367g.getValue()).m9178a(new ka3(c2423a.f9368a, c2423a.f9369b, c2423a.f9371d, fh1Var != null ? fh1Var.f5052i : false), zBooleanValue, bool, true);
        }
        return Unit.INSTANCE;
    }
}
