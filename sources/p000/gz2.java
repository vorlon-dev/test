package p000;

import androidx.media3.extractor.p003ts.PsExtractor;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f6256a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yy2 f6257b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yl3 f6258c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz2(String str, yy2 yy2Var, yl3 yl3Var, Continuation<? super gz2> continuation) {
        super(2, continuation);
        this.f6256a = str;
        this.f6257b = yy2Var;
        this.f6258c = yl3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new gz2(this.f6256a, this.f6257b, this.f6258c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((gz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        String str = this.f6256a;
        str.getClass();
        AbstractC2606oe.m8066U(((ch0) this.f6257b.f20151c).m1955a(), "notification", new String[]{"notification_id"}, "notification_id = ?", new String[]{str}, null, null, new fz2(str, this.f6258c), PsExtractor.VIDEO_STREAM_MASK);
        return Unit.INSTANCE;
    }
}
