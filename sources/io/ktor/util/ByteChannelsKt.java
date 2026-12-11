package io.ktor.util;

import androidx.media3.container.MdtaMetadataEntry;
import io.ktor.utils.p007io.ByteChannel;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2845ts;
import p000.ba1;
import p000.c93;
import p000.in0;
import p000.kh0;
import p000.nd1;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteChannelsKt {
    private static final long CHUNK_BUFFER_SIZE = 4096;

    /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$copyToBoth$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.ByteChannelsKt$copyToBoth$1", m6770f = "ByteChannels.kt", m6771l = {64, 66, MdtaMetadataEntry.TYPE_INDICATOR_INT32, 81, 82, 81, 82, 81, 82}, m6772m = "invokeSuspend")
    public static final class C20171 extends pa4 implements ba1 {
        final /* synthetic */ ByteWriteChannel $first;
        final /* synthetic */ ByteWriteChannel $second;
        final /* synthetic */ ByteReadChannel $this_copyToBoth;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20171(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2, Continuation<? super C20171> continuation) {
            super(2, continuation);
            this.$this_copyToBoth = byteReadChannel;
            this.$first = byteWriteChannel;
            this.$second = byteWriteChannel2;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C20171(this.$this_copyToBoth, this.$first, this.$second, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C20171) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x007c A[Catch: all -> 0x006e, TryCatch #5 {all -> 0x006e, blocks: (B:47:0x00f5, B:26:0x0074, B:28:0x007c, B:30:0x0084, B:32:0x008c, B:35:0x00a5, B:52:0x00fd, B:53:0x0100, B:54:0x0101, B:62:0x012b, B:21:0x006a, B:46:0x00f3, B:36:0x00ae, B:45:0x00ea, B:50:0x00fb), top: B:91:0x006a, inners: #2, #4 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:54:0x0101 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #5 {all -> 0x006e, blocks: (B:47:0x00f5, B:26:0x0074, B:28:0x007c, B:30:0x0084, B:32:0x008c, B:35:0x00a5, B:52:0x00fd, B:53:0x0100, B:54:0x0101, B:62:0x012b, B:21:0x006a, B:46:0x00f3, B:36:0x00ae, B:45:0x00ea, B:50:0x00fb), top: B:91:0x006a, inners: #2, #4 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x0109  */
        /* JADX WARN: Code duplicated, block: B:59:0x011f  */
        /* JADX WARN: Code duplicated, block: B:62:0x012b A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x006e, blocks: (B:47:0x00f5, B:26:0x0074, B:28:0x007c, B:30:0x0084, B:32:0x008c, B:35:0x00a5, B:52:0x00fd, B:53:0x0100, B:54:0x0101, B:62:0x012b, B:21:0x006a, B:46:0x00f3, B:36:0x00ae, B:45:0x00ea, B:50:0x00fb), top: B:91:0x006a, inners: #2, #4 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x0182  */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0128, code lost:
        
            if (r9.flushAndClose(r8) == r0) goto L78;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0155, code lost:
        
            if (r9.flushAndClose(r8) == r0) goto L78;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00e8 -> B:85:0x00f3). Please report as a decompilation issue!!! */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 412
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.ByteChannelsKt.C20171.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.ByteChannelsKt$split$1", m6770f = "ByteChannels.kt", m6771l = {27, 32}, m6772m = "invokeSuspend")
    public static final class C20181 extends pa4 implements ba1 {
        final /* synthetic */ ByteChannel $first;
        final /* synthetic */ ByteChannel $second;
        final /* synthetic */ ByteReadChannel $this_split;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        @kh0(m6769c = "io.ktor.util.ByteChannelsKt$split$1$1", m6770f = "ByteChannels.kt", m6771l = {30}, m6772m = "invokeSuspend")
        public static final class AnonymousClass1 extends pa4 implements ba1 {
            final /* synthetic */ byte[] $buffer;
            final /* synthetic */ ByteChannel $first;
            final /* synthetic */ int $read;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ByteChannel byteChannel, byte[] bArr, int i, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$first = byteChannel;
                this.$buffer = bArr;
                this.$read = i;
            }

            @Override // p000.AbstractC2620on
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$first, this.$buffer, this.$read, continuation);
            }

            @Override // p000.ba1
            public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // p000.AbstractC2620on
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    AbstractC2425a.m6890b(obj);
                    ByteChannel byteChannel = this.$first;
                    byte[] bArr = this.$buffer;
                    int i2 = this.$read;
                    this.label = 1;
                    if (ByteWriteChannelOperationsKt.writeFully(byteChannel, bArr, 0, i2, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        @kh0(m6769c = "io.ktor.util.ByteChannelsKt$split$1$2", m6770f = "ByteChannels.kt", m6771l = {31}, m6772m = "invokeSuspend")
        public static final class AnonymousClass2 extends pa4 implements ba1 {
            final /* synthetic */ byte[] $buffer;
            final /* synthetic */ int $read;
            final /* synthetic */ ByteChannel $second;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ByteChannel byteChannel, byte[] bArr, int i, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$second = byteChannel;
                this.$buffer = bArr;
                this.$read = i;
            }

            @Override // p000.AbstractC2620on
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$second, this.$buffer, this.$read, continuation);
            }

            @Override // p000.ba1
            public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // p000.AbstractC2620on
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    AbstractC2425a.m6890b(obj);
                    ByteChannel byteChannel = this.$second;
                    byte[] bArr = this.$buffer;
                    int i2 = this.$read;
                    this.label = 1;
                    if (ByteWriteChannelOperationsKt.writeFully(byteChannel, bArr, 0, i2, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20181(ByteReadChannel byteReadChannel, ByteChannel byteChannel, ByteChannel byteChannel2, Continuation<? super C20181> continuation) {
            super(2, continuation);
            this.$this_split = byteReadChannel;
            this.$first = byteChannel;
            this.$second = byteChannel2;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20181 c20181 = new C20181(this.$this_split, this.$first, this.$second, continuation);
            c20181.L$0 = obj;
            return c20181;
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C20181) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0053 A[Catch: all -> 0x00c5, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00c5, blocks: (B:17:0x0049, B:20:0x0053), top: B:64:0x0049 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0064  */
        /* JADX WARN: Code duplicated, block: B:25:0x0065  */
        /* JADX WARN: Code duplicated, block: B:28:0x006f A[Catch: all -> 0x00bd, TRY_LEAVE, TryCatch #4 {all -> 0x00bd, blocks: (B:22:0x005e, B:26:0x0067, B:28:0x006f, B:30:0x008d, B:50:0x00c9, B:54:0x00e1), top: B:70:0x005e }] */
        /* JADX WARN: Code duplicated, block: B:33:0x009d A[Catch: all -> 0x00b8, TryCatch #2 {all -> 0x00b8, blocks: (B:31:0x0097, B:33:0x009d, B:34:0x00a0), top: B:66:0x0097 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00a0 A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #2 {all -> 0x00b8, blocks: (B:31:0x0097, B:33:0x009d, B:34:0x00a0), top: B:66:0x0097 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b4 -> B:64:0x0049). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 272
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.ByteChannelsKt.C20181.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final void copyToBoth(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2) {
        byteReadChannel.getClass();
        byteWriteChannel.getClass();
        byteWriteChannel2.getClass();
        ym4.m11704s(nd1.f11104a, in0.f7320a, new C20171(byteReadChannel, byteWriteChannel, byteWriteChannel2, null), 2).invokeOnCompletion(new C2845ts(2, byteWriteChannel, byteWriteChannel2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copyToBoth$lambda$1(ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2, Throwable th) {
        if (th == null) {
            return Unit.INSTANCE;
        }
        ByteWriteChannelOperationsKt.close(byteWriteChannel, th);
        ByteWriteChannelOperationsKt.close(byteWriteChannel2, th);
        return Unit.INSTANCE;
    }

    public static final c93 split(ByteReadChannel byteReadChannel, qa0 qa0Var) {
        byteReadChannel.getClass();
        qa0Var.getClass();
        ByteChannel byteChannel = new ByteChannel(true);
        ByteChannel byteChannel2 = new ByteChannel(true);
        ym4.m11704s(qa0Var, null, new C20181(byteReadChannel, byteChannel, byteChannel2, null), 3).invokeOnCompletion(new C2845ts(3, byteChannel, byteChannel2));
        return new c93(byteChannel, byteChannel2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit split$lambda$0(ByteChannel byteChannel, ByteChannel byteChannel2, Throwable th) {
        if (th == null) {
            return Unit.INSTANCE;
        }
        byteChannel.cancel(th);
        byteChannel2.cancel(th);
        return Unit.INSTANCE;
    }
}
