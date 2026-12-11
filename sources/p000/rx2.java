package p000;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rx2 extends z80 {

    /* JADX INFO: renamed from: a */
    public sx2 f15066a;

    /* JADX INFO: renamed from: b */
    public Iterator f15067b;

    /* JADX INFO: renamed from: c */
    public Integer f15068c;

    /* JADX INFO: renamed from: d */
    public int f15069d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f15070e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ sx2 f15071f;

    /* JADX INFO: renamed from: v */
    public int f15072v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx2(sx2 sx2Var, Continuation<? super rx2> continuation) {
        super(continuation);
        this.f15071f = sx2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15070e = obj;
        this.f15072v |= Integer.MIN_VALUE;
        return this.f15071f.m9920b(0, this);
    }
}
