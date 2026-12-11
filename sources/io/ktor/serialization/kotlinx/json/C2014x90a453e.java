package io.ktor.serialization.kotlinx.json;

import io.ktor.utils.p007io.ByteWriteChannel;
import java.nio.charset.Charset;
import kotlin.coroutines.Continuation;
import p000.kh0;
import p000.r42;
import p000.y21;
import p000.z80;

/* JADX INFO: renamed from: io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2014x90a453e implements y21 {
    final /* synthetic */ ByteWriteChannel $channel$inlined;
    final /* synthetic */ Charset $charset$inlined;
    final /* synthetic */ JsonArraySymbols $jsonArraySymbols$inlined;
    final /* synthetic */ r42 $serializer$inlined;
    private int index;
    final /* synthetic */ KotlinxSerializationJsonExtensions this$0;

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1$1, reason: invalid class name */
    @kh0(m6769c = "io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1", m6770f = "KotlinxSerializationJsonExtensions.kt", m6771l = {120, 123, 124}, m6772m = "emit")
    public static final class AnonymousClass1 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return C2014x90a453e.this.emit(null, this);
        }
    }

    public C2014x90a453e(ByteWriteChannel byteWriteChannel, JsonArraySymbols jsonArraySymbols, KotlinxSerializationJsonExtensions kotlinxSerializationJsonExtensions, r42 r42Var, Charset charset) {
        this.$channel$inlined = byteWriteChannel;
        this.$jsonArraySymbols$inlined = jsonArraySymbols;
        this.this$0 = kotlinxSerializationJsonExtensions;
        this.$serializer$inlined = r42Var;
        this.$charset$inlined = charset;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0094, code lost:
    
        if (r11.flush(r5) == r0) goto L30;
     */
    @Override // p000.y21
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object emit(T r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof io.ktor.serialization.kotlinx.json.C2014x90a453e.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r13
            io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1$1 r0 = (io.ktor.serialization.kotlinx.json.C2014x90a453e.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1$1 r0 = new io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions$serialize$$inlined$collectIndexed$1$1
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r5.result
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r8 = 0
            r9 = 3
            r10 = 2
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 == r2) goto L3c
            if (r1 == r10) goto L38
            if (r1 != r9) goto L32
            kotlin.AbstractC2425a.m6890b(r13)
            goto L97
        L32:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r11)
            return r8
        L38:
            kotlin.AbstractC2425a.m6890b(r13)
            goto L8c
        L3c:
            java.lang.Object r12 = r5.L$0
            kotlin.AbstractC2425a.m6890b(r13)
            goto L67
        L42:
            kotlin.AbstractC2425a.m6890b(r13)
            int r13 = r11.index
            int r1 = r13 + 1
            r11.index = r1
            if (r13 < 0) goto L9a
            if (r13 <= 0) goto L67
            io.ktor.utils.io.ByteWriteChannel r1 = r11.$channel$inlined
            io.ktor.serialization.kotlinx.json.JsonArraySymbols r13 = r11.$jsonArraySymbols$inlined
            byte[] r13 = r13.getObjectSeparator()
            r5.L$0 = r12
            r5.label = r2
            r3 = 0
            r4 = 0
            r6 = 6
            r7 = 0
            r2 = r13
            java.lang.Object r13 = io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeFully$default(r1, r2, r3, r4, r5, r6, r7)
            if (r13 != r0) goto L67
            goto L96
        L67:
            io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions r13 = r11.this$0
            f22 r13 = io.ktor.serialization.kotlinx.json.KotlinxSerializationJsonExtensions.access$getFormat$p(r13)
            r42 r1 = r11.$serializer$inlined
            r42 r1 = (p000.r42) r1
            java.lang.String r12 = r13.m3517b(r1, r12)
            io.ktor.utils.io.ByteWriteChannel r1 = r11.$channel$inlined
            java.nio.charset.Charset r13 = r11.$charset$inlined
            byte[] r2 = io.ktor.utils.p007io.core.StringsKt.toByteArray(r12, r13)
            r5.L$0 = r8
            r5.label = r10
            r3 = 0
            r4 = 0
            r6 = 6
            r7 = 0
            java.lang.Object r12 = io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeFully$default(r1, r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L8c
            goto L96
        L8c:
            io.ktor.utils.io.ByteWriteChannel r11 = r11.$channel$inlined
            r5.label = r9
            java.lang.Object r11 = r11.flush(r5)
            if (r11 != r0) goto L97
        L96:
            return r0
        L97:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L9a:
            java.lang.ArithmeticException r11 = new java.lang.ArithmeticException
            java.lang.String r12 = "Index overflow has happened"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.kotlinx.json.C2014x90a453e.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
