package io.ktor.http.cio;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MultipartJvmAndPosixKt {

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartJvmAndPosixKt$discardBlocking$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.MultipartJvmAndPosixKt$discardBlocking$1", m6770f = "MultipartJvmAndPosix.kt", m6771l = {12}, m6772m = "invokeSuspend")
    public static final class C19731 extends pa4 implements ba1 {
        final /* synthetic */ ByteReadChannel $this_discardBlocking;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19731(ByteReadChannel byteReadChannel, Continuation<? super C19731> continuation) {
            super(2, continuation);
            this.$this_discardBlocking = byteReadChannel;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19731(this.$this_discardBlocking, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Long> continuation) {
            return ((C19731) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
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
            ByteReadChannel byteReadChannel = this.$this_discardBlocking;
            this.label = 1;
            Object objDiscard$default = ByteReadChannelOperationsKt.discard$default(byteReadChannel, 0L, this, 1, null);
            return objDiscard$default == coroutine_suspended ? coroutine_suspended : objDiscard$default;
        }
    }

    public static final void discardBlocking(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        ym4.m11670C(new C19731(byteReadChannel, null));
    }
}
