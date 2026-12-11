package io.ktor.http.cio;

import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.http.cio.internals.TokenizerKt;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.LineEndingMode;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2996xd;
import p000.a73;
import p000.h10;
import p000.i10;
import p000.i15;
import p000.j40;
import p000.kh0;
import p000.nz1;
import p000.o74;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpParserKt {
    private static final int HTTP_LINE_LIMIT = 8192;
    private static final int HTTP_STATUS_CODE_MAX_RANGE = 999;
    private static final int HTTP_STATUS_CODE_MIN_RANGE = 100;
    private static final Set<Character> hostForbiddenSymbols = i15.m4789u('/', '?', '#', '@');
    private static final int httpLineEndings;
    private static final AsciiCharTree<String> versions;

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseHeaders$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.HttpParserKt", m6770f = "HttpParser.kt", m6771l = {106}, m6772m = "parseHeaders")
    public static final class C19691 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19691(Continuation<? super C19691> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpParserKt.parseHeaders(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseHeaders$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.HttpParserKt", m6770f = "HttpParser.kt", m6771l = {122}, m6772m = "parseHeaders")
    public static final class C19702 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C19702(Continuation<? super C19702> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpParserKt.parseHeaders(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseRequest$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.HttpParserKt", m6770f = "HttpParser.kt", m6771l = {45, FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT}, m6772m = "parseRequest")
    public static final class C19711 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C19711(Continuation<? super C19711> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpParserKt.parseRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseResponse$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.HttpParserKt", m6770f = "HttpParser.kt", m6771l = {81, 90}, m6772m = "parseResponse")
    public static final class C19721 extends z80 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C19721(Continuation<? super C19721> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpParserKt.parseResponse(null, this);
        }
    }

    static {
        LineEndingMode.Companion companion = LineEndingMode.Companion;
        httpLineEndings = LineEndingMode.m12259plus1TerO4(companion.m12264getCRLFf0jXZW8(), companion.m12265getLFf0jXZW8());
        versions = AsciiCharTree.Companion.build(i10.m4763p0("HTTP/1.0", "HTTP/1.1"));
    }

    private static final Void characterIsNotAllowed(CharSequence charSequence, char c) {
        throw new ParserException("Character with code " + (c & 255) + " is not allowed in header names, \n" + ((Object) charSequence));
    }

    public static final int getHttpLineEndings() {
        return httpLineEndings;
    }

    private static final boolean isDelimiter(char c) {
        return nz1.m7911j(c, 32) <= 0 || o74.m7976W0("\"(),/:;<=>?@[\\]{}", c);
    }

    private static final Void noColonFound(CharSequence charSequence, MutableRange mutableRange) {
        throw new ParserException("No colon in HTTP header in " + charSequence.subSequence(mutableRange.getStart(), mutableRange.getEnd()).toString() + " in builder: \n" + ((Object) charSequence));
    }

    public static final int parseHeaderName(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        charArrayBuilder.getClass();
        mutableRange.getClass();
        int end = mutableRange.getEnd();
        for (int start = mutableRange.getStart(); start < end; start++) {
            char cCharAt = charArrayBuilder.charAt(start);
            if (cCharAt == ':' && start != mutableRange.getStart()) {
                mutableRange.setStart(start + 1);
                return start;
            }
            if (isDelimiter(cCharAt)) {
                parseHeaderNameFailed(charArrayBuilder, start, mutableRange.getStart(), cCharAt);
                throw new j40(3);
            }
        }
        noColonFound(charArrayBuilder, mutableRange);
        throw new j40(3);
    }

    private static final Void parseHeaderNameFailed(CharArrayBuilder charArrayBuilder, int i, int i2, char c) {
        if (c == ':') {
            throw new ParserException("Empty header names are not allowed as per RFC7230.");
        }
        if (i == i2) {
            throw new ParserException("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.");
        }
        characterIsNotAllowed(charArrayBuilder, c);
        throw new j40(3);
    }

    public static final void parseHeaderValue(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        charArrayBuilder.getClass();
        mutableRange.getClass();
        int start = mutableRange.getStart();
        int end = mutableRange.getEnd();
        int iSkipSpacesAndHorizontalTabs = TokenizerKt.skipSpacesAndHorizontalTabs(charArrayBuilder, start, end);
        if (iSkipSpacesAndHorizontalTabs >= end) {
            mutableRange.setStart(end);
            return;
        }
        int i = iSkipSpacesAndHorizontalTabs;
        int i2 = i;
        while (i < end) {
            char cCharAt = charArrayBuilder.charAt(i);
            if (cCharAt != '\t') {
                if (cCharAt == '\n' || cCharAt == '\r') {
                    characterIsNotAllowed(charArrayBuilder, cCharAt);
                    throw new j40(3);
                }
                if (cCharAt != ' ') {
                    i2 = i;
                }
            }
            i++;
        }
        mutableRange.setStart(iSkipSpacesAndHorizontalTabs);
        mutableRange.setEnd(i2 + 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073 A[Catch: all -> 0x0077, TryCatch #2 {all -> 0x0077, blocks: (B:23:0x006b, B:25:0x0073, B:29:0x007a, B:32:0x008e, B:33:0x00ae, B:34:0x00b5, B:35:0x00b6, B:37:0x00c2), top: B:47:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007a A[Catch: all -> 0x0077, TryCatch #2 {all -> 0x0077, blocks: (B:23:0x006b, B:25:0x0073, B:29:0x007a, B:32:0x008e, B:33:0x00ae, B:34:0x00b5, B:35:0x00b6, B:37:0x00c2), top: B:47:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x008e A[Catch: all -> 0x0077, TryCatch #2 {all -> 0x0077, blocks: (B:23:0x006b, B:25:0x0073, B:29:0x007a, B:32:0x008e, B:33:0x00ae, B:34:0x00b5, B:35:0x00b6, B:37:0x00c2), top: B:47:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0067 -> B:47:0x006b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object parseHeaders(io.ktor.utils.p007io.ByteReadChannel r11, io.ktor.http.cio.internals.CharArrayBuilder r12, io.ktor.http.cio.internals.MutableRange r13, kotlin.coroutines.Continuation<? super io.ktor.http.cio.HttpHeadersMap> r14) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpParserKt.parseHeaders(io.ktor.utils.io.ByteReadChannel, io.ktor.http.cio.internals.CharArrayBuilder, io.ktor.http.cio.internals.MutableRange, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object parseHeaders$default(ByteReadChannel byteReadChannel, CharArrayBuilder charArrayBuilder, MutableRange mutableRange, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            mutableRange = new MutableRange(0, 0);
        }
        return parseHeaders(byteReadChannel, charArrayBuilder, mutableRange, continuation);
    }

    private static final HttpMethod parseHttpMethod(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        HttpMethod httpMethod = (HttpMethod) h10.m4379U0(AsciiCharTree.search$default(CharsKt.getDefaultHttpMethods(), charSequence, mutableRange.getStart(), mutableRange.getEnd(), false, new C2996xd(15), 8, null));
        if (httpMethod == null) {
            return parseHttpMethodFull(charSequence, mutableRange);
        }
        mutableRange.setStart(httpMethod.getValue().length() + mutableRange.getStart());
        return httpMethod;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseHttpMethod$lambda$1(char c, int i) {
        return c == ' ';
    }

    private static final HttpMethod parseHttpMethodFull(CharSequence charSequence, MutableRange mutableRange) {
        return new HttpMethod(TokenizerKt.nextToken(charSequence, mutableRange).toString());
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:13:0x0039, B:30:0x008b, B:33:0x0094, B:35:0x00a5, B:37:0x00be, B:39:0x00c4, B:41:0x00ca, B:52:0x00f0, B:53:0x00f7, B:54:0x00f8, B:55:0x00ff, B:56:0x0100, B:57:0x0126, B:26:0x0075), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:13:0x0039, B:30:0x008b, B:33:0x0094, B:35:0x00a5, B:37:0x00be, B:39:0x00c4, B:41:0x00ca, B:52:0x00f0, B:53:0x00f7, B:54:0x00f8, B:55:0x00ff, B:56:0x0100, B:57:0x0126, B:26:0x0075), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:13:0x0039, B:30:0x008b, B:33:0x0094, B:35:0x00a5, B:37:0x00be, B:39:0x00c4, B:41:0x00ca, B:52:0x00f0, B:53:0x00f7, B:54:0x00f8, B:55:0x00ff, B:56:0x0100, B:57:0x0126, B:26:0x0075), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:13:0x0039, B:30:0x008b, B:33:0x0094, B:35:0x00a5, B:37:0x00be, B:39:0x00c4, B:41:0x00ca, B:52:0x00f0, B:53:0x00f7, B:54:0x00f8, B:55:0x00ff, B:56:0x0100, B:57:0x0126, B:26:0x0075), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:13:0x0039, B:30:0x008b, B:33:0x0094, B:35:0x00a5, B:37:0x00be, B:39:0x00c4, B:41:0x00ca, B:52:0x00f0, B:53:0x00f7, B:54:0x00f8, B:55:0x00ff, B:56:0x0100, B:57:0x0126, B:26:0x0075), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7 A[Catch: all -> 0x00ed, TRY_LEAVE, TryCatch #1 {all -> 0x00ed, blocks: (B:45:0x00e1, B:48:0x00e7), top: B:62:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0 A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:13:0x0039, B:30:0x008b, B:33:0x0094, B:35:0x00a5, B:37:0x00be, B:39:0x00c4, B:41:0x00ca, B:52:0x00f0, B:53:0x00f7, B:54:0x00f8, B:55:0x00ff, B:56:0x0100, B:57:0x0126, B:26:0x0075), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:13:0x0039, B:30:0x008b, B:33:0x0094, B:35:0x00a5, B:37:0x00be, B:39:0x00c4, B:41:0x00ca, B:52:0x00f0, B:53:0x00f7, B:54:0x00f8, B:55:0x00ff, B:56:0x0100, B:57:0x0126, B:26:0x0075), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0100 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:13:0x0039, B:30:0x008b, B:33:0x0094, B:35:0x00a5, B:37:0x00be, B:39:0x00c4, B:41:0x00ca, B:52:0x00f0, B:53:0x00f7, B:54:0x00f8, B:55:0x00ff, B:56:0x0100, B:57:0x0126, B:26:0x0075), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0127  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.ktor.http.cio.HttpParserKt$parseRequest$1] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0088 -> B:30:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object parseRequest(io.ktor.utils.p007io.ByteReadChannel r14, kotlin.coroutines.Continuation<? super io.ktor.http.cio.Request> r15) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpParserKt.parseRequest(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x008f A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #2 {all -> 0x005b, blocks: (B:20:0x0057, B:29:0x0086, B:32:0x008f), top: B:52:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce A[Catch: all -> 0x00d5, TryCatch #1 {all -> 0x00d5, blocks: (B:36:0x00ca, B:38:0x00ce, B:42:0x00d9), top: B:50:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object parseResponse(ByteReadChannel byteReadChannel, Continuation<? super Response> continuation) throws Throwable {
        C19721 c19721;
        Throwable th;
        CharArrayBuilder charArrayBuilder;
        ByteReadChannel byteReadChannel2;
        MutableRange mutableRange;
        CharArrayBuilder charArrayBuilder2;
        CharSequence version;
        int statusCode;
        CharSequence charSequenceSubSequence;
        Object headers;
        CharSequence charSequence;
        CharArrayBuilder charArrayBuilder3;
        int i;
        CharSequence charSequence2;
        HttpHeadersMap httpHeadersMap;
        if (continuation instanceof C19721) {
            c19721 = (C19721) continuation;
            int i2 = c19721.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c19721.label = i2 - Integer.MIN_VALUE;
            } else {
                c19721 = new C19721(continuation);
            }
        } else {
            c19721 = new C19721(continuation);
        }
        Object obj = c19721.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c19721.label;
        ObjectPool objectPool = null;
        Object[] objArr = 0;
        int i4 = 1;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            CharArrayBuilder charArrayBuilder4 = new CharArrayBuilder(objectPool, i4, objArr == true ? 1 : 0);
            MutableRange mutableRange2 = new MutableRange(0, 0);
            try {
                int i5 = httpLineEndings;
                c19721.L$0 = byteReadChannel;
                c19721.L$1 = charArrayBuilder4;
                c19721.L$2 = mutableRange2;
                c19721.label = 1;
                Object objM12251readUTF8LineToRRvyBJ8 = ByteReadChannelOperationsKt.m12251readUTF8LineToRRvyBJ8(byteReadChannel, charArrayBuilder4, 8192, i5, c19721);
                if (objM12251readUTF8LineToRRvyBJ8 != coroutine_suspended) {
                    byteReadChannel2 = byteReadChannel;
                    mutableRange = mutableRange2;
                    charArrayBuilder2 = charArrayBuilder4;
                    obj = objM12251readUTF8LineToRRvyBJ8;
                    if (!((Boolean) obj).booleanValue()) {
                        return null;
                    }
                    mutableRange.setEnd(charArrayBuilder2.length());
                    version = parseVersion(charArrayBuilder2, mutableRange);
                    statusCode = parseStatusCode(charArrayBuilder2, mutableRange);
                    TokenizerKt.skipSpaces(charArrayBuilder2, mutableRange);
                    charSequenceSubSequence = charArrayBuilder2.subSequence(mutableRange.getStart(), mutableRange.getEnd());
                    mutableRange.setStart(mutableRange.getEnd());
                    c19721.L$0 = charArrayBuilder2;
                    c19721.L$1 = version;
                    c19721.L$2 = charSequenceSubSequence;
                    c19721.I$0 = statusCode;
                    c19721.label = 2;
                    headers = parseHeaders(byteReadChannel2, charArrayBuilder2, mutableRange, c19721);
                    if (headers != coroutine_suspended) {
                        charSequence = version;
                        charArrayBuilder3 = charArrayBuilder2;
                        i = statusCode;
                        charSequence2 = charSequenceSubSequence;
                        obj = headers;
                        httpHeadersMap = (HttpHeadersMap) obj;
                        if (httpHeadersMap == null) {
                            httpHeadersMap = new HttpHeadersMap(charArrayBuilder3);
                        }
                        return new Response(charSequence, i, charSequence2, httpHeadersMap, charArrayBuilder3);
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                charArrayBuilder = charArrayBuilder4;
            }
        } else if (i3 == 1) {
            mutableRange = (MutableRange) c19721.L$2;
            charArrayBuilder2 = (CharArrayBuilder) c19721.L$1;
            byteReadChannel2 = (ByteReadChannel) c19721.L$0;
            try {
                AbstractC2425a.m6890b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return null;
                }
                mutableRange.setEnd(charArrayBuilder2.length());
                version = parseVersion(charArrayBuilder2, mutableRange);
                statusCode = parseStatusCode(charArrayBuilder2, mutableRange);
                TokenizerKt.skipSpaces(charArrayBuilder2, mutableRange);
                charSequenceSubSequence = charArrayBuilder2.subSequence(mutableRange.getStart(), mutableRange.getEnd());
                mutableRange.setStart(mutableRange.getEnd());
                c19721.L$0 = charArrayBuilder2;
                c19721.L$1 = version;
                c19721.L$2 = charSequenceSubSequence;
                c19721.I$0 = statusCode;
                c19721.label = 2;
                headers = parseHeaders(byteReadChannel2, charArrayBuilder2, mutableRange, c19721);
                if (headers != coroutine_suspended) {
                    charSequence = version;
                    charArrayBuilder3 = charArrayBuilder2;
                    i = statusCode;
                    charSequence2 = charSequenceSubSequence;
                    obj = headers;
                    httpHeadersMap = (HttpHeadersMap) obj;
                    if (httpHeadersMap == null) {
                        httpHeadersMap = new HttpHeadersMap(charArrayBuilder3);
                    }
                    return new Response(charSequence, i, charSequence2, httpHeadersMap, charArrayBuilder3);
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder = charArrayBuilder2;
            }
        } else {
            if (i3 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i6 = c19721.I$0;
            CharSequence charSequence3 = (CharSequence) c19721.L$2;
            CharSequence charSequence4 = (CharSequence) c19721.L$1;
            charArrayBuilder = (CharArrayBuilder) c19721.L$0;
            try {
                AbstractC2425a.m6890b(obj);
                i = i6;
                charSequence2 = charSequence3;
                charSequence = charSequence4;
                charArrayBuilder3 = charArrayBuilder;
                try {
                    httpHeadersMap = (HttpHeadersMap) obj;
                    if (httpHeadersMap == null) {
                        httpHeadersMap = new HttpHeadersMap(charArrayBuilder3);
                    }
                    return new Response(charSequence, i, charSequence2, httpHeadersMap, charArrayBuilder3);
                } catch (Throwable th4) {
                    th = th4;
                    charArrayBuilder = charArrayBuilder3;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        charArrayBuilder.release();
        throw th;
    }

    private static final int parseStatusCode(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        int end = mutableRange.getEnd();
        int end2 = mutableRange.getEnd();
        int i = 0;
        for (int start = mutableRange.getStart(); start < end2; start++) {
            char cCharAt = charSequence.charAt(start);
            if (cCharAt == ' ') {
                if (!statusOutOfRange(i)) {
                    end = start;
                    break;
                }
                throw new ParserException("Status-code must be 3-digit. Status received: " + i + '.');
            }
            if ('0' > cCharAt || cCharAt >= ':') {
                throw new NumberFormatException("Illegal digit " + cCharAt + " in status code " + charSequence.subSequence(mutableRange.getStart(), TokenizerKt.findSpaceOrEnd(charSequence, mutableRange)).toString());
            }
            i = (i * 10) + (cCharAt - '0');
        }
        mutableRange.setStart(end);
        return i;
    }

    private static final CharSequence parseUri(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        int start = mutableRange.getStart();
        int iFindSpaceOrEnd = TokenizerKt.findSpaceOrEnd(charSequence, mutableRange);
        int i = iFindSpaceOrEnd - start;
        if (i <= 0) {
            return "";
        }
        if (i == 1 && charSequence.charAt(start) == '/') {
            mutableRange.setStart(iFindSpaceOrEnd);
            return "/";
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(start, iFindSpaceOrEnd);
        mutableRange.setStart(iFindSpaceOrEnd);
        return charSequenceSubSequence;
    }

    private static final CharSequence parseVersion(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        if (mutableRange.getStart() >= mutableRange.getEnd()) {
            a73.m207r(charSequence, "Failed to parse version: ");
            return null;
        }
        String str = (String) h10.m4379U0(AsciiCharTree.search$default(versions, charSequence, mutableRange.getStart(), mutableRange.getEnd(), false, new C2996xd(16), 8, null));
        if (str == null) {
            unsupportedHttpVersion(TokenizerKt.nextToken(charSequence, mutableRange));
            throw new j40(3);
        }
        mutableRange.setStart(str.length() + mutableRange.getStart());
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseVersion$lambda$3(char c, int i) {
        return c == ' ';
    }

    private static final boolean statusOutOfRange(int i) {
        return i < 100 || i > 999;
    }

    private static final Void unsupportedHttpVersion(CharSequence charSequence) {
        throw new ParserException("Unsupported HTTP version: " + ((Object) charSequence));
    }

    private static final void validateHostHeader(CharSequence charSequence) {
        if (o74.m7979Z0(ServerSentEventKt.COLON, charSequence)) {
            throw new ParserException("Host header with ':' should contains port: " + ((Object) charSequence));
        }
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            Set<Character> set = hostForbiddenSymbols;
            if (set.contains(Character.valueOf(cCharAt))) {
                throw new ParserException("Host cannot contain any of the following symbols: " + set);
            }
        }
    }

    public static /* synthetic */ void getHttpLineEndings$annotations() {
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object parseHeaders(ByteReadChannel byteReadChannel, Continuation<? super HttpHeadersMap> continuation) {
        C19691 c19691;
        CharArrayBuilder charArrayBuilder;
        if (continuation instanceof C19691) {
            c19691 = (C19691) continuation;
            int i = c19691.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19691.label = i - Integer.MIN_VALUE;
            } else {
                c19691 = new C19691(continuation);
            }
        } else {
            c19691 = new C19691(continuation);
        }
        C19691 c19692 = c19691;
        Object headers$default = c19692.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19692.label;
        ObjectPool objectPool = null;
        Object[] objArr = 0;
        int i3 = 1;
        if (i2 == 0) {
            AbstractC2425a.m6890b(headers$default);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(objectPool, i3, objArr == true ? 1 : 0);
            c19692.L$0 = charArrayBuilder2;
            c19692.label = 1;
            headers$default = parseHeaders$default(byteReadChannel, charArrayBuilder2, null, c19692, 4, null);
            if (headers$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            charArrayBuilder = charArrayBuilder2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charArrayBuilder = (CharArrayBuilder) c19692.L$0;
            AbstractC2425a.m6890b(headers$default);
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) headers$default;
        return httpHeadersMap == null ? new HttpHeadersMap(charArrayBuilder) : httpHeadersMap;
    }
}
