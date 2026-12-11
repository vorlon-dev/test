package p000;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qz2 extends z80 {

    /* JADX INFO: renamed from: a */
    public ArrayList f14472a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14473b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yy2 f14474c;

    /* JADX INFO: renamed from: d */
    public int f14475d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz2(yy2 yy2Var, Continuation<? super qz2> continuation) {
        super(continuation);
        this.f14474c = yy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f14473b = obj;
        this.f14475d |= Integer.MIN_VALUE;
        return this.f14474c.m11812f(null, this);
    }
}
