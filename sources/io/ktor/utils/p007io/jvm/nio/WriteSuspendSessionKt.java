package io.ktor.utils.p007io.jvm.nio;

import io.ktor.utils.p007io.ByteWriteChannel;
import java.nio.ByteBuffer;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2757rs;
import p000.a34;
import p000.kh0;
import p000.lh0;
import p000.n32;
import p000.n91;
import p000.vz1;
import p000.xv3;
import p000.yl3;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WriteSuspendSessionKt {

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeSuspendSession$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt", m6770f = "WriteSuspendSession.kt", m6771l = {43, 45, 45}, m6772m = "writeSuspendSession")
    public static final class C21031 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C21031(Continuation<? super C21031> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WriteSuspendSessionKt.writeSuspendSession(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeWhile$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt", m6770f = "WriteSuspendSession.kt", m6771l = {59}, m6772m = "writeWhile")
    public static final class C21041 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21041(Continuation<? super C21041> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WriteSuspendSessionKt.writeWhile(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        if (r8 == r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [ba1] */
    /* JADX WARN: Type inference failed for: r9v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object writeSuspendSession(io.ktor.utils.p007io.ByteWriteChannel r8, p000.ba1 r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof io.ktor.utils.p007io.jvm.nio.WriteSuspendSessionKt.C21031
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeSuspendSession$1 r0 = (io.ktor.utils.p007io.jvm.nio.WriteSuspendSessionKt.C21031) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeSuspendSession$1 r0 = new io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeSuspendSession$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L4b
            if (r2 == r6) goto L3e
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L32
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r3
        L32:
            java.lang.Object r8 = r0.L$0
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            kotlin.AbstractC2425a.m6890b(r10)
            goto L77
        L3a:
            kotlin.AbstractC2425a.m6890b(r10)
            goto L69
        L3e:
            java.lang.Object r8 = r0.L$0
            io.ktor.utils.io.ByteWriteChannel r8 = (io.ktor.utils.p007io.ByteWriteChannel) r8
            kotlin.AbstractC2425a.m6890b(r10)     // Catch: java.lang.Throwable -> L46
            goto L5e
        L46:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto L6c
        L4b:
            kotlin.AbstractC2425a.m6890b(r10)
            io.ktor.utils.io.jvm.nio.WriteSuspendSession r10 = new io.ktor.utils.io.jvm.nio.WriteSuspendSession     // Catch: java.lang.Throwable -> L46
            r10.<init>(r8)     // Catch: java.lang.Throwable -> L46
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L46
            r0.label = r6     // Catch: java.lang.Throwable -> L46
            java.lang.Object r9 = r9.invoke(r10, r0)     // Catch: java.lang.Throwable -> L46
            if (r9 != r1) goto L5e
            goto L76
        L5e:
            r0.L$0 = r3
            r0.label = r5
            java.lang.Object r8 = r8.flush(r0)
            if (r8 != r1) goto L69
            goto L76
        L69:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L6c:
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r9.flush(r0)
            if (r9 != r1) goto L77
        L76:
            return r1
        L77:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.jvm.nio.WriteSuspendSessionKt.writeSuspendSession(io.ktor.utils.io.ByteWriteChannel, ba1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object writeWhile(ByteWriteChannel byteWriteChannel, n91 n91Var, Continuation<? super Unit> continuation) {
        C21041 c21041;
        ByteWriteChannel byteWriteChannel2;
        yl3 yl3Var;
        n91 n91Var2;
        if (continuation instanceof C21041) {
            c21041 = (C21041) continuation;
            int i = c21041.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c21041.label = i - Integer.MIN_VALUE;
            } else {
                c21041 = new C21041(continuation);
            }
        } else {
            c21041 = new C21041(continuation);
        }
        Object obj = c21041.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c21041.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            byteWriteChannel2 = byteWriteChannel;
            yl3Var = new yl3();
            n91Var2 = n91Var;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl3Var = (yl3) c21041.L$2;
            n91 n91Var3 = (n91) c21041.L$1;
            ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) c21041.L$0;
            AbstractC2425a.m6890b(obj);
            n91Var2 = n91Var3;
            byteWriteChannel2 = byteWriteChannel3;
        }
        while (!yl3Var.f19827a) {
            C2757rs c2757rsMo7528a = byteWriteChannel2.getWriteBuffer().mo7528a();
            xv3 xv3VarM9637L = c2757rsMo7528a.m9637L(1);
            byte[] bArr = xv3VarM9637L.f19216a;
            int i3 = xv3VarM9637L.f19218c;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i3, bArr.length - i3);
            byteBufferWrap.getClass();
            yl3Var.f19827a = !((Boolean) n91Var2.invoke(byteBufferWrap)).booleanValue();
            int iPosition = byteBufferWrap.position() - i3;
            if (iPosition == 1) {
                xv3VarM9637L.f19218c += iPosition;
                c2757rsMo7528a.f14975c += (long) iPosition;
            } else {
                if (iPosition < 0 || iPosition > xv3VarM9637L.m11418a()) {
                    a34.m134g(xv3VarM9637L.m11418a(), n32.m7639o(iPosition, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return null;
                }
                if (iPosition != 0) {
                    xv3VarM9637L.f19218c += iPosition;
                    c2757rsMo7528a.f14975c += (long) iPosition;
                } else if (lh0.m7206E(xv3VarM9637L)) {
                    c2757rsMo7528a.m9641p();
                }
            }
            c21041.L$0 = byteWriteChannel2;
            c21041.L$1 = n91Var2;
            c21041.L$2 = yl3Var;
            c21041.label = 1;
            if (byteWriteChannel2.flush(c21041) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    private static final Object writeWhile$$forInline(ByteWriteChannel byteWriteChannel, n91 n91Var, Continuation<? super Unit> continuation) {
        boolean z = false;
        while (!z) {
            C2757rs c2757rsMo7528a = byteWriteChannel.getWriteBuffer().mo7528a();
            xv3 xv3VarM9637L = c2757rsMo7528a.m9637L(1);
            byte[] bArr = xv3VarM9637L.f19216a;
            int i = xv3VarM9637L.f19218c;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, bArr.length - i);
            byteBufferWrap.getClass();
            boolean z2 = !((Boolean) n91Var.invoke(byteBufferWrap)).booleanValue();
            int iPosition = byteBufferWrap.position() - i;
            if (iPosition == 1) {
                xv3VarM9637L.f19218c += iPosition;
                c2757rsMo7528a.f14975c += (long) iPosition;
            } else {
                if (iPosition < 0 || iPosition > xv3VarM9637L.m11418a()) {
                    a34.m134g(xv3VarM9637L.m11418a(), n32.m7639o(iPosition, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return null;
                }
                if (iPosition != 0) {
                    xv3VarM9637L.f19218c += iPosition;
                    c2757rsMo7528a.f14975c += (long) iPosition;
                } else if (lh0.m7206E(xv3VarM9637L)) {
                    c2757rsMo7528a.m9641p();
                }
            }
            byteWriteChannel.flush(continuation);
            z = z2;
        }
        return Unit.INSTANCE;
    }
}
