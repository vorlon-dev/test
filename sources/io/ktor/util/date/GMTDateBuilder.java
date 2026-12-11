package io.ktor.util.date;

import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class GMTDateBuilder {
    private Integer dayOfMonth;
    private Integer hours;
    private Integer minutes;
    public Month month;
    private Integer seconds;
    private Integer year;

    public final GMTDate build() {
        Integer num = this.seconds;
        num.getClass();
        int iIntValue = num.intValue();
        Integer num2 = this.minutes;
        num2.getClass();
        int iIntValue2 = num2.intValue();
        Integer num3 = this.hours;
        num3.getClass();
        int iIntValue3 = num3.intValue();
        Integer num4 = this.dayOfMonth;
        num4.getClass();
        int iIntValue4 = num4.intValue();
        Month month = getMonth();
        Integer num5 = this.year;
        num5.getClass();
        return DateJvmKt.GMTDate(iIntValue, iIntValue2, iIntValue3, iIntValue4, month, num5.intValue());
    }

    public final Integer getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final Integer getHours() {
        return this.hours;
    }

    public final Integer getMinutes() {
        return this.minutes;
    }

    public final Month getMonth() {
        Month month = this.month;
        if (month != null) {
            return month;
        }
        nz1.m7896L("month");
        throw null;
    }

    public final Integer getSeconds() {
        return this.seconds;
    }

    public final Integer getYear() {
        return this.year;
    }

    public final void setDayOfMonth(Integer num) {
        this.dayOfMonth = num;
    }

    public final void setHours(Integer num) {
        this.hours = num;
    }

    public final void setMinutes(Integer num) {
        this.minutes = num;
    }

    public final void setMonth(Month month) {
        month.getClass();
        this.month = month;
    }

    public final void setSeconds(Integer num) {
        this.seconds = num;
    }

    public final void setYear(Integer num) {
        this.year = num;
    }
}
