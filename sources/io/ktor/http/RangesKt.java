package io.ktor.http;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.c93;
import p000.h10;
import p000.j10;
import p000.o74;
import p000.ue2;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RangesKt {
    public static final List<ue2> mergeRangesKeepOrder(List<ue2> list) {
        list.getClass();
        List<ue2> listM4381W0 = h10.m4381W0(list, new Comparator() { // from class: io.ktor.http.RangesKt$mergeRangesKeepOrder$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Long.valueOf(((ue2) t).f14716a).compareTo(Long.valueOf(((ue2) t2).f14716a));
            }
        });
        ArrayList arrayList = new ArrayList(list.size());
        for (ue2 ue2Var : listM4381W0) {
            if (arrayList.isEmpty()) {
                arrayList.add(ue2Var);
            } else if (((ue2) h10.m4368J0(arrayList)).f14717b < ue2Var.f14716a - 1) {
                arrayList.add(ue2Var);
            } else {
                ue2 ue2Var2 = (ue2) h10.m4368J0(arrayList);
                arrayList.set(arrayList.size() - 1, new ue2(ue2Var2.f14716a, Math.max(ue2Var2.f14717b, ue2Var.f14717b)));
            }
        }
        ue2[] ue2VarArr = new ue2[list.size()];
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            ue2 ue2Var3 = (ue2) next;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (io.ktor.util.RangesKt.contains(ue2Var3, list.get(i))) {
                    ue2VarArr[i] = ue2Var3;
                    break;
                }
            }
        }
        return AbstractC2606oe.m8108x(ue2VarArr);
    }

    public static final RangesSpecifier parseRangesSpecifier(String str) {
        ContentRange bounded;
        str.getClass();
        try {
            int iM7984e1 = o74.m7984e1(str, "=", 0, false, 6);
            if (iM7984e1 != -1) {
                String strSubstring = str.substring(0, iM7984e1);
                List<String> listM8002w1 = o74.m8002w1(str.substring(iM7984e1 + 1), new char[]{','});
                ArrayList arrayList = new ArrayList(j10.m6215t0(listM8002w1, 10));
                for (String str2 : listM8002w1) {
                    if (v74.m10604R0(str2, "-", false)) {
                        bounded = new ContentRange.Suffix(Long.parseLong(o74.m7995p1(str2, "-")));
                    } else {
                        int iM7984e2 = o74.m7984e1(str2, "-", 0, false, 6);
                        c93 c93Var = iM7984e2 == -1 ? new c93("", "") : new c93(str2.substring(0, iM7984e2), str2.substring(iM7984e2 + 1));
                        String str3 = (String) c93Var.f2126a;
                        String str4 = (String) c93Var.f2127b;
                        bounded = str4.length() > 0 ? new ContentRange.Bounded(Long.parseLong(str3), Long.parseLong(str4)) : new ContentRange.TailFrom(Long.parseLong(str3));
                    }
                    arrayList.add(bounded);
                }
                if (!arrayList.isEmpty() && strSubstring.length() != 0) {
                    RangesSpecifier rangesSpecifier = new RangesSpecifier(strSubstring, arrayList);
                    if (RangesSpecifier.isValid$default(rangesSpecifier, null, 1, null)) {
                        return rangesSpecifier;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static final List<ue2> toLongRanges(List<? extends ContentRange> list, long j) {
        ue2 ue2Var;
        ue2 ue2Var2;
        ue2 ue2Var3;
        list.getClass();
        ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
        for (ContentRange contentRange : list) {
            if (contentRange instanceof ContentRange.Bounded) {
                ContentRange.Bounded bounded = (ContentRange.Bounded) contentRange;
                long from = bounded.getFrom();
                long to = bounded.getTo();
                long j2 = j - 1;
                if (to > j2) {
                    to = j2;
                }
                ue2Var3 = new ue2(from, to);
            } else if (contentRange instanceof ContentRange.TailFrom) {
                long from2 = ((ContentRange.TailFrom) contentRange).getFrom();
                if (j <= Long.MIN_VALUE) {
                    ue2.Companion.getClass();
                    ue2Var2 = ue2.f16936d;
                    ue2Var3 = ue2Var2;
                } else {
                    ue2Var = new ue2(from2, j - 1);
                    ue2Var3 = ue2Var;
                }
            } else {
                if (!(contentRange instanceof ContentRange.Suffix)) {
                    C0522cg.m1945e();
                    return null;
                }
                long lastCount = j - ((ContentRange.Suffix) contentRange).getLastCount();
                if (lastCount < 0) {
                    lastCount = 0;
                }
                if (j <= Long.MIN_VALUE) {
                    ue2.Companion.getClass();
                    ue2Var2 = ue2.f16936d;
                    ue2Var3 = ue2Var2;
                } else {
                    ue2Var = new ue2(lastCount, j - 1);
                    ue2Var3 = ue2Var;
                }
            }
            arrayList.add(ue2Var3);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((ue2) obj).isEmpty()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
