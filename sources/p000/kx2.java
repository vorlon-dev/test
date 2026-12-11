package p000;

import kotlin.coroutines.Continuation;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kx2 extends z80 {

    /* JADX INFO: renamed from: a */
    public bx2 f9520a;

    /* JADX INFO: renamed from: b */
    public JSONArray f9521b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f9522c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ bx2 f9523d;

    /* JADX INFO: renamed from: e */
    public int f9524e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx2(bx2 bx2Var, Continuation<? super kx2> continuation) {
        super(continuation);
        this.f9523d = bx2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9522c = obj;
        this.f9524e |= Integer.MIN_VALUE;
        return this.f9523d.m1674d(null, null, this);
    }
}
