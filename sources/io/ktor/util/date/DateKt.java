package io.ktor.util.date;

import p000.ap0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DateKt {
    public static final GMTDate minus(GMTDate gMTDate, long j) {
        gMTDate.getClass();
        return DateJvmKt.GMTDate(Long.valueOf(gMTDate.getTimestamp() - j));
    }

    /* JADX INFO: renamed from: minus-HG0u8IE, reason: not valid java name */
    public static final GMTDate m12245minusHG0u8IE(GMTDate gMTDate, long j) {
        gMTDate.getClass();
        return DateJvmKt.GMTDate(Long.valueOf(gMTDate.getTimestamp() - ap0.m1201d(j)));
    }

    public static final GMTDate plus(GMTDate gMTDate, long j) {
        gMTDate.getClass();
        return DateJvmKt.GMTDate(Long.valueOf(gMTDate.getTimestamp() + j));
    }

    /* JADX INFO: renamed from: plus-HG0u8IE, reason: not valid java name */
    public static final GMTDate m12246plusHG0u8IE(GMTDate gMTDate, long j) {
        gMTDate.getClass();
        return DateJvmKt.GMTDate(Long.valueOf(ap0.m1201d(j) + gMTDate.getTimestamp()));
    }

    public static final GMTDate truncateToSeconds(GMTDate gMTDate) {
        gMTDate.getClass();
        return DateJvmKt.GMTDate(gMTDate.getSeconds(), gMTDate.getMinutes(), gMTDate.getHours(), gMTDate.getDayOfMonth(), gMTDate.getMonth(), gMTDate.getYear());
    }
}
