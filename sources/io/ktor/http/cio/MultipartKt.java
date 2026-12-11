package io.ktor.http.cio;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.http.ContentType;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.http.cio.internals.UnsupportedMediaTypeExceptionCIO;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.core.StringsKt;
import java.io.EOFException;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.C1496gu;
import p000.EnumC2805ss;
import p000.ba1;
import p000.gu0;
import p000.jr0;
import p000.kh0;
import p000.n32;
import p000.o74;
import p000.og3;
import p000.pa4;
import p000.pd6;
import p000.pg3;
import p000.pl3;
import p000.qa0;
import p000.sa0;
import p000.vx5;
import p000.vz1;
import p000.z80;
import p000.zl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MultipartKt {
    private static final C1496gu CrLf = new C1496gu(StringsKt.toByteArray$default(ServerSentEventKt.END_OF_LINE, null, 1, null), 0);
    private static final byte PrefixChar = 45;
    private static final C1496gu PrefixString;

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parseMultipart$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.MultipartKt$parseMultipart$1", m6770f = "Multipart.kt", m6771l = {209, 212, 215, 216, 221, 225, 232, 244, 245, 252, 252, 255, TsExtractor.TS_STREAM_TYPE_AIT}, m6772m = "invokeSuspend")
    public static final class C19741 extends pa4 implements ba1 {
        final /* synthetic */ C1496gu $boundaryPrefixed;
        final /* synthetic */ ByteReadChannel $input;
        final /* synthetic */ long $maxPartSize;
        final /* synthetic */ Long $totalLength;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19741(ByteReadChannel byteReadChannel, C1496gu c1496gu, long j, Long l, Continuation<? super C19741> continuation) {
            super(2, continuation);
            this.$input = byteReadChannel;
            this.$boundaryPrefixed = c1496gu;
            this.$maxPartSize = j;
            this.$totalLength = l;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19741 c19741 = new C19741(this.$input, this.$boundaryPrefixed, this.$maxPartSize, this.$totalLength, continuation);
            c19741.L$0 = obj;
            return c19741;
        }

        @Override // p000.ba1
        public final Object invoke(pg3 pg3Var, Continuation<? super Unit> continuation) {
            return ((C19741) create(pg3Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0096 A[PHI: r0 r2 r3 r4 r5 r8 r12
  0x0096: PHI (r0v17 long) = (r0v11 long), (r0v25 long) binds: [B:18:0x0094, B:57:0x01f4] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r2v18 io.ktor.utils.io.CountedByteReadChannel) = (r2v16 io.ktor.utils.io.CountedByteReadChannel), (r2v21 io.ktor.utils.io.CountedByteReadChannel) binds: [B:18:0x0094, B:57:0x01f4] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r3v36 d40) = (r3v29 d40), (r3v39 d40) binds: [B:18:0x0094, B:57:0x01f4] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r4v18 io.ktor.utils.io.ByteChannel) = (r4v11 io.ktor.utils.io.ByteChannel), (r4v27 io.ktor.utils.io.ByteChannel) binds: [B:18:0x0094, B:57:0x01f4] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r5v7 java.lang.Object) = (r5v5 java.lang.Object), (r5v8 java.lang.Object) binds: [B:18:0x0094, B:57:0x01f4] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r8v2 long) = (r8v0 long), (r8v5 long) binds: [B:18:0x0094, B:57:0x01f4] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r12v5 java.lang.Object) = (r12v4 java.lang.Object), (r12v8 java.lang.Object) binds: [B:18:0x0094, B:57:0x01f4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:24:0x00ca A[PHI: r0 r2 r3 r8
  0x00ca: PHI (r0v26 long) = (r0v9 long), (r0v27 long) binds: [B:23:0x00bd, B:50:0x01b1] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r2v22 io.ktor.utils.io.CountedByteReadChannel) = (r2v9 io.ktor.utils.io.CountedByteReadChannel), (r2v23 io.ktor.utils.io.CountedByteReadChannel) binds: [B:23:0x00bd, B:50:0x01b1] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r3v40 java.lang.Object) = (r3v24 java.lang.Object), (r3v43 java.lang.Object) binds: [B:23:0x00bd, B:50:0x01b1] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r8v6 long) = (r8v0 long), (r8v7 long) binds: [B:23:0x00bd, B:50:0x01b1] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:44:0x017d  */
        /* JADX WARN: Code duplicated, block: B:47:0x0198 A[PHI: r0 r2 r3 r4 r8
  0x0198: PHI (r0v27 long) = (r0v8 long), (r0v28 long) binds: [B:25:0x00cd, B:45:0x0194] A[DONT_GENERATE, DONT_INLINE]
  0x0198: PHI (r2v23 io.ktor.utils.io.CountedByteReadChannel) = (r2v7 io.ktor.utils.io.CountedByteReadChannel), (r2v24 io.ktor.utils.io.CountedByteReadChannel) binds: [B:25:0x00cd, B:45:0x0194] A[DONT_GENERATE, DONT_INLINE]
  0x0198: PHI (r3v43 java.lang.Object) = (r3v22 java.lang.Object), (r3v44 java.lang.Object) binds: [B:25:0x00cd, B:45:0x0194] A[DONT_GENERATE, DONT_INLINE]
  0x0198: PHI (r4v31 java.lang.Object) = (r4v6 java.lang.Object), (r4v38 java.lang.Object) binds: [B:25:0x00cd, B:45:0x0194] A[DONT_GENERATE, DONT_INLINE]
  0x0198: PHI (r8v7 long) = (r8v0 long), (r8v8 long) binds: [B:25:0x00cd, B:45:0x0194] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:49:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:55:0x01de  */
        /* JADX WARN: Code duplicated, block: B:62:0x0204 A[Catch: all -> 0x0233, TRY_LEAVE, TryCatch #1 {all -> 0x0233, blocks: (B:60:0x01fb, B:62:0x0204, B:73:0x0236, B:74:0x0240), top: B:116:0x01fb }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0224  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0224 -> B:122:0x0227). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 808
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.C19741.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parsePartBodyImpl$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.MultipartKt", m6770f = "Multipart.kt", m6771l = {133, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 137}, m6772m = "parsePartBodyImpl")
    public static final class C19751 extends z80 {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C19751(Continuation<? super C19751> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.parsePartBodyImpl(null, null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.MultipartKt", m6770f = "Multipart.kt", m6771l = {114}, m6772m = "parsePartHeadersImpl")
    public static final class C19761 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19761(Continuation<? super C19761> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.parsePartHeadersImpl(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$skipIfFoundReadCount$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.MultipartKt", m6770f = "Multipart.kt", m6771l = {144}, m6772m = "skipIfFoundReadCount")
    public static final class C19771 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19771(Continuation<? super C19771> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.skipIfFoundReadCount(null, null, this);
        }
    }

    static {
        byte[] bArr = {PrefixChar, PrefixChar};
        C1496gu.Companion.getClass();
        PrefixString = new C1496gu(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:28:0x0040  */
    private static final int findBoundary(CharSequence charSequence) {
        CharSequence charSequence2;
        int length = charSequence.length();
        int i = 0;
        char c = 0;
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (c == 0) {
                i = i;
                charSequence2 = charSequence;
                if (cCharAt == ';') {
                    i2 = 0;
                    c = 1;
                }
            } else if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c == 4) {
                            c = 3;
                        }
                    } else if (cCharAt == '\"') {
                        i2 = 0;
                        c = 1;
                    } else if (cCharAt == '\\') {
                        c = 4;
                    }
                } else if (cCharAt == '\"') {
                    c = 3;
                } else if (cCharAt == ',') {
                    c = 0;
                } else if (cCharAt == ';') {
                    i2 = 0;
                    c = 1;
                }
                charSequence2 = charSequence;
            } else if (cCharAt == '=') {
                c = 2;
                charSequence2 = charSequence;
            } else {
                if (cCharAt == ';') {
                    i2 = 0;
                } else if (cCharAt == ',') {
                    c = 0;
                } else if (cCharAt != ' ') {
                    if (i2 == 0) {
                        CharSequence charSequence3 = charSequence;
                        boolean zM7994o1 = o74.m7994o1(charSequence3, i, "boundary=", 0, "boundary=".length(), true);
                        i = i;
                        charSequence2 = charSequence3;
                        if (zM7994o1) {
                            return i;
                        }
                    } else {
                        i = i;
                        charSequence2 = charSequence;
                    }
                    i2++;
                }
                charSequence2 = charSequence;
            }
            CharSequence charSequence4 = charSequence2;
            i++;
            charSequence = charSequence4;
        }
        return -1;
    }

    public static final byte[] parseBoundaryInternal(CharSequence charSequence) throws IOException {
        charSequence.getClass();
        int iFindBoundary = findBoundary(charSequence);
        if (iFindBoundary == -1) {
            gu0.m4318i("Failed to parse multipart: Content-Type's boundary parameter is missing");
            return null;
        }
        byte[] bArr = new byte[74];
        zl3 zl3Var = new zl3();
        parseBoundaryInternal$put(zl3Var, bArr, (byte) 13);
        parseBoundaryInternal$put(zl3Var, bArr, (byte) 10);
        parseBoundaryInternal$put(zl3Var, bArr, PrefixChar);
        parseBoundaryInternal$put(zl3Var, bArr, PrefixChar);
        int length = charSequence.length();
        char c = 0;
        for (int i = iFindBoundary + 9; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            int i2 = 65535 & cCharAt;
            if (i2 > 127) {
                AbstractC2606oe.m8084g(16);
                String string = Integer.toString(i2, 16);
                string.getClass();
                throw new IOException("Failed to parse multipart: wrong boundary byte 0x" + string + " - should be 7bit character");
            }
            if (c != 0) {
                if (c == 1) {
                    if (cCharAt == ' ' || cCharAt == ',' || cCharAt == ';') {
                        break;
                    }
                    parseBoundaryInternal$put(zl3Var, bArr, (byte) i2);
                } else if (c == 2) {
                    if (cCharAt == '\"') {
                        break;
                    }
                    if (cCharAt != '\\') {
                        parseBoundaryInternal$put(zl3Var, bArr, (byte) i2);
                    } else {
                        c = 3;
                    }
                } else if (c == 3) {
                    parseBoundaryInternal$put(zl3Var, bArr, (byte) i2);
                    c = 2;
                }
            } else if (cCharAt == ' ') {
                continue;
            } else if (cCharAt == '\"') {
                c = 2;
            } else {
                if (cCharAt == ',' || cCharAt == ';') {
                    break;
                }
                parseBoundaryInternal$put(zl3Var, bArr, (byte) i2);
                c = 1;
            }
        }
        int i3 = zl3Var.f20617a;
        if (i3 != 4) {
            return AbstractC2606oe.m8098n(bArr, 0, i3);
        }
        gu0.m4318i("Empty multipart boundary is not allowed");
        return null;
    }

    private static final void parseBoundaryInternal$put(zl3 zl3Var, byte[] bArr, byte b) throws IOException {
        int i = zl3Var.f20617a;
        if (i >= bArr.length) {
            gu0.m4318i("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        } else {
            zl3Var.f20617a = i + 1;
            bArr[i] = b;
        }
    }

    public static final pl3 parseMultipart(qa0 qa0Var, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l, long j) throws UnsupportedMediaTypeExceptionCIO {
        qa0Var.getClass();
        byteReadChannel.getClass();
        charSequence.getClass();
        if (ContentType.MultiPart.INSTANCE.contains(charSequence)) {
            return parseMultipart(qa0Var, new C1496gu(parseBoundaryInternal(charSequence), 0), byteReadChannel, l, j);
        }
        throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: Content-Type should be multipart/* but it is " + ((Object) charSequence));
    }

    public static /* synthetic */ pl3 parseMultipart$default(qa0 qa0Var, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l, long j, int i, Object obj) {
        if ((i & 8) != 0) {
            j = Long.MAX_VALUE;
        }
        return parseMultipart(qa0Var, byteReadChannel, charSequence, l, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0100, code lost:
    
        if (r3.flush(r6) == r7) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object parsePartBodyImpl(p000.C1496gu r19, io.ktor.utils.p007io.ByteReadChannel r20, io.ktor.utils.p007io.ByteWriteChannel r21, io.ktor.http.cio.HttpHeadersMap r22, long r23, kotlin.coroutines.Continuation<? super java.lang.Long> r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.parsePartBodyImpl(gu, io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, io.ktor.http.cio.HttpHeadersMap, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object parsePartHeadersImpl(ByteReadChannel byteReadChannel, Continuation<? super HttpHeadersMap> continuation) throws Throwable {
        C19761 c19761;
        Throwable th;
        CharArrayBuilder charArrayBuilder;
        if (continuation instanceof C19761) {
            c19761 = (C19761) continuation;
            int i = c19761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19761.label = i - Integer.MIN_VALUE;
            } else {
                c19761 = new C19761(continuation);
            }
        } else {
            c19761 = new C19761(continuation);
        }
        C19761 c19762 = c19761;
        Object headers$default = c19762.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19762.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(headers$default);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(null, 1, null);
            try {
                c19762.L$0 = charArrayBuilder2;
                c19762.label = 1;
                headers$default = HttpParserKt.parseHeaders$default(byteReadChannel, charArrayBuilder2, null, c19762, 4, null);
                if (headers$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                charArrayBuilder = charArrayBuilder2;
            } catch (Throwable th2) {
                th = th2;
                charArrayBuilder = charArrayBuilder2;
                charArrayBuilder.release();
                throw th;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charArrayBuilder = (CharArrayBuilder) c19762.L$0;
            try {
                AbstractC2425a.m6890b(headers$default);
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder.release();
                throw th;
            }
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) headers$default;
        if (httpHeadersMap != null) {
            return httpHeadersMap;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object parsePreambleImpl(C1496gu c1496gu, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, Continuation<? super Long> continuation) {
        return ByteReadChannelOperationsKt.readUntil(byteReadChannel, c1496gu, byteWriteChannel, j, true, continuation);
    }

    public static /* synthetic */ Object parsePreambleImpl$default(C1496gu c1496gu, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            j = Long.MAX_VALUE;
        }
        return parsePreambleImpl(c1496gu, byteReadChannel, byteWriteChannel, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object skipIfFoundReadCount(ByteReadChannel byteReadChannel, C1496gu c1496gu, Continuation<? super Long> continuation) {
        C19771 c19771;
        if (continuation instanceof C19771) {
            c19771 = (C19771) continuation;
            int i = c19771.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19771.label = i - Integer.MIN_VALUE;
            } else {
                c19771 = new C19771(continuation);
            }
        } else {
            c19771 = new C19771(continuation);
        }
        Object objSkipIfFound = c19771.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19771.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objSkipIfFound);
            c19771.L$0 = c1496gu;
            c19771.label = 1;
            objSkipIfFound = ByteReadChannelOperationsKt.skipIfFound(byteReadChannel, c1496gu, c19771);
            if (objSkipIfFound == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c1496gu = (C1496gu) c19771.L$0;
            AbstractC2425a.m6890b(objSkipIfFound);
        }
        return new Long(((Boolean) objSkipIfFound).booleanValue() ? c1496gu.f6134a.length : 0L);
    }

    private static final Void throwLimitExceeded(long j, long j2) throws IOException {
        throw new IOException(n32.m7635k(n32.m7640p(j, "Multipart content length exceeds limit ", " > "), j2, "; limit is defined using 'formFieldLimit' argument"));
    }

    public static /* synthetic */ pl3 parseMultipart$default(qa0 qa0Var, ByteReadChannel byteReadChannel, HttpHeadersMap httpHeadersMap, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        return parseMultipart(qa0Var, byteReadChannel, httpHeadersMap, j);
    }

    public static final pl3 parseMultipart(qa0 qa0Var, ByteReadChannel byteReadChannel, HttpHeadersMap httpHeadersMap, long j) throws UnsupportedMediaTypeExceptionCIO {
        qa0Var.getClass();
        byteReadChannel.getClass();
        httpHeadersMap.getClass();
        CharSequence charSequence = httpHeadersMap.get(RtspHeaders.CONTENT_TYPE);
        if (charSequence != null) {
            CharSequence charSequence2 = httpHeadersMap.get(RtspHeaders.CONTENT_LENGTH);
            return parseMultipart(qa0Var, byteReadChannel, charSequence, charSequence2 != null ? Long.valueOf(CharsKt.parseDecLong(charSequence2)) : null, j);
        }
        throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: no Content-Type header");
    }

    private static final pl3 parseMultipart(qa0 qa0Var, C1496gu c1496gu, ByteReadChannel byteReadChannel, Long l, long j) {
        ba1 c19741 = new C19741(byteReadChannel, c1496gu, j, l, null);
        og3 og3Var = new og3(vx5.m10770i(qa0Var, jr0.f8629a), pd6.m8854a(0, EnumC2805ss.f15665a, 4), true, true);
        og3Var.m10544Q(sa0.f15290a, og3Var, c19741);
        return og3Var;
    }
}
