package p000;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ee2 extends z80 {

    /* JADX INFO: renamed from: A */
    public int f4268A;

    /* JADX INFO: renamed from: a */
    public ce2 f4269a;

    /* JADX INFO: renamed from: b */
    public be2 f4270b;

    /* JADX INFO: renamed from: c */
    public String f4271c;

    /* JADX INFO: renamed from: d */
    public Map f4272d;

    /* JADX INFO: renamed from: e */
    public Object f4273e;

    /* JADX INFO: renamed from: f */
    public LinkedHashMap f4274f;

    /* JADX INFO: renamed from: v */
    public String f4275v;

    /* JADX INFO: renamed from: w */
    public String f4276w;

    /* JADX INFO: renamed from: x */
    public String f4277x;

    /* JADX INFO: renamed from: y */
    public /* synthetic */ Object f4278y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ ce2 f4279z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee2(ce2 ce2Var, Continuation<? super ee2> continuation) {
        super(continuation);
        this.f4279z = ce2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f4278y = obj;
        this.f4268A |= Integer.MIN_VALUE;
        ce2.C0520a c0520a = ce2.Companion;
        return this.f4279z.m1934d(null, null, null, this);
    }
}
