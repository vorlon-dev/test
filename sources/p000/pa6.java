package p000;

import android.text.TextUtils;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pa6 implements nc6 {

    /* JADX INFO: renamed from: a */
    public final pa6 f13291a;

    /* JADX INFO: renamed from: b */
    public final UUID f13292b;

    /* JADX INFO: renamed from: c */
    public final String f13293c;

    /* JADX INFO: renamed from: d */
    public final String f13294d;

    /* JADX INFO: renamed from: e */
    public Thread f13295e;

    public pa6(String str, pa6 pa6Var, lc6 lc6Var) {
        this.f13294d = str;
        this.f13291a = pa6Var;
        this.f13292b = pa6Var.f13292b;
        this.f13293c = pa6Var.f13293c;
        this.f13295e = Thread.currentThread();
    }

    /* JADX INFO: renamed from: b */
    public static String m8815b(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        lc6 lc6VarM3593c = fb6.m3593c();
        nc6 nc6Var = lc6VarM3593c.f9796b;
        String str = this.f13294d;
        if (nc6Var == null) {
            throw new hw3(n32.m7636l(new StringBuilder(str.length() + ChromeCustomTabsActivity.NO_HISTORY_CHROME_CUSTOM_TAB_REQUEST_CODE), "Tried to end [", str, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."));
        }
        if (this == nc6Var) {
            fb6.m3592b(lc6VarM3593c, ((pa6) nc6Var).f13291a);
            this.f13295e = null;
            return;
        }
        String str2 = ((pa6) nc6Var).f13294d;
        StringBuilder sb = new StringBuilder(str.length() + 79 + str2.length() + 1);
        ba0.m1356B(sb, "Tried to end span ", str, ", but that span is not the current span. The current span is ", str2);
        sb.append(".");
        throw new hw3(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:140:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:76:0x020e  */
    public final String toString() {
        int i;
        int i2;
        sp0 sp0Var;
        Iterator it;
        gc6 gc6Var;
        int i3;
        ic6 ic6Var;
        AtomicReference atomicReference = fb6.f4933a;
        pa6 pa6Var = this;
        int i4 = 0;
        int length = 0;
        while (pa6Var != null) {
            i4++;
            length += pa6Var.f13294d.length();
            pa6Var = pa6Var.f13291a;
            if (pa6Var != null) {
                length += 4;
            }
        }
        if (i4 > 250) {
            String[] strArr = new String[i4];
            pa6 pa6Var2 = this;
            for (int i5 = i4 - 1; i5 >= 0; i5--) {
                strArr[i5] = pa6Var2.f13294d;
                pa6Var2 = pa6Var2.f13291a;
            }
            mr1 mr1VarM7815a = nr1.m7815a();
            int i6 = 1;
            mo4 mo4VarMo1583g = (i4 != 0 ? i4 != 1 ? xr1.m11375i(i4, (Object[]) strArr.clone()) : new s34(strArr[0]) : bn3.f1643y).iterator();
            int i7 = 0;
            while (mo4VarMo1583g.hasNext()) {
                mr1VarM7815a.m7546b(mo4VarMo1583g.next(), Integer.valueOf(i7));
                i7++;
            }
            zm3 zm3VarM7545a = mr1VarM7815a.m7545a(true);
            int i8 = zm3VarM7545a.f20625f;
            int i9 = i4 >> 2;
            if (i8 > i9) {
                sp0Var = null;
            } else {
                int i10 = i4 + 1;
                int[] iArr = new int[i10];
                for (int i11 = 0; i11 < i4; i11++) {
                    iArr[i11] = ((Integer) zm3VarM7545a.get(strArr[i11])).intValue();
                }
                iArr[i4] = i8;
                br0 br0Var = new br0(iArr);
                int i12 = 0;
                while (true) {
                    int i13 = -1;
                    if (i12 >= i10) {
                        break;
                    }
                    br0Var.f1682d += i6;
                    int i14 = iArr[i12];
                    while (true) {
                        ic6 ic6Var2 = null;
                        while (true) {
                            if (br0Var.f1682d <= 0) {
                                i3 = i6;
                                break;
                            }
                            int i15 = br0Var.f1681c;
                            ic6Var = (ic6) br0Var.f1685g;
                            i3 = i6;
                            if (i15 == 0) {
                                break;
                            }
                            int i16 = ((ic6) ic6Var.f7136d.get(Integer.valueOf(iArr[br0Var.f1680b]))).f7133a;
                            int i17 = br0Var.f1681c;
                            if (iArr[i16 + i17] == i14) {
                                if (ic6Var2 != null) {
                                    ic6Var2.f7135c = (ic6) br0Var.f1685g;
                                }
                                br0Var.f1681c = i17 + 1;
                                br0Var.m1607c();
                                break;
                            }
                            ic6 ic6Var3 = (ic6) ((ic6) br0Var.f1685g).f7136d.get(Integer.valueOf(iArr[br0Var.f1680b]));
                            int i18 = ic6Var3.f7133a;
                            int i19 = i13;
                            ic6 ic6Var4 = new ic6(i18, (br0Var.f1681c + i18) - 1);
                            ((ic6) br0Var.f1685g).f7136d.put(Integer.valueOf(iArr[br0Var.f1680b]), ic6Var4);
                            int i20 = ic6Var4.f7134b + 1;
                            Integer numValueOf = Integer.valueOf(iArr[i20]);
                            HashMap map = ic6Var4.f7136d;
                            map.put(numValueOf, ic6Var3);
                            ic6Var3.f7133a = i20;
                            if (ic6Var2 != null) {
                                ic6Var2.f7135c = ic6Var4;
                            }
                            map.put(Integer.valueOf(i14), new ic6(i12, 1073741824));
                            br0Var.f1682d--;
                            br0Var.m1608d();
                            ic6Var2 = ic6Var4;
                            i6 = i3;
                            i13 = i19;
                        }
                        HashMap map2 = ic6Var.f7136d;
                        Integer numValueOf2 = Integer.valueOf(i14);
                        if (map2.containsKey(numValueOf2)) {
                            if (ic6Var2 != null) {
                                ic6Var2.f7135c = (ic6) br0Var.f1685g;
                            }
                            br0Var.f1680b = i12;
                            br0Var.f1681c++;
                            br0Var.m1607c();
                            break;
                        }
                        ((ic6) br0Var.f1685g).f7136d.put(numValueOf2, new ic6(i12, 1073741824));
                        if (ic6Var2 != null) {
                            ic6Var2.f7135c = (ic6) br0Var.f1685g;
                        }
                        br0Var.f1682d += i13;
                        br0Var.m1608d();
                        i6 = i3;
                    }
                    i12++;
                    i6 = i3;
                }
                int i21 = i6;
                ArrayDeque arrayDeque = new ArrayDeque();
                ic6 ic6Var5 = (ic6) br0Var.f1684f;
                gc6 gc6Var2 = new gc6(ic6Var5, 0, -1, -1);
                arrayDeque.push(gc6Var2);
                while (!arrayDeque.isEmpty()) {
                    gc6 gc6Var3 = (gc6) arrayDeque.pop();
                    Iterator it2 = gc6Var3.f5780d.f7136d.values().iterator();
                    while (it2.hasNext()) {
                        ic6 ic6Var6 = (ic6) it2.next();
                        int i22 = gc6Var3.f5778b;
                        int i23 = gc6Var3.f5779c;
                        int i24 = ic6Var6.f7133a;
                        ic6 ic6Var7 = ic6Var5;
                        int i25 = ic6Var6.f7134b;
                        if (br0Var.m1611g(i22, i23, i24, i25)) {
                            it = it2;
                        } else {
                            if (ic6Var6.f7136d.isEmpty()) {
                                int i26 = ic6Var6.f7133a;
                                it = it2;
                                if (br0Var.m1611g(i22, i23, i26, (i26 + i23) - i22)) {
                                }
                                if (gc6Var2.f5777a < gc6Var.f5777a) {
                                    gc6Var2 = gc6Var;
                                }
                                arrayDeque.push(gc6Var);
                                ic6Var5 = ic6Var7;
                                it2 = it;
                                i21 = 1;
                            } else {
                                it = it2;
                            }
                            gc6Var = new gc6(ic6Var6, i21, ic6Var6.f7133a, i25);
                            if (gc6Var2.f5777a < gc6Var.f5777a) {
                                gc6Var2 = gc6Var;
                            }
                            arrayDeque.push(gc6Var);
                            ic6Var5 = ic6Var7;
                            it2 = it;
                            i21 = 1;
                        }
                        gc6Var = new gc6(ic6Var6, gc6Var3.f5777a + i21, i22, i23);
                        if (gc6Var2.f5777a < gc6Var.f5777a) {
                            gc6Var2 = gc6Var;
                        }
                        arrayDeque.push(gc6Var);
                        ic6Var5 = ic6Var7;
                        it2 = it;
                        i21 = 1;
                    }
                    i21 = 1;
                }
                int iMin = Math.min(iArr.length, gc6Var2.f5779c + 1);
                int i27 = 0;
                loop9: while (true) {
                    i = gc6Var2.f5778b;
                    i2 = iMin - i;
                    ic6Var5 = (ic6) ic6Var5.f7136d.get(Integer.valueOf(iArr[(i27 % i2) + i]));
                    if (ic6Var5 == null) {
                        break;
                    }
                    for (int i28 = ic6Var5.f7133a; i28 < ic6Var5.f7134b + 1 && i28 < iArr.length; i28++) {
                        if (iArr[(i27 % i2) + i] != iArr[i28]) {
                            break loop9;
                        }
                        i27++;
                    }
                }
                int i29 = i27 / i2;
                sp0 sp0Var2 = new sp0();
                sp0Var2.f15623a = i;
                sp0Var2.f15624b = iMin;
                sp0Var2.f15625c = i29;
                if (i2 * i29 < i9) {
                    sp0Var = null;
                } else {
                    sp0Var = sp0Var2;
                }
            }
            String strConcat = "";
            if (sp0Var != null) {
                int i30 = sp0Var.f15623a;
                String strConcat2 = i30 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i30))).concat(" -> ") : "";
                int i31 = sp0Var.f15624b;
                int i32 = sp0Var.f15625c;
                int i33 = ((i31 - i30) * i32) + i30;
                strConcat = i33 < i4 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i33, i4)))) : "";
                String strJoin = TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i30, i31));
                Locale locale = Locale.US;
                strConcat = strConcat2 + "{" + strJoin + "}x" + i32 + strConcat;
            }
            if (!strConcat.isEmpty()) {
                return strConcat;
            }
        }
        char[] cArr = new char[length];
        pa6 pa6Var3 = this;
        while (pa6Var3 != null) {
            String str = pa6Var3.f13294d;
            length -= str.length();
            str.getChars(0, str.length(), cArr, length);
            pa6Var3 = pa6Var3.f13291a;
            if (pa6Var3 != null) {
                length -= 4;
                " -> ".getChars(0, 4, cArr, length);
            }
        }
        return new String(cArr);
    }

    public pa6(String str, UUID uuid, String str2, lc6 lc6Var) {
        this.f13294d = str;
        this.f13291a = null;
        this.f13292b = uuid;
        this.f13293c = str2;
        lc6Var.getClass();
        this.f13295e = Thread.currentThread();
    }
}
