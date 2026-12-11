package p000;

import io.flutter.FlutterInjector;
import io.flutter.plugins.videoplayer.VideoPlayerPlugin;
import io.ktor.client.engine.okhttp.OkHttpEngineKt;
import io.ktor.client.plugins.compression.ContentEncodingKt;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLParserKt;
import java.util.Iterator;
import java.util.List;
import okhttp3.Request;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s70 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15219a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15220b;

    public /* synthetic */ s70(Object obj, int i) {
        this.f15219a = i;
        this.f15220b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0041  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x009b A[LOOP:0: B:23:0x006b->B:34:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5 A[LOOP:2: B:40:0x00a6->B:51:0x00d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x012c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0148  */
    /* JADX WARN: Code duplicated, block: B:87:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x0148, please report this as an issue */
    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        String str;
        c93 c93Var;
        String str2;
        Object next2;
        String str3;
        String str4;
        int i = this.f15219a;
        f12 f12Var = null;
        Object obj3 = this.f15220b;
        switch (i) {
            case 0:
                return ContentEncodingKt.ContentEncoding$lambda$8$decode$lambda$7$lambda$5((HeadersBuilder) obj3, (String) obj, (List) obj2);
            case 1:
                return OkHttpEngineKt.convertToOkHttpRequest$lambda$1$lambda$0((Request.Builder) obj3, (String) obj, (String) obj2);
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                da0 da0Var = (da0) obj2;
                ea0 key = da0Var.getKey();
                da0 da0Var2 = ((ks3) obj3).f9434b.get(key);
                if (key == xp0.f19105d) {
                    f12 f12Var2 = (f12) da0Var2;
                    f12 parent = (f12) da0Var;
                    while (parent != null) {
                        if (parent != f12Var2 && (parent instanceof au3)) {
                            InterfaceC2721qy interfaceC2721qy = (InterfaceC2721qy) c22.f1978b.get((au3) parent);
                            parent = interfaceC2721qy != null ? interfaceC2721qy.getParent() : null;
                        } else {
                            f12Var = parent;
                            if (f12Var == f12Var2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + f12Var + ", expected child of " + f12Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (f12Var2 != null) {
                                iIntValue++;
                            }
                        }
                    }
                    if (f12Var == f12Var2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + f12Var + ", expected child of " + f12Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (f12Var2 != null) {
                        iIntValue++;
                    }
                } else if (da0Var != da0Var2) {
                    iIntValue = Integer.MIN_VALUE;
                } else {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
            case 3:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                charSequence.getClass();
                int iM7985f1 = o74.m7985f1(charSequence, (char[]) obj3, iIntValue2, false);
                if (iM7985f1 < 0) {
                    return null;
                }
                return new c93(Integer.valueOf(iM7985f1), 1);
            case 4:
                List list = (List) obj3;
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                charSequence2.getClass();
                if (list.size() == 1) {
                    String str5 = (String) h10.m4377S0(list);
                    int iM7984e1 = o74.m7984e1(charSequence2, str5, iIntValue3, false, 4);
                    if (iM7984e1 < 0) {
                        c93Var = null;
                    } else {
                        c93Var = new c93(Integer.valueOf(iM7984e1), str5);
                    }
                } else {
                    if (iIntValue3 < 0) {
                        iIntValue3 = 0;
                    }
                    ey1 ey1Var = new ey1(iIntValue3, charSequence2.length(), 1);
                    boolean z = charSequence2 instanceof String;
                    int i2 = ey1Var.f3317c;
                    int i3 = ey1Var.f3316b;
                    if (z) {
                        if ((i2 <= 0 || iIntValue3 > i3) && (i2 >= 0 || i3 > iIntValue3)) {
                            c93Var = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        c93Var = new c93(Integer.valueOf(iIntValue3), str3);
                                    } else if (iIntValue3 != i3) {
                                        iIntValue3 += i2;
                                    }
                                } while (!str4.regionMatches(0, (String) charSequence2, iIntValue3, str4.length()));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    c93Var = new c93(Integer.valueOf(iIntValue3), str3);
                                } else if (iIntValue3 != i3) {
                                    iIntValue3 += i2;
                                }
                            }
                            c93Var = null;
                        }
                    } else if ((i2 <= 0 || iIntValue3 > i3) && (i2 >= 0 || i3 > iIntValue3)) {
                        c93Var = null;
                    } else {
                        int i4 = iIntValue3;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    c93Var = new c93(Integer.valueOf(i4), str);
                                } else if (i4 != i3) {
                                    i4 += i2;
                                } else {
                                    c93Var = null;
                                }
                            } while (!o74.m7994o1(str2, 0, charSequence2, i4, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                c93Var = new c93(Integer.valueOf(i4), str);
                            } else if (i4 != i3) {
                                i4 += i2;
                            } else {
                                c93Var = null;
                            }
                        }
                    }
                }
                if (c93Var != null) {
                    return new c93(c93Var.f2126a, Integer.valueOf(((String) c93Var.f2127b).length()));
                }
                return null;
            case 5:
                return URLParserKt.parseQuery$lambda$5((URLBuilder) obj3, (String) obj, (List) obj2);
            default:
                return VideoPlayerPlugin.onAttachedToEngine$lambda$1((FlutterInjector) obj3, (String) obj, (String) obj2);
        }
    }
}
