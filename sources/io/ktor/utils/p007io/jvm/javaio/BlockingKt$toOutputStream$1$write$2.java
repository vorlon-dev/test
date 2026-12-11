package io.ktor.utils.p007io.jvm.javaio;

import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.qa0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.utils.io.jvm.javaio.BlockingKt$toOutputStream$1$write$2", m6770f = "Blocking.kt", m6771l = {63}, m6772m = "invokeSuspend")
public final class BlockingKt$toOutputStream$1$write$2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: $b */
    final /* synthetic */ byte[] f7444$b;
    final /* synthetic */ int $len;
    final /* synthetic */ int $off;
    final /* synthetic */ ByteWriteChannel $this_toOutputStream;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockingKt$toOutputStream$1$write$2(ByteWriteChannel byteWriteChannel, byte[] bArr, int i, int i2, Continuation<? super BlockingKt$toOutputStream$1$write$2> continuation) {
        super(2, continuation);
        this.$this_toOutputStream = byteWriteChannel;
        this.f7444$b = bArr;
        this.$off = i;
        this.$len = i2;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BlockingKt$toOutputStream$1$write$2(this.$this_toOutputStream, this.f7444$b, this.$off, this.$len, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
        return ((BlockingKt$toOutputStream$1$write$2) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            ByteWriteChannel byteWriteChannel = this.$this_toOutputStream;
            byte[] bArr = this.f7444$b;
            int i2 = this.$off;
            int i3 = this.$len + i2;
            this.label = 1;
            if (ByteWriteChannelOperationsKt.writeFully(byteWriteChannel, bArr, i2, i3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }
}
