package p000;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class g63 extends z80 {

    /* JADX INFO: renamed from: a */
    public z53 f5654a;

    /* JADX INFO: renamed from: b */
    public List f5655b;

    /* JADX INFO: renamed from: c */
    public z53.C3077c f5656c;

    /* JADX INFO: renamed from: d */
    public ArrayList f5657d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f5658e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ z53 f5659f;

    /* JADX INFO: renamed from: v */
    public int f5660v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g63(z53 z53Var, Continuation<? super g63> continuation) {
        super(continuation);
        this.f5659f = z53Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5658e = obj;
        this.f5660v |= Integer.MIN_VALUE;
        return this.f5659f.m11888f(null, this);
    }
}
