package p000;

import android.app.Activity;
import androidx.work.CoroutineWorker;
import java.io.File;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: ow */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2631ow extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12964a;

    /* JADX INFO: renamed from: b */
    public int f12965b;

    /* JADX INFO: renamed from: c */
    public Object f12966c;

    /* JADX INFO: renamed from: d */
    public Object f12967d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f12968e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2631ow(c12 c12Var, xe3 xe3Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f12964a = 5;
        this.f12967d = c12Var;
        this.f12968e = xe3Var;
        this.f12966c = obj;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f12964a;
        Object obj2 = this.f12968e;
        switch (i) {
            case 0:
                C2631ow c2631ow = new C2631ow((y21) this.f12967d, (AbstractC2675pw) obj2, continuation, 0);
                c2631ow.f12966c = obj;
                return c2631ow;
            case 1:
                C2631ow c2631ow2 = new C2631ow((nw3) this.f12967d, obj2, continuation, 1);
                c2631ow2.f12966c = obj;
                return c2631ow2;
            case 2:
                return new C2631ow((s12) this.f12967d, (CoroutineWorker) obj2, continuation, 2);
            case 3:
                C2631ow c2631ow3 = new C2631ow((tg0) obj2, continuation, 3);
                c2631ow3.f12966c = obj;
                return c2631ow3;
            case 4:
                C2631ow c2631ow4 = new C2631ow((tg0) this.f12967d, (ba1) obj2, continuation, 4);
                c2631ow4.f12966c = obj;
                return c2631ow4;
            case 5:
                return new C2631ow((c12) this.f12967d, (xe3) obj2, this.f12966c, continuation);
            case 6:
                return new C2631ow((c12) this.f12966c, (xe3) this.f12967d, (Long) obj2, continuation, 6);
            case 7:
                C2631ow c2631ow5 = new C2631ow((File) obj2, continuation, 7);
                c2631ow5.f12966c = obj;
                return c2631ow5;
            case 8:
                return new C2631ow((kz0) this.f12966c, (C2845ts) this.f12967d, (Map) obj2, continuation, 8);
            default:
                C2631ow c2631ow6 = new C2631ow((gr3) this.f12967d, (Activity) obj2, continuation, 9);
                c2631ow6.f12966c = obj;
                return c2631ow6;
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12964a) {
            case 0:
                return ((C2631ow) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((C2631ow) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((C2631ow) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((C2631ow) create((y21) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((C2631ow) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((C2631ow) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((C2631ow) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((C2631ow) create((pg3) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((C2631ow) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C2631ow) create((pg3) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x030a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0315  */
    /* JADX WARN: Code duplicated, block: B:139:0x031e  */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0317, code lost:
    
        if (r12 == r6) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0153, code lost:
    
        if (p000.im4.m4987f(r3, r13, r12) == r0) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [pg3] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C2631ow.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2631ow(Object obj, Object obj2, Object obj3, Continuation continuation, int i) {
        super(2, continuation);
        this.f12964a = i;
        this.f12966c = obj;
        this.f12967d = obj2;
        this.f12968e = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2631ow(Object obj, Object obj2, Continuation continuation, int i) {
        super(2, continuation);
        this.f12964a = i;
        this.f12967d = obj;
        this.f12968e = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2631ow(Object obj, Continuation continuation, int i) {
        super(2, continuation);
        this.f12964a = i;
        this.f12968e = obj;
    }
}
