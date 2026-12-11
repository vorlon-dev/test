package p000;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cx1 {

    /* JADX INFO: renamed from: a */
    public HttpClient f3305a;

    /* JADX INFO: renamed from: b */
    public x05 f3306b;

    /* JADX INFO: renamed from: c */
    public String f3307c;

    /* JADX INFO: renamed from: d */
    public g02 f3308d;

    /* JADX INFO: renamed from: a */
    public static final void m2824a(cx1 cx1Var, HttpRequestBuilder httpRequestBuilder, vy4 vy4Var, boolean z) {
        cx1Var.getClass();
        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
        HttpRequestKt.headers(httpRequestBuilder, new C2845ts(vy4Var, cx1Var, z));
        HttpMessagePropertiesKt.userAgent(httpRequestBuilder, vy4Var.f17972d);
        UtilsKt.parameter(httpRequestBuilder, "prettyPrint", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: b */
    public static Object m2825b(cx1 cx1Var, vy4 vy4Var, String str, String str2, z80 z80Var, int i) {
        String str3 = (i & 2) != 0 ? null : str;
        String str4 = (i & 8) != 0 ? null : str2;
        boolean z = (i & 16) == 0;
        cx1Var.getClass();
        return cx1Var.m2827d(3, 500L, 2.0d, new yw1(z, cx1Var, vy4Var, str3, str4, null), z80Var);
    }

    /* JADX INFO: renamed from: c */
    public static Object m2826c(cx1 cx1Var, vy4 vy4Var, String str, String str2, String str3, z80 z80Var, int i) {
        String str4 = (i & 2) != 0 ? null : str;
        String str5 = (i & 4) != 0 ? null : str2;
        String str6 = (i & 8) != 0 ? null : str3;
        cx1Var.getClass();
        return cx1Var.m2827d(3, 500L, 2.0d, new ax1(cx1Var, vy4Var, str4, str5, str6, null), z80Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:4|(1:6)(1:7))(1:7)|8|(3:(1:(3:12|13|33)(2:14|15))(4:16|35|17|18)|28|(1:30)(1:34))(1:21)|37|22|(1:32)(1:25)) */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        r14 = r12;
        r12 = r1;
        r1 = r14;
        r14 = r13;
        r13 = r3;
        r3 = r14;
        r14 = r10;
        r10 = r6;
        r6 = r8;
        r8 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        if (p000.t93.m9976k(r6, r1) == r2) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a1 -> B:13:0x003b). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m2827d(int r17, long r18, double r20, p000.n91 r22, p000.z80 r23) throws java.io.IOException {
        /*
            r16 = this;
            r0 = r23
            boolean r1 = r0 instanceof p000.bx1
            if (r1 == 0) goto L15
            r1 = r0
            bx1 r1 = (p000.bx1) r1
            int r2 = r1.f1821x
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f1821x = r2
            goto L1c
        L15:
            bx1 r1 = new bx1
            r2 = r16
            r1.<init>(r2, r0)
        L1c:
            java.lang.Object r0 = r1.f1819v
            java.lang.Object r2 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r3 = r1.f1821x
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L5c
            if (r3 == r5) goto L4a
            if (r3 != r4) goto L43
            int r3 = r1.f1814b
            long r6 = r1.f1816d
            double r8 = r1.f1817e
            long r10 = r1.f1815c
            int r12 = r1.f1813a
            n91 r13 = r1.f1818f
            kotlin.AbstractC2425a.m6890b(r0)
        L3b:
            r14 = r12
            r12 = r1
            r1 = r14
            r14 = r13
            r13 = r3
            r3 = r14
            goto La4
        L43:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r0)
            r0 = 0
            return r0
        L4a:
            int r3 = r1.f1814b
            long r6 = r1.f1816d
            double r8 = r1.f1817e
            long r10 = r1.f1815c
            int r12 = r1.f1813a
            n91 r13 = r1.f1818f
            kotlin.AbstractC2425a.m6890b(r0)     // Catch: java.io.IOException -> L5a
            return r0
        L5a:
            r0 = move-exception
            goto L8c
        L5c:
            kotlin.AbstractC2425a.m6890b(r0)
            r0 = 0
            r6 = r18
            r8 = r6
            r10 = r20
            r3 = r22
            r13 = r0
            r12 = r1
            r1 = r17
        L6b:
            r12.f1818f = r3     // Catch: java.io.IOException -> L81
            r12.f1813a = r1     // Catch: java.io.IOException -> L81
            r12.f1815c = r6     // Catch: java.io.IOException -> L81
            r12.f1817e = r10     // Catch: java.io.IOException -> L81
            r12.f1816d = r8     // Catch: java.io.IOException -> L81
            r12.f1814b = r13     // Catch: java.io.IOException -> L81
            r12.f1821x = r5     // Catch: java.io.IOException -> L81
            java.lang.Object r0 = r3.invoke(r12)     // Catch: java.io.IOException -> L81
            if (r0 != r2) goto L80
            goto La3
        L80:
            return r0
        L81:
            r0 = move-exception
            r14 = r12
            r12 = r1
            r1 = r14
            r14 = r13
            r13 = r3
            r3 = r14
            r14 = r10
            r10 = r6
            r6 = r8
            r8 = r14
        L8c:
            int r3 = r3 + r5
            if (r3 >= r12) goto Lac
            r1.f1818f = r13
            r1.f1813a = r12
            r1.f1815c = r10
            r1.f1817e = r8
            r1.f1816d = r6
            r1.f1814b = r3
            r1.f1821x = r4
            java.lang.Object r0 = p000.t93.m9976k(r6, r1)
            if (r0 != r2) goto L3b
        La3:
            return r2
        La4:
            double r6 = (double) r6
            double r6 = r6 * r8
            long r6 = (long) r6
            r14 = r8
            r8 = r6
            r6 = r10
            r10 = r14
            goto L6b
        Lac:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.cx1.m2827d(int, long, double, n91, z80):java.lang.Object");
    }
}
