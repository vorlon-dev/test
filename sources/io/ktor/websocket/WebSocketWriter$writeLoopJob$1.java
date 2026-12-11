package io.ktor.websocket;

import com.google.protobuf.DescriptorProtos;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.nio.ByteBuffer;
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
@kh0(m6769c = "io.ktor.websocket.WebSocketWriter$writeLoopJob$1", m6770f = "WebSocketWriter.kt", m6771l = {DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER}, m6772m = "invokeSuspend")
public final class WebSocketWriter$writeLoopJob$1 extends pa4 implements ba1 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WebSocketWriter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketWriter$writeLoopJob$1(WebSocketWriter webSocketWriter, Continuation<? super WebSocketWriter$writeLoopJob$1> continuation) {
        super(2, continuation);
        this.this$0 = webSocketWriter;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebSocketWriter$writeLoopJob$1(this.this$0, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
        return ((WebSocketWriter$writeLoopJob$1) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        ObjectPool objectPool;
        Object obj2;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            ObjectPool<ByteBuffer> pool = this.this$0.getPool();
            WebSocketWriter webSocketWriter = this.this$0;
            ByteBuffer byteBufferBorrow = pool.borrow();
            try {
                this.L$0 = pool;
                this.L$1 = byteBufferBorrow;
                this.label = 1;
                if (webSocketWriter.writeLoop(byteBufferBorrow, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectPool = pool;
                obj2 = byteBufferBorrow;
            } catch (Throwable th2) {
                th = th2;
                objectPool = pool;
                obj2 = byteBufferBorrow;
                objectPool.recycle(obj2);
                throw th;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.L$1;
            objectPool = (ObjectPool) this.L$0;
            try {
                AbstractC2425a.m6890b(obj);
            } catch (Throwable th3) {
                th = th3;
                objectPool.recycle(obj2);
                throw th;
            }
        }
        Unit unit = Unit.INSTANCE;
        objectPool.recycle(obj2);
        return Unit.INSTANCE;
    }
}
