package p000;

import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yy2 f8809a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bm3 f8810b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String[] f8811c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ bm3 f8812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz2(yy2 yy2Var, bm3 bm3Var, String[] strArr, bm3 bm3Var2, Continuation<? super jz2> continuation) {
        super(2, continuation);
        this.f8809a = yy2Var;
        this.f8810b = bm3Var;
        this.f8811c = strArr;
        this.f8812d = bm3Var2;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new jz2(this.f8809a, this.f8810b, this.f8811c, this.f8812d, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((jz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        AbstractC2606oe.m8066U(((ch0) this.f8809a.f20151c).m1955a(), "notification", new String[]{"android_notification_id"}, (String) this.f8810b.f1638a, this.f8811c, "created_time DESC", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, new iz2(this.f8812d), 48);
        return Unit.INSTANCE;
    }
}
