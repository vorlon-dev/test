package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h94 implements bo1 {
    public static final C1514a Companion = new C1514a(null);

    /* JADX INFO: renamed from: a */
    public final ip1 f6443a;

    /* JADX INFO: renamed from: b */
    public final xk1 f6444b;

    /* JADX INFO: renamed from: c */
    public final ck1 f6445c;

    /* JADX INFO: renamed from: d */
    public final c94 f6446d;

    /* JADX INFO: renamed from: e */
    public final g60 f6447e;

    /* JADX INFO: renamed from: f */
    public final so1 f6448f;

    /* JADX INFO: renamed from: g */
    public final xs2 f6449g;

    /* JADX INFO: renamed from: h */
    public final lk1 f6450h;

    /* JADX INFO: renamed from: i */
    public final a42 f6451i;

    /* JADX INFO: renamed from: j */
    public final rq1 f6452j;

    public h94(ip1 ip1Var, xk1 xk1Var, ck1 ck1Var, c94 c94Var, g60 g60Var, so1 so1Var, xs2 xs2Var, lk1 lk1Var, a42 a42Var, rq1 rq1Var) {
        ip1Var.getClass();
        xk1Var.getClass();
        ck1Var.getClass();
        c94Var.getClass();
        g60Var.getClass();
        so1Var.getClass();
        xs2Var.getClass();
        lk1Var.getClass();
        a42Var.getClass();
        rq1Var.getClass();
        this.f6443a = ip1Var;
        this.f6444b = xk1Var;
        this.f6445c = ck1Var;
        this.f6446d = c94Var;
        this.f6447e = g60Var;
        this.f6448f = so1Var;
        this.f6449g = xs2Var;
        this.f6450h = lk1Var;
        this.f6451i = a42Var;
        this.f6452j = rq1Var;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01da  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:114:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[LOOP:1: B:28:0x00b7->B:115:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x010a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0177  */
    /* JADX WARN: Code duplicated, block: B:75:0x017f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0183  */
    /* JADX WARN: Code duplicated, block: B:79:0x0189  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // p000.bo1
    /* JADX INFO: renamed from: a */
    public final Object mo1429a(List list, Continuation continuation) throws Exception {
        l94 l94Var;
        v53 v53Var;
        Object objM4451f;
        ListIterator listIterator;
        yo4 yo4Var;
        boolean enabled;
        String address;
        o94 status;
        Object objM4452g;
        Object objPrevious;
        String subscriptionId;
        String str;
        h94 h94Var = this;
        if (continuation instanceof l94) {
            l94Var = (l94) continuation;
            int i = l94Var.f9748e;
            if ((i & Integer.MIN_VALUE) != 0) {
                l94Var.f9748e = i - Integer.MIN_VALUE;
            } else {
                l94Var = new l94(h94Var, continuation);
            }
        } else {
            l94Var = new l94(h94Var, continuation);
        }
        Object obj = l94Var.f9746c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = l94Var.f9748e;
        Object obj2 = null;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            v53Var = (v53) h10.m4361C0(list);
            l94Var.f9744a = h94Var;
            l94Var.f9745b = v53Var;
            l94Var.f9748e = 1;
            qd2.m9187b(gc2.DEBUG, "SubscriptionOperationExecutor(operations: " + list + ')');
            if (v53Var instanceof ld0) {
                tk1 tk1Var = tk1.f16166a;
                ld0 ld0Var = (ld0) v53Var;
                String subscriptionId2 = ld0Var.getSubscriptionId();
                tk1Var.getClass();
                if (tk1.m10067b(subscriptionId2)) {
                    objM4451f = h94Var.m4449d(ld0Var, list, l94Var);
                } else {
                    ArrayList arrayList = (ArrayList) list;
                    if (arrayList.isEmpty()) {
                        listIterator = arrayList.listIterator(arrayList.size());
                        while (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                            if (((v53) objPrevious) instanceof yo4) {
                                obj2 = objPrevious;
                                break;
                            }
                        }
                        yo4Var = (yo4) obj2;
                        String appId = ld0Var.getAppId();
                        String onesignalId = ld0Var.getOnesignalId();
                        String externalId = ld0Var.getExternalId();
                        String subscriptionId3 = ld0Var.getSubscriptionId();
                        p94 type = ld0Var.getType();
                        if (yo4Var != null) {
                            enabled = yo4Var.getEnabled();
                        } else {
                            enabled = ld0Var.getEnabled();
                        }
                        boolean z = enabled;
                        if (yo4Var != null || (address = yo4Var.getAddress()) == null) {
                            address = ld0Var.getAddress();
                        }
                        String str2 = address;
                        if (yo4Var != null || (status = yo4Var.getStatus()) == null) {
                            status = ld0Var.getStatus();
                        }
                        yo4 yo4Var2 = new yo4(appId, onesignalId, externalId, subscriptionId3, type, z, str2, status);
                        objM4452g = h94Var.m4452g(yo4Var2, jd1.m6413S(yo4Var2), l94Var);
                    } else {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                listIterator = arrayList.listIterator(arrayList.size());
                                while (listIterator.hasPrevious()) {
                                    objPrevious = listIterator.previous();
                                    if (((v53) objPrevious) instanceof yo4) {
                                        obj2 = objPrevious;
                                        break;
                                    }
                                }
                                yo4Var = (yo4) obj2;
                                String appId2 = ld0Var.getAppId();
                                String onesignalId2 = ld0Var.getOnesignalId();
                                String externalId2 = ld0Var.getExternalId();
                                String subscriptionId4 = ld0Var.getSubscriptionId();
                                p94 type2 = ld0Var.getType();
                                if (yo4Var != null) {
                                    enabled = yo4Var.getEnabled();
                                } else {
                                    enabled = ld0Var.getEnabled();
                                }
                                boolean z2 = enabled;
                                if (yo4Var != null) {
                                    address = ld0Var.getAddress();
                                } else {
                                    address = ld0Var.getAddress();
                                }
                                String str3 = address;
                                if (yo4Var != null) {
                                    status = ld0Var.getStatus();
                                } else {
                                    status = ld0Var.getStatus();
                                }
                                yo4 yo4Var3 = new yo4(appId2, onesignalId2, externalId2, subscriptionId4, type2, z2, str3, status);
                                objM4452g = h94Var.m4452g(yo4Var3, jd1.m6413S(yo4Var3), l94Var);
                            } else if (((v53) it.next()) instanceof tl0) {
                                objM4452g = new vt0(wt0.SUCCESS, null, null, null, null, null, null, 126, null);
                            }
                        }
                    }
                    objM4451f = objM4452g;
                }
            } else {
                ArrayList arrayList2 = (ArrayList) list;
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((v53) it2.next()) instanceof tl0) {
                                if (arrayList2.size() > 1) {
                                    qg1.m9213v(list, "Only supports one operation! Attempted operations:\n");
                                    return null;
                                }
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj3 : arrayList2) {
                                    if (obj3 instanceof tl0) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                objM4451f = h94Var.m4450e((tl0) h10.m4361C0(arrayList3), l94Var);
                            }
                        } else if (v53Var instanceof yo4) {
                            objM4451f = h94Var.m4452g((yo4) v53Var, list, l94Var);
                        } else {
                            if (v53Var instanceof fk4) {
                                qg1.m9213v(v53Var, "Unrecognized operation: ");
                                return null;
                            }
                            if (arrayList2.size() <= 1) {
                                qg1.m9213v(list, "TransferSubscriptionOperation only supports one operation! Attempted operations:\n");
                                return null;
                            }
                            objM4451f = h94Var.m4451f((fk4) v53Var, l94Var);
                        }
                    }
                } else if (v53Var instanceof yo4) {
                    objM4451f = h94Var.m4452g((yo4) v53Var, list, l94Var);
                } else {
                    if (v53Var instanceof fk4) {
                        qg1.m9213v(v53Var, "Unrecognized operation: ");
                        return null;
                    }
                    if (arrayList2.size() <= 1) {
                        qg1.m9213v(list, "TransferSubscriptionOperation only supports one operation! Attempted operations:\n");
                        return null;
                    }
                    objM4451f = h94Var.m4451f((fk4) v53Var, l94Var);
                }
            }
            if (objM4451f == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v53 v53Var2 = l94Var.f9745b;
            h94 h94Var2 = l94Var.f9744a;
            AbstractC2425a.m6890b(obj);
            v53Var = v53Var2;
            h94Var = h94Var2;
            objM4451f = obj;
        }
        vt0 vt0Var = (vt0) objM4451f;
        h94Var.getClass();
        if (!(v53Var instanceof ld0)) {
            if (v53Var instanceof yo4) {
                subscriptionId = ((yo4) v53Var).getSubscriptionId();
            }
            return objM4451f;
        }
        subscriptionId = ((ld0) v53Var).getSubscriptionId();
        wt0 wt0Var = vt0Var.f17850a;
        if (wt0Var != wt0.FAIL_RETRY && wt0Var != wt0.FAIL_UNAUTHORIZED && wt0Var != wt0.FAIL_PAUSE_OPREPO) {
            Map map = vt0Var.f17851b;
            if (map != null && (str = (String) map.get(subscriptionId)) != null) {
                subscriptionId = str;
            }
            b94 b94Var = (b94) h94Var.f6446d.m7276f(subscriptionId);
            if (b94Var != null) {
                b94Var.f1390e = false;
            }
        }
        return objM4451f;
    }

    @Override // p000.bo1
    /* JADX INFO: renamed from: b */
    public final List mo1430b() {
        return i10.m4763p0("create-subscription", "update-subscription", "delete-subscription", "transfer-subscription");
    }

    /* JADX INFO: renamed from: c */
    public final g94 m4448c(p94 p94Var) {
        int i = i94.f7075b[p94Var.ordinal()];
        if (i == 1) {
            return g94.SMS;
        }
        if (i == 2) {
            return g94.EMAIL;
        }
        g94.C1472a c1472a = g94.Companion;
        vk1 vk1VarM6544a = ((jm0) this.f6444b).m6544a();
        c1472a.getClass();
        return g94.C1472a.m4081a(vk1VarM6544a);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0179 A[Catch: vm -> 0x0191, TryCatch #3 {vm -> 0x0191, blocks: (B:65:0x0175, B:67:0x0179, B:71:0x0194, B:73:0x019e, B:77:0x01bc, B:62:0x016e), top: B:123:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0194 A[Catch: vm -> 0x0191, TryCatch #3 {vm -> 0x0191, blocks: (B:65:0x0175, B:67:0x0179, B:71:0x0194, B:73:0x019e, B:77:0x01bc, B:62:0x016e), top: B:123:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:73:0x019e A[Catch: vm -> 0x0191, TryCatch #3 {vm -> 0x0191, blocks: (B:65:0x0175, B:67:0x0179, B:71:0x0194, B:73:0x019e, B:77:0x01bc, B:62:0x016e), top: B:123:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bc A[Catch: vm -> 0x0191, TRY_LEAVE, TryCatch #3 {vm -> 0x0191, blocks: (B:65:0x0175, B:67:0x0179, B:71:0x0194, B:73:0x019e, B:77:0x01bc, B:62:0x016e), top: B:123:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01df A[Catch: vm -> 0x01e7, TryCatch #0 {vm -> 0x01e7, blocks: (B:80:0x01cf, B:82:0x01df, B:85:0x01ee, B:87:0x0202, B:88:0x020b), top: B:118:0x01cf }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0202 A[Catch: vm -> 0x01e7, TryCatch #0 {vm -> 0x01e7, blocks: (B:80:0x01cf, B:82:0x01df, B:85:0x01ee, B:87:0x0202, B:88:0x020b), top: B:118:0x01cf }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01cc, code lost:
    
        if (((p000.d70) r0).m2914c() == r5) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r1v0, types: [h94] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [ld0] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [h94] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [h94] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r2v0, types: [ld0, v53] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [h94] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [ld0] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ld0] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4449d(p000.ld0 r31, java.util.List r32, p000.z80 r33) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.h94.m4449d(ld0, java.util.List, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d  */
    /* JADX WARN: Code duplicated, block: B:46:0x011f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:39:0x00d4->B:54:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: e */
    public final Object m4450e(tl0 tl0Var, z80 z80Var) {
        k94 k94Var;
        C2924vm e;
        int i;
        int i2;
        List listM4763p0;
        Iterator it;
        h94 h94Var = this;
        tl0 tl0Var2 = tl0Var;
        if (z80Var instanceof k94) {
            k94Var = (k94) z80Var;
            int i3 = k94Var.f9039e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                k94Var.f9039e = i3 - Integer.MIN_VALUE;
            } else {
                k94Var = new k94(h94Var, z80Var);
            }
        } else {
            k94Var = new k94(h94Var, z80Var);
        }
        Object obj = k94Var.f9037c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i4 = k94Var.f9039e;
        if (i4 == 0) {
            AbstractC2425a.m6890b(obj);
            String strM3896b = fu0.m3896b(tl0Var2, h94Var.f6451i, h94Var.f6452j);
            try {
                ip1 ip1Var = h94Var.f6443a;
                String appId = tl0Var2.getAppId();
                String subscriptionId = tl0Var2.getSubscriptionId();
                k94Var.f9035a = h94Var;
                k94Var.f9036b = tl0Var2;
                k94Var.f9039e = 1;
                if (((p84) ip1Var).m8799b(appId, subscriptionId, strM3896b, k94Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (C2924vm e2) {
                e = e2;
                ss2.f15676a.getClass();
                i = e.f17760a;
                i2 = i94.f7074a[ss2.m9906a(i).ordinal()];
                if (i2 != 1) {
                    return new vt0(wt0.FAIL_RETRY, null, null, e.f17762c, null, null, null, 118, null);
                }
                if (i2 != 4) {
                    return new vt0(wt0.FAIL_UNAUTHORIZED, null, null, e.f17762c, null, null, null, 118, null);
                }
                if (i2 != 5) {
                    return new vt0(wt0.FAIL_NORETRY, null, null, null, null, null, null, 126, null);
                }
                if (i == 404) {
                    listM4763p0 = i10.m4763p0(tl0Var2.getOnesignalId(), tl0Var2.getSubscriptionId());
                    if (!listM4763p0.isEmpty()) {
                        it = listM4763p0.iterator();
                        while (it.hasNext()) {
                            if (h94Var.f6449g.m11389b((String) it.next())) {
                                return new vt0(wt0.FAIL_RETRY, null, null, e.f17762c, null, null, null, 118, null);
                            }
                        }
                    }
                }
                return new vt0(wt0.SUCCESS, null, null, null, null, null, null, 126, null);
            }
        } else {
            if (i4 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tl0 tl0Var3 = k94Var.f9036b;
            h94 h94Var2 = k94Var.f9035a;
            try {
                AbstractC2425a.m6890b(obj);
                tl0Var2 = tl0Var3;
                h94Var = h94Var2;
            } catch (C2924vm e3) {
                e = e3;
                tl0Var2 = tl0Var3;
                h94Var = h94Var2;
                ss2.f15676a.getClass();
                i = e.f17760a;
                i2 = i94.f7074a[ss2.m9906a(i).ordinal()];
                if (i2 != 1) {
                    return new vt0(wt0.FAIL_RETRY, null, null, e.f17762c, null, null, null, 118, null);
                }
                if (i2 != 4) {
                    return new vt0(wt0.FAIL_UNAUTHORIZED, null, null, e.f17762c, null, null, null, 118, null);
                }
                if (i2 != 5) {
                    return new vt0(wt0.FAIL_NORETRY, null, null, null, null, null, null, 126, null);
                }
                if (i == 404) {
                    listM4763p0 = i10.m4763p0(tl0Var2.getOnesignalId(), tl0Var2.getSubscriptionId());
                    if (!listM4763p0.isEmpty()) {
                        it = listM4763p0.iterator();
                        while (it.hasNext()) {
                            if (h94Var.f6449g.m11389b((String) it.next())) {
                                return new vt0(wt0.FAIL_RETRY, null, null, e.f17762c, null, null, null, 118, null);
                            }
                        }
                    }
                }
                return new vt0(wt0.SUCCESS, null, null, null, null, null, null, 126, null);
            }
        }
        h94Var.f6446d.m7280l(tl0Var2.getSubscriptionId(), "HYDRATE");
        return new vt0(wt0.SUCCESS, null, null, null, null, null, null, 126, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: f */
    public final Object m4451f(fk4 fk4Var, z80 z80Var) {
        m94 m94Var;
        if (z80Var instanceof m94) {
            m94Var = (m94) z80Var;
            int i = m94Var.f10424c;
            if ((i & Integer.MIN_VALUE) != 0) {
                m94Var.f10424c = i - Integer.MIN_VALUE;
            } else {
                m94Var = new m94(this, z80Var);
            }
        } else {
            m94Var = new m94(this, z80Var);
        }
        m94 m94Var2 = m94Var;
        Object obj = m94Var2.f10422a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = m94Var2.f10424c;
        int i3 = 1;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                s02 s02VarM3895a = fu0.m3895a(fk4Var, fk4Var.getOnesignalId(), this.f6451i, this.f6452j);
                ip1 ip1Var = this.f6443a;
                String appId = fk4Var.getAppId();
                String subscriptionId = fk4Var.getSubscriptionId();
                String str = s02VarM3895a.f15104a;
                String str2 = s02VarM3895a.f15105b;
                String str3 = s02VarM3895a.f15106c;
                m94Var2.f10424c = 1;
                if (((p84) ip1Var).m8801d(appId, subscriptionId, str, str2, str3, m94Var2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            i3 = 0;
            return new vt0(wt0.SUCCESS, null, null, null, null, null, null, 126, null);
        } catch (C2924vm e) {
            ss2.f15676a.getClass();
            int i4 = i94.f7074a[ss2.m9906a(e.f17760a).ordinal()];
            if (i4 != i3) {
                return i4 != 4 ? new vt0(wt0.FAIL_NORETRY, null, null, null, null, null, null, 126, null) : new vt0(wt0.FAIL_UNAUTHORIZED, null, null, e.f17762c, null, null, null, 118, null);
            }
            return new vt0(wt0.FAIL_RETRY, null, null, e.f17762c, null, null, null, 118, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x012e, code lost:
    
        if (((p000.d70) r0).m2914c() == r3) goto L81;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4452g(p000.yo4 r29, java.util.List r30, p000.z80 r31) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.h94.m4452g(yo4, java.util.List, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: h94$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1514a {
        public /* synthetic */ C1514a(si0 si0Var) {
            this();
        }

        private C1514a() {
        }
    }
}
