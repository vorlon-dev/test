package io.ktor.http;

import p000.AbstractC2606oe;
import p000.mr0;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class QueryKt {
    private static final void appendParam(ParametersBuilder parametersBuilder, String str, int i, int i2, int i3, boolean z) {
        if (i2 == -1) {
            int iTrimStart = trimStart(i, i3, str);
            int iTrimEnd = trimEnd(iTrimStart, i3, str);
            if (iTrimEnd > iTrimStart) {
                parametersBuilder.appendAll(z ? CodecsKt.decodeURLQueryComponent$default(str, iTrimStart, iTrimEnd, false, null, 12, null) : str.substring(iTrimStart, iTrimEnd), mr0.f10746a);
                return;
            }
            return;
        }
        int iTrimStart2 = trimStart(i, i2, str);
        int iTrimEnd2 = trimEnd(iTrimStart2, i2, str);
        if (iTrimEnd2 > iTrimStart2) {
            String strDecodeURLQueryComponent$default = z ? CodecsKt.decodeURLQueryComponent$default(str, iTrimStart2, iTrimEnd2, false, null, 12, null) : str.substring(iTrimStart2, iTrimEnd2);
            int iTrimStart3 = trimStart(i2 + 1, i3, str);
            int iTrimEnd3 = trimEnd(iTrimStart3, i3, str);
            parametersBuilder.append(strDecodeURLQueryComponent$default, z ? CodecsKt.decodeURLQueryComponent$default(str, iTrimStart3, iTrimEnd3, true, null, 8, null) : str.substring(iTrimStart3, iTrimEnd3));
        }
    }

    private static final void parse(ParametersBuilder parametersBuilder, String str, int i, int i2, boolean z) {
        int i3;
        int i4;
        int iM7980a1 = o74.m7980a1(str);
        int i5 = 0;
        if (i <= iM7980a1) {
            int i6 = -1;
            int i7 = i;
            int i8 = i7;
            while (i5 != i2) {
                char cCharAt = str.charAt(i8);
                if (cCharAt == '&') {
                    appendParam(parametersBuilder, str, i7, i6, i8, z);
                    i5++;
                    i6 = -1;
                    i7 = i8 + 1;
                } else if (cCharAt == '=' && i6 == -1) {
                    i6 = i8;
                }
                if (i8 != iM7980a1) {
                    i8++;
                } else {
                    i4 = i7;
                    i3 = i6;
                }
            }
            return;
        }
        i3 = -1;
        i4 = i;
        if (i5 == i2) {
            return;
        }
        appendParam(parametersBuilder, str, i4, i3, str.length(), z);
    }

    public static final Parameters parseQueryString(String str, int i, int i2, boolean z) {
        str.getClass();
        if (i > str.length() - 1) {
            return Parameters.Companion.getEmpty();
        }
        Parameters.Companion companion = Parameters.Companion;
        ParametersBuilder parametersBuilderParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        parse(parametersBuilderParametersBuilder$default, str, i, i2, z);
        return parametersBuilderParametersBuilder$default.build();
    }

    public static /* synthetic */ Parameters parseQueryString$default(String str, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 1000;
        }
        if ((i3 & 8) != 0) {
            z = true;
        }
        return parseQueryString(str, i, i2, z);
    }

    private static final int trimEnd(int i, int i2, CharSequence charSequence) {
        while (i2 > i && AbstractC2606oe.m8055J(charSequence.charAt(i2 - 1))) {
            i2--;
        }
        return i2;
    }

    private static final int trimStart(int i, int i2, CharSequence charSequence) {
        while (i < i2 && AbstractC2606oe.m8055J(charSequence.charAt(i))) {
            i++;
        }
        return i;
    }
}
