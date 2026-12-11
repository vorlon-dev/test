package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s32 extends z80 {

    /* JADX INFO: renamed from: a */
    public sh0 f15157a;

    /* JADX INFO: renamed from: b */
    public C1338e f15158b;

    /* JADX INFO: renamed from: c */
    public LinkedHashMap f15159c;

    /* JADX INFO: renamed from: d */
    public String f15160d;

    /* JADX INFO: renamed from: e */
    public int f15161e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f15162f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ C1338e f15163v;

    /* JADX INFO: renamed from: w */
    public int f15164w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(C1338e c1338e, AbstractC2620on abstractC2620on) {
        super(abstractC2620on);
        this.f15163v = c1338e;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15162f = obj;
        this.f15164w |= Integer.MIN_VALUE;
        return C1338e.m3257d(this.f15163v, null, this);
    }
}
