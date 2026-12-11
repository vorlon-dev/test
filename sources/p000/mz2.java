package p000;

import androidx.media3.extractor.p003ts.PsExtractor;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yy2 f10893a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f10894b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bm3 f10895c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz2(yy2 yy2Var, String str, bm3 bm3Var, Continuation<? super mz2> continuation) {
        super(2, continuation);
        this.f10893a = yy2Var;
        this.f10894b = str;
        this.f10895c = bm3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new mz2(this.f10893a, this.f10894b, this.f10895c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((mz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        AbstractC2606oe.m8066U(((ch0) this.f10893a.f20151c).m1955a(), "notification", new String[]{"android_notification_id"}, "collapse_id = ? AND dismissed = 0 AND opened = 0 ", new String[]{this.f10894b}, null, null, new lz2(this.f10895c), PsExtractor.VIDEO_STREAM_MASK);
        return Unit.INSTANCE;
    }
}
