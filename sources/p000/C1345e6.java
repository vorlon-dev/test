package p000;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: e6 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1345e6 extends AbstractC0510c6 {
    public static final C1302d6 Companion = new C1302d6();

    @Override // p000.AbstractC0510c6
    /* JADX INFO: renamed from: a */
    public final Intent mo1837a(Context context, Object obj) {
        String[] strArr = (String[]) obj;
        strArr.getClass();
        Companion.getClass();
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
        intentPutExtra.getClass();
        return intentPutExtra;
    }

    @Override // p000.AbstractC0510c6
    /* JADX INFO: renamed from: b */
    public final r55 mo1838b(Context context, Object obj) {
        String[] strArr = (String[]) obj;
        strArr.getClass();
        int i = 4;
        if (strArr.length == 0) {
            return new r55(nr0.f11321a, i);
        }
        for (String str : strArr) {
            if (ym4.m11690e(context, str) != 0) {
                return null;
            }
        }
        int iM6505K = jh2.m6505K(strArr.length);
        if (iM6505K < 16) {
            iM6505K = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM6505K);
        for (String str2 : strArr) {
            linkedHashMap.put(str2, Boolean.TRUE);
        }
        return new r55(linkedHashMap, i);
    }

    @Override // p000.AbstractC0510c6
    /* JADX INFO: renamed from: c */
    public final Object mo1839c(Intent intent, int i) {
        if (i == -1 && intent != null) {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra != null && stringArrayExtra != null) {
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i2 : intArrayExtra) {
                    arrayList.add(Boolean.valueOf(i2 == 0));
                }
                ArrayList arrayListM8108x = AbstractC2606oe.m8108x(stringArrayExtra);
                Iterator it = arrayListM8108x.iterator();
                Iterator it2 = arrayList.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(j10.m6215t0(arrayListM8108x, 10), j10.m6215t0(arrayList, 10)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList2.add(new c93(it.next(), it2.next()));
                }
                return jh2.m6513S(arrayList2);
            }
        }
        return nr0.f11321a;
    }
}
