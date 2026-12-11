package io.ktor.utils.p007io;

import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.ba1;
import p000.c22;
import p000.f40;
import p000.g36;
import p000.h12;
import p000.kh0;
import p000.pa4;
import p000.qa0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.utils.io.ByteWriteChannelOperationsKt$writer$job$1", m6770f = "ByteWriteChannelOperations.kt", m6771l = {173, 183, 184, 183, 184, 183, 184}, m6772m = "invokeSuspend")
public final class ByteWriteChannelOperationsKt$writer$job$1 extends pa4 implements ba1 {
    final /* synthetic */ ba1 $block;
    final /* synthetic */ ByteChannel $channel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteWriteChannelOperationsKt$writer$job$1(ba1 ba1Var, ByteChannel byteChannel, Continuation<? super ByteWriteChannelOperationsKt$writer$job$1> continuation) {
        super(2, continuation);
        this.$block = ba1Var;
        this.$channel = byteChannel;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ByteWriteChannelOperationsKt$writer$job$1 byteWriteChannelOperationsKt$writer$job$1 = new ByteWriteChannelOperationsKt$writer$job$1(this.$block, this.$channel, continuation);
        byteWriteChannelOperationsKt$writer$job$1.L$0 = obj;
        return byteWriteChannelOperationsKt$writer$job$1;
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
        return ((ByteWriteChannelOperationsKt$writer$job$1) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009e A[Catch: all -> 0x00b0, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:28:0x0090, B:30:0x009e), top: B:75:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:68:0x0143  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r9v20 */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        Result.Failure failure;
        ByteChannel byteChannel;
        ByteChannel byteChannel2;
        Throwable th;
        Throwable th2;
        qa0 qa0Var;
        h12 h12Var;
        ByteChannel byteChannel3;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        try {
            try {
                try {
                    switch (r1) {
                        case 0:
                            AbstractC2425a.m6890b(obj);
                            qa0Var = (qa0) this.L$0;
                            h12 h12Var2 = new h12(g36.m4022h(qa0Var.getCoroutineContext()));
                            ba1 ba1Var = this.$block;
                            WriterScope writerScope = new WriterScope(this.$channel, qa0Var.getCoroutineContext().plus(h12Var2));
                            this.L$0 = qa0Var;
                            this.L$1 = h12Var2;
                            this.label = 1;
                            r1 = h12Var2;
                            if (ba1Var.invoke(writerScope, this) != coroutine_suspended) {
                                h12Var = (h12) r1;
                                h12Var.m4397O();
                                try {
                                    if (g36.m4022h(qa0Var.getCoroutineContext()).isCancelled()) {
                                        this.$channel.cancel(g36.m4022h(qa0Var.getCoroutineContext()).getCancellationException());
                                    }
                                    this.L$0 = qa0Var;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if (h12Var.join(this) != coroutine_suspended) {
                                        byteChannel3 = this.$channel;
                                        this.L$0 = null;
                                        this.label = 3;
                                        if (byteChannel3.flushAndClose(this) == coroutine_suspended) {
                                        }
                                        Result.m12273constructorimpl(Unit.INSTANCE);
                                        return Unit.INSTANCE;
                                    }
                                    break;
                                } catch (Throwable th3) {
                                    r1 = h12Var;
                                    th = th3;
                                    try {
                                        ((c22) r1).cancel(AbstractC3062yw.m11772a("Exception thrown while writing to channel", th));
                                        this.$channel.cancel(th);
                                        this.L$0 = qa0Var;
                                        this.L$1 = null;
                                        this.label = 4;
                                        if (((c22) r1).join(this) != coroutine_suspended) {
                                            byteChannel = this.$channel;
                                            this.L$0 = null;
                                            this.label = 5;
                                            if (byteChannel.flushAndClose(this) == coroutine_suspended) {
                                            }
                                            Result.m12273constructorimpl(Unit.INSTANCE);
                                            return Unit.INSTANCE;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        this.L$0 = qa0Var;
                                        this.L$1 = th;
                                        this.label = 6;
                                        if (((c22) r1).join(this) != coroutine_suspended) {
                                            byteChannel2 = this.$channel;
                                            try {
                                                this.L$0 = th;
                                                this.L$1 = null;
                                                this.label = 7;
                                                if (byteChannel2.flushAndClose(this) != coroutine_suspended) {
                                                    th2 = th;
                                                    Result.m12273constructorimpl(Unit.INSTANCE);
                                                    throw th2;
                                                }
                                            } catch (Throwable th5) {
                                                Throwable th6 = th;
                                                th = th5;
                                                th2 = th6;
                                                Result.m12273constructorimpl(new Result.Failure(th));
                                                throw th2;
                                            }
                                        }
                                    }
                                }
                            }
                            return coroutine_suspended;
                        case 1:
                            f40 f40Var = (f40) this.L$1;
                            qa0Var = (qa0) this.L$0;
                            AbstractC2425a.m6890b(obj);
                            r1 = f40Var;
                            h12Var = (h12) r1;
                            h12Var.m4397O();
                            if (g36.m4022h(qa0Var.getCoroutineContext()).isCancelled()) {
                                this.$channel.cancel(g36.m4022h(qa0Var.getCoroutineContext()).getCancellationException());
                                break;
                            }
                            this.L$0 = qa0Var;
                            this.L$1 = null;
                            this.label = 2;
                            if (h12Var.join(this) != coroutine_suspended) {
                                byteChannel3 = this.$channel;
                                this.L$0 = null;
                                this.label = 3;
                                if (byteChannel3.flushAndClose(this) == coroutine_suspended) {
                                }
                                Result.m12273constructorimpl(Unit.INSTANCE);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        case 2:
                            AbstractC2425a.m6890b(obj);
                            byteChannel3 = this.$channel;
                            this.L$0 = null;
                            this.label = 3;
                            if (byteChannel3.flushAndClose(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Result.m12273constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        case 3:
                            AbstractC2425a.m6890b(obj);
                            Result.m12273constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        case 4:
                            AbstractC2425a.m6890b(obj);
                            byteChannel = this.$channel;
                            this.L$0 = null;
                            this.label = 5;
                            if (byteChannel.flushAndClose(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Result.m12273constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        case 5:
                            AbstractC2425a.m6890b(obj);
                            Result.m12273constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        case 6:
                            Throwable th7 = (Throwable) this.L$1;
                            AbstractC2425a.m6890b(obj);
                            th = th7;
                            byteChannel2 = this.$channel;
                            this.L$0 = th;
                            this.L$1 = null;
                            this.label = 7;
                            if (byteChannel2.flushAndClose(this) != coroutine_suspended) {
                                th2 = th;
                                Result.m12273constructorimpl(Unit.INSTANCE);
                                throw th2;
                            }
                            return coroutine_suspended;
                        case 7:
                            th2 = (Throwable) this.L$0;
                            try {
                                AbstractC2425a.m6890b(obj);
                                Result.m12273constructorimpl(Unit.INSTANCE);
                                throw th2;
                            } catch (Throwable th8) {
                                th = th8;
                                Result.m12273constructorimpl(new Result.Failure(th));
                                throw th2;
                            }
                        default:
                            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (Throwable th10) {
                failure = new Result.Failure(th10);
                Result.m12273constructorimpl(failure);
            }
        } catch (Throwable th11) {
            failure = new Result.Failure(th11);
            Result.m12273constructorimpl(failure);
        }
    }
}
