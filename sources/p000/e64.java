package p000;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e64 implements cr2, x21, ra1 {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4121e = AtomicReferenceFieldUpdater.newUpdater(e64.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: a */
    public f64[] f4122a;

    /* JADX INFO: renamed from: b */
    public int f4123b;

    /* JADX INFO: renamed from: c */
    public int f4124c;

    /* JADX INFO: renamed from: d */
    public int f4125d;

    public e64(Object obj) {
        this._state$volatile = obj;
    }

    @Override // p000.ra1
    /* JADX INFO: renamed from: b */
    public final x21 mo3321b(fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        return pd6.m8880s(this, fa0Var, i, enumC2805ss);
    }

    /* JADX INFO: renamed from: c */
    public final Object m3322c() {
        po5 po5Var = yk3.f19809c;
        Object obj = f4121e.get(this);
        if (obj == po5Var) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bb A[Catch: all -> 0x003a, TryCatch #2 {all -> 0x003a, blocks: (B:14:0x0035, B:50:0x00b3, B:52:0x00bb, B:55:0x00c2, B:56:0x00c6, B:58:0x00c9, B:68:0x00ea, B:71:0x00fa, B:60:0x00cf, B:64:0x00d6, B:21:0x004b, B:24:0x0054, B:49:0x00a4), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9 A[Catch: all -> 0x003a, TryCatch #2 {all -> 0x003a, blocks: (B:14:0x0035, B:50:0x00b3, B:52:0x00bb, B:55:0x00c2, B:56:0x00c6, B:58:0x00c9, B:68:0x00ea, B:71:0x00fa, B:60:0x00cf, B:64:0x00d6, B:21:0x004b, B:24:0x0054, B:49:0x00a4), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fa A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #2 {all -> 0x003a, blocks: (B:14:0x0035, B:50:0x00b3, B:52:0x00bb, B:55:0x00c2, B:56:0x00c6, B:58:0x00c9, B:68:0x00ea, B:71:0x00fa, B:60:0x00cf, B:64:0x00d6, B:21:0x004b, B:24:0x0054, B:49:0x00a4), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v5, types: [f64] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x00f9 -> B:50:0x00b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x010a -> B:50:0x00b3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.x21
    public final java.lang.Object collect(p000.y21 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.e64.collect(y21, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3323d(Object obj, Object obj2) {
        int i;
        f64[] f64VarArr;
        po5 po5Var;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4121e;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !nz1.m7903b(obj3, obj)) {
                return false;
            }
            if (nz1.m7903b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.f4125d;
            if ((i2 & 1) != 0) {
                this.f4125d = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.f4125d = i3;
            f64[] f64VarArr2 = this.f4122a;
            Unit unit = Unit.INSTANCE;
            while (true) {
                if (f64VarArr2 != null) {
                    for (f64 f64Var : f64VarArr2) {
                        if (f64Var != null) {
                            AtomicReference atomicReference = f64Var.f4851a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (po5Var = pd6.f13367d)) {
                                    break;
                                }
                                po5 po5Var2 = pd6.f13366c;
                                if (obj4 != po5Var2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, po5Var2)) {
                                            ((C2891uv) obj4).resumeWith(Result.m12273constructorimpl(Unit.INSTANCE));
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, po5Var)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.f4125d;
                    if (i == i3) {
                        this.f4125d = i3 + 1;
                        return true;
                    }
                    f64VarArr = this.f4122a;
                    Unit unit2 = Unit.INSTANCE;
                }
                f64VarArr2 = f64VarArr;
                i3 = i;
            }
        }
    }

    @Override // p000.y21
    public final Object emit(Object obj, Continuation continuation) {
        if (obj == null) {
            obj = yk3.f19809c;
        }
        m3323d(null, obj);
        return Unit.INSTANCE;
    }
}
