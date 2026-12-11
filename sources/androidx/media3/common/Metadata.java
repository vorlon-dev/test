package androidx.media3.common;

import androidx.media3.common.util.Util;
import java.util.Arrays;
import java.util.List;
import p000.er1;
import p000.ir1;
import p000.jd1;
import p000.je3;
import p000.pe3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class Metadata {
    private final Entry[] entries;
    public final long presentationTimeUs;

    public Metadata(List<? extends Entry> list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    private <T extends Entry> T entryIfMatches(Entry entry, Class<T> cls, je3 je3Var) {
        if (!cls.isAssignableFrom(entry.getClass())) {
            return null;
        }
        T tCast = cls.cast(entry);
        if (je3Var.apply(tCast)) {
            return tCast;
        }
        return null;
    }

    public Metadata copyWithAppendedEntries(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata(this.presentationTimeUs, (Entry[]) Util.nullSafeArrayConcatenation(this.entries, entryArr));
    }

    public Metadata copyWithAppendedEntriesFrom(Metadata metadata) {
        return metadata == null ? this : copyWithAppendedEntries(metadata.entries);
    }

    public Metadata copyWithPresentationTimeUs(long j) {
        return this.presentationTimeUs == j ? this : new Metadata(j, this.entries);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Metadata.class == obj.getClass()) {
            Metadata metadata = (Metadata) obj;
            if (Arrays.equals(this.entries, metadata.entries) && this.presentationTimeUs == metadata.presentationTimeUs) {
                return true;
            }
        }
        return false;
    }

    public Entry get(int i) {
        return this.entries[i];
    }

    public <T extends Entry> ir1 getEntriesOfType(Class<T> cls) {
        er1 er1VarM5732i = ir1.m5732i();
        for (Entry entry : this.entries) {
            if (cls.isAssignableFrom(entry.getClass())) {
                er1VarM5732i.m12027c(cls.cast(entry));
            }
        }
        return er1VarM5732i.m3438g();
    }

    public <T extends Entry> T getFirstEntryOfType(Class<T> cls) {
        return (T) getFirstMatchingEntry(cls, pe3.f13388a);
    }

    public <T extends Entry> T getFirstMatchingEntry(Class<T> cls, je3 je3Var) {
        for (Entry entry : this.entries) {
            T t = (T) entryIfMatches(entry, cls, je3Var);
            if (t != null) {
                return t;
            }
        }
        return null;
    }

    public <T extends Entry> ir1 getMatchingEntries(Class<T> cls, je3 je3Var) {
        er1 er1VarM5732i = ir1.m5732i();
        for (Entry entry : this.entries) {
            Entry entryEntryIfMatches = entryIfMatches(entry, cls, je3Var);
            if (entryEntryIfMatches != null) {
                er1VarM5732i.m12027c(entryEntryIfMatches);
            }
        }
        return er1VarM5732i.m3438g();
    }

    public int hashCode() {
        return jd1.m6410P(this.presentationTimeUs) + (Arrays.hashCode(this.entries) * 31);
    }

    public int length() {
        return this.entries.length;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.entries));
        if (this.presentationTimeUs == C0104C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.presentationTimeUs;
        }
        sb.append(str);
        return sb.toString();
    }

    public Metadata(long j, Entry... entryArr) {
        this.presentationTimeUs = j;
        this.entries = entryArr;
    }

    public Metadata(Entry... entryArr) {
        this(C0104C.TIME_UNSET, entryArr);
    }

    public Metadata(long j, List<? extends Entry> list) {
        this(j, (Entry[]) list.toArray(new Entry[0]));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Entry {
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        default Format getWrappedMetadataFormat() {
            return null;
        }

        default void populateMediaMetadata(MediaMetadata.Builder builder) {
        }
    }
}
