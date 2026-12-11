package io.ktor.utils.p007io;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2757rs;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.qa0;
import p000.vk3;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteReadChannelSource implements vk3 {
    private final ByteReadChannel origin;

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelSource$readAtMostTo$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelSource$readAtMostTo$1", m6770f = "ByteReadChannelSource.kt", m6771l = {29}, m6772m = "invokeSuspend")
    public static final class C20841 extends pa4 implements ba1 {
        int label;

        public C20841(Continuation<? super C20841> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ByteReadChannelSource.this.new C20841(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C20841) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    AbstractC2425a.m6890b(obj);
                    return obj;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            ByteReadChannel byteReadChannel = ByteReadChannelSource.this.origin;
            this.label = 1;
            Object objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, this, 1, null);
            return objAwaitContent$default == coroutine_suspended ? coroutine_suspended : objAwaitContent$default;
        }
    }

    public ByteReadChannelSource(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        this.origin = byteReadChannel;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        ByteReadChannelKt.cancel(this.origin);
    }

    @Override // p000.vk3
    public long readAtMostTo(C2757rs c2757rs, long j) {
        c2757rs.getClass();
        if (this.origin.getReadBuffer().mo4810e()) {
            ym4.m11670C(new C20841(null));
        }
        if (this.origin.getReadBuffer().mo4810e()) {
            return -1L;
        }
        return this.origin.getReadBuffer().readAtMostTo(c2757rs, j);
    }
}
