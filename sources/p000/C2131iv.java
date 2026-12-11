package p000;

import android.net.Uri;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: renamed from: iv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2131iv extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7548a;

    /* JADX INFO: renamed from: b */
    public int f7549b;

    /* JADX INFO: renamed from: c */
    public Object f7550c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f7551d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2131iv(Object obj, Object obj2, Continuation continuation, int i) {
        super(2, continuation);
        this.f7548a = i;
        this.f7550c = obj;
        this.f7551d = obj2;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f7548a;
        Object obj2 = this.f7551d;
        switch (i) {
            case 0:
                return new C2131iv((x21) this.f7550c, (n70) obj2, continuation, 0);
            case 1:
                C2131iv c2131iv = new C2131iv((AbstractC2675pw) obj2, continuation, 1);
                c2131iv.f7550c = obj;
                return c2131iv;
            case 2:
                C2131iv c2131iv2 = new C2131iv((AbstractC2811sw) obj2, continuation, 2);
                c2131iv2.f7550c = obj;
                return c2131iv2;
            case 3:
                C2131iv c2131iv3 = new C2131iv((List) obj2, continuation, 3);
                c2131iv3.f7550c = obj;
                return c2131iv3;
            case 4:
                return new C2131iv((tg0) this.f7550c, (jk2) obj2, continuation, 4);
            case 5:
                return new C2131iv((ba1) this.f7550c, (if0) obj2, continuation, 5);
            case 6:
                C2131iv c2131iv4 = new C2131iv((tg0) obj2, continuation, 6);
                c2131iv4.f7550c = obj;
                return c2131iv4;
            case 7:
                return new C2131iv((b21) this.f7550c, (nz3) obj2, continuation, 7);
            case 8:
                return new C2131iv((c12) this.f7550c, (n91) obj2, continuation, 8);
            case 9:
                return new C2131iv((ii2) this.f7550c, (Uri) obj2, continuation, 9);
            case 10:
                C2131iv c2131iv5 = new C2131iv((qn3) obj2, continuation, 10);
                c2131iv5.f7550c = obj;
                return c2131iv5;
            case 11:
                return new C2131iv((a24) this.f7550c, (fy3) obj2, continuation, 11);
            case 12:
                return new C2131iv((by3) obj2, continuation, 12);
            default:
                C2131iv c2131iv6 = new C2131iv((y21) obj2, continuation, 13);
                c2131iv6.f7550c = obj;
                return c2131iv6;
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7548a) {
            case 0:
                return ((C2131iv) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((C2131iv) create((pg3) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((C2131iv) create((y21) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((C2131iv) create((ag0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((C2131iv) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((C2131iv) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((C2131iv) create((jk2) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((C2131iv) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((C2131iv) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((C2131iv) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((C2131iv) create((JSONObject) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((C2131iv) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((C2131iv) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C2131iv) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0086 A[PHI: r2 r3
  0x0086: PHI (r2v43 iv) = (r2v49 iv), (r2v55 iv) binds: [B:24:0x0083, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0086: PHI (r3v16 java.lang.Object) = (r3v19 java.lang.Object), (r3v20 java.lang.Object) binds: [B:24:0x0083, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02e7, code lost:
    
        if (r2.m9432b(r17) == r9) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x03c4, code lost:
    
        if (r0 == r3) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0409, code lost:
    
        if (r0 == r3) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008e, code lost:
    
        if (r2.invoke(r3, r17) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:?, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d8, code lost:
    
        if (r0.mo10020a(r6, r17) == r10) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0121, code lost:
    
        if (p000.a24.m122a(r9, r0, p000.x14.f18672b, r17) == r10) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x008e -> B:29:0x0092). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C2131iv.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2131iv(Object obj, Continuation continuation, int i) {
        super(2, continuation);
        this.f7548a = i;
        this.f7551d = obj;
    }
}
