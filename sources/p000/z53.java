package p000;

import android.os.SystemClock;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class z53 implements co1, fp1 {
    public static final C3075a Companion = new C3075a(null);

    /* JADX INFO: renamed from: A */
    public boolean f20322A;

    /* JADX INFO: renamed from: B */
    public boolean f20323B;

    /* JADX INFO: renamed from: C */
    public final C3078d f20324C;

    /* JADX INFO: renamed from: D */
    public final e40 f20325D;

    /* JADX INFO: renamed from: E */
    public int f20326E;

    /* JADX INFO: renamed from: a */
    public final y53 f20327a;

    /* JADX INFO: renamed from: b */
    public final g60 f20328b;

    /* JADX INFO: renamed from: c */
    public final mp1 f20329c;

    /* JADX INFO: renamed from: d */
    public final xs2 f20330d;

    /* JADX INFO: renamed from: e */
    public final a42 f20331e;

    /* JADX INFO: renamed from: f */
    public final rq1 f20332f;

    /* JADX INFO: renamed from: v */
    public final bb4 f20333v;

    /* JADX INFO: renamed from: w */
    public final LinkedHashMap f20334w;

    /* JADX INFO: renamed from: x */
    public final ArrayList f20335x;

    /* JADX INFO: renamed from: y */
    public final LinkedHashMap f20336y;

    /* JADX INFO: renamed from: z */
    public final pt4 f20337z;

    /* JADX INFO: renamed from: z53$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3078d extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C3078d f20346a = new C3078d();

        public C3078d() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            double dNextDouble;
            mk3 mk3Var = nk3.f11211a;
            AbstractC3024y1 abstractC3024y1 = nk3.f11212b;
            abstractC3024y1.getClass();
            if (!Double.isInfinite(0.5d) || Math.abs(0.5d) > Double.MAX_VALUE || Math.abs(1.0d) > Double.MAX_VALUE) {
                dNextDouble = 0.5d + (abstractC3024y1.mo7875h().nextDouble() * 0.5d);
            } else {
                double dNextDouble2 = abstractC3024y1.mo7875h().nextDouble() * 0.25d;
                dNextDouble = 0.5d + dNextDouble2 + dNextDouble2;
            }
            if (dNextDouble >= 1.0d) {
                dNextDouble = Math.nextAfter(1.0d, Double.NEGATIVE_INFINITY);
            }
            return Double.valueOf(dNextDouble);
        }
    }

    /* JADX INFO: renamed from: z53$e */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3079e extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C3079e f20347a = new C3079e();

        public C3079e() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return u30.m10266a(new cu0(Executors.unconfigurableExecutorService(Executors.newScheduledThreadPool(1, new ThreadFactoryC2126iq(new AtomicInteger())))));
        }
    }

    public z53(List<? extends bo1> list, y53 y53Var, g60 g60Var, mp1 mp1Var, xs2 xs2Var, a42 a42Var, rq1 rq1Var) {
        list.getClass();
        y53Var.getClass();
        g60Var.getClass();
        mp1Var.getClass();
        xs2Var.getClass();
        a42Var.getClass();
        rq1Var.getClass();
        this.f20327a = y53Var;
        this.f20328b = g60Var;
        this.f20329c = mp1Var;
        this.f20330d = xs2Var;
        this.f20331e = a42Var;
        this.f20332f = rq1Var;
        this.f20333v = tx3.m10191s(C3079e.f20347a);
        this.f20335x = new ArrayList();
        this.f20336y = new LinkedHashMap();
        this.f20337z = new pt4();
        this.f20324C = C3078d.f20346a;
        this.f20325D = tx3.m10176a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (bo1 bo1Var : list) {
            Iterator it = bo1Var.mo1430b().iterator();
            while (it.hasNext()) {
                linkedHashMap.put((String) it.next(), bo1Var);
            }
        }
        this.f20334w = linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:107:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0129 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca A[Catch: all -> 0x00e2, TRY_LEAVE, TryCatch #1 {all -> 0x00e2, blocks: (B:37:0x00b7, B:38:0x00c4, B:40:0x00ca, B:43:0x00da, B:46:0x00e5, B:48:0x00ef, B:50:0x00f7, B:52:0x0105, B:55:0x010b, B:57:0x0114, B:60:0x011b, B:63:0x0122, B:68:0x012f, B:70:0x0135, B:71:0x0144, B:73:0x014a, B:75:0x0156, B:79:0x015d), top: B:109:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00da A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #1 {all -> 0x00e2, blocks: (B:37:0x00b7, B:38:0x00c4, B:40:0x00ca, B:43:0x00da, B:46:0x00e5, B:48:0x00ef, B:50:0x00f7, B:52:0x0105, B:55:0x010b, B:57:0x0114, B:60:0x011b, B:63:0x0122, B:68:0x012f, B:70:0x0135, B:71:0x0144, B:73:0x014a, B:75:0x0156, B:79:0x015d), top: B:109:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5 A[Catch: all -> 0x00e2, TryCatch #1 {all -> 0x00e2, blocks: (B:37:0x00b7, B:38:0x00c4, B:40:0x00ca, B:43:0x00da, B:46:0x00e5, B:48:0x00ef, B:50:0x00f7, B:52:0x0105, B:55:0x010b, B:57:0x0114, B:60:0x011b, B:63:0x0122, B:68:0x012f, B:70:0x0135, B:71:0x0144, B:73:0x014a, B:75:0x0156, B:79:0x015d), top: B:109:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef A[Catch: all -> 0x00e2, TryCatch #1 {all -> 0x00e2, blocks: (B:37:0x00b7, B:38:0x00c4, B:40:0x00ca, B:43:0x00da, B:46:0x00e5, B:48:0x00ef, B:50:0x00f7, B:52:0x0105, B:55:0x010b, B:57:0x0114, B:60:0x011b, B:63:0x0122, B:68:0x012f, B:70:0x0135, B:71:0x0144, B:73:0x014a, B:75:0x0156, B:79:0x015d), top: B:109:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0135 A[Catch: all -> 0x00e2, TryCatch #1 {all -> 0x00e2, blocks: (B:37:0x00b7, B:38:0x00c4, B:40:0x00ca, B:43:0x00da, B:46:0x00e5, B:48:0x00ef, B:50:0x00f7, B:52:0x0105, B:55:0x010b, B:57:0x0114, B:60:0x011b, B:63:0x0122, B:68:0x012f, B:70:0x0135, B:71:0x0144, B:73:0x014a, B:75:0x0156, B:79:0x015d), top: B:109:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x014a A[Catch: all -> 0x00e2, TryCatch #1 {all -> 0x00e2, blocks: (B:37:0x00b7, B:38:0x00c4, B:40:0x00ca, B:43:0x00da, B:46:0x00e5, B:48:0x00ef, B:50:0x00f7, B:52:0x0105, B:55:0x010b, B:57:0x0114, B:60:0x011b, B:63:0x0122, B:68:0x012f, B:70:0x0135, B:71:0x0144, B:73:0x014a, B:75:0x0156, B:79:0x015d), top: B:109:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0156 A[Catch: all -> 0x00e2, TryCatch #1 {all -> 0x00e2, blocks: (B:37:0x00b7, B:38:0x00c4, B:40:0x00ca, B:43:0x00da, B:46:0x00e5, B:48:0x00ef, B:50:0x00f7, B:52:0x0105, B:55:0x010b, B:57:0x0114, B:60:0x011b, B:63:0x0122, B:68:0x012f, B:70:0x0135, B:71:0x0144, B:73:0x014a, B:75:0x0156, B:79:0x015d), top: B:109:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0159  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0167  */
    /* JADX WARN: Code duplicated, block: B:85:0x0171  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b2 A[PHI: r0 r4 r18
  0x01b2: PHI (r0v2 z53) = (r0v3 z53), (r0v10 z53) binds: [B:95:0x01af, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x01b2: PHI (r4v1 char) = (r4v6 char), (r4v8 char) binds: [B:95:0x01af, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x01b2: PHI (r18v1 boolean) = (r9v2 boolean), (r18v6 boolean) binds: [B:95:0x01af, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x01dc -> B:104:0x01df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m11883a(p000.z53 r17, p000.z80 r18) {
        /*
            Method dump skipped, instruction units count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.z53.m11883a(z53, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m11884b(long j, z80 z80Var) {
        b63 b63Var;
        if (z80Var instanceof b63) {
            b63Var = (b63) z80Var;
            int i = b63Var.f1356e;
            if ((i & Integer.MIN_VALUE) != 0) {
                b63Var.f1356e = i - Integer.MIN_VALUE;
            } else {
                b63Var = new b63(this, z80Var);
            }
        } else {
            b63Var = new b63(this, z80Var);
        }
        Object obj = b63Var.f1354c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = b63Var.f1356e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            b63Var.f1352a = this;
            b63Var.f1353b = j;
            b63Var.f1356e = 1;
            if (t93.m9976k(j, b63Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = b63Var.f1353b;
            this = b63Var.f1352a;
            AbstractC2425a.m6890b(obj);
        }
        synchronized (this.f20335x) {
            if (!this.f20335x.isEmpty()) {
                this.f20337z.m8987a(new C3076b(false, j));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: c */
    public final void m11885c(List list, vt0 vt0Var) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f20327a.m7280l(((C3077c) it.next()).f20340a.getId(), "NORMAL");
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((C3077c) it2.next()).m11894a(i15.m4790v(vt0Var, false));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11886d(v53 v53Var, boolean z) {
        if (m11892j(v53Var)) {
            return;
        }
        qd2.m9187b(gc2.DEBUG, "OperationRepo.enqueue(operation: " + v53Var + ", flush: " + z + ')');
        String string = UUID.randomUUID().toString();
        string.getClass();
        fm2.m3679E(v53Var, TtmlNode.ATTR_ID, string, 12);
        ym4.m11704s((qa0) this.f20333v.getValue(), null, new c63(this, v53Var, z, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m11887e(be2 be2Var, z80 z80Var) {
        d63 d63Var;
        long opRepoAwaitTimeout;
        be2 be2Var2;
        if (z80Var instanceof d63) {
            d63Var = (d63) z80Var;
            int i = d63Var.f3472e;
            if ((i & Integer.MIN_VALUE) != 0) {
                d63Var.f3472e = i - Integer.MIN_VALUE;
            } else {
                d63Var = new d63(this, z80Var);
            }
        } else {
            d63Var = new d63(this, z80Var);
        }
        Object objM9064D = d63Var.f3470c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = d63Var.f3472e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM9064D);
            if (m11892j(be2Var)) {
                return new s63(false, null, null, null, 14, null);
            }
            qd2.m9187b(gc2.DEBUG, "OperationRepo.enqueueAndWait(operation: " + be2Var + ", force: false)");
            String string = UUID.randomUUID().toString();
            string.getClass();
            be2Var.getClass();
            fm2.m3679E(be2Var, TtmlNode.ATTR_ID, string, 12);
            pt4 pt4Var = new pt4();
            ym4.m11704s((qa0) this.f20333v.getValue(), null, new e63(this, be2Var, pt4Var, false, null), 3);
            opRepoAwaitTimeout = ((e60) this.f20328b.m10556a()).getOpRepoAwaitTimeout();
            f63 f63Var = new f63(pt4Var, null);
            d63Var.f3468a = be2Var;
            d63Var.f3469b = opRepoAwaitTimeout;
            d63Var.f3472e = 1;
            objM9064D = q65.m9064D(opRepoAwaitTimeout, f63Var, d63Var);
            if (objM9064D == coroutine_suspended) {
                return coroutine_suspended;
            }
            be2Var2 = be2Var;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            opRepoAwaitTimeout = d63Var.f3469b;
            be2Var2 = d63Var.f3468a;
            AbstractC2425a.m6890b(objM9064D);
        }
        s63 s63Var = (s63) objM9064D;
        if (s63Var != null) {
            return s63Var;
        }
        qd2.m9189d("OperationRepo.enqueueAndWait timed out after " + opRepoAwaitTimeout + " ms: " + be2Var2);
        return new s63(false, null, null, null, 14, null);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0256  */
    /* JADX WARN: Code duplicated, block: B:108:0x025b A[Catch: all -> 0x02c4, TryCatch #4 {all -> 0x02c4, blocks: (B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b), top: B:288:0x0252, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02ac A[Catch: all -> 0x02c4, TryCatch #4 {all -> 0x02c4, blocks: (B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b), top: B:288:0x0252, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02b6 A[Catch: all -> 0x02c4, TryCatch #4 {all -> 0x02c4, blocks: (B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b), top: B:288:0x0252, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d5 A[Catch: all -> 0x02cb, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02dc A[Catch: all -> 0x02cb, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0305 A[Catch: all -> 0x0316, TryCatch #15 {all -> 0x0316, blocks: (B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:307:0x02f6, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0326 A[Catch: all -> 0x0316, LOOP:13: B:141:0x0320->B:143:0x0326, LOOP_END, TryCatch #15 {all -> 0x0316, blocks: (B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:307:0x02f6, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x033a A[Catch: all -> 0x02cb, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x035e A[Catch: all -> 0x02cb, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x03b5 A[Catch: all -> 0x02cb, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x03b9 A[Catch: all -> 0x02cb, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03c2 A[Catch: all -> 0x02cb, TRY_LEAVE, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x03d3 A[Catch: all -> 0x02cb, PHI: r6
  0x03d3: PHI (r6v12 ??) = (r6v46 ??), (r6v47 ??) binds: [B:174:0x03c0, B:179:0x03d0] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x03eb A[Catch: all -> 0x02cb, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x03f6 A[Catch: all -> 0x02cb, LOOP:16: B:183:0x03f0->B:185:0x03f6, LOOP_END, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0412 A[Catch: all -> 0x02cb, LOOP:17: B:187:0x040c->B:189:0x0412, LOOP_END, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0425 A[Catch: all -> 0x02cb, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0438 A[Catch: all -> 0x0474, LOOP:6: B:195:0x0432->B:197:0x0438, LOOP_END, TryCatch #13 {all -> 0x0474, blocks: (B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476), top: B:303:0x0428, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x0480 A[Catch: all -> 0x02cb, TRY_LEAVE, TryCatch #10 {all -> 0x02cb, blocks: (B:190:0x0421, B:192:0x0425, B:193:0x0427, B:201:0x0478, B:203:0x047a, B:204:0x047b, B:205:0x047c, B:207:0x0480, B:102:0x0241, B:103:0x0251, B:120:0x02c8, B:124:0x02ce, B:125:0x02cf, B:128:0x02d5, B:129:0x02db, B:130:0x02dc, B:131:0x02f5, B:145:0x0335, B:147:0x0338, B:148:0x0339, B:149:0x033a, B:150:0x0358, B:152:0x035e, B:154:0x036b, B:155:0x036f, B:157:0x0375, B:159:0x037b, B:160:0x0388, B:168:0x03a8, B:169:0x03a9, B:170:0x03b3, B:171:0x03b4, B:172:0x03b5, B:173:0x03b9, B:175:0x03c2, B:181:0x03d3, B:182:0x03eb, B:183:0x03f0, B:185:0x03f6, B:186:0x0408, B:187:0x040c, B:189:0x0412, B:161:0x0389, B:162:0x0391, B:164:0x0397, B:167:0x03a6, B:104:0x0252, B:109:0x0262, B:110:0x02a6, B:112:0x02ac, B:114:0x02b6, B:116:0x02bb, B:119:0x02c6, B:108:0x025b, B:194:0x0428, B:195:0x0432, B:197:0x0438, B:200:0x0476, B:132:0x02f6, B:133:0x02ff, B:135:0x0305, B:137:0x0312, B:140:0x0318, B:141:0x0320, B:143:0x0326, B:144:0x0333), top: B:299:0x0143, inners: #3, #4, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x049f  */
    /* JADX WARN: Code duplicated, block: B:212:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:218:0x04b2 A[Catch: all -> 0x04c3, TryCatch #2 {all -> 0x04c3, blocks: (B:215:0x04a8, B:216:0x04ac, B:218:0x04b2, B:220:0x04be, B:226:0x04ca, B:227:0x04d4), top: B:284:0x04a8 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x04be A[Catch: all -> 0x04c3, TryCatch #2 {all -> 0x04c3, blocks: (B:215:0x04a8, B:216:0x04ac, B:218:0x04b2, B:220:0x04be, B:226:0x04ca, B:227:0x04d4), top: B:284:0x04a8 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:242:0x0519 A[Catch: all -> 0x052a, TryCatch #9 {all -> 0x052a, blocks: (B:239:0x050f, B:240:0x0513, B:242:0x0519, B:244:0x0525, B:250:0x0531, B:251:0x053b), top: B:297:0x050f }] */
    /* JADX WARN: Code duplicated, block: B:244:0x0525 A[Catch: all -> 0x052a, TryCatch #9 {all -> 0x052a, blocks: (B:239:0x050f, B:240:0x0513, B:242:0x0519, B:244:0x0525, B:250:0x0531, B:251:0x053b), top: B:297:0x050f }] */
    /* JADX WARN: Code duplicated, block: B:247:0x052c  */
    /* JADX WARN: Code duplicated, block: B:280:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x04a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x0252 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x050f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x0428 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x02f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x04ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:0x0531 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x0530 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x0312 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x02ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x036b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0358 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf A[Catch: all -> 0x00e7, TryCatch #7 {all -> 0x00e7, blocks: (B:37:0x00ae, B:39:0x00cf, B:40:0x00d3, B:42:0x00d9, B:45:0x00eb, B:46:0x00ed, B:54:0x010c, B:55:0x010d, B:56:0x0117, B:58:0x011d, B:59:0x0136, B:60:0x0137, B:61:0x0138, B:62:0x0143, B:64:0x0149, B:65:0x0165, B:67:0x016b, B:68:0x0179, B:69:0x017b, B:77:0x01a5, B:79:0x01a7, B:80:0x01a8, B:81:0x01a9, B:83:0x01d3, B:86:0x01dc, B:87:0x01ed, B:89:0x01f3, B:90:0x0200, B:92:0x020a, B:93:0x0212, B:95:0x0218, B:98:0x0224, B:177:0x03cb, B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3, B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:294:0x00ae, inners: #0, #8 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[Catch: all -> 0x00e7, LOOP:3: B:40:0x00d3->B:42:0x00d9, LOOP_END, TryCatch #7 {all -> 0x00e7, blocks: (B:37:0x00ae, B:39:0x00cf, B:40:0x00d3, B:42:0x00d9, B:45:0x00eb, B:46:0x00ed, B:54:0x010c, B:55:0x010d, B:56:0x0117, B:58:0x011d, B:59:0x0136, B:60:0x0137, B:61:0x0138, B:62:0x0143, B:64:0x0149, B:65:0x0165, B:67:0x016b, B:68:0x0179, B:69:0x017b, B:77:0x01a5, B:79:0x01a7, B:80:0x01a8, B:81:0x01a9, B:83:0x01d3, B:86:0x01dc, B:87:0x01ed, B:89:0x01f3, B:90:0x0200, B:92:0x020a, B:93:0x0212, B:95:0x0218, B:98:0x0224, B:177:0x03cb, B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3, B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:294:0x00ae, inners: #0, #8 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa A[Catch: all -> 0x0108, LOOP:4: B:48:0x00f4->B:50:0x00fa, LOOP_END, TryCatch #8 {all -> 0x0108, blocks: (B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:295:0x00ee, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x011d A[Catch: all -> 0x00e7, LOOP:5: B:56:0x0117->B:58:0x011d, LOOP_END, TryCatch #7 {all -> 0x00e7, blocks: (B:37:0x00ae, B:39:0x00cf, B:40:0x00d3, B:42:0x00d9, B:45:0x00eb, B:46:0x00ed, B:54:0x010c, B:55:0x010d, B:56:0x0117, B:58:0x011d, B:59:0x0136, B:60:0x0137, B:61:0x0138, B:62:0x0143, B:64:0x0149, B:65:0x0165, B:67:0x016b, B:68:0x0179, B:69:0x017b, B:77:0x01a5, B:79:0x01a7, B:80:0x01a8, B:81:0x01a9, B:83:0x01d3, B:86:0x01dc, B:87:0x01ed, B:89:0x01f3, B:90:0x0200, B:92:0x020a, B:93:0x0212, B:95:0x0218, B:98:0x0224, B:177:0x03cb, B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3, B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:294:0x00ae, inners: #0, #8 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0146 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:64:0x0149 A[Catch: all -> 0x00e7, TryCatch #7 {all -> 0x00e7, blocks: (B:37:0x00ae, B:39:0x00cf, B:40:0x00d3, B:42:0x00d9, B:45:0x00eb, B:46:0x00ed, B:54:0x010c, B:55:0x010d, B:56:0x0117, B:58:0x011d, B:59:0x0136, B:60:0x0137, B:61:0x0138, B:62:0x0143, B:64:0x0149, B:65:0x0165, B:67:0x016b, B:68:0x0179, B:69:0x017b, B:77:0x01a5, B:79:0x01a7, B:80:0x01a8, B:81:0x01a9, B:83:0x01d3, B:86:0x01dc, B:87:0x01ed, B:89:0x01f3, B:90:0x0200, B:92:0x020a, B:93:0x0212, B:95:0x0218, B:98:0x0224, B:177:0x03cb, B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3, B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:294:0x00ae, inners: #0, #8 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x016b A[Catch: all -> 0x00e7, LOOP:7: B:65:0x0165->B:67:0x016b, LOOP_END, TryCatch #7 {all -> 0x00e7, blocks: (B:37:0x00ae, B:39:0x00cf, B:40:0x00d3, B:42:0x00d9, B:45:0x00eb, B:46:0x00ed, B:54:0x010c, B:55:0x010d, B:56:0x0117, B:58:0x011d, B:59:0x0136, B:60:0x0137, B:61:0x0138, B:62:0x0143, B:64:0x0149, B:65:0x0165, B:67:0x016b, B:68:0x0179, B:69:0x017b, B:77:0x01a5, B:79:0x01a7, B:80:0x01a8, B:81:0x01a9, B:83:0x01d3, B:86:0x01dc, B:87:0x01ed, B:89:0x01f3, B:90:0x0200, B:92:0x020a, B:93:0x0212, B:95:0x0218, B:98:0x0224, B:177:0x03cb, B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3, B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:294:0x00ae, inners: #0, #8 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x018a A[Catch: all -> 0x01a1, LOOP:8: B:71:0x0184->B:73:0x018a, LOOP_END, TryCatch #0 {all -> 0x01a1, blocks: (B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3), top: B:280:0x017c, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a9 A[Catch: all -> 0x00e7, TryCatch #7 {all -> 0x00e7, blocks: (B:37:0x00ae, B:39:0x00cf, B:40:0x00d3, B:42:0x00d9, B:45:0x00eb, B:46:0x00ed, B:54:0x010c, B:55:0x010d, B:56:0x0117, B:58:0x011d, B:59:0x0136, B:60:0x0137, B:61:0x0138, B:62:0x0143, B:64:0x0149, B:65:0x0165, B:67:0x016b, B:68:0x0179, B:69:0x017b, B:77:0x01a5, B:79:0x01a7, B:80:0x01a8, B:81:0x01a9, B:83:0x01d3, B:86:0x01dc, B:87:0x01ed, B:89:0x01f3, B:90:0x0200, B:92:0x020a, B:93:0x0212, B:95:0x0218, B:98:0x0224, B:177:0x03cb, B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3, B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:294:0x00ae, inners: #0, #8 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01d3 A[Catch: all -> 0x00e7, TryCatch #7 {all -> 0x00e7, blocks: (B:37:0x00ae, B:39:0x00cf, B:40:0x00d3, B:42:0x00d9, B:45:0x00eb, B:46:0x00ed, B:54:0x010c, B:55:0x010d, B:56:0x0117, B:58:0x011d, B:59:0x0136, B:60:0x0137, B:61:0x0138, B:62:0x0143, B:64:0x0149, B:65:0x0165, B:67:0x016b, B:68:0x0179, B:69:0x017b, B:77:0x01a5, B:79:0x01a7, B:80:0x01a8, B:81:0x01a9, B:83:0x01d3, B:86:0x01dc, B:87:0x01ed, B:89:0x01f3, B:90:0x0200, B:92:0x020a, B:93:0x0212, B:95:0x0218, B:98:0x0224, B:177:0x03cb, B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3, B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:294:0x00ae, inners: #0, #8 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01da  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f3 A[Catch: all -> 0x00e7, LOOP:9: B:87:0x01ed->B:89:0x01f3, LOOP_END, TryCatch #7 {all -> 0x00e7, blocks: (B:37:0x00ae, B:39:0x00cf, B:40:0x00d3, B:42:0x00d9, B:45:0x00eb, B:46:0x00ed, B:54:0x010c, B:55:0x010d, B:56:0x0117, B:58:0x011d, B:59:0x0136, B:60:0x0137, B:61:0x0138, B:62:0x0143, B:64:0x0149, B:65:0x0165, B:67:0x016b, B:68:0x0179, B:69:0x017b, B:77:0x01a5, B:79:0x01a7, B:80:0x01a8, B:81:0x01a9, B:83:0x01d3, B:86:0x01dc, B:87:0x01ed, B:89:0x01f3, B:90:0x0200, B:92:0x020a, B:93:0x0212, B:95:0x0218, B:98:0x0224, B:177:0x03cb, B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3, B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:294:0x00ae, inners: #0, #8 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x020a A[Catch: all -> 0x00e7, TryCatch #7 {all -> 0x00e7, blocks: (B:37:0x00ae, B:39:0x00cf, B:40:0x00d3, B:42:0x00d9, B:45:0x00eb, B:46:0x00ed, B:54:0x010c, B:55:0x010d, B:56:0x0117, B:58:0x011d, B:59:0x0136, B:60:0x0137, B:61:0x0138, B:62:0x0143, B:64:0x0149, B:65:0x0165, B:67:0x016b, B:68:0x0179, B:69:0x017b, B:77:0x01a5, B:79:0x01a7, B:80:0x01a8, B:81:0x01a9, B:83:0x01d3, B:86:0x01dc, B:87:0x01ed, B:89:0x01f3, B:90:0x0200, B:92:0x020a, B:93:0x0212, B:95:0x0218, B:98:0x0224, B:177:0x03cb, B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3, B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:294:0x00ae, inners: #0, #8 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0218 A[Catch: all -> 0x00e7, TryCatch #7 {all -> 0x00e7, blocks: (B:37:0x00ae, B:39:0x00cf, B:40:0x00d3, B:42:0x00d9, B:45:0x00eb, B:46:0x00ed, B:54:0x010c, B:55:0x010d, B:56:0x0117, B:58:0x011d, B:59:0x0136, B:60:0x0137, B:61:0x0138, B:62:0x0143, B:64:0x0149, B:65:0x0165, B:67:0x016b, B:68:0x0179, B:69:0x017b, B:77:0x01a5, B:79:0x01a7, B:80:0x01a8, B:81:0x01a9, B:83:0x01d3, B:86:0x01dc, B:87:0x01ed, B:89:0x01f3, B:90:0x0200, B:92:0x020a, B:93:0x0212, B:95:0x0218, B:98:0x0224, B:177:0x03cb, B:70:0x017c, B:71:0x0184, B:73:0x018a, B:76:0x01a3, B:47:0x00ee, B:48:0x00f4, B:50:0x00fa, B:53:0x010a), top: B:294:0x00ae, inners: #0, #8 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:149:0x033a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:181:0x03d3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0149, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x01a9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [z53] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [z53] */
    /* JADX WARN: Type inference failed for: r6v12, types: [z53] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [z53] */
    /* JADX WARN: Type inference failed for: r6v15, types: [z53] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [z53] */
    /* JADX WARN: Type inference failed for: r6v29, types: [z53] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v35, types: [z53] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: f */
    public final Object m11888f(ArrayList arrayList, z80 z80Var) throws Throwable {
        g63 g63Var;
        ?? r6;
        List list;
        C3077c c3077c;
        z53 z53Var;
        ArrayList arrayList2;
        Object obj;
        ?? r7;
        vt0 vt0Var;
        Iterator it;
        Iterator it2;
        z53 z53Var2;
        boolean zM9629c;
        boolean zM7966a;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Iterator it3;
        long jElapsedRealtime;
        e60 e60Var;
        Integer num;
        int iIntValue;
        long jMin;
        Iterator it4;
        Iterator it5;
        int i;
        z53 z53Var3;
        long jMin2;
        long jMax;
        long j;
        int i2;
        Iterator it6;
        ?? r10;
        long opRepoPostCreateDelay;
        ?? r2;
        List list2;
        Iterator it7;
        Iterator it8;
        ?? r8;
        be2 be2Var;
        ArrayList arrayList5;
        Iterator it9;
        v53 v53Var;
        be2 be2Var2;
        Iterator it10;
        v53 v53Var2;
        be2 be2Var3;
        if (z80Var instanceof g63) {
            g63Var = (g63) z80Var;
            int i3 = g63Var.f5660v;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                g63Var.f5660v = i3 - Integer.MIN_VALUE;
            } else {
                g63Var = new g63(this, z80Var);
            }
        } else {
            g63Var = new g63(this, z80Var);
        }
        Object obj2 = g63Var.f5658e;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i4 = g63Var.f5660v;
        if (i4 != 0) {
            if (i4 == 1) {
                arrayList2 = g63Var.f5657d;
                C3077c c3077c2 = g63Var.f5656c;
                List list3 = g63Var.f5655b;
                z53 z53Var4 = g63Var.f5654a;
                try {
                    AbstractC2425a.m6890b(obj2);
                    c3077c = c3077c2;
                    list = list3;
                    z53Var = z53Var4;
                    obj = obj2;
                    r7 = z53Var4;
                    try {
                        vt0Var = (vt0) obj;
                        String str = "OperationRepo: execute response = " + vt0Var.f17850a;
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.DEBUG, str, null);
                        if (vt0Var.f17851b != null) {
                            it7 = list.iterator();
                            while (it7.hasNext()) {
                                ((C3077c) it7.next()).f20340a.mo397H(vt0Var.f17851b);
                            }
                            synchronized (z53Var.f20335x) {
                                try {
                                    it8 = z53Var.f20335x.iterator();
                                    r8 = r7;
                                    while (it8.hasNext()) {
                                        v53 v53Var3 = ((C3077c) it8.next()).f20340a;
                                        Map map = vt0Var.f17851b;
                                        v53Var3.mo397H(map);
                                        r8 = map;
                                    }
                                    Unit unit = Unit.INSTANCE;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            r7 = r8;
                            for (String str2 : vt0Var.f17851b.values()) {
                                xs2 xs2Var = z53Var.f20330d;
                                str2.getClass();
                                LinkedHashMap linkedHashMap = xs2Var.f19155b;
                                Long lValueOf = Long.valueOf(System.currentTimeMillis());
                                linkedHashMap.put(str2, lValueOf);
                                r7 = lValueOf;
                            }
                        }
                        try {
                            switch (a63.f109a[vt0Var.f17850a.ordinal()]) {
                                case 1:
                                    r7 = z53Var;
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        r7.f20327a.m7280l(((C3077c) it.next()).f20340a.getId(), "NORMAL");
                                    }
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        ((C3077c) it2.next()).m11894a(i15.m4790v(vt0Var, true));
                                    }
                                    if (vt0Var.f17852c != null) {
                                        synchronized (r7.f20335x) {
                                            try {
                                                for (v53 v53Var4 : h10.m4376R0(vt0Var.f17852c)) {
                                                    String string = UUID.randomUUID().toString();
                                                    string.getClass();
                                                    v53Var4.getClass();
                                                    fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string, 12);
                                                    C3077c c3077c3 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                                    r7.f20335x.add(0, c3077c3);
                                                    dc0.m2965F(r7.f20327a, c3077c3.f20340a);
                                                }
                                                Unit unit2 = Unit.INSTANCE;
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    }
                                    if (vt0Var.f17851b != null) {
                                        opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                        g63Var.f5654a = r7;
                                        g63Var.f5655b = list;
                                        g63Var.f5656c = null;
                                        g63Var.f5657d = null;
                                        g63Var.f5660v = 2;
                                        if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                            r2 = r7;
                                            list2 = list;
                                            list = list2;
                                            r10 = r2;
                                        }
                                        return coroutine_suspended;
                                    }
                                    r10 = r7;
                                    arrayList5 = r10.f20335x;
                                    synchronized (arrayList5) {
                                        it10 = list.iterator();
                                        while (it10.hasNext()) {
                                            v53Var2 = ((C3077c) it10.next()).f20340a;
                                            if (v53Var2 instanceof be2) {
                                                be2Var3 = (be2) v53Var2;
                                            } else {
                                                be2Var3 = null;
                                            }
                                            if (be2Var3 == null) {
                                                r10.f20336y.remove(be2Var3.getOnesignalId());
                                            }
                                        }
                                        Unit unit3 = Unit.INSTANCE;
                                        break;
                                    }
                                    break;
                                case 2:
                                    z53Var2 = z53Var;
                                    zM9629c = z53Var2.f20332f.m9629c();
                                    r7 = z53Var2;
                                    if (zM9629c) {
                                        zM7966a = o63.m7966a(z53Var2, c3077c, list, z53Var2.f20331e, z53Var2.f20332f.m9628a(), vt0Var);
                                        r7 = z53Var2;
                                        r7 = r7;
                                        if (!zM7966a) {
                                            qd2.m9189d("Operation execution failed without retry: " + arrayList2);
                                            r7.m11885c(list, vt0Var);
                                        }
                                    } else {
                                        qd2.m9189d("Operation execution failed without retry: " + arrayList2);
                                        r7.m11885c(list, vt0Var);
                                    }
                                    if (vt0Var.f17852c != null) {
                                        synchronized (r7.f20335x) {
                                            while (r0.hasNext()) {
                                                String string2 = UUID.randomUUID().toString();
                                                string2.getClass();
                                                v53Var4.getClass();
                                                fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string2, 12);
                                                C3077c c3077c4 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                                r7.f20335x.add(0, c3077c4);
                                                dc0.m2965F(r7.f20327a, c3077c4.f20340a);
                                            }
                                            Unit unit4 = Unit.INSTANCE;
                                        }
                                    }
                                    if (vt0Var.f17851b != null) {
                                        opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                        g63Var.f5654a = r7;
                                        g63Var.f5655b = list;
                                        g63Var.f5656c = null;
                                        g63Var.f5657d = null;
                                        g63Var.f5660v = 2;
                                        if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                            r2 = r7;
                                            list2 = list;
                                            list = list2;
                                            r10 = r2;
                                        }
                                        return coroutine_suspended;
                                    }
                                    r10 = r7;
                                    arrayList5 = r10.f20335x;
                                    synchronized (arrayList5) {
                                        it10 = list.iterator();
                                        while (it10.hasNext()) {
                                            v53Var2 = ((C3077c) it10.next()).f20340a;
                                            if (v53Var2 instanceof be2) {
                                                be2Var3 = (be2) v53Var2;
                                            } else {
                                                be2Var3 = null;
                                            }
                                            if (be2Var3 == null) {
                                                r10.f20336y.remove(be2Var3.getOnesignalId());
                                            }
                                        }
                                        Unit unit5 = Unit.INSTANCE;
                                        break;
                                    }
                                    break;
                                case 3:
                                case 4:
                                    r7 = z53Var;
                                    qd2.m9189d("Operation execution failed without retry: " + arrayList2);
                                    arrayList3 = new ArrayList();
                                    for (Object obj3 : list) {
                                        if (!nz1.m7903b((C3077c) obj3, c3077c)) {
                                            arrayList3.add(obj3);
                                        }
                                    }
                                    if ((c3077c.f20340a instanceof be2) || arrayList3.isEmpty()) {
                                        r7.m11885c(list, vt0Var);
                                    } else {
                                        r7.f20327a.m7280l(c3077c.f20340a.getId(), "NORMAL");
                                        synchronized (r7.f20335x) {
                                            try {
                                                Iterator it11 = h10.m4376R0(arrayList3).iterator();
                                                while (it11.hasNext()) {
                                                    r7.f20335x.add(0, (C3077c) it11.next());
                                                }
                                                Unit unit6 = Unit.INSTANCE;
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                        c3077c.m11894a(i15.m4790v(vt0Var, false));
                                    }
                                    if (vt0Var.f17852c != null) {
                                        synchronized (r7.f20335x) {
                                            while (r0.hasNext()) {
                                                String string3 = UUID.randomUUID().toString();
                                                string3.getClass();
                                                v53Var4.getClass();
                                                fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string3, 12);
                                                C3077c c3077c5 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                                r7.f20335x.add(0, c3077c5);
                                                dc0.m2965F(r7.f20327a, c3077c5.f20340a);
                                            }
                                            Unit unit7 = Unit.INSTANCE;
                                        }
                                    }
                                    if (vt0Var.f17851b != null) {
                                        opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                        g63Var.f5654a = r7;
                                        g63Var.f5655b = list;
                                        g63Var.f5656c = null;
                                        g63Var.f5657d = null;
                                        g63Var.f5660v = 2;
                                        if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                            r2 = r7;
                                            list2 = list;
                                            list = list2;
                                            r10 = r2;
                                        }
                                        return coroutine_suspended;
                                    }
                                    r10 = r7;
                                    arrayList5 = r10.f20335x;
                                    synchronized (arrayList5) {
                                        it10 = list.iterator();
                                        while (it10.hasNext()) {
                                            v53Var2 = ((C3077c) it10.next()).f20340a;
                                            if (v53Var2 instanceof be2) {
                                                be2Var3 = (be2) v53Var2;
                                            } else {
                                                be2Var3 = null;
                                            }
                                            if (be2Var3 == null) {
                                                r10.f20336y.remove(be2Var3.getOnesignalId());
                                            }
                                        }
                                        Unit unit8 = Unit.INSTANCE;
                                        break;
                                    }
                                    break;
                                case 5:
                                    r7 = z53Var;
                                    r7.f20327a.m7280l(c3077c.f20340a.getId(), "NORMAL");
                                    c3077c.m11894a(i15.m4790v(vt0Var, true));
                                    synchronized (r7.f20335x) {
                                        try {
                                            arrayList4 = new ArrayList();
                                            for (Object obj4 : list) {
                                                if (!nz1.m7903b((C3077c) obj4, c3077c)) {
                                                    arrayList4.add(obj4);
                                                }
                                            }
                                            it3 = h10.m4376R0(arrayList4).iterator();
                                            while (it3.hasNext()) {
                                                r7.f20335x.add(0, (C3077c) it3.next());
                                            }
                                            Unit unit9 = Unit.INSTANCE;
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                    if (vt0Var.f17852c != null) {
                                        synchronized (r7.f20335x) {
                                            while (r0.hasNext()) {
                                                String string4 = UUID.randomUUID().toString();
                                                string4.getClass();
                                                v53Var4.getClass();
                                                fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string4, 12);
                                                C3077c c3077c6 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                                r7.f20335x.add(0, c3077c6);
                                                dc0.m2965F(r7.f20327a, c3077c6.f20340a);
                                            }
                                            Unit unit10 = Unit.INSTANCE;
                                        }
                                    }
                                    if (vt0Var.f17851b != null) {
                                        opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                        g63Var.f5654a = r7;
                                        g63Var.f5655b = list;
                                        g63Var.f5656c = null;
                                        g63Var.f5657d = null;
                                        g63Var.f5660v = 2;
                                        if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                            r2 = r7;
                                            list2 = list;
                                            list = list2;
                                            r10 = r2;
                                        }
                                        return coroutine_suspended;
                                    }
                                    r10 = r7;
                                    arrayList5 = r10.f20335x;
                                    synchronized (arrayList5) {
                                        it10 = list.iterator();
                                        while (it10.hasNext()) {
                                            v53Var2 = ((C3077c) it10.next()).f20340a;
                                            if (v53Var2 instanceof be2) {
                                                be2Var3 = (be2) v53Var2;
                                            } else {
                                                be2Var3 = null;
                                            }
                                            if (be2Var3 == null) {
                                                r10.f20336y.remove(be2Var3.getOnesignalId());
                                            }
                                        }
                                        Unit unit11 = Unit.INSTANCE;
                                        break;
                                    }
                                    break;
                                case 6:
                                    qd2.m9188c(gc2.INFO, "Operation execution failed, retrying: " + arrayList2, null);
                                    mp1 mp1Var = z53Var.f20329c;
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                    e60Var = (e60) z53Var.f20328b.m10556a();
                                    TimeUnit timeUnit = TimeUnit.SECONDS;
                                    num = vt0Var.f17853d;
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    jMin = Math.min(timeUnit.toMillis(iIntValue), e60Var.getMaxRetryAfter());
                                    it4 = list.iterator();
                                    while (it4.hasNext()) {
                                        ((C3077c) it4.next()).f20342c++;
                                    }
                                    it5 = list.iterator();
                                    if (it5.hasNext()) {
                                        throw new NoSuchElementException();
                                    }
                                    i = ((C3077c) it5.next()).f20342c;
                                    while (it5.hasNext()) {
                                        i2 = ((C3077c) it5.next()).f20342c;
                                        if (i < i2) {
                                            i = i2;
                                        }
                                    }
                                    z53Var3 = z53Var;
                                    try {
                                        r7 = z53Var3;
                                        jMin2 = (long) (Math.min(e60Var.getOpRepoBaseFailRetryBackoff() << Math.min(i - 1, 20), e60Var.getOpRepoMaxFailRetryBackoff()) * ((Number) r7.f20324C.invoke()).doubleValue());
                                        synchronized (r7.f20335x) {
                                            try {
                                                if (r7.f20323B) {
                                                    jMax = 0;
                                                } else {
                                                    jMax = Math.max(jMin2, jMin);
                                                }
                                                qd2.m9188c(gc2.DEBUG, "OperationRepo: retry #" + i + " of " + arrayList2 + " in " + jMax + " ms (backoff: " + jMin2 + " ms, Retry-After: " + jMin + " ms)", null);
                                                for (C3077c c3077c7 : h10.m4376R0(list)) {
                                                    if (jMax > 0) {
                                                        j = jElapsedRealtime + jMax;
                                                    } else {
                                                        j = 0;
                                                    }
                                                    c3077c7.f20343d = j;
                                                    r7.f20335x.add(0, c3077c7);
                                                }
                                                Unit unit12 = Unit.INSTANCE;
                                            } catch (Throwable th5) {
                                                throw th5;
                                            }
                                        }
                                        if (vt0Var.f17852c != null) {
                                            synchronized (r7.f20335x) {
                                                while (r0.hasNext()) {
                                                    String string5 = UUID.randomUUID().toString();
                                                    string5.getClass();
                                                    v53Var4.getClass();
                                                    fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string5, 12);
                                                    C3077c c3077c8 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                                    r7.f20335x.add(0, c3077c8);
                                                    dc0.m2965F(r7.f20327a, c3077c8.f20340a);
                                                }
                                                Unit unit13 = Unit.INSTANCE;
                                            }
                                        }
                                        if (vt0Var.f17851b != null) {
                                            opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                            g63Var.f5654a = r7;
                                            g63Var.f5655b = list;
                                            g63Var.f5656c = null;
                                            g63Var.f5657d = null;
                                            g63Var.f5660v = 2;
                                            if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                                r2 = r7;
                                                list2 = list;
                                                list = list2;
                                                r10 = r2;
                                            }
                                            return coroutine_suspended;
                                        }
                                        r10 = r7;
                                        arrayList5 = r10.f20335x;
                                        synchronized (arrayList5) {
                                            it10 = list.iterator();
                                            while (it10.hasNext()) {
                                                v53Var2 = ((C3077c) it10.next()).f20340a;
                                                if (v53Var2 instanceof be2) {
                                                    be2Var3 = (be2) v53Var2;
                                                } else {
                                                    be2Var3 = null;
                                                }
                                                if (be2Var3 == null) {
                                                    r10.f20336y.remove(be2Var3.getOnesignalId());
                                                }
                                            }
                                            Unit unit14 = Unit.INSTANCE;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        r6 = z53Var3;
                                        qd2.m9188c(gc2.ERROR, "Error attempting to execute operation: " + list, th);
                                        be2Var = null;
                                        r6.m11885c(list, null);
                                        arrayList5 = r6.f20335x;
                                        synchronized (arrayList5) {
                                            it9 = list.iterator();
                                            while (it9.hasNext()) {
                                                v53Var = ((C3077c) it9.next()).f20340a;
                                                if (v53Var instanceof be2) {
                                                    be2Var2 = (be2) v53Var;
                                                } else {
                                                    be2Var2 = null;
                                                }
                                                if (be2Var2 != null) {
                                                    r6.f20336y.remove(be2Var2.getOnesignalId());
                                                }
                                            }
                                            Unit unit15 = Unit.INSTANCE;
                                        }
                                    }
                                    break;
                                    break;
                                case 7:
                                    qd2.m9188c(gc2.ERROR, "Operation execution failed with eventual retry, pausing the operation repo: " + arrayList2, null);
                                    z53Var.f20322A = true;
                                    it6 = list.iterator();
                                    while (it6.hasNext()) {
                                        ((C3077c) it6.next()).m11894a(i15.m4790v(vt0Var, false));
                                    }
                                    synchronized (z53Var.f20335x) {
                                        try {
                                            for (C3077c c3077c9 : h10.m4376R0(list)) {
                                                z53Var.f20335x.add(0, new C3077c(c3077c9.f20340a, null, c3077c9.f20341b, c3077c9.f20342c));
                                            }
                                            Unit unit16 = Unit.INSTANCE;
                                        } catch (Throwable th7) {
                                            throw th7;
                                        }
                                    }
                                default:
                                    r7 = z53Var;
                                    if (vt0Var.f17852c != null) {
                                        synchronized (r7.f20335x) {
                                            while (r0.hasNext()) {
                                                String string6 = UUID.randomUUID().toString();
                                                string6.getClass();
                                                v53Var4.getClass();
                                                fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string6, 12);
                                                C3077c c3077c10 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                                r7.f20335x.add(0, c3077c10);
                                                dc0.m2965F(r7.f20327a, c3077c10.f20340a);
                                            }
                                            Unit unit17 = Unit.INSTANCE;
                                        }
                                    }
                                    if (vt0Var.f17851b != null) {
                                        opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                        g63Var.f5654a = r7;
                                        g63Var.f5655b = list;
                                        g63Var.f5656c = null;
                                        g63Var.f5657d = null;
                                        g63Var.f5660v = 2;
                                        if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                            r2 = r7;
                                            list2 = list;
                                            list = list2;
                                            r10 = r2;
                                        }
                                        return coroutine_suspended;
                                    }
                                    r10 = r7;
                                    arrayList5 = r10.f20335x;
                                    synchronized (arrayList5) {
                                        it10 = list.iterator();
                                        while (it10.hasNext()) {
                                            v53Var2 = ((C3077c) it10.next()).f20340a;
                                            if (v53Var2 instanceof be2) {
                                                be2Var3 = (be2) v53Var2;
                                            } else {
                                                be2Var3 = null;
                                            }
                                            if (be2Var3 == null) {
                                                r10.f20336y.remove(be2Var3.getOnesignalId());
                                            }
                                        }
                                        Unit unit18 = Unit.INSTANCE;
                                        break;
                                    }
                                    break;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            r6 = r7;
                            qd2.m9188c(gc2.ERROR, "Error attempting to execute operation: " + list, th);
                            be2Var = null;
                            r6.m11885c(list, null);
                            arrayList5 = r6.f20335x;
                            synchronized (arrayList5) {
                                it9 = list.iterator();
                                while (it9.hasNext()) {
                                    v53Var = ((C3077c) it9.next()).f20340a;
                                    if (v53Var instanceof be2) {
                                        be2Var2 = (be2) v53Var;
                                    } else {
                                        be2Var2 = null;
                                    }
                                    if (be2Var2 != null) {
                                        r6.f20336y.remove(be2Var2.getOnesignalId());
                                    }
                                }
                                Unit unit19 = Unit.INSTANCE;
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        r6 = z53Var;
                        qd2.m9188c(gc2.ERROR, "Error attempting to execute operation: " + list, th);
                        be2Var = null;
                        r6.m11885c(list, null);
                        arrayList5 = r6.f20335x;
                        synchronized (arrayList5) {
                            it9 = list.iterator();
                            while (it9.hasNext()) {
                                v53Var = ((C3077c) it9.next()).f20340a;
                                if (v53Var instanceof be2) {
                                    be2Var2 = (be2) v53Var;
                                } else {
                                    be2Var2 = null;
                                }
                                if (be2Var2 != null) {
                                    r6.f20336y.remove(be2Var2.getOnesignalId());
                                }
                            }
                            Unit unit110 = Unit.INSTANCE;
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                    list = list3;
                    r6 = z53Var4;
                }
            } else {
                if (i4 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list2 = g63Var.f5655b;
                z53 z53Var5 = g63Var.f5654a;
                try {
                    AbstractC2425a.m6890b(obj2);
                    r2 = z53Var5;
                    list = list2;
                    r10 = r2;
                    arrayList5 = r10.f20335x;
                    synchronized (arrayList5) {
                        try {
                            it10 = list.iterator();
                            while (it10.hasNext()) {
                                v53Var2 = ((C3077c) it10.next()).f20340a;
                                if (v53Var2 instanceof be2) {
                                    be2Var3 = (be2) v53Var2;
                                } else {
                                    be2Var3 = null;
                                }
                                if (be2Var3 == null) {
                                    r10.f20336y.remove(be2Var3.getOnesignalId());
                                }
                            }
                            Unit unit111 = Unit.INSTANCE;
                        } catch (Throwable th11) {
                            throw th11;
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    list = list2;
                    r6 = z53Var5;
                    qd2.m9188c(gc2.ERROR, "Error attempting to execute operation: " + list, th);
                    be2Var = null;
                    try {
                        r6.m11885c(list, null);
                        arrayList5 = r6.f20335x;
                        synchronized (arrayList5) {
                            try {
                                it9 = list.iterator();
                                while (it9.hasNext()) {
                                    v53Var = ((C3077c) it9.next()).f20340a;
                                    if (v53Var instanceof be2) {
                                        be2Var2 = (be2) v53Var;
                                    } else {
                                        be2Var2 = null;
                                    }
                                    if (be2Var2 != null) {
                                        r6.f20336y.remove(be2Var2.getOnesignalId());
                                    }
                                }
                                Unit unit112 = Unit.INSTANCE;
                            } catch (Throwable th13) {
                                throw th13;
                            }
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        synchronized (r6.f20335x) {
                            try {
                                Iterator it12 = list.iterator();
                                while (it12.hasNext()) {
                                    v53 v53Var5 = ((C3077c) it12.next()).f20340a;
                                    be2 be2Var4 = v53Var5 instanceof be2 ? (be2) v53Var5 : be2Var;
                                    if (be2Var4 != null) {
                                        r6.f20336y.remove(be2Var4.getOnesignalId());
                                    }
                                }
                                Unit unit20 = Unit.INSTANCE;
                            } catch (Throwable th15) {
                                throw th15;
                            }
                        }
                        throw th;
                    }
                }
            }
            try {
                qd2.m9188c(gc2.ERROR, "Error attempting to execute operation: " + list, th);
                be2Var = null;
                r6.m11885c(list, null);
                arrayList5 = r6.f20335x;
                synchronized (arrayList5) {
                    it9 = list.iterator();
                    while (it9.hasNext()) {
                        v53Var = ((C3077c) it9.next()).f20340a;
                        if (v53Var instanceof be2) {
                            be2Var2 = (be2) v53Var;
                        } else {
                            be2Var2 = null;
                        }
                        if (be2Var2 != null) {
                            r6.f20336y.remove(be2Var2.getOnesignalId());
                        }
                    }
                    Unit unit113 = Unit.INSTANCE;
                }
            } catch (Throwable th16) {
                th = th16;
                be2Var = null;
            }
        } else {
            AbstractC2425a.m6890b(obj2);
            try {
                C3077c c3077c11 = (C3077c) h10.m4361C0(arrayList);
                bo1 bo1Var = (bo1) this.f20334w.get(c3077c11.f20340a.getName());
                if (bo1Var == null) {
                    throw new Exception("Could not find executor for operation " + c3077c11.f20340a.getName());
                }
                ArrayList arrayList6 = new ArrayList(j10.m6215t0(arrayList, 10));
                Iterator it13 = arrayList.iterator();
                while (it13.hasNext()) {
                    arrayList6.add(((C3077c) it13.next()).f20340a);
                }
                g63Var.f5654a = this;
                g63Var.f5655b = arrayList;
                g63Var.f5656c = c3077c11;
                g63Var.f5657d = arrayList6;
                g63Var.f5660v = 1;
                Object objMo1429a = bo1Var.mo1429a(arrayList6, g63Var);
                if (objMo1429a != coroutine_suspended) {
                    c3077c = c3077c11;
                    z53Var = this;
                    list = arrayList;
                    arrayList2 = arrayList6;
                    obj = objMo1429a;
                    r7 = objMo1429a;
                    vt0Var = (vt0) obj;
                    String str3 = "OperationRepo: execute response = " + vt0Var.f17850a;
                    qd2 qd2Var2 = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, str3, null);
                    if (vt0Var.f17851b != null) {
                        it7 = list.iterator();
                        while (it7.hasNext()) {
                            ((C3077c) it7.next()).f20340a.mo397H(vt0Var.f17851b);
                        }
                        synchronized (z53Var.f20335x) {
                            it8 = z53Var.f20335x.iterator();
                            r8 = r7;
                            while (it8.hasNext()) {
                                v53 v53Var6 = ((C3077c) it8.next()).f20340a;
                                Map map2 = vt0Var.f17851b;
                                v53Var6.mo397H(map2);
                                r8 = map2;
                            }
                            Unit unit21 = Unit.INSTANCE;
                            r7 = r8;
                            while (r0.hasNext()) {
                                xs2 xs2Var2 = z53Var.f20330d;
                                str2.getClass();
                                LinkedHashMap linkedHashMap2 = xs2Var2.f19155b;
                                Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
                                linkedHashMap2.put(str2, lValueOf2);
                                r7 = lValueOf2;
                            }
                        }
                    }
                    switch (a63.f109a[vt0Var.f17850a.ordinal()]) {
                        case 1:
                            r7 = z53Var;
                            it = list.iterator();
                            while (it.hasNext()) {
                                r7.f20327a.m7280l(((C3077c) it.next()).f20340a.getId(), "NORMAL");
                            }
                            it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((C3077c) it2.next()).m11894a(i15.m4790v(vt0Var, true));
                            }
                            if (vt0Var.f17852c != null) {
                                synchronized (r7.f20335x) {
                                    while (r0.hasNext()) {
                                        String string7 = UUID.randomUUID().toString();
                                        string7.getClass();
                                        v53Var4.getClass();
                                        fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string7, 12);
                                        C3077c c3077c12 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                        r7.f20335x.add(0, c3077c12);
                                        dc0.m2965F(r7.f20327a, c3077c12.f20340a);
                                    }
                                    Unit unit114 = Unit.INSTANCE;
                                }
                            }
                            if (vt0Var.f17851b != null) {
                                opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                g63Var.f5654a = r7;
                                g63Var.f5655b = list;
                                g63Var.f5656c = null;
                                g63Var.f5657d = null;
                                g63Var.f5660v = 2;
                                if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                    r2 = r7;
                                    list2 = list;
                                    list = list2;
                                    r10 = r2;
                                }
                            } else {
                                r10 = r7;
                            }
                            arrayList5 = r10.f20335x;
                            synchronized (arrayList5) {
                                it10 = list.iterator();
                                while (it10.hasNext()) {
                                    v53Var2 = ((C3077c) it10.next()).f20340a;
                                    if (v53Var2 instanceof be2) {
                                        be2Var3 = (be2) v53Var2;
                                    } else {
                                        be2Var3 = null;
                                    }
                                    if (be2Var3 == null) {
                                        r10.f20336y.remove(be2Var3.getOnesignalId());
                                    }
                                }
                                Unit unit115 = Unit.INSTANCE;
                                break;
                            }
                            break;
                        case 2:
                            z53Var2 = z53Var;
                            zM9629c = z53Var2.f20332f.m9629c();
                            r7 = z53Var2;
                            if (zM9629c) {
                                zM7966a = o63.m7966a(z53Var2, c3077c, list, z53Var2.f20331e, z53Var2.f20332f.m9628a(), vt0Var);
                                r7 = z53Var2;
                                r7 = r7;
                                if (!zM7966a) {
                                    qd2.m9189d("Operation execution failed without retry: " + arrayList2);
                                    r7.m11885c(list, vt0Var);
                                }
                            } else {
                                qd2.m9189d("Operation execution failed without retry: " + arrayList2);
                                r7.m11885c(list, vt0Var);
                            }
                            if (vt0Var.f17852c != null) {
                                synchronized (r7.f20335x) {
                                    while (r0.hasNext()) {
                                        String string8 = UUID.randomUUID().toString();
                                        string8.getClass();
                                        v53Var4.getClass();
                                        fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string8, 12);
                                        C3077c c3077c13 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                        r7.f20335x.add(0, c3077c13);
                                        dc0.m2965F(r7.f20327a, c3077c13.f20340a);
                                    }
                                    Unit unit116 = Unit.INSTANCE;
                                }
                            }
                            if (vt0Var.f17851b != null) {
                                opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                g63Var.f5654a = r7;
                                g63Var.f5655b = list;
                                g63Var.f5656c = null;
                                g63Var.f5657d = null;
                                g63Var.f5660v = 2;
                                if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                    r2 = r7;
                                    list2 = list;
                                    list = list2;
                                    r10 = r2;
                                }
                            } else {
                                r10 = r7;
                            }
                            arrayList5 = r10.f20335x;
                            synchronized (arrayList5) {
                                it10 = list.iterator();
                                while (it10.hasNext()) {
                                    v53Var2 = ((C3077c) it10.next()).f20340a;
                                    if (v53Var2 instanceof be2) {
                                        be2Var3 = (be2) v53Var2;
                                    } else {
                                        be2Var3 = null;
                                    }
                                    if (be2Var3 == null) {
                                        r10.f20336y.remove(be2Var3.getOnesignalId());
                                    }
                                }
                                Unit unit117 = Unit.INSTANCE;
                                break;
                            }
                            break;
                        case 3:
                        case 4:
                            r7 = z53Var;
                            qd2.m9189d("Operation execution failed without retry: " + arrayList2);
                            arrayList3 = new ArrayList();
                            while (r1.hasNext()) {
                                if (!nz1.m7903b((C3077c) obj3, c3077c)) {
                                    arrayList3.add(obj3);
                                }
                            }
                            if (c3077c.f20340a instanceof be2) {
                                r7.m11885c(list, vt0Var);
                                if (vt0Var.f17852c != null) {
                                    synchronized (r7.f20335x) {
                                        while (r0.hasNext()) {
                                            String string9 = UUID.randomUUID().toString();
                                            string9.getClass();
                                            v53Var4.getClass();
                                            fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string9, 12);
                                            C3077c c3077c14 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                            r7.f20335x.add(0, c3077c14);
                                            dc0.m2965F(r7.f20327a, c3077c14.f20340a);
                                        }
                                        Unit unit118 = Unit.INSTANCE;
                                    }
                                }
                                if (vt0Var.f17851b != null) {
                                    opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                    g63Var.f5654a = r7;
                                    g63Var.f5655b = list;
                                    g63Var.f5656c = null;
                                    g63Var.f5657d = null;
                                    g63Var.f5660v = 2;
                                    if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                        r2 = r7;
                                        list2 = list;
                                        list = list2;
                                        r10 = r2;
                                    }
                                } else {
                                    r10 = r7;
                                }
                                arrayList5 = r10.f20335x;
                                synchronized (arrayList5) {
                                    it10 = list.iterator();
                                    while (it10.hasNext()) {
                                        v53Var2 = ((C3077c) it10.next()).f20340a;
                                        if (v53Var2 instanceof be2) {
                                            be2Var3 = (be2) v53Var2;
                                        } else {
                                            be2Var3 = null;
                                        }
                                        if (be2Var3 == null) {
                                            r10.f20336y.remove(be2Var3.getOnesignalId());
                                        }
                                    }
                                    Unit unit119 = Unit.INSTANCE;
                                }
                            } else {
                                r7.m11885c(list, vt0Var);
                                if (vt0Var.f17852c != null) {
                                    synchronized (r7.f20335x) {
                                        while (r0.hasNext()) {
                                            String string10 = UUID.randomUUID().toString();
                                            string10.getClass();
                                            v53Var4.getClass();
                                            fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string10, 12);
                                            C3077c c3077c15 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                            r7.f20335x.add(0, c3077c15);
                                            dc0.m2965F(r7.f20327a, c3077c15.f20340a);
                                        }
                                        Unit unit1110 = Unit.INSTANCE;
                                    }
                                }
                                if (vt0Var.f17851b != null) {
                                    opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                    g63Var.f5654a = r7;
                                    g63Var.f5655b = list;
                                    g63Var.f5656c = null;
                                    g63Var.f5657d = null;
                                    g63Var.f5660v = 2;
                                    if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                        r2 = r7;
                                        list2 = list;
                                        list = list2;
                                        r10 = r2;
                                    }
                                } else {
                                    r10 = r7;
                                }
                                arrayList5 = r10.f20335x;
                                synchronized (arrayList5) {
                                    it10 = list.iterator();
                                    while (it10.hasNext()) {
                                        v53Var2 = ((C3077c) it10.next()).f20340a;
                                        if (v53Var2 instanceof be2) {
                                            be2Var3 = (be2) v53Var2;
                                        } else {
                                            be2Var3 = null;
                                        }
                                        if (be2Var3 == null) {
                                            r10.f20336y.remove(be2Var3.getOnesignalId());
                                        }
                                    }
                                    Unit unit1111 = Unit.INSTANCE;
                                }
                            }
                            break;
                        case 5:
                            r7 = z53Var;
                            r7.f20327a.m7280l(c3077c.f20340a.getId(), "NORMAL");
                            c3077c.m11894a(i15.m4790v(vt0Var, true));
                            synchronized (r7.f20335x) {
                                arrayList4 = new ArrayList();
                                while (r2.hasNext()) {
                                    if (!nz1.m7903b((C3077c) obj4, c3077c)) {
                                        arrayList4.add(obj4);
                                    }
                                }
                                it3 = h10.m4376R0(arrayList4).iterator();
                                while (it3.hasNext()) {
                                    r7.f20335x.add(0, (C3077c) it3.next());
                                }
                                Unit unit22 = Unit.INSTANCE;
                                if (vt0Var.f17852c != null) {
                                    synchronized (r7.f20335x) {
                                        while (r0.hasNext()) {
                                            String string11 = UUID.randomUUID().toString();
                                            string11.getClass();
                                            v53Var4.getClass();
                                            fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string11, 12);
                                            C3077c c3077c16 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                            r7.f20335x.add(0, c3077c16);
                                            dc0.m2965F(r7.f20327a, c3077c16.f20340a);
                                        }
                                        Unit unit1112 = Unit.INSTANCE;
                                    }
                                }
                                if (vt0Var.f17851b != null) {
                                    opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                    g63Var.f5654a = r7;
                                    g63Var.f5655b = list;
                                    g63Var.f5656c = null;
                                    g63Var.f5657d = null;
                                    g63Var.f5660v = 2;
                                    if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                        r2 = r7;
                                        list2 = list;
                                        list = list2;
                                        r10 = r2;
                                    }
                                } else {
                                    r10 = r7;
                                }
                                arrayList5 = r10.f20335x;
                                synchronized (arrayList5) {
                                    it10 = list.iterator();
                                    while (it10.hasNext()) {
                                        v53Var2 = ((C3077c) it10.next()).f20340a;
                                        if (v53Var2 instanceof be2) {
                                            be2Var3 = (be2) v53Var2;
                                        } else {
                                            be2Var3 = null;
                                        }
                                        if (be2Var3 == null) {
                                            r10.f20336y.remove(be2Var3.getOnesignalId());
                                        }
                                    }
                                    Unit unit1113 = Unit.INSTANCE;
                                    break;
                                }
                            }
                            break;
                        case 6:
                            qd2.m9188c(gc2.INFO, "Operation execution failed, retrying: " + arrayList2, null);
                            mp1 mp1Var2 = z53Var.f20329c;
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                            e60Var = (e60) z53Var.f20328b.m10556a();
                            TimeUnit timeUnit2 = TimeUnit.SECONDS;
                            num = vt0Var.f17853d;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            jMin = Math.min(timeUnit2.toMillis(iIntValue), e60Var.getMaxRetryAfter());
                            it4 = list.iterator();
                            while (it4.hasNext()) {
                                ((C3077c) it4.next()).f20342c++;
                            }
                            it5 = list.iterator();
                            if (it5.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            i = ((C3077c) it5.next()).f20342c;
                            while (it5.hasNext()) {
                                i2 = ((C3077c) it5.next()).f20342c;
                                if (i < i2) {
                                    i = i2;
                                }
                            }
                            z53Var3 = z53Var;
                            r7 = z53Var3;
                            jMin2 = (long) (Math.min(e60Var.getOpRepoBaseFailRetryBackoff() << Math.min(i - 1, 20), e60Var.getOpRepoMaxFailRetryBackoff()) * ((Number) r7.f20324C.invoke()).doubleValue());
                            synchronized (r7.f20335x) {
                                if (r7.f20323B) {
                                    jMax = 0;
                                } else {
                                    jMax = Math.max(jMin2, jMin);
                                }
                                qd2.m9188c(gc2.DEBUG, "OperationRepo: retry #" + i + " of " + arrayList2 + " in " + jMax + " ms (backoff: " + jMin2 + " ms, Retry-After: " + jMin + " ms)", null);
                                while (r0.hasNext()) {
                                    if (jMax > 0) {
                                        j = jElapsedRealtime + jMax;
                                    } else {
                                        j = 0;
                                    }
                                    c3077c7.f20343d = j;
                                    r7.f20335x.add(0, c3077c7);
                                }
                                Unit unit120 = Unit.INSTANCE;
                                if (vt0Var.f17852c != null) {
                                    synchronized (r7.f20335x) {
                                        while (r0.hasNext()) {
                                            String string12 = UUID.randomUUID().toString();
                                            string12.getClass();
                                            v53Var4.getClass();
                                            fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string12, 12);
                                            C3077c c3077c17 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                            r7.f20335x.add(0, c3077c17);
                                            dc0.m2965F(r7.f20327a, c3077c17.f20340a);
                                        }
                                        Unit unit1114 = Unit.INSTANCE;
                                    }
                                }
                                if (vt0Var.f17851b != null) {
                                    opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                    g63Var.f5654a = r7;
                                    g63Var.f5655b = list;
                                    g63Var.f5656c = null;
                                    g63Var.f5657d = null;
                                    g63Var.f5660v = 2;
                                    if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                        r2 = r7;
                                        list2 = list;
                                        list = list2;
                                        r10 = r2;
                                    }
                                } else {
                                    r10 = r7;
                                }
                                arrayList5 = r10.f20335x;
                                synchronized (arrayList5) {
                                    it10 = list.iterator();
                                    while (it10.hasNext()) {
                                        v53Var2 = ((C3077c) it10.next()).f20340a;
                                        if (v53Var2 instanceof be2) {
                                            be2Var3 = (be2) v53Var2;
                                        } else {
                                            be2Var3 = null;
                                        }
                                        if (be2Var3 == null) {
                                            r10.f20336y.remove(be2Var3.getOnesignalId());
                                        }
                                    }
                                    Unit unit1115 = Unit.INSTANCE;
                                    break;
                                }
                            }
                            break;
                        case 7:
                            qd2.m9188c(gc2.ERROR, "Operation execution failed with eventual retry, pausing the operation repo: " + arrayList2, null);
                            z53Var.f20322A = true;
                            it6 = list.iterator();
                            while (it6.hasNext()) {
                                ((C3077c) it6.next()).m11894a(i15.m4790v(vt0Var, false));
                            }
                            synchronized (z53Var.f20335x) {
                                while (r0.hasNext()) {
                                    z53Var.f20335x.add(0, new C3077c(c3077c9.f20340a, null, c3077c9.f20341b, c3077c9.f20342c));
                                }
                                Unit unit121 = Unit.INSTANCE;
                                break;
                            }
                        default:
                            r7 = z53Var;
                            if (vt0Var.f17852c != null) {
                                synchronized (r7.f20335x) {
                                    while (r0.hasNext()) {
                                        String string13 = UUID.randomUUID().toString();
                                        string13.getClass();
                                        v53Var4.getClass();
                                        fm2.m3679E(v53Var4, TtmlNode.ATTR_ID, string13, 12);
                                        C3077c c3077c18 = new C3077c(v53Var4, null, 0, 0, 10, null);
                                        r7.f20335x.add(0, c3077c18);
                                        dc0.m2965F(r7.f20327a, c3077c18.f20340a);
                                    }
                                    Unit unit1116 = Unit.INSTANCE;
                                }
                            }
                            if (vt0Var.f17851b != null) {
                                opRepoPostCreateDelay = ((e60) r7.f20328b.m10556a()).getOpRepoPostCreateDelay();
                                g63Var.f5654a = r7;
                                g63Var.f5655b = list;
                                g63Var.f5656c = null;
                                g63Var.f5657d = null;
                                g63Var.f5660v = 2;
                                if (r7.m11884b(opRepoPostCreateDelay, g63Var) != coroutine_suspended) {
                                    r2 = r7;
                                    list2 = list;
                                    list = list2;
                                    r10 = r2;
                                }
                            } else {
                                r10 = r7;
                            }
                            arrayList5 = r10.f20335x;
                            synchronized (arrayList5) {
                                it10 = list.iterator();
                                while (it10.hasNext()) {
                                    v53Var2 = ((C3077c) it10.next()).f20340a;
                                    if (v53Var2 instanceof be2) {
                                        be2Var3 = (be2) v53Var2;
                                    } else {
                                        be2Var3 = null;
                                    }
                                    if (be2Var3 == null) {
                                        r10.f20336y.remove(be2Var3.getOnesignalId());
                                    }
                                }
                                Unit unit1117 = Unit.INSTANCE;
                                break;
                            }
                            break;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th17) {
                th = th17;
                r6 = this;
                list = arrayList;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: g */
    public final void m11889g() throws Exception {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (this.f20335x) {
            try {
                this.f20323B = true;
                ArrayList arrayList = this.f20335x;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((C3077c) obj).f20343d > jElapsedRealtime) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((C3077c) it.next()).f20343d = 0L;
                }
                z = !arrayList2.isEmpty();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f20337z.m8987a(new C3076b(z, 0L, 2, null));
    }

    /* JADX INFO: renamed from: h */
    public final ArrayList m11890h(C3077c c3077c, long j) throws Exception {
        ArrayList arrayListM4764q0 = i10.m4764q0(c3077c);
        v53 v53Var = c3077c.f20340a;
        if (v53Var.getGroupComparisonType() != ff1.NONE) {
            String createComparisonKey = v53Var.getGroupComparisonType() == ff1.CREATE ? v53Var.getCreateComparisonKey() : v53Var.getModifyComparisonKey();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList = this.f20335x;
            for (C3077c c3077c2 : h10.m4386b1(arrayList)) {
                long j2 = c3077c2.f20343d;
                v53 v53Var2 = c3077c2.f20340a;
                if (j2 > j) {
                    linkedHashSet.add(v53Var2.getApplyToRecordId());
                } else {
                    String createComparisonKey2 = v53Var.getGroupComparisonType() == ff1.CREATE ? v53Var2.getCreateComparisonKey() : v53Var2.getModifyComparisonKey();
                    if (nz1.m7903b(createComparisonKey2, "") && nz1.m7903b(createComparisonKey, "")) {
                        throw new Exception("Both comparison keys can not be blank!");
                    }
                    if (nz1.m7903b(createComparisonKey2, createComparisonKey) && this.f20330d.m11388a(v53Var2.getApplyToRecordId()) && !linkedHashSet.contains(v53Var2.getApplyToRecordId())) {
                        arrayList.remove(c3077c2);
                        arrayListM4764q0.add(c3077c2);
                    }
                }
            }
        }
        return arrayListM4764q0;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0134 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:4:0x0003, B:6:0x0008, B:19:0x005a, B:21:0x0060, B:22:0x0066, B:24:0x006c, B:26:0x0079, B:30:0x008e, B:32:0x0092, B:35:0x00a5, B:37:0x00a9, B:38:0x00af, B:40:0x00b5, B:42:0x00cd, B:46:0x00dc, B:48:0x00ec, B:50:0x00fa, B:52:0x0100, B:54:0x0158, B:53:0x0134, B:55:0x015d, B:56:0x0162, B:60:0x016c, B:70:0x0188, B:64:0x0171, B:65:0x0172, B:66:0x0176, B:68:0x017c, B:73:0x0195, B:74:0x0196, B:77:0x019b, B:80:0x01a8, B:81:0x01af, B:78:0x01a3, B:11:0x0013, B:12:0x0017, B:14:0x001d, B:16:0x0035, B:57:0x0163, B:59:0x0167), top: B:89:0x0003, inners: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x0134, please report this as an issue */
    /* JADX INFO: renamed from: i */
    public final void m11891i(C3077c c3077c, boolean z, boolean z2, Integer num) throws Exception {
        Object next;
        synchronized (this.f20335x) {
            try {
                ArrayList arrayList = this.f20335x;
                if (arrayList == null || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (nz1.m7903b(((C3077c) it.next()).f20340a.getId(), c3077c.f20340a.getId())) {
                            String str = "OperationRepo: internalEnqueue - operation.id: " + c3077c.f20340a.getId() + " already exists in the queue.";
                            qd2 qd2Var = qd2.f14085a;
                            qd2.m9188c(gc2.DEBUG, str, null);
                            return;
                        }
                    }
                }
                v53 v53Var = c3077c.f20340a;
                if (v53Var instanceof be2) {
                    Iterator it2 = this.f20335x.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        v53 v53Var2 = ((C3077c) next).f20340a;
                        if ((v53Var2 instanceof be2) && nz1.m7903b(((be2) v53Var2).getOnesignalId(), ((be2) v53Var).getOnesignalId())) {
                            break;
                        }
                    }
                    C3077c c3077c2 = (C3077c) next;
                    C3077c c3077c3 = c3077c2 == null ? (C3077c) this.f20336y.get(((be2) v53Var).getOnesignalId()) : c3077c2;
                    if (c3077c3 != null) {
                        if (this.f20322A) {
                            Iterator it3 = c3077c.f20344e.iterator();
                            while (it3.hasNext()) {
                                ((pt4) it3.next()).m8987a(new s63(false, null, null, null, 14, null));
                            }
                            if (!z2) {
                                this.f20327a.m7280l(c3077c.f20340a.getId(), "NORMAL");
                            }
                            return;
                        }
                        if (c3077c2 != null) {
                            v53 v53Var3 = c3077c3.f20340a;
                            v53Var3.getClass();
                            be2 be2Var = (be2) v53Var3;
                            String existingOnesignalId = ((be2) v53Var).getExistingOnesignalId();
                            if (existingOnesignalId != null) {
                                tk1.f16166a.getClass();
                                if (v74.m10604R0(existingOnesignalId, "local-", false) || be2Var.getExistingOnesignalId() != null) {
                                    String str2 = "OperationRepo: internalEnqueue - LoginUserOperation for onesignalId: " + ((be2) v53Var).getOnesignalId() + " already exists in the queue.";
                                    qd2 qd2Var2 = qd2.f14085a;
                                    qd2.m9188c(gc2.DEBUG, str2, null);
                                } else {
                                    String str3 = "OperationRepo: internalEnqueue - merging existingOnesignalId=" + existingOnesignalId + " into queued LoginUserOperation for onesignalId: " + ((be2) v53Var).getOnesignalId() + '.';
                                    qd2 qd2Var3 = qd2.f14085a;
                                    qd2.m9188c(gc2.DEBUG, str3, null);
                                    fm2.m3678D(be2Var, "existingOnesignalId", existingOnesignalId, null, 12);
                                }
                            } else {
                                String str4 = "OperationRepo: internalEnqueue - LoginUserOperation for onesignalId: " + ((be2) v53Var).getOnesignalId() + " already exists in the queue.";
                                qd2 qd2Var4 = qd2.f14085a;
                                qd2.m9188c(gc2.DEBUG, str4, null);
                            }
                            be2Var.m1434J((be2) v53Var);
                        }
                        ArrayList arrayList2 = c3077c.f20344e;
                        arrayList2.getClass();
                        synchronized (c3077c3) {
                            try {
                                s63 s63Var = c3077c3.f20345f;
                                if (s63Var == null) {
                                    c3077c3.f20344e.addAll(arrayList2);
                                } else {
                                    Iterator it4 = arrayList2.iterator();
                                    while (it4.hasNext()) {
                                        ((pt4) it4.next()).m8987a(s63Var);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (!z2) {
                            this.f20327a.m7280l(c3077c.f20340a.getId(), "NORMAL");
                        }
                        return;
                    }
                }
                ArrayList arrayList3 = this.f20335x;
                if (num != null) {
                    arrayList3.add(num.intValue(), c3077c);
                } else {
                    arrayList3.add(c3077c);
                }
                if (z2) {
                    this.f20327a.m7273a(c3077c.f20340a, "NORMAL");
                }
                Unit unit = Unit.INSTANCE;
                this.f20337z.m8987a(new C3076b(z, 0L));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m11892j(v53 v53Var) {
        boolean z = false;
        if (!this.f20332f.m9629c() || (v53Var instanceof be2)) {
            return false;
        }
        if (((e60) this.f20328b.m10556a()).getUseIdentityVerification$com_onesignal_core() == w32.REQUIRED && v53Var.getExternalId() == null) {
            z = true;
        }
        if (z) {
            String str = "OperationRepo: suppressing anonymous op under IV-required: " + v53Var;
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, str, null);
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:55:0x012e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013f, code lost:
    
        if (r1 == r3) goto L57;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x013f -> B:58:0x0142). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11893k(p000.z80 r17) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.z53.m11893k(z80):java.lang.Object");
    }

    @Override // p000.fp1
    public final void start() {
        this.f20322A = false;
        rq1 rq1Var = this.f20332f;
        j63 j63Var = new j63(this);
        synchronized (rq1Var.f14943c) {
            rq1Var.f14944d = j63Var;
            Unit unit = Unit.INSTANCE;
        }
        ym4.m11704s((qa0) this.f20333v.getValue(), null, new k63(this, null), 3);
    }

    /* JADX INFO: renamed from: z53$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3075a {
        public /* synthetic */ C3075a(si0 si0Var) {
            this();
        }

        private C3075a() {
        }
    }

    /* JADX INFO: renamed from: z53$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3076b {

        /* JADX INFO: renamed from: a */
        public final boolean f20338a;

        /* JADX INFO: renamed from: b */
        public final long f20339b;

        public /* synthetic */ C3076b(boolean z, long j, int i, si0 si0Var) {
            this(z, (i & 2) != 0 ? 0L : j);
        }

        public C3076b(boolean z, long j) {
            this.f20338a = z;
            this.f20339b = j;
        }
    }

    /* JADX INFO: renamed from: z53$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3077c {

        /* JADX INFO: renamed from: a */
        public final v53 f20340a;

        /* JADX INFO: renamed from: b */
        public final int f20341b;

        /* JADX INFO: renamed from: c */
        public int f20342c;

        /* JADX INFO: renamed from: d */
        public long f20343d;

        /* JADX INFO: renamed from: e */
        public final ArrayList f20344e;

        /* JADX INFO: renamed from: f */
        public volatile s63 f20345f;

        public C3077c(v53 v53Var, pt4 pt4Var, int i, int i2) {
            v53Var.getClass();
            this.f20340a = v53Var;
            this.f20341b = i;
            this.f20342c = i2;
            ArrayList arrayList = new ArrayList();
            this.f20344e = arrayList;
            if (pt4Var != null) {
                arrayList.add(pt4Var);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m11894a(s63 s63Var) throws Exception {
            List listM4386b1;
            synchronized (this) {
                this.f20345f = s63Var;
                listM4386b1 = h10.m4386b1(this.f20344e);
                this.f20344e.clear();
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = listM4386b1.iterator();
            while (it.hasNext()) {
                ((pt4) it.next()).m8987a(s63Var);
            }
        }

        public final String toString() {
            return "bucket:" + this.f20341b + ", retries:" + this.f20342c + ", retryAt:" + this.f20343d + ", operation:" + this.f20340a + '\n';
        }

        public /* synthetic */ C3077c(v53 v53Var, pt4 pt4Var, int i, int i2, int i3, si0 si0Var) {
            this(v53Var, (i3 & 2) != 0 ? null : pt4Var, i, (i3 & 8) != 0 ? 0 : i2);
        }
    }
}
