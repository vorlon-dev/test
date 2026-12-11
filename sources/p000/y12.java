package p000;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y12 extends mp3 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19318a;

    /* JADX INFO: renamed from: b */
    public Object f19319b;

    /* JADX INFO: renamed from: c */
    public int f19320c;

    /* JADX INFO: renamed from: d */
    public int f19321d;

    /* JADX INFO: renamed from: e */
    public int f19322e;

    /* JADX INFO: renamed from: f */
    public Object f19323f;

    /* JADX INFO: renamed from: v */
    public Object f19324v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Object f19325w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y12(Object obj, Continuation continuation, int i) {
        super(2, continuation);
        this.f19318a = i;
        this.f19325w = obj;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f19318a;
        Object obj2 = this.f19325w;
        switch (i) {
            case 0:
                y12 y12Var = new y12((c22) obj2, continuation, 0);
                y12Var.f19319b = obj;
                return y12Var;
            default:
                y12 y12Var2 = new y12((Iterator) obj2, continuation, 1);
                y12Var2.f19324v = obj;
                return y12Var2;
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        sw3 sw3Var = (sw3) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f19318a) {
            case 0:
                break;
        }
        return ((y12) create(sw3Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:94:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ef  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00e7 -> B:46:0x00eb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0147 -> B:66:0x0164). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x015b -> B:65:0x015e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01ed -> B:99:0x0208). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x0204 -> B:99:0x0208). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC2620on
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.y12.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
