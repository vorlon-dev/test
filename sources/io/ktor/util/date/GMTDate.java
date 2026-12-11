package io.ktor.util.date;

import p000.dx3;
import p000.ex3;
import p000.i62;
import p000.js0;
import p000.nz1;
import p000.q50;
import p000.r42;
import p000.si0;
import p000.tx3;
import p000.u30;
import p000.v90;
import p000.w52;
import p000.ww3;
import p000.y64;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class GMTDate implements Comparable<GMTDate> {
    private static final w52[] $childSerializers;
    public static final Companion Companion = new Companion(null);
    private static final GMTDate START;
    private final int dayOfMonth;
    private final WeekDay dayOfWeek;
    private final int dayOfYear;
    private final int hours;
    private final int minutes;
    private final Month month;
    private final int seconds;
    private final long timestamp;
    private final int year;

    static {
        v90 v90Var = new v90(28);
        i62 i62Var = i62.f6985a;
        $childSerializers = new w52[]{null, null, null, tx3.m10190r(i62Var, v90Var), null, null, tx3.m10190r(i62Var, new v90(29)), null, null};
        START = DateJvmKt.GMTDate(0L);
    }

    public /* synthetic */ GMTDate(int i, int i2, int i3, int i4, WeekDay weekDay, int i5, int i6, Month month, int i7, long j, ex3 ex3Var) {
        if (511 != (i & 511)) {
            u30.m10260U(i, 511, GMTDate$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.seconds = i2;
        this.minutes = i3;
        this.hours = i4;
        this.dayOfWeek = weekDay;
        this.dayOfMonth = i5;
        this.dayOfYear = i6;
        this.month = month;
        this.year = i7;
        this.timestamp = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r42 _childSerializers$_anonymous_() {
        WeekDay[] weekDayArrValues = WeekDay.values();
        weekDayArrValues.getClass();
        return new js0("io.ktor.util.date.WeekDay", weekDayArrValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r42 _childSerializers$_anonymous_$0() {
        Month[] monthArrValues = Month.values();
        monthArrValues.getClass();
        return new js0("io.ktor.util.date.Month", monthArrValues);
    }

    public static /* synthetic */ GMTDate copy$default(GMTDate gMTDate, int i, int i2, int i3, WeekDay weekDay, int i4, int i5, Month month, int i6, long j, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = gMTDate.seconds;
        }
        if ((i7 & 2) != 0) {
            i2 = gMTDate.minutes;
        }
        if ((i7 & 4) != 0) {
            i3 = gMTDate.hours;
        }
        if ((i7 & 8) != 0) {
            weekDay = gMTDate.dayOfWeek;
        }
        if ((i7 & 16) != 0) {
            i4 = gMTDate.dayOfMonth;
        }
        if ((i7 & 32) != 0) {
            i5 = gMTDate.dayOfYear;
        }
        if ((i7 & 64) != 0) {
            month = gMTDate.month;
        }
        if ((i7 & 128) != 0) {
            i6 = gMTDate.year;
        }
        if ((i7 & 256) != 0) {
            j = gMTDate.timestamp;
        }
        long j2 = j;
        Month month2 = month;
        int i8 = i6;
        int i9 = i4;
        int i10 = i5;
        return gMTDate.copy(i, i2, i3, weekDay, i9, i10, month2, i8, j2);
    }

    public static final /* synthetic */ void write$Self$ktor_utils(GMTDate gMTDate, q50 q50Var, ww3 ww3Var) {
        w52[] w52VarArr = $childSerializers;
        y64 y64Var = (y64) q50Var;
        y64Var.m11499w(0, gMTDate.seconds, ww3Var);
        y64Var.m11499w(1, gMTDate.minutes, ww3Var);
        y64Var.m11499w(2, gMTDate.hours, ww3Var);
        y64Var.m11501y(ww3Var, 3, (r42) w52VarArr[3].getValue(), gMTDate.dayOfWeek);
        y64Var.m11499w(4, gMTDate.dayOfMonth, ww3Var);
        y64Var.m11499w(5, gMTDate.dayOfYear, ww3Var);
        y64Var.m11501y(ww3Var, 6, (r42) w52VarArr[6].getValue(), gMTDate.month);
        y64Var.m11499w(7, gMTDate.year, ww3Var);
        y64Var.m11500x(ww3Var, 8, gMTDate.timestamp);
    }

    @Override // java.lang.Comparable
    public int compareTo(GMTDate gMTDate) {
        gMTDate.getClass();
        return nz1.m7912k(this.timestamp, gMTDate.timestamp);
    }

    public final int component1() {
        return this.seconds;
    }

    public final int component2() {
        return this.minutes;
    }

    public final int component3() {
        return this.hours;
    }

    public final WeekDay component4() {
        return this.dayOfWeek;
    }

    public final int component5() {
        return this.dayOfMonth;
    }

    public final int component6() {
        return this.dayOfYear;
    }

    public final Month component7() {
        return this.month;
    }

    public final int component8() {
        return this.year;
    }

    public final long component9() {
        return this.timestamp;
    }

    public final GMTDate copy(int i, int i2, int i3, WeekDay weekDay, int i4, int i5, Month month, int i6, long j) {
        weekDay.getClass();
        month.getClass();
        return new GMTDate(i, i2, i3, weekDay, i4, i5, month, i6, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GMTDate)) {
            return false;
        }
        GMTDate gMTDate = (GMTDate) obj;
        return this.seconds == gMTDate.seconds && this.minutes == gMTDate.minutes && this.hours == gMTDate.hours && this.dayOfWeek == gMTDate.dayOfWeek && this.dayOfMonth == gMTDate.dayOfMonth && this.dayOfYear == gMTDate.dayOfYear && this.month == gMTDate.month && this.year == gMTDate.year && this.timestamp == gMTDate.timestamp;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final WeekDay getDayOfWeek() {
        return this.dayOfWeek;
    }

    public final int getDayOfYear() {
        return this.dayOfYear;
    }

    public final int getHours() {
        return this.hours;
    }

    public final int getMinutes() {
        return this.minutes;
    }

    public final Month getMonth() {
        return this.month;
    }

    public final int getSeconds() {
        return this.seconds;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + ((Integer.hashCode(this.year) + ((this.month.hashCode() + ((Integer.hashCode(this.dayOfYear) + ((Integer.hashCode(this.dayOfMonth) + ((this.dayOfWeek.hashCode() + ((Integer.hashCode(this.hours) + ((Integer.hashCode(this.minutes) + (Integer.hashCode(this.seconds) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "GMTDate(seconds=" + this.seconds + ", minutes=" + this.minutes + ", hours=" + this.hours + ", dayOfWeek=" + this.dayOfWeek + ", dayOfMonth=" + this.dayOfMonth + ", dayOfYear=" + this.dayOfYear + ", month=" + this.month + ", year=" + this.year + ", timestamp=" + this.timestamp + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final GMTDate getSTART() {
            return GMTDate.START;
        }

        public final r42 serializer() {
            return GMTDate$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public final GMTDate copy() {
        return DateJvmKt.GMTDate$default(null, 1, null);
    }

    public GMTDate(int i, int i2, int i3, WeekDay weekDay, int i4, int i5, Month month, int i6, long j) {
        weekDay.getClass();
        month.getClass();
        this.seconds = i;
        this.minutes = i2;
        this.hours = i3;
        this.dayOfWeek = weekDay;
        this.dayOfMonth = i4;
        this.dayOfYear = i5;
        this.month = month;
        this.year = i6;
        this.timestamp = j;
    }
}
