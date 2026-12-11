package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.measurement.internal.C0538b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g95 extends i36 {

    /* JADX INFO: renamed from: d */
    public String f5705d;

    /* JADX INFO: renamed from: e */
    public HashSet f5706e;

    /* JADX INFO: renamed from: f */
    public C1478ge f5707f;

    /* JADX INFO: renamed from: v */
    public Long f5708v;

    /* JADX INFO: renamed from: w */
    public Long f5709w;

    /* JADX WARN: Code duplicated, block: B:102:0x0242 A[LOOP:20: B:85:0x01f2->B:102:0x0242, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x0274  */
    /* JADX WARN: Code duplicated, block: B:121:0x027e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0289  */
    /* JADX WARN: Code duplicated, block: B:125:0x0294  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c2 A[Catch: all -> 0x02dd, SQLiteException -> 0x02df, LOOP:11: B:131:0x02c2->B:568:?, LOOP_START, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:129:0x02bc, B:131:0x02c2, B:133:0x02d3, B:139:0x02e1, B:142:0x02f6), top: B:478:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02d3 A[Catch: all -> 0x02dd, SQLiteException -> 0x02df, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:129:0x02bc, B:131:0x02c2, B:133:0x02d3, B:139:0x02e1, B:142:0x02f6), top: B:478:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02f6 A[Catch: all -> 0x02dd, SQLiteException -> 0x02df, TRY_ENTER, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:129:0x02bc, B:131:0x02c2, B:133:0x02d3, B:139:0x02e1, B:142:0x02f6), top: B:478:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0335  */
    /* JADX WARN: Code duplicated, block: B:162:0x0343  */
    /* JADX WARN: Code duplicated, block: B:164:0x035a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0455  */
    /* JADX WARN: Code duplicated, block: B:194:0x0466  */
    /* JADX WARN: Code duplicated, block: B:196:0x0486  */
    /* JADX WARN: Code duplicated, block: B:202:0x049d  */
    /* JADX WARN: Code duplicated, block: B:206:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:207:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:211:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:217:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:223:0x051d  */
    /* JADX WARN: Code duplicated, block: B:226:0x0526  */
    /* JADX WARN: Code duplicated, block: B:228:0x0532  */
    /* JADX WARN: Code duplicated, block: B:230:0x0554  */
    /* JADX WARN: Code duplicated, block: B:231:0x0558  */
    /* JADX WARN: Code duplicated, block: B:236:0x0571 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:247:0x0590  */
    /* JADX WARN: Code duplicated, block: B:249:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:252:0x05be  */
    /* JADX WARN: Code duplicated, block: B:255:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:262:0x060d  */
    /* JADX WARN: Code duplicated, block: B:265:0x0621  */
    /* JADX WARN: Code duplicated, block: B:271:0x0654  */
    /* JADX WARN: Code duplicated, block: B:275:0x0695  */
    /* JADX WARN: Code duplicated, block: B:282:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:288:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:299:0x06f9 A[LOOP:3: B:276:0x0697->B:299:0x06f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:300:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:315:0x072c  */
    /* JADX WARN: Code duplicated, block: B:320:0x0737  */
    /* JADX WARN: Code duplicated, block: B:322:0x073b  */
    /* JADX WARN: Code duplicated, block: B:326:0x074d  */
    /* JADX WARN: Code duplicated, block: B:332:0x077c  */
    /* JADX WARN: Code duplicated, block: B:334:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:336:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:339:0x07bf A[LOOP:5: B:330:0x0776->B:339:0x07bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:343:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:346:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:349:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:352:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:354:0x0810  */
    /* JADX WARN: Code duplicated, block: B:358:0x084b  */
    /* JADX WARN: Code duplicated, block: B:365:0x0873  */
    /* JADX WARN: Code duplicated, block: B:371:0x0884  */
    /* JADX WARN: Code duplicated, block: B:382:0x08b3 A[LOOP:7: B:359:0x084d->B:382:0x08b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:385:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:400:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:404:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:406:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:410:0x090c  */
    /* JADX WARN: Code duplicated, block: B:414:0x092d  */
    /* JADX WARN: Code duplicated, block: B:417:0x093e  */
    /* JADX WARN: Code duplicated, block: B:419:0x0955  */
    /* JADX WARN: Code duplicated, block: B:421:0x0963  */
    /* JADX WARN: Code duplicated, block: B:423:0x096e  */
    /* JADX WARN: Code duplicated, block: B:425:0x0999  */
    /* JADX WARN: Code duplicated, block: B:428:0x09a3  */
    /* JADX WARN: Code duplicated, block: B:441:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:442:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:446:0x0a2a A[PHI: r16 r20 r21
  0x0a2a: PHI (r16v2 java.util.Map) = (r16v3 java.util.Map), (r16v4 java.util.Map) binds: [B:445:0x0a28, B:443:0x0a18] A[DONT_GENERATE, DONT_INLINE]
  0x0a2a: PHI (r20v5 w24) = (r20v6 w24), (r2v41 w24) binds: [B:445:0x0a28, B:443:0x0a18] A[DONT_GENERATE, DONT_INLINE]
  0x0a2a: PHI (r21v20 java.util.Iterator) = (r21v21 java.util.Iterator), (r3v56 java.util.Iterator) binds: [B:445:0x0a28, B:443:0x0a18] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:451:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:464:0x0ad9  */
    /* JADX WARN: Code duplicated, block: B:467:0x0ae1  */
    /* JADX WARN: Code duplicated, block: B:536:0x062f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x0646 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:539:0x061b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x061b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x06f4 A[EDGE_INSN: B:542:0x06f4->B:298:0x06f4 BREAK  A[LOOP:3: B:276:0x0697->B:299:0x06f9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:543:0x076b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x075f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:548:0x07cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:0x07d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:553:0x08ae A[EDGE_INSN: B:553:0x08ae->B:381:0x08ae BREAK  A[LOOP:7: B:359:0x084d->B:382:0x08b3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:554:0x091e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:0x0a2f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:557:0x0a22 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:558:0x09fa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:0x0aaf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:0x0a4d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:571:0x04a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x0497 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x04f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x04e1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x05d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:590:0x0360 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x023e A[EDGE_INSN: B:604:0x023e->B:101:0x023e BREAK  A[LOOP:20: B:85:0x01f2->B:102:0x0242], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x018e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d1 A[Catch: all -> 0x01dd, SQLiteException -> 0x01e0, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x01e0, blocks: (B:72:0x01cb, B:74:0x01d1, B:83:0x01eb), top: B:476:0x01cb }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb A[Catch: all -> 0x01dd, SQLiteException -> 0x01e0, TRY_ENTER, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x01e0, blocks: (B:72:0x01cb, B:74:0x01d1, B:83:0x01eb), top: B:476:0x01cb }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v202 */
    /* JADX WARN: Type inference failed for: r0v203 */
    /* JADX WARN: Type inference failed for: r0v31, types: [ge, w24] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v20, types: [ge, w24] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [gu5] */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24, types: [gu5] */
    /* JADX WARN: Type inference failed for: r17v30 */
    /* JADX WARN: Type inference failed for: r17v31 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v20, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v26 */
    /* JADX WARN: Type inference failed for: r18v27 */
    /* JADX WARN: Type inference failed for: r18v28 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v30 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r3v69, types: [zr5] */
    /* JADX WARN: Type inference failed for: r3v83, types: [zr5] */
    /* JADX WARN: Type inference failed for: r42v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r42v10 */
    /* JADX WARN: Type inference failed for: r42v11, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r42v12 */
    /* JADX WARN: Type inference failed for: r42v13 */
    /* JADX WARN: Type inference failed for: r42v14 */
    /* JADX WARN: Type inference failed for: r42v15 */
    /* JADX WARN: Type inference failed for: r42v16, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r42v17 */
    /* JADX WARN: Type inference failed for: r42v18 */
    /* JADX WARN: Type inference failed for: r42v19 */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r42v20 */
    /* JADX WARN: Type inference failed for: r42v21 */
    /* JADX WARN: Type inference failed for: r42v22 */
    /* JADX WARN: Type inference failed for: r42v23 */
    /* JADX WARN: Type inference failed for: r42v24 */
    /* JADX WARN: Type inference failed for: r42v25 */
    /* JADX WARN: Type inference failed for: r42v26 */
    /* JADX WARN: Type inference failed for: r42v27 */
    /* JADX WARN: Type inference failed for: r42v28 */
    /* JADX WARN: Type inference failed for: r42v29 */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r42v30 */
    /* JADX WARN: Type inference failed for: r42v31 */
    /* JADX WARN: Type inference failed for: r42v32 */
    /* JADX WARN: Type inference failed for: r42v33 */
    /* JADX WARN: Type inference failed for: r42v4 */
    /* JADX WARN: Type inference failed for: r42v5 */
    /* JADX WARN: Type inference failed for: r42v6 */
    /* JADX WARN: Type inference failed for: r42v7 */
    /* JADX WARN: Type inference failed for: r42v8 */
    /* JADX WARN: Type inference failed for: r42v9 */
    /* JADX WARN: Type inference failed for: r4v31, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v67, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v68, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX INFO: renamed from: S */
    public final ArrayList m4082S(String str, List list, List list2, Long l, Long l2, boolean z) throws Throwable {
        boolean z2;
        boolean z3;
        String str2;
        Map map;
        Object obj;
        ?? r5;
        Cursor cursorQuery;
        ?? r17;
        String str3;
        Object obj2;
        ?? r21;
        Map map2;
        String str4;
        gu5 gu5Var;
        Map map3;
        Map map4;
        Map map5;
        String str5;
        ou5 ou5Var;
        BitSet bitSet;
        BitSet bitSet2;
        C1478ge c1478ge;
        ou5 ou5Var2;
        C1478ge c1478ge2;
        List<dq5> list3;
        long jLongValue;
        Integer numValueOf;
        int i;
        boolean z4;
        Iterator it;
        ru5 ru5Var;
        Long lValueOf;
        qj5 qj5VarM2095h0;
        String str6;
        ?? c1478ge3;
        ?? r7;
        Cursor cursorRawQuery;
        ?? r0;
        C1478ge c1478ge4;
        Iterator it2;
        Integer num;
        ou5 ou5Var3;
        List list4;
        ?? r18;
        Iterator it3;
        gu5 gu5Var2;
        Integer numValueOf2;
        List arrayList;
        String str7;
        ArrayList arrayList2;
        qj5 qj5VarM2095h1;
        gu5 gu5Var3;
        String str8;
        ContentValues contentValues;
        Iterator it4;
        w24 w24Var;
        String strM11409v;
        Map map6;
        Iterator it5;
        Iterator it6;
        w24 w24Var2;
        Integer num2;
        int iIntValue;
        Iterator it7;
        boolean zM6339b;
        w24 w24Var3;
        Map map7;
        lq5 lq5Var;
        Integer numValueOf3;
        j65 j65Var;
        int i2;
        Integer numValueOf4;
        gu5 gu5Var4;
        String str9;
        C1478ge c1478ge5;
        Cursor cursor;
        gu5 gu5Var5;
        String str10;
        Cursor cursorQuery2;
        Integer numValueOf5;
        List list5;
        List arrayList3;
        ig6 ig6Var;
        ?? c1478ge6;
        ot5 ot5VarM4935a;
        nk5 nk5VarM9285y0;
        long j;
        String strM8676y;
        Map map8;
        int iIntValue2;
        Iterator it8;
        boolean zM6338a;
        Map map9;
        ig6 ig6Var2;
        Integer num3;
        j65 j65Var2;
        int iM3164u;
        qe6 qe6Var;
        boolean z5;
        String str11;
        C1478ge c1478ge7;
        ?? r8;
        String str12;
        ?? r2;
        ?? r42;
        ?? r43;
        ?? Query;
        ?? r44;
        ?? r45;
        ?? r46;
        ?? r47;
        Integer numValueOf6;
        List list6;
        ?? r48;
        List arrayList4;
        C1478ge c1478ge8;
        int i3;
        ?? r6;
        Object obj3;
        ?? r9;
        ?? r19;
        ?? r110;
        List arrayList5;
        gu5 gu5Var6 = (gu5) this.f19021a;
        lh0.m7225h(str);
        lh0.m7228k(list);
        lh0.m7228k(list2);
        this.f5705d = str;
        this.f5706e = new HashSet();
        this.f5707f = new C1478ge();
        this.f5708v = l;
        this.f5709w = l2;
        Iterator it9 = list.iterator();
        while (true) {
            if (!it9.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(((ot5) it9.next()).m8676y())) {
                z2 = true;
                break;
            }
        }
        ee5.m3374a();
        boolean zM3630Z = gu5Var6.f6168d.m3630Z(this.f5705d, tq5.f16348F0);
        ee5.m3374a();
        boolean zM3630Z2 = gu5Var6.f6168d.m3630Z(this.f5705d, tq5.f16346E0);
        C0538b c0538b = this.f17438b;
        if (z2) {
            qj5 qj5VarM2095h2 = c0538b.m2095h0();
            String str13 = this.f5705d;
            qj5VarM2095h2.m4804P();
            qj5VarM2095h2.mo1242N();
            lh0.m7225h(str13);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                qj5VarM2095h2.m9235F0().update("events", contentValues2, "app_id = ?", new String[]{str13});
            } catch (SQLiteException e) {
                ((gu5) qj5VarM2095h2.f19021a).mo2082b().m2781S().m12037c(cs5.m2778W(str13), e, "Error resetting session-scoped event counts. appId");
            }
        }
        Map map10 = Collections.EMPTY_MAP;
        String str14 = "Failed to merge filter. appId";
        Object objM2778W = "Database error querying filters. appId";
        String str15 = "audience_id";
        try {
            try {
                try {
                    if (zM3630Z2 && zM3630Z) {
                        qj5 qj5VarM2095h3 = c0538b.m2095h0();
                        gu5 gu5Var7 = (gu5) qj5VarM2095h3.f19021a;
                        String str16 = this.f5705d;
                        lh0.m7225h(str16);
                        z3 = z2;
                        C1478ge c1478ge9 = new C1478ge();
                        try {
                            ?? Query2 = qj5VarM2095h3.m9235F0().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str16}, null, null, null);
                            try {
                                try {
                                    if (Query2.moveToFirst()) {
                                        str2 = "data";
                                        Query2 = Query2;
                                        ?? r111 = "event_filters";
                                        while (true) {
                                            try {
                                                try {
                                                    dq5 dq5Var = (dq5) ((bq5) d46.m2886z0(dq5.m3155F(), Query2.getBlob(1))).m11222e();
                                                    if (dq5Var.m3169z()) {
                                                        Integer numValueOf7 = Integer.valueOf(Query2.getInt(0));
                                                        List list7 = (List) c1478ge9.get(numValueOf7);
                                                        if (list7 == null) {
                                                            arrayList5 = new ArrayList();
                                                            c1478ge9.put(numValueOf7, arrayList5);
                                                        } else {
                                                            arrayList5 = list7;
                                                        }
                                                        arrayList5.add(dq5Var);
                                                        r111 = Query2;
                                                    } else {
                                                        r111 = Query2;
                                                    }
                                                } catch (IOException e2) {
                                                    r111 = Query2;
                                                    gu5Var7.mo2082b().m2781S().m12037c(cs5.m2778W(str16), e2, "Failed to merge filter. appId");
                                                }
                                                try {
                                                    if (!r111.moveToNext()) {
                                                        break;
                                                    }
                                                    Query2 = r111;
                                                    r111 = r111;
                                                } catch (SQLiteException e3) {
                                                    e = e3;
                                                    r110 = r111;
                                                    r9 = r110;
                                                    try {
                                                        gu5Var7.mo2082b().m2781S().m12037c(cs5.m2778W(str16), e, "Database error querying filters. appId");
                                                        map10 = Collections.EMPTY_MAP;
                                                        if (r9 != 0) {
                                                            r9.close();
                                                        }
                                                        map = map10;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        if (r9 != 0) {
                                                            r9.close();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    r19 = r111;
                                                    r9 = r19;
                                                    if (r9 != 0) {
                                                        r9.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (SQLiteException e4) {
                                                e = e4;
                                                r110 = Query2;
                                                r9 = r110;
                                                gu5Var7.mo2082b().m2781S().m12037c(cs5.m2778W(str16), e, "Database error querying filters. appId");
                                                map10 = Collections.EMPTY_MAP;
                                                if (r9 != 0) {
                                                    r9.close();
                                                }
                                                map = map10;
                                                qj5 qj5VarM2095h4 = c0538b.m2095h0();
                                                obj = (gu5) qj5VarM2095h4.f19021a;
                                                r5 = this.f5705d;
                                                qj5VarM2095h4.m4804P();
                                                qj5VarM2095h4.mo1242N();
                                                lh0.m7225h(r5);
                                                cursorQuery = qj5VarM2095h4.m9235F0().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{r5}, null, null, null);
                                                if (cursorQuery.moveToFirst()) {
                                                    c1478ge8 = new C1478ge();
                                                    r17 = obj;
                                                    r21 = r5;
                                                    while (true) {
                                                        try {
                                                            i3 = cursorQuery.getInt(0);
                                                            try {
                                                                ou5 ou5Var4 = (ou5) ((mu5) d46.m2886z0(ou5.m8680B(), cursorQuery.getBlob(1))).m11222e();
                                                                Object objValueOf = Integer.valueOf(i3);
                                                                c1478ge8.put(objValueOf, ou5Var4);
                                                                str3 = str14;
                                                                obj2 = objM2778W;
                                                                obj3 = objValueOf;
                                                                r6 = r21;
                                                            } catch (IOException e5) {
                                                                zr5 zr5VarM2781S = r17.mo2082b().m2781S();
                                                                str3 = str14;
                                                                str14 = "Failed to merge filter results. appId, audienceId, error";
                                                                obj2 = objM2778W;
                                                                try {
                                                                    objM2778W = cs5.m2778W(r21);
                                                                    Integer numValueOf8 = Integer.valueOf(i3);
                                                                    zr5VarM2781S.m12038d("Failed to merge filter results. appId, audienceId, error", objM2778W, numValueOf8, e5);
                                                                    obj3 = zr5VarM2781S;
                                                                    r6 = numValueOf8;
                                                                } catch (SQLiteException e6) {
                                                                    e = e6;
                                                                    r21 = r21;
                                                                    r17.mo2082b().m2781S().m12037c(cs5.m2778W(r21), e, "Database error querying filter results. appId");
                                                                    Map map11 = Collections.EMPTY_MAP;
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                    map2 = map11;
                                                                    if (map2.isEmpty()) {
                                                                        str5 = "audience_id";
                                                                        gu5Var = gu5Var6;
                                                                    } else {
                                                                        HashSet<Integer> hashSet = new HashSet(map2.keySet());
                                                                        if (z3) {
                                                                            String str17 = this.f5705d;
                                                                            qj5VarM2095h0 = c0538b.m2095h0();
                                                                            str6 = this.f5705d;
                                                                            qj5VarM2095h0.m4804P();
                                                                            qj5VarM2095h0.mo1242N();
                                                                            lh0.m7225h(str6);
                                                                            c1478ge3 = new C1478ge();
                                                                            try {
                                                                                try {
                                                                                    cursorRawQuery = qj5VarM2095h0.m9235F0().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                                                                    try {
                                                                                        if (cursorRawQuery.moveToFirst()) {
                                                                                            do {
                                                                                                numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                                                arrayList = (List) c1478ge3.get(numValueOf2);
                                                                                                if (arrayList == null) {
                                                                                                    arrayList = new ArrayList();
                                                                                                    c1478ge3.put(numValueOf2, arrayList);
                                                                                                }
                                                                                                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                                            } while (cursorRawQuery.moveToNext());
                                                                                        } else {
                                                                                            c1478ge3 = Collections.EMPTY_MAP;
                                                                                        }
                                                                                    } catch (SQLiteException e7) {
                                                                                        e = e7;
                                                                                        ((gu5) qj5VarM2095h0.f19021a).mo2082b().m2781S().m12037c(cs5.m2778W(str6), e, "Database error querying scoped filters. appId");
                                                                                        c1478ge3 = Collections.EMPTY_MAP;
                                                                                        r0 = c1478ge3;
                                                                                        if (cursorRawQuery != null) {
                                                                                        }
                                                                                        lh0.m7225h(str17);
                                                                                        c1478ge4 = new C1478ge();
                                                                                        if (!map2.isEmpty()) {
                                                                                            it2 = map2.keySet().iterator();
                                                                                            while (it2.hasNext()) {
                                                                                                num = (Integer) it2.next();
                                                                                                num.getClass();
                                                                                                ou5Var3 = (ou5) map2.get(num);
                                                                                                list4 = (List) r0.get(num);
                                                                                                if (list4 != null) {
                                                                                                }
                                                                                                r18 = r0;
                                                                                                it3 = it2;
                                                                                                gu5Var2 = gu5Var6;
                                                                                                c1478ge4.put(num, ou5Var3);
                                                                                                r0 = r18;
                                                                                                str15 = str15;
                                                                                                it2 = it3;
                                                                                                gu5Var6 = gu5Var2;
                                                                                            }
                                                                                        }
                                                                                        str4 = str15;
                                                                                        gu5Var = gu5Var6;
                                                                                        map3 = c1478ge4;
                                                                                        map5 = map3;
                                                                                        map4 = map2;
                                                                                        for (Integer num4 : hashSet) {
                                                                                            num4.getClass();
                                                                                            ou5Var = (ou5) map5.get(num4);
                                                                                            bitSet = new BitSet();
                                                                                            bitSet2 = new BitSet();
                                                                                            c1478ge = new C1478ge();
                                                                                            if (ou5Var != null) {
                                                                                                for (mt5 mt5Var : ou5Var.m8695x()) {
                                                                                                    if (mt5Var.m7562t()) {
                                                                                                        ou5 ou5Var5 = ou5Var;
                                                                                                        Integer numValueOf9 = Integer.valueOf(mt5Var.m7563u());
                                                                                                        if (mt5Var.m7564v()) {
                                                                                                            lValueOf = Long.valueOf(mt5Var.m7565w());
                                                                                                        } else {
                                                                                                            lValueOf = null;
                                                                                                        }
                                                                                                        c1478ge.put(numValueOf9, lValueOf);
                                                                                                        ou5Var = ou5Var5;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            ou5Var2 = ou5Var;
                                                                                            c1478ge2 = new C1478ge();
                                                                                            if (ou5Var2 != null) {
                                                                                                it = ou5Var2.m8697z().iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    ru5Var = (ru5) it.next();
                                                                                                    if (!ru5Var.m9662t()) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            Map map12 = map5;
                                                                                            if (ou5Var2 != null) {
                                                                                                i = 0;
                                                                                                while (i < ou5Var2.m8692u() * 64) {
                                                                                                    if (d46.m2884t0((la5) ou5Var2.m8691t(), i)) {
                                                                                                        z4 = zM3630Z;
                                                                                                        gu5Var.mo2082b().m2784V().m12037c(num4, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                                                        bitSet2.set(i);
                                                                                                        if (d46.m2884t0((la5) ou5Var2.m8693v(), i)) {
                                                                                                            bitSet.set(i);
                                                                                                        }
                                                                                                        i++;
                                                                                                        zM3630Z = z4;
                                                                                                    } else {
                                                                                                        z4 = zM3630Z;
                                                                                                    }
                                                                                                    c1478ge.remove(Integer.valueOf(i));
                                                                                                    i++;
                                                                                                    zM3630Z = z4;
                                                                                                }
                                                                                            }
                                                                                            boolean z6 = zM3630Z;
                                                                                            ou5 ou5Var6 = (ou5) map4.get(num4);
                                                                                            if (zM3630Z2) {
                                                                                                for (dq5 dq5Var2 : list3) {
                                                                                                    int iM3164u2 = dq5Var2.m3164u();
                                                                                                    Integer num5 = num4;
                                                                                                    jLongValue = this.f5709w.longValue() / 1000;
                                                                                                    if (dq5Var2.m3158C()) {
                                                                                                        jLongValue = this.f5708v.longValue() / 1000;
                                                                                                    }
                                                                                                    numValueOf = Integer.valueOf(iM3164u2);
                                                                                                    if (c1478ge.containsKey(numValueOf)) {
                                                                                                        c1478ge.put(numValueOf, Long.valueOf(jLongValue));
                                                                                                    }
                                                                                                    if (c1478ge2.containsKey(numValueOf)) {
                                                                                                        c1478ge2.put(numValueOf, Long.valueOf(jLongValue));
                                                                                                    }
                                                                                                    num4 = num5;
                                                                                                }
                                                                                            }
                                                                                            this.f5707f.put(num4, new qe6(this, this.f5705d, ou5Var6, bitSet, bitSet2, c1478ge, c1478ge2));
                                                                                            map = map;
                                                                                            zM3630Z = z6;
                                                                                            map4 = map4;
                                                                                            zM3630Z2 = zM3630Z2;
                                                                                            str3 = str3;
                                                                                            map5 = map12;
                                                                                        }
                                                                                        str5 = str4;
                                                                                        str7 = str2;
                                                                                        String str18 = str3;
                                                                                        ?? r10 = obj2;
                                                                                        if (!list.isEmpty()) {
                                                                                            ig6Var = new ig6(this);
                                                                                            c1478ge6 = new C1478ge();
                                                                                            for (ot5 ot5Var : list) {
                                                                                                ot5VarM4935a = ig6Var.m4935a(this.f5705d, ot5Var);
                                                                                                if (ot5VarM4935a != null) {
                                                                                                    nk5VarM9285y0 = c0538b.m2095h0().m9285y0(this.f5705d, ot5Var, ot5VarM4935a.m8676y());
                                                                                                    c0538b.m2095h0().m9277p0("events", nk5VarM9285y0);
                                                                                                    if (z) {
                                                                                                        continue;
                                                                                                    } else {
                                                                                                        j = nk5VarM9285y0.f11236c;
                                                                                                        strM8676y = ot5VarM4935a.m8676y();
                                                                                                        map8 = (Map) c1478ge6.get(strM8676y);
                                                                                                        if (map8 == null) {
                                                                                                            qj5 qj5VarM2095h5 = c0538b.m2095h0();
                                                                                                            gu5 gu5Var8 = (gu5) qj5VarM2095h5.f19021a;
                                                                                                            str11 = this.f5705d;
                                                                                                            qj5VarM2095h5.m4804P();
                                                                                                            qj5VarM2095h5.mo1242N();
                                                                                                            lh0.m7225h(str11);
                                                                                                            lh0.m7225h(strM8676y);
                                                                                                            c1478ge7 = new C1478ge();
                                                                                                            try {
                                                                                                                Query = qj5VarM2095h5.m9235F0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strM8676y}, null, null, null);
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (Query.moveToFirst()) {
                                                                                                                            str12 = str11;
                                                                                                                            Query = Query;
                                                                                                                            r46 = list;
                                                                                                                            while (true) {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        dq5 dq5Var3 = (dq5) ((bq5) d46.m2886z0(dq5.m3155F(), Query.getBlob(1))).m11222e();
                                                                                                                                        numValueOf6 = Integer.valueOf(Query.getInt(0));
                                                                                                                                        list6 = (List) c1478ge7.get(numValueOf6);
                                                                                                                                        if (list6 == null) {
                                                                                                                                            r46 = Query;
                                                                                                                                            try {
                                                                                                                                                arrayList4 = new ArrayList();
                                                                                                                                                c1478ge7.put(numValueOf6, arrayList4);
                                                                                                                                                r48 = r46;
                                                                                                                                            } catch (SQLiteException e8) {
                                                                                                                                                e = e8;
                                                                                                                                                r45 = r46;
                                                                                                                                                r2 = r45;
                                                                                                                                                r42 = r45;
                                                                                                                                                try {
                                                                                                                                                    gu5Var8.mo2082b().m2781S().m12037c(cs5.m2778W(str12), e, r10);
                                                                                                                                                    map8 = Collections.EMPTY_MAP;
                                                                                                                                                    r43 = r42;
                                                                                                                                                    if (r2 != 0) {
                                                                                                                                                        r2.close();
                                                                                                                                                        r43 = r42;
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th3) {
                                                                                                                                                    th = th3;
                                                                                                                                                    r8 = r2;
                                                                                                                                                    if (r8 != 0) {
                                                                                                                                                        r8.close();
                                                                                                                                                    }
                                                                                                                                                    throw th;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th4) {
                                                                                                                                                th = th4;
                                                                                                                                                r44 = r46;
                                                                                                                                                r8 = r44;
                                                                                                                                                if (r8 != 0) {
                                                                                                                                                    r8.close();
                                                                                                                                                }
                                                                                                                                                throw th;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            r48 = Query;
                                                                                                                                            arrayList4 = list6;
                                                                                                                                        }
                                                                                                                                        arrayList4.add(dq5Var3);
                                                                                                                                        r47 = r48;
                                                                                                                                    } catch (IOException e9) {
                                                                                                                                        r47 = Query;
                                                                                                                                        gu5Var8.mo2082b().m2781S().m12037c(cs5.m2778W(str12), e9, str18);
                                                                                                                                    }
                                                                                                                                    if (!r47.moveToNext()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    Query = r47;
                                                                                                                                    r46 = r47;
                                                                                                                                } catch (SQLiteException e10) {
                                                                                                                                    e = e10;
                                                                                                                                    r45 = Query;
                                                                                                                                    r2 = r45;
                                                                                                                                    r42 = r45;
                                                                                                                                    gu5Var8.mo2082b().m2781S().m12037c(cs5.m2778W(str12), e, r10);
                                                                                                                                    map8 = Collections.EMPTY_MAP;
                                                                                                                                    r43 = r42;
                                                                                                                                    if (r2 != 0) {
                                                                                                                                        r2.close();
                                                                                                                                        r43 = r42;
                                                                                                                                    }
                                                                                                                                    c1478ge6.put(strM8676y, map8);
                                                                                                                                    list = r43;
                                                                                                                                    for (Integer num6 : map8.keySet()) {
                                                                                                                                        iIntValue2 = num6.intValue();
                                                                                                                                        if (this.f5706e.contains(num6)) {
                                                                                                                                            gu5Var.mo2082b().m2784V().m12036b(num6, "Skipping failed audience ID");
                                                                                                                                        } else {
                                                                                                                                            it8 = ((List) map8.get(num6)).iterator();
                                                                                                                                            zM6338a = true;
                                                                                                                                            while (true) {
                                                                                                                                                if (!it8.hasNext()) {
                                                                                                                                                    map9 = map8;
                                                                                                                                                    ig6Var2 = ig6Var;
                                                                                                                                                    num3 = num6;
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                dq5 dq5Var4 = (dq5) it8.next();
                                                                                                                                                ig6Var2 = ig6Var;
                                                                                                                                                num3 = num6;
                                                                                                                                                map9 = map8;
                                                                                                                                                j65Var2 = new j65(this, this.f5705d, iIntValue2, dq5Var4, 0);
                                                                                                                                                Long l3 = this.f5708v;
                                                                                                                                                Long l4 = this.f5709w;
                                                                                                                                                iM3164u = dq5Var4.m3164u();
                                                                                                                                                qe6Var = (qe6) this.f5707f.get(num3);
                                                                                                                                                if (qe6Var == null) {
                                                                                                                                                    z5 = false;
                                                                                                                                                } else {
                                                                                                                                                    z5 = qe6Var.f14123d.get(iM3164u);
                                                                                                                                                }
                                                                                                                                                zM6338a = j65Var2.m6338a(l3, l4, ot5VarM4935a, j, nk5VarM9285y0, z5);
                                                                                                                                                if (!zM6338a) {
                                                                                                                                                    this.f5706e.add(num3);
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                m4083T(num3).m9190a(j65Var2);
                                                                                                                                                num6 = num3;
                                                                                                                                                map8 = map9;
                                                                                                                                                ig6Var = ig6Var2;
                                                                                                                                            }
                                                                                                                                            if (!zM6338a) {
                                                                                                                                                this.f5706e.add(num3);
                                                                                                                                            }
                                                                                                                                            ig6Var = ig6Var2;
                                                                                                                                            map8 = map9;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            r47.close();
                                                                                                                            map8 = c1478ge7;
                                                                                                                            r43 = r47;
                                                                                                                        } else {
                                                                                                                            ?? r49 = Query;
                                                                                                                            map8 = Collections.EMPTY_MAP;
                                                                                                                            r49.close();
                                                                                                                            r43 = r49;
                                                                                                                        }
                                                                                                                    } catch (SQLiteException e11) {
                                                                                                                        e = e11;
                                                                                                                        str12 = str11;
                                                                                                                    }
                                                                                                                } catch (Throwable th5) {
                                                                                                                    th = th5;
                                                                                                                    r44 = Query;
                                                                                                                }
                                                                                                            } catch (SQLiteException e12) {
                                                                                                                e = e12;
                                                                                                                str12 = str11;
                                                                                                                r2 = 0;
                                                                                                                r42 = list;
                                                                                                            } catch (Throwable th6) {
                                                                                                                th = th6;
                                                                                                                r8 = 0;
                                                                                                            }
                                                                                                            c1478ge6.put(strM8676y, map8);
                                                                                                            list = r43;
                                                                                                        } else {
                                                                                                            list = list;
                                                                                                        }
                                                                                                        while (r19.hasNext()) {
                                                                                                            iIntValue2 = num6.intValue();
                                                                                                            if (this.f5706e.contains(num6)) {
                                                                                                                gu5Var.mo2082b().m2784V().m12036b(num6, "Skipping failed audience ID");
                                                                                                            } else {
                                                                                                                it8 = ((List) map8.get(num6)).iterator();
                                                                                                                zM6338a = true;
                                                                                                                while (true) {
                                                                                                                    if (!it8.hasNext()) {
                                                                                                                        map9 = map8;
                                                                                                                        ig6Var2 = ig6Var;
                                                                                                                        num3 = num6;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    dq5 dq5Var5 = (dq5) it8.next();
                                                                                                                    ig6Var2 = ig6Var;
                                                                                                                    num3 = num6;
                                                                                                                    map9 = map8;
                                                                                                                    j65Var2 = new j65(this, this.f5705d, iIntValue2, dq5Var5, 0);
                                                                                                                    Long l5 = this.f5708v;
                                                                                                                    Long l6 = this.f5709w;
                                                                                                                    iM3164u = dq5Var5.m3164u();
                                                                                                                    qe6Var = (qe6) this.f5707f.get(num3);
                                                                                                                    if (qe6Var == null) {
                                                                                                                        z5 = false;
                                                                                                                    } else {
                                                                                                                        z5 = qe6Var.f14123d.get(iM3164u);
                                                                                                                    }
                                                                                                                    zM6338a = j65Var2.m6338a(l5, l6, ot5VarM4935a, j, nk5VarM9285y0, z5);
                                                                                                                    if (!zM6338a) {
                                                                                                                        this.f5706e.add(num3);
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    m4083T(num3).m9190a(j65Var2);
                                                                                                                    num6 = num3;
                                                                                                                    map8 = map9;
                                                                                                                    ig6Var = ig6Var2;
                                                                                                                }
                                                                                                                if (!zM6338a) {
                                                                                                                    this.f5706e.add(num3);
                                                                                                                }
                                                                                                                ig6Var = ig6Var2;
                                                                                                                map8 = map9;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (!z) {
                                                                                            return new ArrayList();
                                                                                        }
                                                                                        if (!list2.isEmpty()) {
                                                                                            C1478ge c1478ge10 = new C1478ge();
                                                                                            it4 = list2.iterator();
                                                                                            w24Var = c1478ge10;
                                                                                            while (it4.hasNext()) {
                                                                                                xu5 xu5Var = (xu5) it4.next();
                                                                                                strM11409v = xu5Var.m11409v();
                                                                                                map6 = (Map) w24Var.get(strM11409v);
                                                                                                if (map6 == null) {
                                                                                                    qj5 qj5VarM2095h6 = c0538b.m2095h0();
                                                                                                    gu5Var4 = (gu5) qj5VarM2095h6.f19021a;
                                                                                                    str9 = this.f5705d;
                                                                                                    qj5VarM2095h6.m4804P();
                                                                                                    qj5VarM2095h6.mo1242N();
                                                                                                    lh0.m7225h(str9);
                                                                                                    lh0.m7225h(strM11409v);
                                                                                                    c1478ge5 = new C1478ge();
                                                                                                    try {
                                                                                                        cursorQuery2 = qj5VarM2095h6.m9235F0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strM11409v}, null, null, null);
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (cursorQuery2.moveToFirst()) {
                                                                                                                    it5 = it4;
                                                                                                                    while (true) {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                lq5 lq5Var2 = (lq5) ((kq5) d46.m2886z0(lq5.m7284B(), cursorQuery2.getBlob(1))).m11222e();
                                                                                                                                numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                                                list5 = (List) c1478ge5.get(numValueOf5);
                                                                                                                                if (list5 == null) {
                                                                                                                                    gu5Var5 = gu5Var4;
                                                                                                                                    try {
                                                                                                                                        arrayList3 = new ArrayList();
                                                                                                                                        c1478ge5.put(numValueOf5, arrayList3);
                                                                                                                                    } catch (SQLiteException e13) {
                                                                                                                                        e = e13;
                                                                                                                                        str10 = str9;
                                                                                                                                        cursor = cursorQuery2;
                                                                                                                                        try {
                                                                                                                                            gu5Var5.mo2082b().m2781S().m12037c(cs5.m2778W(str10), e, r10);
                                                                                                                                            map6 = Collections.EMPTY_MAP;
                                                                                                                                            if (cursor != null) {
                                                                                                                                                cursor.close();
                                                                                                                                            }
                                                                                                                                            w24Var.put(strM11409v, map6);
                                                                                                                                            it6 = map6.keySet().iterator();
                                                                                                                                            w24Var2 = w24Var;
                                                                                                                                            while (it6.hasNext()) {
                                                                                                                                                num2 = (Integer) it6.next();
                                                                                                                                                iIntValue = num2.intValue();
                                                                                                                                                if (this.f5706e.contains(num2)) {
                                                                                                                                                    gu5Var.mo2082b().m2784V().m12036b(num2, "Skipping failed audience ID");
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                it7 = ((List) map6.get(num2)).iterator();
                                                                                                                                                zM6339b = true;
                                                                                                                                                w24Var3 = w24Var2;
                                                                                                                                                while (true) {
                                                                                                                                                    if (it7.hasNext()) {
                                                                                                                                                        lq5Var = (lq5) it7.next();
                                                                                                                                                        map7 = map6;
                                                                                                                                                        if (Log.isLoggable(gu5Var.mo2082b().m2786Y(), 2)) {
                                                                                                                                                            zr5 zr5VarM2784V = gu5Var.mo2082b().m2784V();
                                                                                                                                                            if (lq5Var.m7287t()) {
                                                                                                                                                                numValueOf4 = Integer.valueOf(lq5Var.m7288u());
                                                                                                                                                            } else {
                                                                                                                                                                numValueOf4 = null;
                                                                                                                                                            }
                                                                                                                                                            zr5VarM2784V.m12038d("Evaluating filter. audience, filter, property", num2, numValueOf4, gu5Var.m4329n().m9902c(lq5Var.m7289v()));
                                                                                                                                                            gu5Var.mo2082b().m2784V().m12036b(c0538b.m2101k0().m2896q0(lq5Var), "Filter definition");
                                                                                                                                                        }
                                                                                                                                                        if (lq5Var.m7287t()) {
                                                                                                                                                        }
                                                                                                                                                        zr5 zr5VarM2782T = gu5Var.mo2082b().m2782T();
                                                                                                                                                        bs5 bs5VarM2778W = cs5.m2778W(this.f5705d);
                                                                                                                                                        if (lq5Var.m7287t()) {
                                                                                                                                                            numValueOf3 = Integer.valueOf(lq5Var.m7288u());
                                                                                                                                                        } else {
                                                                                                                                                            numValueOf3 = null;
                                                                                                                                                        }
                                                                                                                                                        zr5VarM2782T.m12037c(bs5VarM2778W, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                                                                                                        this.f5706e.add(num2);
                                                                                                                                                        map6 = map7;
                                                                                                                                                        w24Var2 = w24Var3;
                                                                                                                                                        it6 = it6;
                                                                                                                                                    } else {
                                                                                                                                                        map7 = map6;
                                                                                                                                                        w24Var3 = w24Var3;
                                                                                                                                                        it6 = it6;
                                                                                                                                                    }
                                                                                                                                                    if (!zM6339b) {
                                                                                                                                                        this.f5706e.add(num2);
                                                                                                                                                    }
                                                                                                                                                    map6 = map7;
                                                                                                                                                    w24Var2 = w24Var3;
                                                                                                                                                    it6 = it6;
                                                                                                                                                    m4083T(num2).m9190a(j65Var);
                                                                                                                                                    iIntValue = i2;
                                                                                                                                                    map6 = map7;
                                                                                                                                                    w24Var3 = w24Var3;
                                                                                                                                                    it6 = it6;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            it4 = it5;
                                                                                                                                            w24Var = w24Var2;
                                                                                                                                        } catch (Throwable th7) {
                                                                                                                                            th = th7;
                                                                                                                                            if (cursor != null) {
                                                                                                                                                cursor.close();
                                                                                                                                            }
                                                                                                                                            throw th;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    gu5Var5 = gu5Var4;
                                                                                                                                    arrayList3 = list5;
                                                                                                                                }
                                                                                                                                arrayList3.add(lq5Var2);
                                                                                                                                str10 = str9;
                                                                                                                            } catch (IOException e14) {
                                                                                                                                gu5Var5 = gu5Var4;
                                                                                                                                str10 = str9;
                                                                                                                                gu5Var5.mo2082b().m2781S().m12037c(cs5.m2778W(str10), e14, "Failed to merge filter");
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                if (!cursorQuery2.moveToNext()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                gu5Var4 = gu5Var5;
                                                                                                                                str9 = str10;
                                                                                                                            } catch (SQLiteException e15) {
                                                                                                                                e = e15;
                                                                                                                                cursor = cursorQuery2;
                                                                                                                                gu5Var5.mo2082b().m2781S().m12037c(cs5.m2778W(str10), e, r10);
                                                                                                                                map6 = Collections.EMPTY_MAP;
                                                                                                                                if (cursor != null) {
                                                                                                                                    cursor.close();
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } catch (SQLiteException e16) {
                                                                                                                            e = e16;
                                                                                                                            gu5Var5 = gu5Var4;
                                                                                                                            str10 = str9;
                                                                                                                            cursor = cursorQuery2;
                                                                                                                            gu5Var5.mo2082b().m2781S().m12037c(cs5.m2778W(str10), e, r10);
                                                                                                                            map6 = Collections.EMPTY_MAP;
                                                                                                                            if (cursor != null) {
                                                                                                                                cursor.close();
                                                                                                                            }
                                                                                                                            w24Var.put(strM11409v, map6);
                                                                                                                            it6 = map6.keySet().iterator();
                                                                                                                            w24Var2 = w24Var;
                                                                                                                            while (it6.hasNext()) {
                                                                                                                                num2 = (Integer) it6.next();
                                                                                                                                iIntValue = num2.intValue();
                                                                                                                                if (this.f5706e.contains(num2)) {
                                                                                                                                    gu5Var.mo2082b().m2784V().m12036b(num2, "Skipping failed audience ID");
                                                                                                                                    break;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                it7 = ((List) map6.get(num2)).iterator();
                                                                                                                                zM6339b = true;
                                                                                                                                w24Var3 = w24Var2;
                                                                                                                                while (true) {
                                                                                                                                    if (it7.hasNext()) {
                                                                                                                                        lq5Var = (lq5) it7.next();
                                                                                                                                        map7 = map6;
                                                                                                                                        if (Log.isLoggable(gu5Var.mo2082b().m2786Y(), 2)) {
                                                                                                                                            zr5 zr5VarM2784V2 = gu5Var.mo2082b().m2784V();
                                                                                                                                            if (lq5Var.m7287t()) {
                                                                                                                                                numValueOf4 = Integer.valueOf(lq5Var.m7288u());
                                                                                                                                            } else {
                                                                                                                                                numValueOf4 = null;
                                                                                                                                            }
                                                                                                                                            zr5VarM2784V2.m12038d("Evaluating filter. audience, filter, property", num2, numValueOf4, gu5Var.m4329n().m9902c(lq5Var.m7289v()));
                                                                                                                                            gu5Var.mo2082b().m2784V().m12036b(c0538b.m2101k0().m2896q0(lq5Var), "Filter definition");
                                                                                                                                        }
                                                                                                                                        if (lq5Var.m7287t()) {
                                                                                                                                        }
                                                                                                                                        zr5 zr5VarM2782T2 = gu5Var.mo2082b().m2782T();
                                                                                                                                        bs5 bs5VarM2778W2 = cs5.m2778W(this.f5705d);
                                                                                                                                        if (lq5Var.m7287t()) {
                                                                                                                                            numValueOf3 = Integer.valueOf(lq5Var.m7288u());
                                                                                                                                        } else {
                                                                                                                                            numValueOf3 = null;
                                                                                                                                        }
                                                                                                                                        zr5VarM2782T2.m12037c(bs5VarM2778W2, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                                                                                        this.f5706e.add(num2);
                                                                                                                                        map6 = map7;
                                                                                                                                        w24Var2 = w24Var3;
                                                                                                                                        it6 = it6;
                                                                                                                                    } else {
                                                                                                                                        map7 = map6;
                                                                                                                                        w24Var3 = w24Var3;
                                                                                                                                        it6 = it6;
                                                                                                                                    }
                                                                                                                                    if (!zM6339b) {
                                                                                                                                        this.f5706e.add(num2);
                                                                                                                                    }
                                                                                                                                    map6 = map7;
                                                                                                                                    w24Var2 = w24Var3;
                                                                                                                                    it6 = it6;
                                                                                                                                    m4083T(num2).m9190a(j65Var);
                                                                                                                                    iIntValue = i2;
                                                                                                                                    map6 = map7;
                                                                                                                                    w24Var3 = w24Var3;
                                                                                                                                    it6 = it6;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            it4 = it5;
                                                                                                                            w24Var = w24Var2;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    cursorQuery2.close();
                                                                                                                    map6 = c1478ge5;
                                                                                                                } else {
                                                                                                                    it5 = it4;
                                                                                                                    map6 = Collections.EMPTY_MAP;
                                                                                                                    cursorQuery2.close();
                                                                                                                }
                                                                                                            } catch (Throwable th8) {
                                                                                                                th = th8;
                                                                                                                cursor = cursorQuery2;
                                                                                                                if (cursor != null) {
                                                                                                                    cursor.close();
                                                                                                                }
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } catch (SQLiteException e17) {
                                                                                                            e = e17;
                                                                                                            it5 = it4;
                                                                                                        }
                                                                                                    } catch (SQLiteException e18) {
                                                                                                        e = e18;
                                                                                                        it5 = it4;
                                                                                                        gu5Var5 = gu5Var4;
                                                                                                        str10 = str9;
                                                                                                        cursor = null;
                                                                                                    } catch (Throwable th9) {
                                                                                                        th = th9;
                                                                                                        cursor = null;
                                                                                                    }
                                                                                                    w24Var.put(strM11409v, map6);
                                                                                                } else {
                                                                                                    it5 = it4;
                                                                                                }
                                                                                                it6 = map6.keySet().iterator();
                                                                                                w24Var2 = w24Var;
                                                                                                while (it6.hasNext()) {
                                                                                                    num2 = (Integer) it6.next();
                                                                                                    iIntValue = num2.intValue();
                                                                                                    if (this.f5706e.contains(num2)) {
                                                                                                        gu5Var.mo2082b().m2784V().m12036b(num2, "Skipping failed audience ID");
                                                                                                        break;
                                                                                                        break;
                                                                                                    }
                                                                                                    it7 = ((List) map6.get(num2)).iterator();
                                                                                                    zM6339b = true;
                                                                                                    w24Var3 = w24Var2;
                                                                                                    while (true) {
                                                                                                        if (it7.hasNext()) {
                                                                                                            lq5Var = (lq5) it7.next();
                                                                                                            map7 = map6;
                                                                                                            if (Log.isLoggable(gu5Var.mo2082b().m2786Y(), 2)) {
                                                                                                                zr5 zr5VarM2784V3 = gu5Var.mo2082b().m2784V();
                                                                                                                if (lq5Var.m7287t()) {
                                                                                                                    numValueOf4 = Integer.valueOf(lq5Var.m7288u());
                                                                                                                } else {
                                                                                                                    numValueOf4 = null;
                                                                                                                }
                                                                                                                zr5VarM2784V3.m12038d("Evaluating filter. audience, filter, property", num2, numValueOf4, gu5Var.m4329n().m9902c(lq5Var.m7289v()));
                                                                                                                gu5Var.mo2082b().m2784V().m12036b(c0538b.m2101k0().m2896q0(lq5Var), "Filter definition");
                                                                                                            }
                                                                                                            if (lq5Var.m7287t()) {
                                                                                                            }
                                                                                                            zr5 zr5VarM2782T3 = gu5Var.mo2082b().m2782T();
                                                                                                            bs5 bs5VarM2778W3 = cs5.m2778W(this.f5705d);
                                                                                                            if (lq5Var.m7287t()) {
                                                                                                                numValueOf3 = Integer.valueOf(lq5Var.m7288u());
                                                                                                            } else {
                                                                                                                numValueOf3 = null;
                                                                                                            }
                                                                                                            zr5VarM2782T3.m12037c(bs5VarM2778W3, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                                                            this.f5706e.add(num2);
                                                                                                            map6 = map7;
                                                                                                            w24Var2 = w24Var3;
                                                                                                            it6 = it6;
                                                                                                        } else {
                                                                                                            map7 = map6;
                                                                                                            w24Var3 = w24Var3;
                                                                                                            it6 = it6;
                                                                                                        }
                                                                                                        if (!zM6339b) {
                                                                                                            this.f5706e.add(num2);
                                                                                                        }
                                                                                                        map6 = map7;
                                                                                                        w24Var2 = w24Var3;
                                                                                                        it6 = it6;
                                                                                                        m4083T(num2).m9190a(j65Var);
                                                                                                        iIntValue = i2;
                                                                                                        map6 = map7;
                                                                                                        w24Var3 = w24Var3;
                                                                                                        it6 = it6;
                                                                                                    }
                                                                                                }
                                                                                                it4 = it5;
                                                                                                w24Var = w24Var2;
                                                                                            }
                                                                                        }
                                                                                        arrayList2 = new ArrayList();
                                                                                        C1312de<Integer> c1312de = (C1312de) this.f5707f.keySet();
                                                                                        c1312de.removeAll(this.f5706e);
                                                                                        for (Integer num7 : c1312de) {
                                                                                            int iIntValue3 = num7.intValue();
                                                                                            qe6 qe6Var2 = (qe6) this.f5707f.get(num7);
                                                                                            lh0.m7228k(qe6Var2);
                                                                                            zs5 zs5VarM9191b = qe6Var2.m9191b(iIntValue3);
                                                                                            arrayList2.add(zs5VarM9191b);
                                                                                            qj5VarM2095h1 = c0538b.m2095h0();
                                                                                            gu5Var3 = (gu5) qj5VarM2095h1.f19021a;
                                                                                            str8 = this.f5705d;
                                                                                            ou5 ou5VarM12049v = zs5VarM9191b.m12049v();
                                                                                            qj5VarM2095h1.m4804P();
                                                                                            qj5VarM2095h1.mo1242N();
                                                                                            lh0.m7225h(str8);
                                                                                            lh0.m7228k(ou5VarM12049v);
                                                                                            byte[] bArrM8008a = ou5VarM12049v.m8008a();
                                                                                            contentValues = new ContentValues();
                                                                                            contentValues.put("app_id", str8);
                                                                                            contentValues.put(str5, num7);
                                                                                            contentValues.put("current_results", bArrM8008a);
                                                                                            try {
                                                                                                try {
                                                                                                    if (qj5VarM2095h1.m9235F0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                                        gu5Var3.mo2082b().m2781S().m12036b(cs5.m2778W(str8), "Failed to insert filter results (got -1). appId");
                                                                                                    }
                                                                                                } catch (SQLiteException e19) {
                                                                                                    e = e19;
                                                                                                    gu5Var3.mo2082b().m2781S().m12037c(cs5.m2778W(str8), e, "Error storing filter results. appId");
                                                                                                }
                                                                                            } catch (SQLiteException e20) {
                                                                                                e = e20;
                                                                                            }
                                                                                        }
                                                                                        return arrayList2;
                                                                                    }
                                                                                } catch (SQLiteException e21) {
                                                                                    e = e21;
                                                                                    cursorRawQuery = null;
                                                                                } catch (Throwable th10) {
                                                                                    th = th10;
                                                                                    r7 = 0;
                                                                                    if (r7 != 0) {
                                                                                        r7.close();
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                                cursorRawQuery.close();
                                                                                r0 = c1478ge3;
                                                                                lh0.m7225h(str17);
                                                                                c1478ge4 = new C1478ge();
                                                                                if (!map2.isEmpty()) {
                                                                                    it2 = map2.keySet().iterator();
                                                                                    while (it2.hasNext()) {
                                                                                        num = (Integer) it2.next();
                                                                                        num.getClass();
                                                                                        ou5Var3 = (ou5) map2.get(num);
                                                                                        list4 = (List) r0.get(num);
                                                                                        if (list4 != null) {
                                                                                        }
                                                                                        r18 = r0;
                                                                                        it3 = it2;
                                                                                        gu5Var2 = gu5Var6;
                                                                                        c1478ge4.put(num, ou5Var3);
                                                                                        r0 = r18;
                                                                                        str15 = str15;
                                                                                        it2 = it3;
                                                                                        gu5Var6 = gu5Var2;
                                                                                    }
                                                                                }
                                                                                str4 = str15;
                                                                                gu5Var = gu5Var6;
                                                                                map3 = c1478ge4;
                                                                            } catch (Throwable th11) {
                                                                                th = th11;
                                                                                r7 = hashSet;
                                                                            }
                                                                        } else {
                                                                            str4 = "audience_id";
                                                                            gu5Var = gu5Var6;
                                                                            map3 = map2;
                                                                        }
                                                                        map5 = map3;
                                                                        map4 = map2;
                                                                        while (r17.hasNext()) {
                                                                            num4.getClass();
                                                                            ou5Var = (ou5) map5.get(num4);
                                                                            bitSet = new BitSet();
                                                                            bitSet2 = new BitSet();
                                                                            c1478ge = new C1478ge();
                                                                            if (ou5Var != null) {
                                                                                while (r3.hasNext()) {
                                                                                    if (mt5Var.m7562t()) {
                                                                                        ou5 ou5Var7 = ou5Var;
                                                                                        Integer numValueOf10 = Integer.valueOf(mt5Var.m7563u());
                                                                                        if (mt5Var.m7564v()) {
                                                                                            lValueOf = Long.valueOf(mt5Var.m7565w());
                                                                                        } else {
                                                                                            lValueOf = null;
                                                                                        }
                                                                                        c1478ge.put(numValueOf10, lValueOf);
                                                                                        ou5Var = ou5Var7;
                                                                                    }
                                                                                }
                                                                            }
                                                                            ou5Var2 = ou5Var;
                                                                            c1478ge2 = new C1478ge();
                                                                            if (ou5Var2 != null) {
                                                                                it = ou5Var2.m8697z().iterator();
                                                                                while (it.hasNext()) {
                                                                                    ru5Var = (ru5) it.next();
                                                                                    if (!ru5Var.m9662t()) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            Map map13 = map5;
                                                                            if (ou5Var2 != null) {
                                                                                i = 0;
                                                                                while (i < ou5Var2.m8692u() * 64) {
                                                                                    if (d46.m2884t0((la5) ou5Var2.m8691t(), i)) {
                                                                                        z4 = zM3630Z;
                                                                                        gu5Var.mo2082b().m2784V().m12037c(num4, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                                        bitSet2.set(i);
                                                                                        if (d46.m2884t0((la5) ou5Var2.m8693v(), i)) {
                                                                                            bitSet.set(i);
                                                                                        }
                                                                                        i++;
                                                                                        zM3630Z = z4;
                                                                                    } else {
                                                                                        z4 = zM3630Z;
                                                                                    }
                                                                                    c1478ge.remove(Integer.valueOf(i));
                                                                                    i++;
                                                                                    zM3630Z = z4;
                                                                                }
                                                                            }
                                                                            boolean z7 = zM3630Z;
                                                                            ou5 ou5Var8 = (ou5) map4.get(num4);
                                                                            if (zM3630Z2) {
                                                                                while (r2.hasNext()) {
                                                                                    int iM3164u3 = dq5Var2.m3164u();
                                                                                    Integer num8 = num4;
                                                                                    jLongValue = this.f5709w.longValue() / 1000;
                                                                                    if (dq5Var2.m3158C()) {
                                                                                        jLongValue = this.f5708v.longValue() / 1000;
                                                                                    }
                                                                                    numValueOf = Integer.valueOf(iM3164u3);
                                                                                    if (c1478ge.containsKey(numValueOf)) {
                                                                                        c1478ge.put(numValueOf, Long.valueOf(jLongValue));
                                                                                    }
                                                                                    if (c1478ge2.containsKey(numValueOf)) {
                                                                                        c1478ge2.put(numValueOf, Long.valueOf(jLongValue));
                                                                                    }
                                                                                    num4 = num8;
                                                                                }
                                                                            }
                                                                            this.f5707f.put(num4, new qe6(this, this.f5705d, ou5Var8, bitSet, bitSet2, c1478ge, c1478ge2));
                                                                            map = map;
                                                                            zM3630Z = z7;
                                                                            map4 = map4;
                                                                            zM3630Z2 = zM3630Z2;
                                                                            str3 = str3;
                                                                            map5 = map13;
                                                                        }
                                                                        str5 = str4;
                                                                    }
                                                                    str7 = str2;
                                                                    String str19 = str3;
                                                                    ?? r11 = obj2;
                                                                    if (!list.isEmpty()) {
                                                                        ig6Var = new ig6(this);
                                                                        c1478ge6 = new C1478ge();
                                                                        while (r17.hasNext()) {
                                                                            ot5VarM4935a = ig6Var.m4935a(this.f5705d, ot5Var);
                                                                            if (ot5VarM4935a != null) {
                                                                                nk5VarM9285y0 = c0538b.m2095h0().m9285y0(this.f5705d, ot5Var, ot5VarM4935a.m8676y());
                                                                                c0538b.m2095h0().m9277p0("events", nk5VarM9285y0);
                                                                                if (z) {
                                                                                    j = nk5VarM9285y0.f11236c;
                                                                                    strM8676y = ot5VarM4935a.m8676y();
                                                                                    map8 = (Map) c1478ge6.get(strM8676y);
                                                                                    if (map8 == null) {
                                                                                        qj5 qj5VarM2095h7 = c0538b.m2095h0();
                                                                                        gu5 gu5Var9 = (gu5) qj5VarM2095h7.f19021a;
                                                                                        str11 = this.f5705d;
                                                                                        qj5VarM2095h7.m4804P();
                                                                                        qj5VarM2095h7.mo1242N();
                                                                                        lh0.m7225h(str11);
                                                                                        lh0.m7225h(strM8676y);
                                                                                        c1478ge7 = new C1478ge();
                                                                                        Query = qj5VarM2095h7.m9235F0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strM8676y}, null, null, null);
                                                                                        if (Query.moveToFirst()) {
                                                                                            str12 = str11;
                                                                                            Query = Query;
                                                                                            r46 = list;
                                                                                            while (true) {
                                                                                                dq5 dq5Var6 = (dq5) ((bq5) d46.m2886z0(dq5.m3155F(), Query.getBlob(1))).m11222e();
                                                                                                numValueOf6 = Integer.valueOf(Query.getInt(0));
                                                                                                list6 = (List) c1478ge7.get(numValueOf6);
                                                                                                if (list6 == null) {
                                                                                                    r46 = Query;
                                                                                                    arrayList4 = new ArrayList();
                                                                                                    c1478ge7.put(numValueOf6, arrayList4);
                                                                                                    r48 = r46;
                                                                                                } else {
                                                                                                    r48 = Query;
                                                                                                    arrayList4 = list6;
                                                                                                }
                                                                                                arrayList4.add(dq5Var6);
                                                                                                r47 = r48;
                                                                                                if (!r47.moveToNext()) {
                                                                                                    break;
                                                                                                    break;
                                                                                                }
                                                                                                Query = r47;
                                                                                                r46 = r47;
                                                                                            }
                                                                                            r47.close();
                                                                                            map8 = c1478ge7;
                                                                                            r43 = r47;
                                                                                        } else {
                                                                                            ?? r410 = Query;
                                                                                            map8 = Collections.EMPTY_MAP;
                                                                                            r410.close();
                                                                                            r43 = r410;
                                                                                        }
                                                                                        c1478ge6.put(strM8676y, map8);
                                                                                        list = r43;
                                                                                    } else {
                                                                                        list = list;
                                                                                    }
                                                                                    while (r19.hasNext()) {
                                                                                        iIntValue2 = num6.intValue();
                                                                                        if (this.f5706e.contains(num6)) {
                                                                                            gu5Var.mo2082b().m2784V().m12036b(num6, "Skipping failed audience ID");
                                                                                        } else {
                                                                                            it8 = ((List) map8.get(num6)).iterator();
                                                                                            zM6338a = true;
                                                                                            while (true) {
                                                                                                if (!it8.hasNext()) {
                                                                                                    map9 = map8;
                                                                                                    ig6Var2 = ig6Var;
                                                                                                    num3 = num6;
                                                                                                    break;
                                                                                                }
                                                                                                dq5 dq5Var7 = (dq5) it8.next();
                                                                                                ig6Var2 = ig6Var;
                                                                                                num3 = num6;
                                                                                                map9 = map8;
                                                                                                j65Var2 = new j65(this, this.f5705d, iIntValue2, dq5Var7, 0);
                                                                                                Long l7 = this.f5708v;
                                                                                                Long l8 = this.f5709w;
                                                                                                iM3164u = dq5Var7.m3164u();
                                                                                                qe6Var = (qe6) this.f5707f.get(num3);
                                                                                                if (qe6Var == null) {
                                                                                                    z5 = false;
                                                                                                } else {
                                                                                                    z5 = qe6Var.f14123d.get(iM3164u);
                                                                                                }
                                                                                                zM6338a = j65Var2.m6338a(l7, l8, ot5VarM4935a, j, nk5VarM9285y0, z5);
                                                                                                if (!zM6338a) {
                                                                                                    this.f5706e.add(num3);
                                                                                                    break;
                                                                                                }
                                                                                                m4083T(num3).m9190a(j65Var2);
                                                                                                num6 = num3;
                                                                                                map8 = map9;
                                                                                                ig6Var = ig6Var2;
                                                                                            }
                                                                                            if (!zM6338a) {
                                                                                                this.f5706e.add(num3);
                                                                                            }
                                                                                            ig6Var = ig6Var2;
                                                                                            map8 = map9;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    continue;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if (!z) {
                                                                        return new ArrayList();
                                                                    }
                                                                    if (!list2.isEmpty()) {
                                                                        C1478ge c1478ge11 = new C1478ge();
                                                                        it4 = list2.iterator();
                                                                        w24Var = c1478ge11;
                                                                        while (it4.hasNext()) {
                                                                            xu5 xu5Var2 = (xu5) it4.next();
                                                                            strM11409v = xu5Var2.m11409v();
                                                                            map6 = (Map) w24Var.get(strM11409v);
                                                                            if (map6 == null) {
                                                                                qj5 qj5VarM2095h8 = c0538b.m2095h0();
                                                                                gu5Var4 = (gu5) qj5VarM2095h8.f19021a;
                                                                                str9 = this.f5705d;
                                                                                qj5VarM2095h8.m4804P();
                                                                                qj5VarM2095h8.mo1242N();
                                                                                lh0.m7225h(str9);
                                                                                lh0.m7225h(strM11409v);
                                                                                c1478ge5 = new C1478ge();
                                                                                cursorQuery2 = qj5VarM2095h8.m9235F0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strM11409v}, null, null, null);
                                                                                if (cursorQuery2.moveToFirst()) {
                                                                                    it5 = it4;
                                                                                    while (true) {
                                                                                        lq5 lq5Var3 = (lq5) ((kq5) d46.m2886z0(lq5.m7284B(), cursorQuery2.getBlob(1))).m11222e();
                                                                                        numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                        list5 = (List) c1478ge5.get(numValueOf5);
                                                                                        if (list5 == null) {
                                                                                            gu5Var5 = gu5Var4;
                                                                                            arrayList3 = new ArrayList();
                                                                                            c1478ge5.put(numValueOf5, arrayList3);
                                                                                        } else {
                                                                                            gu5Var5 = gu5Var4;
                                                                                            arrayList3 = list5;
                                                                                        }
                                                                                        arrayList3.add(lq5Var3);
                                                                                        str10 = str9;
                                                                                        if (!cursorQuery2.moveToNext()) {
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        gu5Var4 = gu5Var5;
                                                                                        str9 = str10;
                                                                                    }
                                                                                    cursorQuery2.close();
                                                                                    map6 = c1478ge5;
                                                                                } else {
                                                                                    it5 = it4;
                                                                                    map6 = Collections.EMPTY_MAP;
                                                                                    cursorQuery2.close();
                                                                                }
                                                                                w24Var.put(strM11409v, map6);
                                                                            } else {
                                                                                it5 = it4;
                                                                            }
                                                                            it6 = map6.keySet().iterator();
                                                                            w24Var2 = w24Var;
                                                                            while (it6.hasNext()) {
                                                                                num2 = (Integer) it6.next();
                                                                                iIntValue = num2.intValue();
                                                                                if (this.f5706e.contains(num2)) {
                                                                                    gu5Var.mo2082b().m2784V().m12036b(num2, "Skipping failed audience ID");
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                it7 = ((List) map6.get(num2)).iterator();
                                                                                zM6339b = true;
                                                                                w24Var3 = w24Var2;
                                                                                while (true) {
                                                                                    if (it7.hasNext()) {
                                                                                        lq5Var = (lq5) it7.next();
                                                                                        map7 = map6;
                                                                                        if (Log.isLoggable(gu5Var.mo2082b().m2786Y(), 2)) {
                                                                                            zr5 zr5VarM2784V4 = gu5Var.mo2082b().m2784V();
                                                                                            if (lq5Var.m7287t()) {
                                                                                                numValueOf4 = Integer.valueOf(lq5Var.m7288u());
                                                                                            } else {
                                                                                                numValueOf4 = null;
                                                                                            }
                                                                                            zr5VarM2784V4.m12038d("Evaluating filter. audience, filter, property", num2, numValueOf4, gu5Var.m4329n().m9902c(lq5Var.m7289v()));
                                                                                            gu5Var.mo2082b().m2784V().m12036b(c0538b.m2101k0().m2896q0(lq5Var), "Filter definition");
                                                                                        }
                                                                                        if (lq5Var.m7287t()) {
                                                                                        }
                                                                                        zr5 zr5VarM2782T4 = gu5Var.mo2082b().m2782T();
                                                                                        bs5 bs5VarM2778W4 = cs5.m2778W(this.f5705d);
                                                                                        if (lq5Var.m7287t()) {
                                                                                            numValueOf3 = Integer.valueOf(lq5Var.m7288u());
                                                                                        } else {
                                                                                            numValueOf3 = null;
                                                                                        }
                                                                                        zr5VarM2782T4.m12037c(bs5VarM2778W4, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                                        this.f5706e.add(num2);
                                                                                        map6 = map7;
                                                                                        w24Var2 = w24Var3;
                                                                                        it6 = it6;
                                                                                    } else {
                                                                                        map7 = map6;
                                                                                        w24Var3 = w24Var3;
                                                                                        it6 = it6;
                                                                                    }
                                                                                    if (!zM6339b) {
                                                                                        this.f5706e.add(num2);
                                                                                    }
                                                                                    map6 = map7;
                                                                                    w24Var2 = w24Var3;
                                                                                    it6 = it6;
                                                                                    m4083T(num2).m9190a(j65Var);
                                                                                    iIntValue = i2;
                                                                                    map6 = map7;
                                                                                    w24Var3 = w24Var3;
                                                                                    it6 = it6;
                                                                                }
                                                                            }
                                                                            it4 = it5;
                                                                            w24Var = w24Var2;
                                                                        }
                                                                    }
                                                                    arrayList2 = new ArrayList();
                                                                    C1312de<Integer> c1312de2 = (C1312de) this.f5707f.keySet();
                                                                    c1312de2.removeAll(this.f5706e);
                                                                    while (r3.hasNext()) {
                                                                        int iIntValue4 = num7.intValue();
                                                                        qe6 qe6Var3 = (qe6) this.f5707f.get(num7);
                                                                        lh0.m7228k(qe6Var3);
                                                                        zs5 zs5VarM9191b2 = qe6Var3.m9191b(iIntValue4);
                                                                        arrayList2.add(zs5VarM9191b2);
                                                                        qj5VarM2095h1 = c0538b.m2095h0();
                                                                        gu5Var3 = (gu5) qj5VarM2095h1.f19021a;
                                                                        str8 = this.f5705d;
                                                                        ou5 ou5VarM12049v2 = zs5VarM9191b2.m12049v();
                                                                        qj5VarM2095h1.m4804P();
                                                                        qj5VarM2095h1.mo1242N();
                                                                        lh0.m7225h(str8);
                                                                        lh0.m7228k(ou5VarM12049v2);
                                                                        byte[] bArrM8008a2 = ou5VarM12049v2.m8008a();
                                                                        contentValues = new ContentValues();
                                                                        contentValues.put("app_id", str8);
                                                                        contentValues.put(str5, num7);
                                                                        contentValues.put("current_results", bArrM8008a2);
                                                                        if (qj5VarM2095h1.m9235F0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                            gu5Var3.mo2082b().m2781S().m12036b(cs5.m2778W(str8), "Failed to insert filter results (got -1). appId");
                                                                        }
                                                                    }
                                                                    return arrayList2;
                                                                }
                                                            }
                                                            try {
                                                                if (!cursorQuery.moveToNext()) {
                                                                    break;
                                                                }
                                                                str14 = str3;
                                                                objM2778W = obj2;
                                                                r21 = r21;
                                                            } catch (SQLiteException e22) {
                                                                e = e22;
                                                                r17.mo2082b().m2781S().m12037c(cs5.m2778W(r21), e, "Database error querying filter results. appId");
                                                                Map map14 = Collections.EMPTY_MAP;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                map2 = map14;
                                                            }
                                                        } catch (SQLiteException e23) {
                                                            e = e23;
                                                            r21 = r21;
                                                            r17 = r17;
                                                            str3 = str14;
                                                            obj2 = objM2778W;
                                                            r21 = r21;
                                                            r17.mo2082b().m2781S().m12037c(cs5.m2778W(r21), e, "Database error querying filter results. appId");
                                                            Map map15 = Collections.EMPTY_MAP;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            map2 = map15;
                                                            if (map2.isEmpty()) {
                                                                str5 = "audience_id";
                                                                gu5Var = gu5Var6;
                                                            } else {
                                                                HashSet<Integer> hashSet2 = new HashSet(map2.keySet());
                                                                if (z3) {
                                                                    String str110 = this.f5705d;
                                                                    qj5VarM2095h0 = c0538b.m2095h0();
                                                                    str6 = this.f5705d;
                                                                    qj5VarM2095h0.m4804P();
                                                                    qj5VarM2095h0.mo1242N();
                                                                    lh0.m7225h(str6);
                                                                    c1478ge3 = new C1478ge();
                                                                    cursorRawQuery = qj5VarM2095h0.m9235F0().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                                                    if (cursorRawQuery.moveToFirst()) {
                                                                        do {
                                                                            numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                            arrayList = (List) c1478ge3.get(numValueOf2);
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                                c1478ge3.put(numValueOf2, arrayList);
                                                                            }
                                                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                        } while (cursorRawQuery.moveToNext());
                                                                    } else {
                                                                        c1478ge3 = Collections.EMPTY_MAP;
                                                                    }
                                                                    cursorRawQuery.close();
                                                                    r0 = c1478ge3;
                                                                    lh0.m7225h(str110);
                                                                    c1478ge4 = new C1478ge();
                                                                    if (!map2.isEmpty()) {
                                                                        it2 = map2.keySet().iterator();
                                                                        while (it2.hasNext()) {
                                                                            num = (Integer) it2.next();
                                                                            num.getClass();
                                                                            ou5Var3 = (ou5) map2.get(num);
                                                                            list4 = (List) r0.get(num);
                                                                            if (list4 != null) {
                                                                            }
                                                                            r18 = r0;
                                                                            it3 = it2;
                                                                            gu5Var2 = gu5Var6;
                                                                            c1478ge4.put(num, ou5Var3);
                                                                            r0 = r18;
                                                                            str15 = str15;
                                                                            it2 = it3;
                                                                            gu5Var6 = gu5Var2;
                                                                        }
                                                                    }
                                                                    str4 = str15;
                                                                    gu5Var = gu5Var6;
                                                                    map3 = c1478ge4;
                                                                } else {
                                                                    str4 = "audience_id";
                                                                    gu5Var = gu5Var6;
                                                                    map3 = map2;
                                                                }
                                                                map5 = map3;
                                                                map4 = map2;
                                                                while (r17.hasNext()) {
                                                                    num4.getClass();
                                                                    ou5Var = (ou5) map5.get(num4);
                                                                    bitSet = new BitSet();
                                                                    bitSet2 = new BitSet();
                                                                    c1478ge = new C1478ge();
                                                                    if (ou5Var != null) {
                                                                        while (r3.hasNext()) {
                                                                            if (mt5Var.m7562t()) {
                                                                                ou5 ou5Var9 = ou5Var;
                                                                                Integer numValueOf11 = Integer.valueOf(mt5Var.m7563u());
                                                                                if (mt5Var.m7564v()) {
                                                                                    lValueOf = Long.valueOf(mt5Var.m7565w());
                                                                                } else {
                                                                                    lValueOf = null;
                                                                                }
                                                                                c1478ge.put(numValueOf11, lValueOf);
                                                                                ou5Var = ou5Var9;
                                                                            }
                                                                        }
                                                                    }
                                                                    ou5Var2 = ou5Var;
                                                                    c1478ge2 = new C1478ge();
                                                                    if (ou5Var2 != null) {
                                                                        it = ou5Var2.m8697z().iterator();
                                                                        while (it.hasNext()) {
                                                                            ru5Var = (ru5) it.next();
                                                                            if (!ru5Var.m9662t()) {
                                                                            }
                                                                        }
                                                                    }
                                                                    Map map16 = map5;
                                                                    if (ou5Var2 != null) {
                                                                        i = 0;
                                                                        while (i < ou5Var2.m8692u() * 64) {
                                                                            if (d46.m2884t0((la5) ou5Var2.m8691t(), i)) {
                                                                                z4 = zM3630Z;
                                                                                gu5Var.mo2082b().m2784V().m12037c(num4, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                                bitSet2.set(i);
                                                                                if (d46.m2884t0((la5) ou5Var2.m8693v(), i)) {
                                                                                    bitSet.set(i);
                                                                                }
                                                                                i++;
                                                                                zM3630Z = z4;
                                                                            } else {
                                                                                z4 = zM3630Z;
                                                                            }
                                                                            c1478ge.remove(Integer.valueOf(i));
                                                                            i++;
                                                                            zM3630Z = z4;
                                                                        }
                                                                    }
                                                                    boolean z8 = zM3630Z;
                                                                    ou5 ou5Var10 = (ou5) map4.get(num4);
                                                                    if (zM3630Z2) {
                                                                        while (r2.hasNext()) {
                                                                            int iM3164u4 = dq5Var2.m3164u();
                                                                            Integer num9 = num4;
                                                                            jLongValue = this.f5709w.longValue() / 1000;
                                                                            if (dq5Var2.m3158C()) {
                                                                                jLongValue = this.f5708v.longValue() / 1000;
                                                                            }
                                                                            numValueOf = Integer.valueOf(iM3164u4);
                                                                            if (c1478ge.containsKey(numValueOf)) {
                                                                                c1478ge.put(numValueOf, Long.valueOf(jLongValue));
                                                                            }
                                                                            if (c1478ge2.containsKey(numValueOf)) {
                                                                                c1478ge2.put(numValueOf, Long.valueOf(jLongValue));
                                                                            }
                                                                            num4 = num9;
                                                                        }
                                                                    }
                                                                    this.f5707f.put(num4, new qe6(this, this.f5705d, ou5Var10, bitSet, bitSet2, c1478ge, c1478ge2));
                                                                    map = map;
                                                                    zM3630Z = z8;
                                                                    map4 = map4;
                                                                    zM3630Z2 = zM3630Z2;
                                                                    str3 = str3;
                                                                    map5 = map16;
                                                                }
                                                                str5 = str4;
                                                            }
                                                            str7 = str2;
                                                            String str111 = str3;
                                                            ?? r12 = obj2;
                                                            if (!list.isEmpty()) {
                                                                ig6Var = new ig6(this);
                                                                c1478ge6 = new C1478ge();
                                                                while (r17.hasNext()) {
                                                                    ot5VarM4935a = ig6Var.m4935a(this.f5705d, ot5Var);
                                                                    if (ot5VarM4935a != null) {
                                                                        nk5VarM9285y0 = c0538b.m2095h0().m9285y0(this.f5705d, ot5Var, ot5VarM4935a.m8676y());
                                                                        c0538b.m2095h0().m9277p0("events", nk5VarM9285y0);
                                                                        if (z) {
                                                                            j = nk5VarM9285y0.f11236c;
                                                                            strM8676y = ot5VarM4935a.m8676y();
                                                                            map8 = (Map) c1478ge6.get(strM8676y);
                                                                            if (map8 == null) {
                                                                                qj5 qj5VarM2095h9 = c0538b.m2095h0();
                                                                                gu5 gu5Var10 = (gu5) qj5VarM2095h9.f19021a;
                                                                                str11 = this.f5705d;
                                                                                qj5VarM2095h9.m4804P();
                                                                                qj5VarM2095h9.mo1242N();
                                                                                lh0.m7225h(str11);
                                                                                lh0.m7225h(strM8676y);
                                                                                c1478ge7 = new C1478ge();
                                                                                Query = qj5VarM2095h9.m9235F0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strM8676y}, null, null, null);
                                                                                if (Query.moveToFirst()) {
                                                                                    str12 = str11;
                                                                                    Query = Query;
                                                                                    r46 = list;
                                                                                    while (true) {
                                                                                        dq5 dq5Var8 = (dq5) ((bq5) d46.m2886z0(dq5.m3155F(), Query.getBlob(1))).m11222e();
                                                                                        numValueOf6 = Integer.valueOf(Query.getInt(0));
                                                                                        list6 = (List) c1478ge7.get(numValueOf6);
                                                                                        if (list6 == null) {
                                                                                            r46 = Query;
                                                                                            arrayList4 = new ArrayList();
                                                                                            c1478ge7.put(numValueOf6, arrayList4);
                                                                                            r48 = r46;
                                                                                        } else {
                                                                                            r48 = Query;
                                                                                            arrayList4 = list6;
                                                                                        }
                                                                                        arrayList4.add(dq5Var8);
                                                                                        r47 = r48;
                                                                                        if (!r47.moveToNext()) {
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        Query = r47;
                                                                                        r46 = r47;
                                                                                    }
                                                                                    r47.close();
                                                                                    map8 = c1478ge7;
                                                                                    r43 = r47;
                                                                                } else {
                                                                                    ?? r411 = Query;
                                                                                    map8 = Collections.EMPTY_MAP;
                                                                                    r411.close();
                                                                                    r43 = r411;
                                                                                }
                                                                                c1478ge6.put(strM8676y, map8);
                                                                                list = r43;
                                                                            } else {
                                                                                list = list;
                                                                            }
                                                                            while (r19.hasNext()) {
                                                                                iIntValue2 = num6.intValue();
                                                                                if (this.f5706e.contains(num6)) {
                                                                                    gu5Var.mo2082b().m2784V().m12036b(num6, "Skipping failed audience ID");
                                                                                } else {
                                                                                    it8 = ((List) map8.get(num6)).iterator();
                                                                                    zM6338a = true;
                                                                                    while (true) {
                                                                                        if (!it8.hasNext()) {
                                                                                            map9 = map8;
                                                                                            ig6Var2 = ig6Var;
                                                                                            num3 = num6;
                                                                                            break;
                                                                                        }
                                                                                        dq5 dq5Var9 = (dq5) it8.next();
                                                                                        ig6Var2 = ig6Var;
                                                                                        num3 = num6;
                                                                                        map9 = map8;
                                                                                        j65Var2 = new j65(this, this.f5705d, iIntValue2, dq5Var9, 0);
                                                                                        Long l9 = this.f5708v;
                                                                                        Long l10 = this.f5709w;
                                                                                        iM3164u = dq5Var9.m3164u();
                                                                                        qe6Var = (qe6) this.f5707f.get(num3);
                                                                                        if (qe6Var == null) {
                                                                                            z5 = false;
                                                                                        } else {
                                                                                            z5 = qe6Var.f14123d.get(iM3164u);
                                                                                        }
                                                                                        zM6338a = j65Var2.m6338a(l9, l10, ot5VarM4935a, j, nk5VarM9285y0, z5);
                                                                                        if (!zM6338a) {
                                                                                            this.f5706e.add(num3);
                                                                                            break;
                                                                                        }
                                                                                        m4083T(num3).m9190a(j65Var2);
                                                                                        num6 = num3;
                                                                                        map8 = map9;
                                                                                        ig6Var = ig6Var2;
                                                                                    }
                                                                                    if (!zM6338a) {
                                                                                        this.f5706e.add(num3);
                                                                                    }
                                                                                    ig6Var = ig6Var2;
                                                                                    map8 = map9;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if (!z) {
                                                                return new ArrayList();
                                                            }
                                                            if (!list2.isEmpty()) {
                                                                C1478ge c1478ge12 = new C1478ge();
                                                                it4 = list2.iterator();
                                                                w24Var = c1478ge12;
                                                                while (it4.hasNext()) {
                                                                    xu5 xu5Var3 = (xu5) it4.next();
                                                                    strM11409v = xu5Var3.m11409v();
                                                                    map6 = (Map) w24Var.get(strM11409v);
                                                                    if (map6 == null) {
                                                                        qj5 qj5VarM2095h10 = c0538b.m2095h0();
                                                                        gu5Var4 = (gu5) qj5VarM2095h10.f19021a;
                                                                        str9 = this.f5705d;
                                                                        qj5VarM2095h10.m4804P();
                                                                        qj5VarM2095h10.mo1242N();
                                                                        lh0.m7225h(str9);
                                                                        lh0.m7225h(strM11409v);
                                                                        c1478ge5 = new C1478ge();
                                                                        cursorQuery2 = qj5VarM2095h10.m9235F0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strM11409v}, null, null, null);
                                                                        if (cursorQuery2.moveToFirst()) {
                                                                            it5 = it4;
                                                                            while (true) {
                                                                                lq5 lq5Var4 = (lq5) ((kq5) d46.m2886z0(lq5.m7284B(), cursorQuery2.getBlob(1))).m11222e();
                                                                                numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                list5 = (List) c1478ge5.get(numValueOf5);
                                                                                if (list5 == null) {
                                                                                    gu5Var5 = gu5Var4;
                                                                                    arrayList3 = new ArrayList();
                                                                                    c1478ge5.put(numValueOf5, arrayList3);
                                                                                } else {
                                                                                    gu5Var5 = gu5Var4;
                                                                                    arrayList3 = list5;
                                                                                }
                                                                                arrayList3.add(lq5Var4);
                                                                                str10 = str9;
                                                                                if (!cursorQuery2.moveToNext()) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                gu5Var4 = gu5Var5;
                                                                                str9 = str10;
                                                                            }
                                                                            cursorQuery2.close();
                                                                            map6 = c1478ge5;
                                                                        } else {
                                                                            it5 = it4;
                                                                            map6 = Collections.EMPTY_MAP;
                                                                            cursorQuery2.close();
                                                                        }
                                                                        w24Var.put(strM11409v, map6);
                                                                    } else {
                                                                        it5 = it4;
                                                                    }
                                                                    it6 = map6.keySet().iterator();
                                                                    w24Var2 = w24Var;
                                                                    while (it6.hasNext()) {
                                                                        num2 = (Integer) it6.next();
                                                                        iIntValue = num2.intValue();
                                                                        if (this.f5706e.contains(num2)) {
                                                                            gu5Var.mo2082b().m2784V().m12036b(num2, "Skipping failed audience ID");
                                                                            break;
                                                                            break;
                                                                        }
                                                                        it7 = ((List) map6.get(num2)).iterator();
                                                                        zM6339b = true;
                                                                        w24Var3 = w24Var2;
                                                                        while (true) {
                                                                            if (it7.hasNext()) {
                                                                                lq5Var = (lq5) it7.next();
                                                                                map7 = map6;
                                                                                if (Log.isLoggable(gu5Var.mo2082b().m2786Y(), 2)) {
                                                                                    zr5 zr5VarM2784V5 = gu5Var.mo2082b().m2784V();
                                                                                    if (lq5Var.m7287t()) {
                                                                                        numValueOf4 = Integer.valueOf(lq5Var.m7288u());
                                                                                    } else {
                                                                                        numValueOf4 = null;
                                                                                    }
                                                                                    zr5VarM2784V5.m12038d("Evaluating filter. audience, filter, property", num2, numValueOf4, gu5Var.m4329n().m9902c(lq5Var.m7289v()));
                                                                                    gu5Var.mo2082b().m2784V().m12036b(c0538b.m2101k0().m2896q0(lq5Var), "Filter definition");
                                                                                }
                                                                                if (lq5Var.m7287t()) {
                                                                                }
                                                                                zr5 zr5VarM2782T5 = gu5Var.mo2082b().m2782T();
                                                                                bs5 bs5VarM2778W5 = cs5.m2778W(this.f5705d);
                                                                                if (lq5Var.m7287t()) {
                                                                                    numValueOf3 = Integer.valueOf(lq5Var.m7288u());
                                                                                } else {
                                                                                    numValueOf3 = null;
                                                                                }
                                                                                zr5VarM2782T5.m12037c(bs5VarM2778W5, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                                this.f5706e.add(num2);
                                                                                map6 = map7;
                                                                                w24Var2 = w24Var3;
                                                                                it6 = it6;
                                                                            } else {
                                                                                map7 = map6;
                                                                                w24Var3 = w24Var3;
                                                                                it6 = it6;
                                                                            }
                                                                            if (!zM6339b) {
                                                                                this.f5706e.add(num2);
                                                                            }
                                                                            map6 = map7;
                                                                            w24Var2 = w24Var3;
                                                                            it6 = it6;
                                                                            m4083T(num2).m9190a(j65Var);
                                                                            iIntValue = i2;
                                                                            map6 = map7;
                                                                            w24Var3 = w24Var3;
                                                                            it6 = it6;
                                                                        }
                                                                    }
                                                                    it4 = it5;
                                                                    w24Var = w24Var2;
                                                                }
                                                            }
                                                            arrayList2 = new ArrayList();
                                                            C1312de<Integer> c1312de3 = (C1312de) this.f5707f.keySet();
                                                            c1312de3.removeAll(this.f5706e);
                                                            while (r3.hasNext()) {
                                                                int iIntValue5 = num7.intValue();
                                                                qe6 qe6Var4 = (qe6) this.f5707f.get(num7);
                                                                lh0.m7228k(qe6Var4);
                                                                zs5 zs5VarM9191b3 = qe6Var4.m9191b(iIntValue5);
                                                                arrayList2.add(zs5VarM9191b3);
                                                                qj5VarM2095h1 = c0538b.m2095h0();
                                                                gu5Var3 = (gu5) qj5VarM2095h1.f19021a;
                                                                str8 = this.f5705d;
                                                                ou5 ou5VarM12049v3 = zs5VarM9191b3.m12049v();
                                                                qj5VarM2095h1.m4804P();
                                                                qj5VarM2095h1.mo1242N();
                                                                lh0.m7225h(str8);
                                                                lh0.m7228k(ou5VarM12049v3);
                                                                byte[] bArrM8008a3 = ou5VarM12049v3.m8008a();
                                                                contentValues = new ContentValues();
                                                                contentValues.put("app_id", str8);
                                                                contentValues.put(str5, num7);
                                                                contentValues.put("current_results", bArrM8008a3);
                                                                if (qj5VarM2095h1.m9235F0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                    gu5Var3.mo2082b().m2781S().m12036b(cs5.m2778W(str8), "Failed to insert filter results (got -1). appId");
                                                                }
                                                            }
                                                            return arrayList2;
                                                        }
                                                    }
                                                    cursorQuery.close();
                                                    obj = obj3;
                                                    r5 = r6;
                                                    map2 = c1478ge8;
                                                } else {
                                                    Map map17 = Collections.EMPTY_MAP;
                                                    cursorQuery.close();
                                                    map2 = map17;
                                                    str3 = "Failed to merge filter. appId";
                                                    obj2 = "Database error querying filters. appId";
                                                    obj = obj;
                                                    r5 = r5;
                                                }
                                                if (map2.isEmpty()) {
                                                    str5 = "audience_id";
                                                    gu5Var = gu5Var6;
                                                } else {
                                                    HashSet<Integer> hashSet3 = new HashSet(map2.keySet());
                                                    if (z3) {
                                                        String str112 = this.f5705d;
                                                        qj5VarM2095h0 = c0538b.m2095h0();
                                                        str6 = this.f5705d;
                                                        qj5VarM2095h0.m4804P();
                                                        qj5VarM2095h0.mo1242N();
                                                        lh0.m7225h(str6);
                                                        c1478ge3 = new C1478ge();
                                                        cursorRawQuery = qj5VarM2095h0.m9235F0().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                                        if (cursorRawQuery.moveToFirst()) {
                                                            do {
                                                                numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                arrayList = (List) c1478ge3.get(numValueOf2);
                                                                if (arrayList == null) {
                                                                    arrayList = new ArrayList();
                                                                    c1478ge3.put(numValueOf2, arrayList);
                                                                }
                                                                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                            } while (cursorRawQuery.moveToNext());
                                                        } else {
                                                            c1478ge3 = Collections.EMPTY_MAP;
                                                        }
                                                        cursorRawQuery.close();
                                                        r0 = c1478ge3;
                                                        lh0.m7225h(str112);
                                                        c1478ge4 = new C1478ge();
                                                        if (!map2.isEmpty()) {
                                                            it2 = map2.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                num = (Integer) it2.next();
                                                                num.getClass();
                                                                ou5Var3 = (ou5) map2.get(num);
                                                                list4 = (List) r0.get(num);
                                                                if (list4 != null) {
                                                                }
                                                                r18 = r0;
                                                                it3 = it2;
                                                                gu5Var2 = gu5Var6;
                                                                c1478ge4.put(num, ou5Var3);
                                                                r0 = r18;
                                                                str15 = str15;
                                                                it2 = it3;
                                                                gu5Var6 = gu5Var2;
                                                            }
                                                        }
                                                        str4 = str15;
                                                        gu5Var = gu5Var6;
                                                        map3 = c1478ge4;
                                                    } else {
                                                        str4 = "audience_id";
                                                        gu5Var = gu5Var6;
                                                        map3 = map2;
                                                    }
                                                    map5 = map3;
                                                    map4 = map2;
                                                    while (r17.hasNext()) {
                                                        num4.getClass();
                                                        ou5Var = (ou5) map5.get(num4);
                                                        bitSet = new BitSet();
                                                        bitSet2 = new BitSet();
                                                        c1478ge = new C1478ge();
                                                        if (ou5Var != null) {
                                                            while (r3.hasNext()) {
                                                                if (mt5Var.m7562t()) {
                                                                    ou5 ou5Var11 = ou5Var;
                                                                    Integer numValueOf12 = Integer.valueOf(mt5Var.m7563u());
                                                                    if (mt5Var.m7564v()) {
                                                                        lValueOf = Long.valueOf(mt5Var.m7565w());
                                                                    } else {
                                                                        lValueOf = null;
                                                                    }
                                                                    c1478ge.put(numValueOf12, lValueOf);
                                                                    ou5Var = ou5Var11;
                                                                }
                                                            }
                                                        }
                                                        ou5Var2 = ou5Var;
                                                        c1478ge2 = new C1478ge();
                                                        if (ou5Var2 != null) {
                                                            it = ou5Var2.m8697z().iterator();
                                                            while (it.hasNext()) {
                                                                ru5Var = (ru5) it.next();
                                                                if (!ru5Var.m9662t()) {
                                                                }
                                                            }
                                                        }
                                                        Map map18 = map5;
                                                        if (ou5Var2 != null) {
                                                            i = 0;
                                                            while (i < ou5Var2.m8692u() * 64) {
                                                                if (d46.m2884t0((la5) ou5Var2.m8691t(), i)) {
                                                                    z4 = zM3630Z;
                                                                    gu5Var.mo2082b().m2784V().m12037c(num4, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                                                    bitSet2.set(i);
                                                                    if (d46.m2884t0((la5) ou5Var2.m8693v(), i)) {
                                                                        bitSet.set(i);
                                                                    }
                                                                    i++;
                                                                    zM3630Z = z4;
                                                                } else {
                                                                    z4 = zM3630Z;
                                                                }
                                                                c1478ge.remove(Integer.valueOf(i));
                                                                i++;
                                                                zM3630Z = z4;
                                                            }
                                                        }
                                                        boolean z9 = zM3630Z;
                                                        ou5 ou5Var12 = (ou5) map4.get(num4);
                                                        if (zM3630Z2) {
                                                            while (r2.hasNext()) {
                                                                int iM3164u5 = dq5Var2.m3164u();
                                                                Integer num10 = num4;
                                                                jLongValue = this.f5709w.longValue() / 1000;
                                                                if (dq5Var2.m3158C()) {
                                                                    jLongValue = this.f5708v.longValue() / 1000;
                                                                }
                                                                numValueOf = Integer.valueOf(iM3164u5);
                                                                if (c1478ge.containsKey(numValueOf)) {
                                                                    c1478ge.put(numValueOf, Long.valueOf(jLongValue));
                                                                }
                                                                if (c1478ge2.containsKey(numValueOf)) {
                                                                    c1478ge2.put(numValueOf, Long.valueOf(jLongValue));
                                                                }
                                                                num4 = num10;
                                                            }
                                                        }
                                                        this.f5707f.put(num4, new qe6(this, this.f5705d, ou5Var12, bitSet, bitSet2, c1478ge, c1478ge2));
                                                        map = map;
                                                        zM3630Z = z9;
                                                        map4 = map4;
                                                        zM3630Z2 = zM3630Z2;
                                                        str3 = str3;
                                                        map5 = map18;
                                                    }
                                                    str5 = str4;
                                                }
                                                str7 = str2;
                                                String str113 = str3;
                                                ?? r13 = obj2;
                                                if (!list.isEmpty()) {
                                                    ig6Var = new ig6(this);
                                                    c1478ge6 = new C1478ge();
                                                    while (r17.hasNext()) {
                                                        ot5VarM4935a = ig6Var.m4935a(this.f5705d, ot5Var);
                                                        if (ot5VarM4935a != null) {
                                                            nk5VarM9285y0 = c0538b.m2095h0().m9285y0(this.f5705d, ot5Var, ot5VarM4935a.m8676y());
                                                            c0538b.m2095h0().m9277p0("events", nk5VarM9285y0);
                                                            if (z) {
                                                                j = nk5VarM9285y0.f11236c;
                                                                strM8676y = ot5VarM4935a.m8676y();
                                                                map8 = (Map) c1478ge6.get(strM8676y);
                                                                if (map8 == null) {
                                                                    qj5 qj5VarM2095h11 = c0538b.m2095h0();
                                                                    gu5 gu5Var11 = (gu5) qj5VarM2095h11.f19021a;
                                                                    str11 = this.f5705d;
                                                                    qj5VarM2095h11.m4804P();
                                                                    qj5VarM2095h11.mo1242N();
                                                                    lh0.m7225h(str11);
                                                                    lh0.m7225h(strM8676y);
                                                                    c1478ge7 = new C1478ge();
                                                                    Query = qj5VarM2095h11.m9235F0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strM8676y}, null, null, null);
                                                                    if (Query.moveToFirst()) {
                                                                        str12 = str11;
                                                                        Query = Query;
                                                                        r46 = list;
                                                                        while (true) {
                                                                            dq5 dq5Var10 = (dq5) ((bq5) d46.m2886z0(dq5.m3155F(), Query.getBlob(1))).m11222e();
                                                                            numValueOf6 = Integer.valueOf(Query.getInt(0));
                                                                            list6 = (List) c1478ge7.get(numValueOf6);
                                                                            if (list6 == null) {
                                                                                r46 = Query;
                                                                                arrayList4 = new ArrayList();
                                                                                c1478ge7.put(numValueOf6, arrayList4);
                                                                                r48 = r46;
                                                                            } else {
                                                                                r48 = Query;
                                                                                arrayList4 = list6;
                                                                            }
                                                                            arrayList4.add(dq5Var10);
                                                                            r47 = r48;
                                                                            if (!r47.moveToNext()) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            Query = r47;
                                                                            r46 = r47;
                                                                        }
                                                                        r47.close();
                                                                        map8 = c1478ge7;
                                                                        r43 = r47;
                                                                    } else {
                                                                        ?? r412 = Query;
                                                                        map8 = Collections.EMPTY_MAP;
                                                                        r412.close();
                                                                        r43 = r412;
                                                                    }
                                                                    c1478ge6.put(strM8676y, map8);
                                                                    list = r43;
                                                                } else {
                                                                    list = list;
                                                                }
                                                                while (r19.hasNext()) {
                                                                    iIntValue2 = num6.intValue();
                                                                    if (this.f5706e.contains(num6)) {
                                                                        gu5Var.mo2082b().m2784V().m12036b(num6, "Skipping failed audience ID");
                                                                    } else {
                                                                        it8 = ((List) map8.get(num6)).iterator();
                                                                        zM6338a = true;
                                                                        while (true) {
                                                                            if (!it8.hasNext()) {
                                                                                map9 = map8;
                                                                                ig6Var2 = ig6Var;
                                                                                num3 = num6;
                                                                                break;
                                                                            }
                                                                            dq5 dq5Var11 = (dq5) it8.next();
                                                                            ig6Var2 = ig6Var;
                                                                            num3 = num6;
                                                                            map9 = map8;
                                                                            j65Var2 = new j65(this, this.f5705d, iIntValue2, dq5Var11, 0);
                                                                            Long l11 = this.f5708v;
                                                                            Long l12 = this.f5709w;
                                                                            iM3164u = dq5Var11.m3164u();
                                                                            qe6Var = (qe6) this.f5707f.get(num3);
                                                                            if (qe6Var == null) {
                                                                                z5 = false;
                                                                            } else {
                                                                                z5 = qe6Var.f14123d.get(iM3164u);
                                                                            }
                                                                            zM6338a = j65Var2.m6338a(l11, l12, ot5VarM4935a, j, nk5VarM9285y0, z5);
                                                                            if (!zM6338a) {
                                                                                this.f5706e.add(num3);
                                                                                break;
                                                                            }
                                                                            m4083T(num3).m9190a(j65Var2);
                                                                            num6 = num3;
                                                                            map8 = map9;
                                                                            ig6Var = ig6Var2;
                                                                        }
                                                                        if (!zM6338a) {
                                                                            this.f5706e.add(num3);
                                                                        }
                                                                        ig6Var = ig6Var2;
                                                                        map8 = map9;
                                                                    }
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                    }
                                                }
                                                if (!z) {
                                                    return new ArrayList();
                                                }
                                                if (!list2.isEmpty()) {
                                                    C1478ge c1478ge13 = new C1478ge();
                                                    it4 = list2.iterator();
                                                    w24Var = c1478ge13;
                                                    while (it4.hasNext()) {
                                                        xu5 xu5Var4 = (xu5) it4.next();
                                                        strM11409v = xu5Var4.m11409v();
                                                        map6 = (Map) w24Var.get(strM11409v);
                                                        if (map6 == null) {
                                                            qj5 qj5VarM2095h12 = c0538b.m2095h0();
                                                            gu5Var4 = (gu5) qj5VarM2095h12.f19021a;
                                                            str9 = this.f5705d;
                                                            qj5VarM2095h12.m4804P();
                                                            qj5VarM2095h12.mo1242N();
                                                            lh0.m7225h(str9);
                                                            lh0.m7225h(strM11409v);
                                                            c1478ge5 = new C1478ge();
                                                            cursorQuery2 = qj5VarM2095h12.m9235F0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strM11409v}, null, null, null);
                                                            if (cursorQuery2.moveToFirst()) {
                                                                it5 = it4;
                                                                while (true) {
                                                                    lq5 lq5Var5 = (lq5) ((kq5) d46.m2886z0(lq5.m7284B(), cursorQuery2.getBlob(1))).m11222e();
                                                                    numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                    list5 = (List) c1478ge5.get(numValueOf5);
                                                                    if (list5 == null) {
                                                                        gu5Var5 = gu5Var4;
                                                                        arrayList3 = new ArrayList();
                                                                        c1478ge5.put(numValueOf5, arrayList3);
                                                                    } else {
                                                                        gu5Var5 = gu5Var4;
                                                                        arrayList3 = list5;
                                                                    }
                                                                    arrayList3.add(lq5Var5);
                                                                    str10 = str9;
                                                                    if (!cursorQuery2.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    gu5Var4 = gu5Var5;
                                                                    str9 = str10;
                                                                }
                                                                cursorQuery2.close();
                                                                map6 = c1478ge5;
                                                            } else {
                                                                it5 = it4;
                                                                map6 = Collections.EMPTY_MAP;
                                                                cursorQuery2.close();
                                                            }
                                                            w24Var.put(strM11409v, map6);
                                                        } else {
                                                            it5 = it4;
                                                        }
                                                        it6 = map6.keySet().iterator();
                                                        w24Var2 = w24Var;
                                                        while (it6.hasNext()) {
                                                            num2 = (Integer) it6.next();
                                                            iIntValue = num2.intValue();
                                                            if (this.f5706e.contains(num2)) {
                                                                gu5Var.mo2082b().m2784V().m12036b(num2, "Skipping failed audience ID");
                                                                break;
                                                                break;
                                                            }
                                                            it7 = ((List) map6.get(num2)).iterator();
                                                            zM6339b = true;
                                                            w24Var3 = w24Var2;
                                                            while (true) {
                                                                if (it7.hasNext()) {
                                                                    lq5Var = (lq5) it7.next();
                                                                    map7 = map6;
                                                                    if (Log.isLoggable(gu5Var.mo2082b().m2786Y(), 2)) {
                                                                        zr5 zr5VarM2784V6 = gu5Var.mo2082b().m2784V();
                                                                        if (lq5Var.m7287t()) {
                                                                            numValueOf4 = Integer.valueOf(lq5Var.m7288u());
                                                                        } else {
                                                                            numValueOf4 = null;
                                                                        }
                                                                        zr5VarM2784V6.m12038d("Evaluating filter. audience, filter, property", num2, numValueOf4, gu5Var.m4329n().m9902c(lq5Var.m7289v()));
                                                                        gu5Var.mo2082b().m2784V().m12036b(c0538b.m2101k0().m2896q0(lq5Var), "Filter definition");
                                                                    }
                                                                    if (lq5Var.m7287t()) {
                                                                    }
                                                                    zr5 zr5VarM2782T6 = gu5Var.mo2082b().m2782T();
                                                                    bs5 bs5VarM2778W6 = cs5.m2778W(this.f5705d);
                                                                    if (lq5Var.m7287t()) {
                                                                        numValueOf3 = Integer.valueOf(lq5Var.m7288u());
                                                                    } else {
                                                                        numValueOf3 = null;
                                                                    }
                                                                    zr5VarM2782T6.m12037c(bs5VarM2778W6, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                                    this.f5706e.add(num2);
                                                                    map6 = map7;
                                                                    w24Var2 = w24Var3;
                                                                    it6 = it6;
                                                                } else {
                                                                    map7 = map6;
                                                                    w24Var3 = w24Var3;
                                                                    it6 = it6;
                                                                }
                                                                if (!zM6339b) {
                                                                    this.f5706e.add(num2);
                                                                }
                                                                map6 = map7;
                                                                w24Var2 = w24Var3;
                                                                it6 = it6;
                                                                m4083T(num2).m9190a(j65Var);
                                                                iIntValue = i2;
                                                                map6 = map7;
                                                                w24Var3 = w24Var3;
                                                                it6 = it6;
                                                            }
                                                        }
                                                        it4 = it5;
                                                        w24Var = w24Var2;
                                                    }
                                                }
                                                arrayList2 = new ArrayList();
                                                C1312de<Integer> c1312de4 = (C1312de) this.f5707f.keySet();
                                                c1312de4.removeAll(this.f5706e);
                                                while (r3.hasNext()) {
                                                    int iIntValue6 = num7.intValue();
                                                    qe6 qe6Var5 = (qe6) this.f5707f.get(num7);
                                                    lh0.m7228k(qe6Var5);
                                                    zs5 zs5VarM9191b4 = qe6Var5.m9191b(iIntValue6);
                                                    arrayList2.add(zs5VarM9191b4);
                                                    qj5VarM2095h1 = c0538b.m2095h0();
                                                    gu5Var3 = (gu5) qj5VarM2095h1.f19021a;
                                                    str8 = this.f5705d;
                                                    ou5 ou5VarM12049v4 = zs5VarM9191b4.m12049v();
                                                    qj5VarM2095h1.m4804P();
                                                    qj5VarM2095h1.mo1242N();
                                                    lh0.m7225h(str8);
                                                    lh0.m7228k(ou5VarM12049v4);
                                                    byte[] bArrM8008a4 = ou5VarM12049v4.m8008a();
                                                    contentValues = new ContentValues();
                                                    contentValues.put("app_id", str8);
                                                    contentValues.put(str5, num7);
                                                    contentValues.put("current_results", bArrM8008a4);
                                                    if (qj5VarM2095h1.m9235F0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                        gu5Var3.mo2082b().m2781S().m12036b(cs5.m2778W(str8), "Failed to insert filter results (got -1). appId");
                                                    }
                                                }
                                                return arrayList2;
                                            }
                                        }
                                        r111.close();
                                        map = c1478ge9;
                                    } else {
                                        str2 = "data";
                                        Query2.close();
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    r19 = Query2;
                                }
                            } catch (SQLiteException e24) {
                                e = e24;
                                str2 = "data";
                            }
                        } catch (SQLiteException e25) {
                            e = e25;
                            str2 = "data";
                            r9 = 0;
                        } catch (Throwable th13) {
                            th = th13;
                            r9 = 0;
                        }
                        qj5 qj5VarM2095h13 = c0538b.m2095h0();
                        obj = (gu5) qj5VarM2095h13.f19021a;
                        r5 = this.f5705d;
                        qj5VarM2095h13.m4804P();
                        qj5VarM2095h13.mo1242N();
                        lh0.m7225h(r5);
                        cursorQuery = qj5VarM2095h13.m9235F0().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{r5}, null, null, null);
                        if (cursorQuery.moveToFirst()) {
                            Map map19 = Collections.EMPTY_MAP;
                            cursorQuery.close();
                            map2 = map19;
                            str3 = "Failed to merge filter. appId";
                            obj2 = "Database error querying filters. appId";
                            obj = obj;
                            r5 = r5;
                        } else {
                            c1478ge8 = new C1478ge();
                            r17 = obj;
                            r21 = r5;
                            while (true) {
                                i3 = cursorQuery.getInt(0);
                                ou5 ou5Var13 = (ou5) ((mu5) d46.m2886z0(ou5.m8680B(), cursorQuery.getBlob(1))).m11222e();
                                Object objValueOf2 = Integer.valueOf(i3);
                                c1478ge8.put(objValueOf2, ou5Var13);
                                str3 = str14;
                                obj2 = objM2778W;
                                obj3 = objValueOf2;
                                r6 = r21;
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                    break;
                                }
                                str14 = str3;
                                objM2778W = obj2;
                                r21 = r21;
                            }
                            cursorQuery.close();
                            obj = obj3;
                            r5 = r6;
                            map2 = c1478ge8;
                        }
                        if (map2.isEmpty()) {
                            str5 = "audience_id";
                            gu5Var = gu5Var6;
                        } else {
                            HashSet<Integer> hashSet4 = new HashSet(map2.keySet());
                            if (z3) {
                                String str114 = this.f5705d;
                                qj5VarM2095h0 = c0538b.m2095h0();
                                str6 = this.f5705d;
                                qj5VarM2095h0.m4804P();
                                qj5VarM2095h0.mo1242N();
                                lh0.m7225h(str6);
                                c1478ge3 = new C1478ge();
                                cursorRawQuery = qj5VarM2095h0.m9235F0().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                        arrayList = (List) c1478ge3.get(numValueOf2);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            c1478ge3.put(numValueOf2, arrayList);
                                        }
                                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    c1478ge3 = Collections.EMPTY_MAP;
                                }
                                cursorRawQuery.close();
                                r0 = c1478ge3;
                                lh0.m7225h(str114);
                                c1478ge4 = new C1478ge();
                                if (!map2.isEmpty()) {
                                    it2 = map2.keySet().iterator();
                                    while (it2.hasNext()) {
                                        num = (Integer) it2.next();
                                        num.getClass();
                                        ou5Var3 = (ou5) map2.get(num);
                                        list4 = (List) r0.get(num);
                                        if (list4 != null || list4.isEmpty()) {
                                            r18 = r0;
                                            it3 = it2;
                                            gu5Var2 = gu5Var6;
                                            c1478ge4.put(num, ou5Var3);
                                            r0 = r18;
                                            str15 = str15;
                                            it2 = it3;
                                            gu5Var6 = gu5Var2;
                                        } else {
                                            ?? r112 = r0;
                                            it3 = it2;
                                            List listM2898v0 = c0538b.m2101k0().m2898v0((la5) ou5Var3.m8693v(), list4);
                                            if (listM2898v0.isEmpty()) {
                                                r0 = r112;
                                                it2 = it3;
                                            } else {
                                                mu5 mu5Var = (mu5) ou5Var3.m282k();
                                                mu5Var.m7571i();
                                                mu5Var.m11220c();
                                                ((ou5) mu5Var.f18811b).m8685F(listM2898v0);
                                                List listM2898v1 = c0538b.m2101k0().m2898v0((la5) ou5Var3.m8691t(), list4);
                                                mu5Var.m7570h();
                                                mu5Var.m11220c();
                                                ((ou5) mu5Var.f18811b).m8683D(listM2898v1);
                                                ArrayList arrayList6 = new ArrayList();
                                                Iterator it10 = ou5Var3.m8695x().iterator();
                                                while (it10.hasNext()) {
                                                    Iterator it11 = it10;
                                                    mt5 mt5Var2 = (mt5) it10.next();
                                                    gu5 gu5Var12 = gu5Var6;
                                                    if (!list4.contains(Integer.valueOf(mt5Var2.m7563u()))) {
                                                        arrayList6.add(mt5Var2);
                                                    }
                                                    it10 = it11;
                                                    gu5Var6 = gu5Var12;
                                                }
                                                gu5Var2 = gu5Var6;
                                                mu5Var.m7572j();
                                                mu5Var.m11220c();
                                                ((ou5) mu5Var.f18811b).m8687H(arrayList6);
                                                ArrayList arrayList7 = new ArrayList();
                                                for (ru5 ru5Var2 : ou5Var3.m8697z()) {
                                                    if (!list4.contains(Integer.valueOf(ru5Var2.m9663u()))) {
                                                        arrayList7.add(ru5Var2);
                                                    }
                                                }
                                                mu5Var.m7573k();
                                                mu5Var.m11220c();
                                                ((ou5) mu5Var.f18811b).m8689J(arrayList7);
                                                c1478ge4.put(num, (ou5) mu5Var.m11222e());
                                                r18 = r112;
                                                r0 = r18;
                                                str15 = str15;
                                                it2 = it3;
                                                gu5Var6 = gu5Var2;
                                            }
                                        }
                                    }
                                }
                                str4 = str15;
                                gu5Var = gu5Var6;
                                map3 = c1478ge4;
                            } else {
                                str4 = "audience_id";
                                gu5Var = gu5Var6;
                                map3 = map2;
                            }
                            map5 = map3;
                            map4 = map2;
                            while (r17.hasNext()) {
                                num4.getClass();
                                ou5Var = (ou5) map5.get(num4);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                c1478ge = new C1478ge();
                                if (ou5Var != null && ou5Var.m8696y() != 0) {
                                    while (r3.hasNext()) {
                                        if (mt5Var.m7562t()) {
                                            ou5 ou5Var14 = ou5Var;
                                            Integer numValueOf13 = Integer.valueOf(mt5Var.m7563u());
                                            if (mt5Var.m7564v()) {
                                                lValueOf = Long.valueOf(mt5Var.m7565w());
                                            } else {
                                                lValueOf = null;
                                            }
                                            c1478ge.put(numValueOf13, lValueOf);
                                            ou5Var = ou5Var14;
                                        }
                                    }
                                }
                                ou5Var2 = ou5Var;
                                c1478ge2 = new C1478ge();
                                if (ou5Var2 != null && ou5Var2.m8682A() != 0) {
                                    it = ou5Var2.m8697z().iterator();
                                    while (it.hasNext()) {
                                        ru5Var = (ru5) it.next();
                                        if (!ru5Var.m9662t() && ru5Var.m9665w() > 0) {
                                            c1478ge2.put(Integer.valueOf(ru5Var.m9663u()), Long.valueOf(ru5Var.m9666x(ru5Var.m9665w() - 1)));
                                            it = it;
                                            map5 = map5;
                                        }
                                    }
                                }
                                Map map110 = map5;
                                if (ou5Var2 != null) {
                                    i = 0;
                                    while (i < ou5Var2.m8692u() * 64) {
                                        if (d46.m2884t0((la5) ou5Var2.m8691t(), i)) {
                                            z4 = zM3630Z;
                                            gu5Var.mo2082b().m2784V().m12037c(num4, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                                            bitSet2.set(i);
                                            if (d46.m2884t0((la5) ou5Var2.m8693v(), i)) {
                                                bitSet.set(i);
                                            }
                                            i++;
                                            zM3630Z = z4;
                                        } else {
                                            z4 = zM3630Z;
                                        }
                                        c1478ge.remove(Integer.valueOf(i));
                                        i++;
                                        zM3630Z = z4;
                                    }
                                }
                                boolean z10 = zM3630Z;
                                ou5 ou5Var15 = (ou5) map4.get(num4);
                                if (zM3630Z2 && z10 && (list3 = (List) map.get(num4)) != null && this.f5709w != null && this.f5708v != null) {
                                    while (r2.hasNext()) {
                                        int iM3164u6 = dq5Var2.m3164u();
                                        Integer num11 = num4;
                                        jLongValue = this.f5709w.longValue() / 1000;
                                        if (dq5Var2.m3158C()) {
                                            jLongValue = this.f5708v.longValue() / 1000;
                                        }
                                        numValueOf = Integer.valueOf(iM3164u6);
                                        if (c1478ge.containsKey(numValueOf)) {
                                            c1478ge.put(numValueOf, Long.valueOf(jLongValue));
                                        }
                                        if (c1478ge2.containsKey(numValueOf)) {
                                            c1478ge2.put(numValueOf, Long.valueOf(jLongValue));
                                        }
                                        num4 = num11;
                                    }
                                }
                                this.f5707f.put(num4, new qe6(this, this.f5705d, ou5Var15, bitSet, bitSet2, c1478ge, c1478ge2));
                                map = map;
                                zM3630Z = z10;
                                map4 = map4;
                                zM3630Z2 = zM3630Z2;
                                str3 = str3;
                                map5 = map110;
                            }
                            str5 = str4;
                        }
                        str7 = str2;
                        String str115 = str3;
                        ?? r14 = obj2;
                        if (!list.isEmpty()) {
                            ig6Var = new ig6(this);
                            c1478ge6 = new C1478ge();
                            while (r17.hasNext()) {
                                ot5VarM4935a = ig6Var.m4935a(this.f5705d, ot5Var);
                                if (ot5VarM4935a != null) {
                                    nk5VarM9285y0 = c0538b.m2095h0().m9285y0(this.f5705d, ot5Var, ot5VarM4935a.m8676y());
                                    c0538b.m2095h0().m9277p0("events", nk5VarM9285y0);
                                    if (z) {
                                        j = nk5VarM9285y0.f11236c;
                                        strM8676y = ot5VarM4935a.m8676y();
                                        map8 = (Map) c1478ge6.get(strM8676y);
                                        if (map8 == null) {
                                            qj5 qj5VarM2095h14 = c0538b.m2095h0();
                                            gu5 gu5Var13 = (gu5) qj5VarM2095h14.f19021a;
                                            str11 = this.f5705d;
                                            qj5VarM2095h14.m4804P();
                                            qj5VarM2095h14.mo1242N();
                                            lh0.m7225h(str11);
                                            lh0.m7225h(strM8676y);
                                            c1478ge7 = new C1478ge();
                                            Query = qj5VarM2095h14.m9235F0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strM8676y}, null, null, null);
                                            if (Query.moveToFirst()) {
                                                str12 = str11;
                                                Query = Query;
                                                r46 = list;
                                                while (true) {
                                                    dq5 dq5Var12 = (dq5) ((bq5) d46.m2886z0(dq5.m3155F(), Query.getBlob(1))).m11222e();
                                                    numValueOf6 = Integer.valueOf(Query.getInt(0));
                                                    list6 = (List) c1478ge7.get(numValueOf6);
                                                    if (list6 == null) {
                                                        r46 = Query;
                                                        arrayList4 = new ArrayList();
                                                        c1478ge7.put(numValueOf6, arrayList4);
                                                        r48 = r46;
                                                    } else {
                                                        r48 = Query;
                                                        arrayList4 = list6;
                                                    }
                                                    arrayList4.add(dq5Var12);
                                                    r47 = r48;
                                                    if (!r47.moveToNext()) {
                                                        break;
                                                        break;
                                                    }
                                                    Query = r47;
                                                    r46 = r47;
                                                }
                                                r47.close();
                                                map8 = c1478ge7;
                                                r43 = r47;
                                            } else {
                                                ?? r413 = Query;
                                                map8 = Collections.EMPTY_MAP;
                                                r413.close();
                                                r43 = r413;
                                            }
                                            c1478ge6.put(strM8676y, map8);
                                            list = r43;
                                        } else {
                                            list = list;
                                        }
                                        while (r19.hasNext()) {
                                            iIntValue2 = num6.intValue();
                                            if (this.f5706e.contains(num6)) {
                                                gu5Var.mo2082b().m2784V().m12036b(num6, "Skipping failed audience ID");
                                            } else {
                                                it8 = ((List) map8.get(num6)).iterator();
                                                zM6338a = true;
                                                while (true) {
                                                    if (!it8.hasNext()) {
                                                        map9 = map8;
                                                        ig6Var2 = ig6Var;
                                                        num3 = num6;
                                                        break;
                                                    }
                                                    dq5 dq5Var13 = (dq5) it8.next();
                                                    ig6Var2 = ig6Var;
                                                    num3 = num6;
                                                    map9 = map8;
                                                    j65Var2 = new j65(this, this.f5705d, iIntValue2, dq5Var13, 0);
                                                    Long l13 = this.f5708v;
                                                    Long l14 = this.f5709w;
                                                    iM3164u = dq5Var13.m3164u();
                                                    qe6Var = (qe6) this.f5707f.get(num3);
                                                    if (qe6Var == null) {
                                                        z5 = false;
                                                    } else {
                                                        z5 = qe6Var.f14123d.get(iM3164u);
                                                    }
                                                    zM6338a = j65Var2.m6338a(l13, l14, ot5VarM4935a, j, nk5VarM9285y0, z5);
                                                    if (!zM6338a) {
                                                        this.f5706e.add(num3);
                                                        break;
                                                    }
                                                    m4083T(num3).m9190a(j65Var2);
                                                    num6 = num3;
                                                    map8 = map9;
                                                    ig6Var = ig6Var2;
                                                }
                                                if (!zM6338a) {
                                                    this.f5706e.add(num3);
                                                }
                                                ig6Var = ig6Var2;
                                                map8 = map9;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        if (!z) {
                            return new ArrayList();
                        }
                        if (!list2.isEmpty()) {
                            C1478ge c1478ge14 = new C1478ge();
                            it4 = list2.iterator();
                            w24Var = c1478ge14;
                            while (it4.hasNext()) {
                                xu5 xu5Var5 = (xu5) it4.next();
                                strM11409v = xu5Var5.m11409v();
                                map6 = (Map) w24Var.get(strM11409v);
                                if (map6 == null) {
                                    qj5 qj5VarM2095h15 = c0538b.m2095h0();
                                    gu5Var4 = (gu5) qj5VarM2095h15.f19021a;
                                    str9 = this.f5705d;
                                    qj5VarM2095h15.m4804P();
                                    qj5VarM2095h15.mo1242N();
                                    lh0.m7225h(str9);
                                    lh0.m7225h(strM11409v);
                                    c1478ge5 = new C1478ge();
                                    cursorQuery2 = qj5VarM2095h15.m9235F0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strM11409v}, null, null, null);
                                    if (cursorQuery2.moveToFirst()) {
                                        it5 = it4;
                                        while (true) {
                                            lq5 lq5Var6 = (lq5) ((kq5) d46.m2886z0(lq5.m7284B(), cursorQuery2.getBlob(1))).m11222e();
                                            numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                            list5 = (List) c1478ge5.get(numValueOf5);
                                            if (list5 == null) {
                                                gu5Var5 = gu5Var4;
                                                arrayList3 = new ArrayList();
                                                c1478ge5.put(numValueOf5, arrayList3);
                                            } else {
                                                gu5Var5 = gu5Var4;
                                                arrayList3 = list5;
                                            }
                                            arrayList3.add(lq5Var6);
                                            str10 = str9;
                                            if (!cursorQuery2.moveToNext()) {
                                                break;
                                                break;
                                            }
                                            gu5Var4 = gu5Var5;
                                            str9 = str10;
                                        }
                                        cursorQuery2.close();
                                        map6 = c1478ge5;
                                    } else {
                                        it5 = it4;
                                        map6 = Collections.EMPTY_MAP;
                                        cursorQuery2.close();
                                    }
                                    w24Var.put(strM11409v, map6);
                                } else {
                                    it5 = it4;
                                }
                                it6 = map6.keySet().iterator();
                                w24Var2 = w24Var;
                                while (it6.hasNext()) {
                                    num2 = (Integer) it6.next();
                                    iIntValue = num2.intValue();
                                    if (this.f5706e.contains(num2)) {
                                        gu5Var.mo2082b().m2784V().m12036b(num2, "Skipping failed audience ID");
                                        break;
                                        break;
                                    }
                                    it7 = ((List) map6.get(num2)).iterator();
                                    zM6339b = true;
                                    w24Var3 = w24Var2;
                                    while (true) {
                                        if (it7.hasNext()) {
                                            lq5Var = (lq5) it7.next();
                                            map7 = map6;
                                            if (Log.isLoggable(gu5Var.mo2082b().m2786Y(), 2)) {
                                                zr5 zr5VarM2784V7 = gu5Var.mo2082b().m2784V();
                                                if (lq5Var.m7287t()) {
                                                    numValueOf4 = Integer.valueOf(lq5Var.m7288u());
                                                } else {
                                                    numValueOf4 = null;
                                                }
                                                zr5VarM2784V7.m12038d("Evaluating filter. audience, filter, property", num2, numValueOf4, gu5Var.m4329n().m9902c(lq5Var.m7289v()));
                                                gu5Var.mo2082b().m2784V().m12036b(c0538b.m2101k0().m2896q0(lq5Var), "Filter definition");
                                            }
                                            if (lq5Var.m7287t() || lq5Var.m7288u() > 256) {
                                                zr5 zr5VarM2782T7 = gu5Var.mo2082b().m2782T();
                                                bs5 bs5VarM2778W7 = cs5.m2778W(this.f5705d);
                                                if (lq5Var.m7287t()) {
                                                    numValueOf3 = Integer.valueOf(lq5Var.m7288u());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                zr5VarM2782T7.m12037c(bs5VarM2778W7, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                                                this.f5706e.add(num2);
                                                map6 = map7;
                                                w24Var2 = w24Var3;
                                                it6 = it6;
                                            } else {
                                                i2 = iIntValue;
                                                j65Var = new j65(this, this.f5705d, i2, lq5Var, 1);
                                                Long l15 = this.f5708v;
                                                Long l16 = this.f5709w;
                                                int iM7288u = lq5Var.m7288u();
                                                qe6 qe6Var6 = (qe6) this.f5707f.get(num2);
                                                zM6339b = j65Var.m6339b(l15, l16, xu5Var5, qe6Var6 == null ? false : qe6Var6.f14123d.get(iM7288u));
                                                if (zM6339b) {
                                                    m4083T(num2).m9190a(j65Var);
                                                    iIntValue = i2;
                                                    map6 = map7;
                                                    w24Var3 = w24Var3;
                                                    it6 = it6;
                                                } else {
                                                    this.f5706e.add(num2);
                                                    w24Var3 = w24Var3;
                                                }
                                            }
                                        } else {
                                            map7 = map6;
                                            w24Var3 = w24Var3;
                                            it6 = it6;
                                        }
                                        if (!zM6339b) {
                                            this.f5706e.add(num2);
                                        }
                                        map6 = map7;
                                        w24Var2 = w24Var3;
                                        it6 = it6;
                                    }
                                }
                                it4 = it5;
                                w24Var = w24Var2;
                            }
                        }
                        arrayList2 = new ArrayList();
                        C1312de<Integer> c1312de5 = (C1312de) this.f5707f.keySet();
                        c1312de5.removeAll(this.f5706e);
                        while (r3.hasNext()) {
                            int iIntValue7 = num7.intValue();
                            qe6 qe6Var7 = (qe6) this.f5707f.get(num7);
                            lh0.m7228k(qe6Var7);
                            zs5 zs5VarM9191b5 = qe6Var7.m9191b(iIntValue7);
                            arrayList2.add(zs5VarM9191b5);
                            qj5VarM2095h1 = c0538b.m2095h0();
                            gu5Var3 = (gu5) qj5VarM2095h1.f19021a;
                            str8 = this.f5705d;
                            ou5 ou5VarM12049v5 = zs5VarM9191b5.m12049v();
                            qj5VarM2095h1.m4804P();
                            qj5VarM2095h1.mo1242N();
                            lh0.m7225h(str8);
                            lh0.m7228k(ou5VarM12049v5);
                            byte[] bArrM8008a5 = ou5VarM12049v5.m8008a();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str8);
                            contentValues.put(str5, num7);
                            contentValues.put("current_results", bArrM8008a5);
                            if (qj5VarM2095h1.m9235F0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                gu5Var3.mo2082b().m2781S().m12036b(cs5.m2778W(str8), "Failed to insert filter results (got -1). appId");
                            }
                        }
                        return arrayList2;
                    }
                    z3 = z2;
                    str2 = "data";
                    if (cursorQuery.moveToFirst()) {
                        Map map111 = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        map2 = map111;
                        str3 = "Failed to merge filter. appId";
                        obj2 = "Database error querying filters. appId";
                        obj = obj;
                        r5 = r5;
                    } else {
                        c1478ge8 = new C1478ge();
                        r17 = obj;
                        r21 = r5;
                        while (true) {
                            i3 = cursorQuery.getInt(0);
                            ou5 ou5Var16 = (ou5) ((mu5) d46.m2886z0(ou5.m8680B(), cursorQuery.getBlob(1))).m11222e();
                            Object objValueOf3 = Integer.valueOf(i3);
                            c1478ge8.put(objValueOf3, ou5Var16);
                            str3 = str14;
                            obj2 = objM2778W;
                            obj3 = objValueOf3;
                            r6 = r21;
                            if (!cursorQuery.moveToNext()) {
                                break;
                                break;
                            }
                            str14 = str3;
                            objM2778W = obj2;
                            r21 = r21;
                        }
                        cursorQuery.close();
                        obj = obj3;
                        r5 = r6;
                        map2 = c1478ge8;
                    }
                } catch (SQLiteException e26) {
                    e = e26;
                    r17 = obj;
                    r21 = r5;
                }
            } catch (Throwable th14) {
                th = th14;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
            cursorQuery = qj5VarM2095h13.m9235F0().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{r5}, null, null, null);
        } catch (SQLiteException e27) {
            e = e27;
            r17 = obj;
            str3 = "Failed to merge filter. appId";
            obj2 = "Database error querying filters. appId";
            r21 = r5;
            cursorQuery = null;
        } catch (Throwable th15) {
            th = th15;
            cursorQuery = null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        map = map10;
        qj5 qj5VarM2095h16 = c0538b.m2095h0();
        obj = (gu5) qj5VarM2095h16.f19021a;
        r5 = this.f5705d;
        qj5VarM2095h16.m4804P();
        qj5VarM2095h16.mo1242N();
        lh0.m7225h(r5);
        if (map2.isEmpty()) {
            str5 = "audience_id";
            gu5Var = gu5Var6;
        } else {
            HashSet<Integer> hashSet5 = new HashSet(map2.keySet());
            if (z3) {
                String str116 = this.f5705d;
                qj5VarM2095h0 = c0538b.m2095h0();
                str6 = this.f5705d;
                qj5VarM2095h0.m4804P();
                qj5VarM2095h0.mo1242N();
                lh0.m7225h(str6);
                c1478ge3 = new C1478ge();
                cursorRawQuery = qj5VarM2095h0.m9235F0().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                        arrayList = (List) c1478ge3.get(numValueOf2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c1478ge3.put(numValueOf2, arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                } else {
                    c1478ge3 = Collections.EMPTY_MAP;
                }
                cursorRawQuery.close();
                r0 = c1478ge3;
                lh0.m7225h(str116);
                c1478ge4 = new C1478ge();
                if (!map2.isEmpty()) {
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.getClass();
                        ou5Var3 = (ou5) map2.get(num);
                        list4 = (List) r0.get(num);
                        if (list4 != null) {
                        }
                        r18 = r0;
                        it3 = it2;
                        gu5Var2 = gu5Var6;
                        c1478ge4.put(num, ou5Var3);
                        r0 = r18;
                        str15 = str15;
                        it2 = it3;
                        gu5Var6 = gu5Var2;
                    }
                }
                str4 = str15;
                gu5Var = gu5Var6;
                map3 = c1478ge4;
            } else {
                str4 = "audience_id";
                gu5Var = gu5Var6;
                map3 = map2;
            }
            map5 = map3;
            map4 = map2;
            while (r17.hasNext()) {
                num4.getClass();
                ou5Var = (ou5) map5.get(num4);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                c1478ge = new C1478ge();
                if (ou5Var != null) {
                    while (r3.hasNext()) {
                        if (mt5Var.m7562t()) {
                            ou5 ou5Var17 = ou5Var;
                            Integer numValueOf14 = Integer.valueOf(mt5Var.m7563u());
                            if (mt5Var.m7564v()) {
                                lValueOf = Long.valueOf(mt5Var.m7565w());
                            } else {
                                lValueOf = null;
                            }
                            c1478ge.put(numValueOf14, lValueOf);
                            ou5Var = ou5Var17;
                        }
                    }
                }
                ou5Var2 = ou5Var;
                c1478ge2 = new C1478ge();
                if (ou5Var2 != null) {
                    it = ou5Var2.m8697z().iterator();
                    while (it.hasNext()) {
                        ru5Var = (ru5) it.next();
                        if (!ru5Var.m9662t()) {
                        }
                    }
                }
                Map map112 = map5;
                if (ou5Var2 != null) {
                    i = 0;
                    while (i < ou5Var2.m8692u() * 64) {
                        if (d46.m2884t0((la5) ou5Var2.m8691t(), i)) {
                            z4 = zM3630Z;
                            gu5Var.mo2082b().m2784V().m12037c(num4, Integer.valueOf(i), "Filter already evaluated. audience ID, filter ID");
                            bitSet2.set(i);
                            if (d46.m2884t0((la5) ou5Var2.m8693v(), i)) {
                                bitSet.set(i);
                            }
                            i++;
                            zM3630Z = z4;
                        } else {
                            z4 = zM3630Z;
                        }
                        c1478ge.remove(Integer.valueOf(i));
                        i++;
                        zM3630Z = z4;
                    }
                }
                boolean z11 = zM3630Z;
                ou5 ou5Var18 = (ou5) map4.get(num4);
                if (zM3630Z2) {
                    while (r2.hasNext()) {
                        int iM3164u7 = dq5Var2.m3164u();
                        Integer num12 = num4;
                        jLongValue = this.f5709w.longValue() / 1000;
                        if (dq5Var2.m3158C()) {
                            jLongValue = this.f5708v.longValue() / 1000;
                        }
                        numValueOf = Integer.valueOf(iM3164u7);
                        if (c1478ge.containsKey(numValueOf)) {
                            c1478ge.put(numValueOf, Long.valueOf(jLongValue));
                        }
                        if (c1478ge2.containsKey(numValueOf)) {
                            c1478ge2.put(numValueOf, Long.valueOf(jLongValue));
                        }
                        num4 = num12;
                    }
                }
                this.f5707f.put(num4, new qe6(this, this.f5705d, ou5Var18, bitSet, bitSet2, c1478ge, c1478ge2));
                map = map;
                zM3630Z = z11;
                map4 = map4;
                zM3630Z2 = zM3630Z2;
                str3 = str3;
                map5 = map112;
            }
            str5 = str4;
        }
        str7 = str2;
        String str117 = str3;
        ?? r15 = obj2;
        if (!list.isEmpty()) {
            ig6Var = new ig6(this);
            c1478ge6 = new C1478ge();
            while (r17.hasNext()) {
                ot5VarM4935a = ig6Var.m4935a(this.f5705d, ot5Var);
                if (ot5VarM4935a != null) {
                    nk5VarM9285y0 = c0538b.m2095h0().m9285y0(this.f5705d, ot5Var, ot5VarM4935a.m8676y());
                    c0538b.m2095h0().m9277p0("events", nk5VarM9285y0);
                    if (z) {
                        j = nk5VarM9285y0.f11236c;
                        strM8676y = ot5VarM4935a.m8676y();
                        map8 = (Map) c1478ge6.get(strM8676y);
                        if (map8 == null) {
                            qj5 qj5VarM2095h17 = c0538b.m2095h0();
                            gu5 gu5Var14 = (gu5) qj5VarM2095h17.f19021a;
                            str11 = this.f5705d;
                            qj5VarM2095h17.m4804P();
                            qj5VarM2095h17.mo1242N();
                            lh0.m7225h(str11);
                            lh0.m7225h(strM8676y);
                            c1478ge7 = new C1478ge();
                            Query = qj5VarM2095h17.m9235F0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strM8676y}, null, null, null);
                            if (Query.moveToFirst()) {
                                str12 = str11;
                                Query = Query;
                                r46 = list;
                                while (true) {
                                    dq5 dq5Var14 = (dq5) ((bq5) d46.m2886z0(dq5.m3155F(), Query.getBlob(1))).m11222e();
                                    numValueOf6 = Integer.valueOf(Query.getInt(0));
                                    list6 = (List) c1478ge7.get(numValueOf6);
                                    if (list6 == null) {
                                        r46 = Query;
                                        arrayList4 = new ArrayList();
                                        c1478ge7.put(numValueOf6, arrayList4);
                                        r48 = r46;
                                    } else {
                                        r48 = Query;
                                        arrayList4 = list6;
                                    }
                                    arrayList4.add(dq5Var14);
                                    r47 = r48;
                                    if (!r47.moveToNext()) {
                                        break;
                                        break;
                                    }
                                    Query = r47;
                                    r46 = r47;
                                }
                                r47.close();
                                map8 = c1478ge7;
                                r43 = r47;
                            } else {
                                ?? r414 = Query;
                                map8 = Collections.EMPTY_MAP;
                                r414.close();
                                r43 = r414;
                            }
                            c1478ge6.put(strM8676y, map8);
                            list = r43;
                        } else {
                            list = list;
                        }
                        while (r19.hasNext()) {
                            iIntValue2 = num6.intValue();
                            if (this.f5706e.contains(num6)) {
                                gu5Var.mo2082b().m2784V().m12036b(num6, "Skipping failed audience ID");
                            } else {
                                it8 = ((List) map8.get(num6)).iterator();
                                zM6338a = true;
                                while (true) {
                                    if (!it8.hasNext()) {
                                        map9 = map8;
                                        ig6Var2 = ig6Var;
                                        num3 = num6;
                                        break;
                                    }
                                    dq5 dq5Var15 = (dq5) it8.next();
                                    ig6Var2 = ig6Var;
                                    num3 = num6;
                                    map9 = map8;
                                    j65Var2 = new j65(this, this.f5705d, iIntValue2, dq5Var15, 0);
                                    Long l17 = this.f5708v;
                                    Long l18 = this.f5709w;
                                    iM3164u = dq5Var15.m3164u();
                                    qe6Var = (qe6) this.f5707f.get(num3);
                                    if (qe6Var == null) {
                                        z5 = false;
                                    } else {
                                        z5 = qe6Var.f14123d.get(iM3164u);
                                    }
                                    zM6338a = j65Var2.m6338a(l17, l18, ot5VarM4935a, j, nk5VarM9285y0, z5);
                                    if (!zM6338a) {
                                        this.f5706e.add(num3);
                                        break;
                                    }
                                    m4083T(num3).m9190a(j65Var2);
                                    num6 = num3;
                                    map8 = map9;
                                    ig6Var = ig6Var2;
                                }
                                if (!zM6338a) {
                                    this.f5706e.add(num3);
                                }
                                ig6Var = ig6Var2;
                                map8 = map9;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (!z) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            C1478ge c1478ge15 = new C1478ge();
            it4 = list2.iterator();
            w24Var = c1478ge15;
            while (it4.hasNext()) {
                xu5 xu5Var6 = (xu5) it4.next();
                strM11409v = xu5Var6.m11409v();
                map6 = (Map) w24Var.get(strM11409v);
                if (map6 == null) {
                    qj5 qj5VarM2095h18 = c0538b.m2095h0();
                    gu5Var4 = (gu5) qj5VarM2095h18.f19021a;
                    str9 = this.f5705d;
                    qj5VarM2095h18.m4804P();
                    qj5VarM2095h18.mo1242N();
                    lh0.m7225h(str9);
                    lh0.m7225h(strM11409v);
                    c1478ge5 = new C1478ge();
                    cursorQuery2 = qj5VarM2095h18.m9235F0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strM11409v}, null, null, null);
                    if (cursorQuery2.moveToFirst()) {
                        it5 = it4;
                        while (true) {
                            lq5 lq5Var7 = (lq5) ((kq5) d46.m2886z0(lq5.m7284B(), cursorQuery2.getBlob(1))).m11222e();
                            numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                            list5 = (List) c1478ge5.get(numValueOf5);
                            if (list5 == null) {
                                gu5Var5 = gu5Var4;
                                arrayList3 = new ArrayList();
                                c1478ge5.put(numValueOf5, arrayList3);
                            } else {
                                gu5Var5 = gu5Var4;
                                arrayList3 = list5;
                            }
                            arrayList3.add(lq5Var7);
                            str10 = str9;
                            if (!cursorQuery2.moveToNext()) {
                                break;
                                break;
                            }
                            gu5Var4 = gu5Var5;
                            str9 = str10;
                        }
                        cursorQuery2.close();
                        map6 = c1478ge5;
                    } else {
                        it5 = it4;
                        map6 = Collections.EMPTY_MAP;
                        cursorQuery2.close();
                    }
                    w24Var.put(strM11409v, map6);
                } else {
                    it5 = it4;
                }
                it6 = map6.keySet().iterator();
                w24Var2 = w24Var;
                while (it6.hasNext()) {
                    num2 = (Integer) it6.next();
                    iIntValue = num2.intValue();
                    if (this.f5706e.contains(num2)) {
                        gu5Var.mo2082b().m2784V().m12036b(num2, "Skipping failed audience ID");
                        break;
                        break;
                    }
                    it7 = ((List) map6.get(num2)).iterator();
                    zM6339b = true;
                    w24Var3 = w24Var2;
                    while (true) {
                        if (it7.hasNext()) {
                            lq5Var = (lq5) it7.next();
                            map7 = map6;
                            if (Log.isLoggable(gu5Var.mo2082b().m2786Y(), 2)) {
                                zr5 zr5VarM2784V8 = gu5Var.mo2082b().m2784V();
                                if (lq5Var.m7287t()) {
                                    numValueOf4 = Integer.valueOf(lq5Var.m7288u());
                                } else {
                                    numValueOf4 = null;
                                }
                                zr5VarM2784V8.m12038d("Evaluating filter. audience, filter, property", num2, numValueOf4, gu5Var.m4329n().m9902c(lq5Var.m7289v()));
                                gu5Var.mo2082b().m2784V().m12036b(c0538b.m2101k0().m2896q0(lq5Var), "Filter definition");
                            }
                            if (lq5Var.m7287t()) {
                            }
                            zr5 zr5VarM2782T8 = gu5Var.mo2082b().m2782T();
                            bs5 bs5VarM2778W8 = cs5.m2778W(this.f5705d);
                            if (lq5Var.m7287t()) {
                                numValueOf3 = Integer.valueOf(lq5Var.m7288u());
                            } else {
                                numValueOf3 = null;
                            }
                            zr5VarM2782T8.m12037c(bs5VarM2778W8, String.valueOf(numValueOf3), "Invalid property filter ID. appId, id");
                            this.f5706e.add(num2);
                            map6 = map7;
                            w24Var2 = w24Var3;
                            it6 = it6;
                        } else {
                            map7 = map6;
                            w24Var3 = w24Var3;
                            it6 = it6;
                        }
                        if (!zM6339b) {
                            this.f5706e.add(num2);
                        }
                        map6 = map7;
                        w24Var2 = w24Var3;
                        it6 = it6;
                        m4083T(num2).m9190a(j65Var);
                        iIntValue = i2;
                        map6 = map7;
                        w24Var3 = w24Var3;
                        it6 = it6;
                    }
                }
                it4 = it5;
                w24Var = w24Var2;
            }
        }
        arrayList2 = new ArrayList();
        C1312de<Integer> c1312de6 = (C1312de) this.f5707f.keySet();
        c1312de6.removeAll(this.f5706e);
        while (r3.hasNext()) {
            int iIntValue8 = num7.intValue();
            qe6 qe6Var8 = (qe6) this.f5707f.get(num7);
            lh0.m7228k(qe6Var8);
            zs5 zs5VarM9191b6 = qe6Var8.m9191b(iIntValue8);
            arrayList2.add(zs5VarM9191b6);
            qj5VarM2095h1 = c0538b.m2095h0();
            gu5Var3 = (gu5) qj5VarM2095h1.f19021a;
            str8 = this.f5705d;
            ou5 ou5VarM12049v6 = zs5VarM9191b6.m12049v();
            qj5VarM2095h1.m4804P();
            qj5VarM2095h1.mo1242N();
            lh0.m7225h(str8);
            lh0.m7228k(ou5VarM12049v6);
            byte[] bArrM8008a6 = ou5VarM12049v6.m8008a();
            contentValues = new ContentValues();
            contentValues.put("app_id", str8);
            contentValues.put(str5, num7);
            contentValues.put("current_results", bArrM8008a6);
            if (qj5VarM2095h1.m9235F0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                gu5Var3.mo2082b().m2781S().m12036b(cs5.m2778W(str8), "Failed to insert filter results (got -1). appId");
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: T */
    public final qe6 m4083T(Integer num) {
        if (this.f5707f.containsKey(num)) {
            return (qe6) this.f5707f.get(num);
        }
        qe6 qe6Var = new qe6(this, this.f5705d);
        this.f5707f.put(num, qe6Var);
        return qe6Var;
    }

    @Override // p000.i36
    /* JADX INFO: renamed from: R */
    public final void mo2853R() {
    }
}
