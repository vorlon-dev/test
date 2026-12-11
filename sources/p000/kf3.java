package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kf3 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public long f9182a;

    /* JADX INFO: renamed from: b */
    public int f9183b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ jf3 f9184c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf3(jf3 jf3Var, Continuation<? super kf3> continuation) {
        super(1, continuation);
        this.f9184c = jf3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new kf3(this.f9184c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((kf3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b A[Catch: all -> 0x0015, TryCatch #2 {all -> 0x0015, blocks: (B:7:0x0011, B:17:0x0039, B:18:0x0045, B:20:0x004b, B:21:0x0062, B:26:0x0073, B:29:0x0078, B:31:0x007c, B:32:0x0085, B:33:0x008d, B:35:0x0091, B:36:0x009e, B:37:0x00a2, B:61:0x0106, B:62:0x0107, B:63:0x010c, B:64:0x010d, B:65:0x010e, B:74:0x012f, B:14:0x0020, B:38:0x00a3, B:39:0x00ab, B:41:0x00b1, B:43:0x00bf, B:46:0x00c7, B:48:0x00cb, B:49:0x00d5, B:51:0x00d9, B:52:0x00e3, B:54:0x00e7, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:60:0x0101), top: B:82:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x007c A[Catch: all -> 0x0015, TryCatch #2 {all -> 0x0015, blocks: (B:7:0x0011, B:17:0x0039, B:18:0x0045, B:20:0x004b, B:21:0x0062, B:26:0x0073, B:29:0x0078, B:31:0x007c, B:32:0x0085, B:33:0x008d, B:35:0x0091, B:36:0x009e, B:37:0x00a2, B:61:0x0106, B:62:0x0107, B:63:0x010c, B:64:0x010d, B:65:0x010e, B:74:0x012f, B:14:0x0020, B:38:0x00a3, B:39:0x00ab, B:41:0x00b1, B:43:0x00bf, B:46:0x00c7, B:48:0x00cb, B:49:0x00d5, B:51:0x00d9, B:52:0x00e3, B:54:0x00e7, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:60:0x0101), top: B:82:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0091 A[Catch: all -> 0x0015, TryCatch #2 {all -> 0x0015, blocks: (B:7:0x0011, B:17:0x0039, B:18:0x0045, B:20:0x004b, B:21:0x0062, B:26:0x0073, B:29:0x0078, B:31:0x007c, B:32:0x0085, B:33:0x008d, B:35:0x0091, B:36:0x009e, B:37:0x00a2, B:61:0x0106, B:62:0x0107, B:63:0x010c, B:64:0x010d, B:65:0x010e, B:74:0x012f, B:14:0x0020, B:38:0x00a3, B:39:0x00ab, B:41:0x00b1, B:43:0x00bf, B:46:0x00c7, B:48:0x00cb, B:49:0x00d5, B:51:0x00d9, B:52:0x00e3, B:54:0x00e7, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:60:0x0101), top: B:82:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1 A[Catch: all -> 0x00c5, TryCatch #1 {all -> 0x00c5, blocks: (B:38:0x00a3, B:39:0x00ab, B:41:0x00b1, B:43:0x00bf, B:46:0x00c7, B:48:0x00cb, B:49:0x00d5, B:51:0x00d9, B:52:0x00e3, B:54:0x00e7, B:55:0x00f1, B:57:0x00f5, B:59:0x00fd, B:60:0x0101), top: B:80:0x00a3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x012e A[EDGE_INSN: B:87:0x012e->B:73:0x012e BREAK  A[LOOP:0: B:17:0x0039->B:86:0x0039], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[PHI: r5
  PHI (r5v2 long) = (r5v3 long), (r5v1 long), (r5v8 long), (r5v10 long) binds: [B:77:0x0140, B:75:0x013d, B:16:0x0025, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x013d -> B:17:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:80:0x00a3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC2620on
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.kf3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
