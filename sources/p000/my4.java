package p000;

import java.util.ArrayList;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class my4 extends z80 {

    /* JADX INFO: renamed from: a */
    public fu4 f10874a;

    /* JADX INFO: renamed from: b */
    public ty4 f10875b;

    /* JADX INFO: renamed from: c */
    public String f10876c;

    /* JADX INFO: renamed from: d */
    public ArrayList f10877d;

    /* JADX INFO: renamed from: e */
    public Integer f10878e;

    /* JADX INFO: renamed from: f */
    public tt2 f10879f;

    /* JADX INFO: renamed from: v */
    public fu4 f10880v;

    /* JADX INFO: renamed from: w */
    public /* synthetic */ Object f10881w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ty4 f10882x;

    /* JADX INFO: renamed from: y */
    public int f10883y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my4(ty4 ty4Var, z80 z80Var) {
        super(z80Var);
        this.f10882x = ty4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10881w = obj;
        this.f10883y |= Integer.MIN_VALUE;
        Object objM10203c = this.f10882x.m10203c(null, this);
        return objM10203c == vz1.getCOROUTINE_SUSPENDED() ? objM10203c : Result.m12272boximpl(objM10203c);
    }
}
