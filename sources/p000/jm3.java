package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jm3 implements bo1 {
    public static final C2373a Companion = new C2373a(null);

    /* JADX INFO: renamed from: a */
    public final xp1 f8559a;

    /* JADX INFO: renamed from: b */
    public final mq1 f8560b;

    /* JADX INFO: renamed from: c */
    public final xg3 f8561c;

    /* JADX INFO: renamed from: d */
    public final c94 f8562d;

    /* JADX INFO: renamed from: e */
    public final g60 f8563e;

    /* JADX INFO: renamed from: f */
    public final so1 f8564f;

    /* JADX INFO: renamed from: g */
    public final xs2 f8565g;

    /* JADX INFO: renamed from: h */
    public final a42 f8566h;

    /* JADX INFO: renamed from: i */
    public final rq1 f8567i;

    public jm3(xp1 xp1Var, mq1 mq1Var, xg3 xg3Var, c94 c94Var, g60 g60Var, so1 so1Var, xs2 xs2Var, a42 a42Var, rq1 rq1Var) {
        xp1Var.getClass();
        mq1Var.getClass();
        xg3Var.getClass();
        c94Var.getClass();
        g60Var.getClass();
        so1Var.getClass();
        xs2Var.getClass();
        a42Var.getClass();
        rq1Var.getClass();
        this.f8559a = xp1Var;
        this.f8560b = mq1Var;
        this.f8561c = xg3Var;
        this.f8562d = c94Var;
        this.f8563e = g60Var;
        this.f8564f = so1Var;
        this.f8565g = xs2Var;
        this.f8566h = a42Var;
        this.f8567i = rq1Var;
    }

    @Override // p000.bo1
    /* JADX INFO: renamed from: a */
    public final Object mo1429a(List list, Continuation continuation) throws Exception {
        qd2.m9187b(gc2.DEBUG, "RefreshUserOperationExecutor(operation: " + list + ')');
        if (!((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (!(((v53) it.next()) instanceof im3)) {
                    qg1.m9213v(list, "Unrecognized operation(s)! Attempted operations:\n");
                    return null;
                }
            }
        }
        v53 v53Var = (v53) h10.m4361C0(list);
        if (v53Var instanceof im3) {
            return m6547d((im3) v53Var, (z80) continuation);
        }
        qg1.m9213v(v53Var, "Unrecognized operation: ");
        return null;
    }

    @Override // p000.bo1
    /* JADX INFO: renamed from: b */
    public final List mo1430b() {
        return jd1.m6413S("refresh-user");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX INFO: renamed from: c */
    public final yo4 m6546c(im3 im3Var, e94 e94Var, String str) {
        boolean z;
        Boolean bool = e94Var.f4164d;
        b94 b94Var = (b94) this.f8562d.m7276f(str);
        if (b94Var != null && b94Var.getType() == p94.PUSH) {
            d94.Companion.getClass();
            c93 c93VarM2932a = d94.C1306a.m2932a(b94Var);
            boolean zBooleanValue = ((Boolean) c93VarM2932a.f2126a).booleanValue();
            o94 o94Var = (o94) c93VarM2932a.f2127b;
            Integer num = e94Var.f4165e;
            if (nz1.m7903b(bool, Boolean.TRUE)) {
                if ((num != null ? num.intValue() : 0) > 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            o94.Companion.getClass();
            if ((!zBooleanValue || z || (o94.C2597a.m8015b(num) != null)) ? false : true) {
                String str2 = "RefreshUserOperationExecutor: push subscription " + str + " diverged from server (server enabled=" + bool + " notificationTypes=" + num + "; local opted-in and SUBSCRIBED). Enqueuing follow-up update-subscription op to re-assert local truth via PATCH /subscriptions/{id}.";
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.INFO, str2, null);
                return new yo4(im3Var.getAppId(), im3Var.getOnesignalId(), ((lq1) this.f8560b.m10556a()).getExternalId(), str, b94Var.getType(), zBooleanValue, b94Var.getAddress(), o94Var);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0241 A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0248  */
    /* JADX WARN: Code duplicated, block: B:107:0x0274  */
    /* JADX WARN: Code duplicated, block: B:109:0x0277  */
    /* JADX WARN: Code duplicated, block: B:111:0x027a  */
    /* JADX WARN: Code duplicated, block: B:112:0x028c  */
    /* JADX WARN: Code duplicated, block: B:120:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:131:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x008f A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1 A[Catch: vm -> 0x00a7, LOOP:0: B:30:0x00bb->B:32:0x00c1, LOOP_END, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ea A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3 A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00fc A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:44:0x010a A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0155 A[Catch: vm -> 0x00a7, TRY_LEAVE, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0170  */
    /* JADX WARN: Code duplicated, block: B:56:0x017c A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0181 A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a4 A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01a7 A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01aa A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01b9 A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x020a A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:90:0x020e A[Catch: vm -> 0x00a7, TryCatch #0 {vm -> 0x00a7, blocks: (B:23:0x0075, B:25:0x008f, B:29:0x00aa, B:30:0x00bb, B:32:0x00c1, B:33:0x00d3, B:35:0x00ea, B:36:0x00ef, B:38:0x00f3, B:39:0x00f8, B:41:0x00fc, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x0129, B:48:0x014f, B:50:0x0155, B:54:0x0171, B:56:0x017c, B:58:0x0187, B:62:0x01a4, B:65:0x01ac, B:67:0x01b9, B:74:0x01d6, B:77:0x01de, B:80:0x01e8, B:83:0x01f2, B:87:0x01fd, B:89:0x020a, B:90:0x020e, B:93:0x0218, B:63:0x01a7, B:64:0x01aa, B:57:0x0181, B:96:0x0225, B:98:0x022d, B:99:0x0230, B:101:0x0241, B:103:0x024a, B:20:0x005a), top: B:126:0x005a }] */
    /* JADX INFO: renamed from: d */
    public final Object m6547d(im3 im3Var, z80 z80Var) {
        lm3 lm3Var;
        int i;
        int i2;
        md0 md0Var;
        String onesignalId;
        mq1 mq1Var;
        c94 c94Var;
        lq1 lq1Var;
        wg3 wg3Var;
        String str;
        String str2;
        Map map;
        String pushSubscriptionId;
        ArrayList arrayList;
        yo4 yo4VarM6546c;
        List listM6413S;
        b94 b94Var;
        b94 b94Var2;
        String str3;
        String str4;
        Integer num;
        int iM8012b;
        int i3;
        p94 p94Var;
        boolean z;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z2;
        jm3 jm3Var = this;
        im3 im3Var2 = im3Var;
        if (z80Var instanceof lm3) {
            lm3Var = (lm3) z80Var;
            int i4 = lm3Var.f10088e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lm3Var.f10088e = i4 - Integer.MIN_VALUE;
            } else {
                lm3Var = new lm3(jm3Var, z80Var);
            }
        } else {
            lm3Var = new lm3(jm3Var, z80Var);
        }
        lm3 lm3Var2 = lm3Var;
        Object objM8923b = lm3Var2.f10086c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i5 = lm3Var2.f10088e;
        if (i5 != 0) {
            if (i5 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            im3 im3Var3 = lm3Var2.f10085b;
            jm3 jm3Var2 = lm3Var2.f10084a;
            try {
                AbstractC2425a.m6890b(objM8923b);
                im3Var2 = im3Var3;
                jm3Var = jm3Var2;
                md0Var = (md0) objM8923b;
                onesignalId = im3Var2.getOnesignalId();
                mq1Var = jm3Var.f8560b;
                c94Var = jm3Var.f8562d;
                if (!nz1.m7903b(onesignalId, ((lq1) mq1Var.m10556a()).getOnesignalId())) {
                    return new vt0(wt0.SUCCESS, null, null, null, null, null, null, 126, null);
                }
                lq1Var = new lq1();
                Map map2 = md0Var.f10511a;
                zg3 zg3Var = md0Var.f10512b;
                for (Map.Entry entry : map2.entrySet()) {
                    lq1Var.put(entry.getKey(), entry.getValue());
                }
                wg3Var = new wg3();
                String onesignalId2 = im3Var2.getOnesignalId();
                onesignalId2.getClass();
                fm2.m3679E(wg3Var, "onesignalId", onesignalId2, 12);
                str = zg3Var.f20512d;
                if (str != null) {
                    fm2.m3679E(wg3Var, "country", str, 12);
                }
                str2 = zg3Var.f20510b;
                if (str2 != null) {
                    fm2.m3678D(wg3Var, "language", str2, null, 12);
                }
                map = zg3Var.f20509a;
                if (map != null) {
                    for (Map.Entry entry2 : map.entrySet()) {
                        if (entry2.getValue() != null) {
                            ch2 tags = wg3Var.getTags();
                            Object key = entry2.getKey();
                            Object value = entry2.getValue();
                            value.getClass();
                            tags.put(key, value);
                        }
                    }
                }
                ve4.f17635a.getClass();
                fm2.m3678D(wg3Var, "timezone", ve4.m10677a(), null, 12);
                pushSubscriptionId = ((e60) jm3Var.f8563e.m10556a()).getPushSubscriptionId();
                arrayList = new ArrayList();
                yo4VarM6546c = null;
                for (e94 e94Var : md0Var.f10513c) {
                    b94Var2 = new b94();
                    String str9 = e94Var.f4161a;
                    str9.getClass();
                    fm2.m3679E(b94Var2, TtmlNode.ATTR_ID, str9, 12);
                    str3 = e94Var.f4163c;
                    str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    fm2.m3679E(b94Var2, "address", str3, 12);
                    o94.C2597a c2597a = o94.Companion;
                    num = e94Var.f4165e;
                    if (num != null) {
                        iM8012b = num.intValue();
                    } else {
                        iM8012b = o94.SUBSCRIBED.m8012b();
                    }
                    c2597a.getClass();
                    b94Var2.m1350I(o94.C2597a.m8014a(iM8012b));
                    g94 g94Var = e94Var.f4162b;
                    g94Var.getClass();
                    i3 = km3.f9345a[g94Var.ordinal()];
                    if (i3 != 1) {
                        p94Var = p94.EMAIL;
                    } else if (i3 != 2) {
                        p94Var = p94.PUSH;
                    } else {
                        p94Var = p94.SMS;
                    }
                    b94Var2.m1351J(p94Var);
                    if (b94Var2.getStatus() == o94.UNSUBSCRIBE) {
                        z = false;
                    } else {
                        if (o94.C2597a.m8015b(new Integer(b94Var2.getStatus().m8012b())) != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z = false;
                        } else {
                            z = true;
                        }
                    }
                    b94Var2.m1348G(z);
                    str5 = e94Var.f4166f;
                    if (str5 == null) {
                        str5 = "";
                    }
                    fm2.m3679E(b94Var2, "sdk", str5, 12);
                    str6 = e94Var.f4168h;
                    if (str6 == null) {
                        str6 = "";
                    }
                    fm2.m3679E(b94Var2, "deviceOS", str6, 12);
                    str7 = e94Var.f4171k;
                    if (str7 == null) {
                        str7 = "";
                    }
                    fm2.m3679E(b94Var2, "carrier", str7, 12);
                    str8 = e94Var.f4172l;
                    if (str8 == null) {
                        str4 = str8;
                    }
                    fm2.m3679E(b94Var2, "appVersion", str4, 12);
                    if (b94Var2.getType() != p94.PUSH) {
                        arrayList.add(b94Var2);
                    } else if (!nz1.m7903b(e94Var.f4161a, pushSubscriptionId) && yo4VarM6546c == null) {
                        jm3Var.m6548e(e94Var, pushSubscriptionId);
                        yo4VarM6546c = jm3Var.m6546c(im3Var2, e94Var, pushSubscriptionId);
                    }
                }
                if (pushSubscriptionId != null && (b94Var = (b94) c94Var.m7276f(pushSubscriptionId)) != null) {
                    arrayList.add(b94Var);
                }
                jm3Var.f8560b.m10557e(lq1Var, "HYDRATE");
                jm3Var.f8561c.m10557e(wg3Var, "HYDRATE");
                c94Var.mo1877n("HYDRATE", arrayList);
                wt0 wt0Var = wt0.SUCCESS;
                if (yo4VarM6546c != null) {
                    listM6413S = jd1.m6413S(yo4VarM6546c);
                } else {
                    listM6413S = null;
                }
                return new vt0(wt0Var, null, listM6413S, null, null, null, null, 122, null);
            } catch (C2924vm e) {
                e = e;
                im3Var2 = im3Var3;
                jm3Var = jm3Var2;
                ss2.f15676a.getClass();
                i = e.f17760a;
                i2 = km3.f9346b[ss2.m9906a(i).ordinal()];
                if (i2 != 1) {
                    return new vt0(wt0.FAIL_RETRY, null, null, e.f17762c, null, null, null, 118, null);
                }
                if (i2 != 2) {
                    return new vt0(wt0.FAIL_UNAUTHORIZED, null, null, e.f17762c, null, null, null, 118, null);
                }
                if (i2 != 3) {
                    return new vt0(wt0.FAIL_NORETRY, null, null, null, null, null, null, 126, null);
                }
                if (i != 404) {
                }
                ArrayList arrayListM8545a = ((ol3) jm3Var.f8564f).m8545a(im3Var2.getAppId(), im3Var2.getOnesignalId());
                return arrayListM8545a == null ? new vt0(wt0.FAIL_NORETRY, null, null, null, null, null, null, 126, null) : new vt0(wt0.FAIL_RETRY, null, arrayListM8545a, e.f17762c, null, null, null, 114, null);
            }
        }
        AbstractC2425a.m6890b(objM8923b);
        s02 s02VarM3895a = fu0.m3895a(im3Var2, im3Var2.getOnesignalId(), jm3Var.f8566h, jm3Var.f8567i);
        try {
            xp1 xp1Var = jm3Var.f8559a;
            String appId = im3Var2.getAppId();
            String str10 = s02VarM3895a.f15104a;
            String str11 = s02VarM3895a.f15105b;
            String str12 = s02VarM3895a.f15106c;
            lm3Var2.f10084a = jm3Var;
            lm3Var2.f10085b = im3Var2;
            lm3Var2.f10088e = 1;
            objM8923b = ((pp4) xp1Var).m8923b(appId, str10, str11, str12, lm3Var2);
            if (objM8923b == coroutine_suspended) {
                return coroutine_suspended;
            }
            md0Var = (md0) objM8923b;
            onesignalId = im3Var2.getOnesignalId();
            mq1Var = jm3Var.f8560b;
            c94Var = jm3Var.f8562d;
            if (!nz1.m7903b(onesignalId, ((lq1) mq1Var.m10556a()).getOnesignalId())) {
                return new vt0(wt0.SUCCESS, null, null, null, null, null, null, 126, null);
            }
            lq1Var = new lq1();
            Map map3 = md0Var.f10511a;
            zg3 zg3Var2 = md0Var.f10512b;
            while (r5.hasNext()) {
                lq1Var.put(entry.getKey(), entry.getValue());
            }
            wg3Var = new wg3();
            String onesignalId3 = im3Var2.getOnesignalId();
            onesignalId3.getClass();
            fm2.m3679E(wg3Var, "onesignalId", onesignalId3, 12);
            str = zg3Var2.f20512d;
            if (str != null) {
                fm2.m3679E(wg3Var, "country", str, 12);
            }
            str2 = zg3Var2.f20510b;
            if (str2 != null) {
                fm2.m3678D(wg3Var, "language", str2, null, 12);
            }
            map = zg3Var2.f20509a;
            if (map != null) {
                while (r7.hasNext()) {
                    if (entry2.getValue() != null) {
                        ch2 tags2 = wg3Var.getTags();
                        Object key2 = entry2.getKey();
                        Object value2 = entry2.getValue();
                        value2.getClass();
                        tags2.put(key2, value2);
                    }
                }
            }
            ve4.f17635a.getClass();
            fm2.m3678D(wg3Var, "timezone", ve4.m10677a(), null, 12);
            pushSubscriptionId = ((e60) jm3Var.f8563e.m10556a()).getPushSubscriptionId();
            arrayList = new ArrayList();
            yo4VarM6546c = null;
            while (r0.hasNext()) {
                b94Var2 = new b94();
                String str13 = e94Var.f4161a;
                str13.getClass();
                fm2.m3679E(b94Var2, TtmlNode.ATTR_ID, str13, 12);
                str3 = e94Var.f4163c;
                str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                fm2.m3679E(b94Var2, "address", str3, 12);
                o94.C2597a c2597a2 = o94.Companion;
                num = e94Var.f4165e;
                if (num != null) {
                    iM8012b = num.intValue();
                } else {
                    iM8012b = o94.SUBSCRIBED.m8012b();
                }
                c2597a2.getClass();
                b94Var2.m1350I(o94.C2597a.m8014a(iM8012b));
                g94 g94Var2 = e94Var.f4162b;
                g94Var2.getClass();
                i3 = km3.f9345a[g94Var2.ordinal()];
                if (i3 != 1) {
                    p94Var = p94.EMAIL;
                } else if (i3 != 2) {
                    p94Var = p94.PUSH;
                } else {
                    p94Var = p94.SMS;
                }
                b94Var2.m1351J(p94Var);
                if (b94Var2.getStatus() == o94.UNSUBSCRIBE) {
                    z = false;
                } else {
                    if (o94.C2597a.m8015b(new Integer(b94Var2.getStatus().m8012b())) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                b94Var2.m1348G(z);
                str5 = e94Var.f4166f;
                if (str5 == null) {
                    str5 = "";
                }
                fm2.m3679E(b94Var2, "sdk", str5, 12);
                str6 = e94Var.f4168h;
                if (str6 == null) {
                    str6 = "";
                }
                fm2.m3679E(b94Var2, "deviceOS", str6, 12);
                str7 = e94Var.f4171k;
                if (str7 == null) {
                    str7 = "";
                }
                fm2.m3679E(b94Var2, "carrier", str7, 12);
                str8 = e94Var.f4172l;
                if (str8 == null) {
                    str4 = str8;
                }
                fm2.m3679E(b94Var2, "appVersion", str4, 12);
                if (b94Var2.getType() != p94.PUSH) {
                    arrayList.add(b94Var2);
                } else if (!nz1.m7903b(e94Var.f4161a, pushSubscriptionId)) {
                }
            }
            if (pushSubscriptionId != null) {
                arrayList.add(b94Var);
            }
            jm3Var.f8560b.m10557e(lq1Var, "HYDRATE");
            jm3Var.f8561c.m10557e(wg3Var, "HYDRATE");
            c94Var.mo1877n("HYDRATE", arrayList);
            wt0 wt0Var2 = wt0.SUCCESS;
            if (yo4VarM6546c != null) {
                listM6413S = jd1.m6413S(yo4VarM6546c);
            } else {
                listM6413S = null;
            }
            return new vt0(wt0Var2, null, listM6413S, null, null, null, null, 122, null);
        } catch (C2924vm e2) {
            e = e2;
            ss2.f15676a.getClass();
            i = e.f17760a;
            i2 = km3.f9346b[ss2.m9906a(i).ordinal()];
            if (i2 != 1) {
                return new vt0(wt0.FAIL_RETRY, null, null, e.f17762c, null, null, null, 118, null);
            }
            if (i2 != 2) {
                return new vt0(wt0.FAIL_UNAUTHORIZED, null, null, e.f17762c, null, null, null, 118, null);
            }
            if (i2 != 3) {
                return new vt0(wt0.FAIL_NORETRY, null, null, null, null, null, null, 126, null);
            }
            if (i != 404 && jm3Var.f8565g.m11389b(im3Var2.getOnesignalId())) {
                return new vt0(wt0.FAIL_RETRY, null, null, e.f17762c, null, null, null, 118, null);
            }
            ArrayList arrayListM8545a2 = ((ol3) jm3Var.f8564f).m8545a(im3Var2.getAppId(), im3Var2.getOnesignalId());
            if (arrayListM8545a2 == null) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6548e(e94 e94Var, String str) {
        String str2;
        b94 b94Var = (b94) this.f8562d.m7276f(str);
        Integer num = e94Var.f4165e;
        if (b94Var == null || num == null) {
            return;
        }
        o94.Companion.getClass();
        int iIntValue = o94.C2597a.m8015b(num) != null ? num.intValue() : 0;
        if (iIntValue == 0) {
            b94Var.f1390e = false;
        } else if (b94Var.getRemoteDisableClearedByUser()) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "RefreshUserOperationExecutor: keeping an opt-in over a stale remote disable report", null);
            return;
        }
        if (b94Var.getRemoteDisabledReason() != iIntValue) {
            if (iIntValue != 0) {
                str2 = "RefreshUserOperationExecutor: recording remote disable " + iIntValue + " for push subscription " + str;
            } else {
                str2 = "RefreshUserOperationExecutor: clearing remote disable " + b94Var.getRemoteDisabledReason() + " for push subscription " + str;
            }
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, str2, null);
            fm2.m3686w(b94Var, "remoteDisabledReason", iIntValue, "NORMAL", 8);
        }
    }

    /* JADX INFO: renamed from: jm3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2373a {
        public /* synthetic */ C2373a(si0 si0Var) {
            this();
        }

        private C2373a() {
        }
    }
}
