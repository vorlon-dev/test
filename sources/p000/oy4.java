package p000;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oy4 extends z80 {

    /* JADX INFO: renamed from: a */
    public String f13016a;

    /* JADX INFO: renamed from: b */
    public ty4 f13017b;

    /* JADX INFO: renamed from: c */
    public yp2 f13018c;

    /* JADX INFO: renamed from: d */
    public bm3 f13019d;

    /* JADX INFO: renamed from: e */
    public C2575ns f13020e;

    /* JADX INFO: renamed from: f */
    public C2575ns f13021f;

    /* JADX INFO: renamed from: v */
    public int f13022v;

    /* JADX INFO: renamed from: w */
    public /* synthetic */ Object f13023w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ty4 f13024x;

    /* JADX INFO: renamed from: y */
    public int f13025y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy4(ty4 ty4Var, z80 z80Var) {
        super(z80Var);
        this.f13024x = ty4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13023w = obj;
        this.f13025y |= Integer.MIN_VALUE;
        Object objM10205f = this.f13024x.m10205f(null, this);
        return objM10205f == vz1.getCOROUTINE_SUSPENDED() ? objM10205f : Result.m12272boximpl(objM10205f);
    }
}
