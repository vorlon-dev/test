package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hx2 extends z80 {

    /* JADX INFO: renamed from: a */
    public bx2 f6842a;

    /* JADX INFO: renamed from: b */
    public String f6843b;

    /* JADX INFO: renamed from: c */
    public String f6844c;

    /* JADX INFO: renamed from: d */
    public String f6845d;

    /* JADX INFO: renamed from: e */
    public vk1 f6846e;

    /* JADX INFO: renamed from: f */
    public int f6847f;

    /* JADX INFO: renamed from: v */
    public int f6848v;

    /* JADX INFO: renamed from: w */
    public /* synthetic */ Object f6849w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ bx2 f6850x;

    /* JADX INFO: renamed from: y */
    public int f6851y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx2(bx2 bx2Var, Continuation<? super hx2> continuation) {
        super(continuation);
        this.f6850x = bx2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6849w = obj;
        this.f6851y |= Integer.MIN_VALUE;
        return bx2.m1671a(this.f6850x, null, null, null, null, this);
    }
}
