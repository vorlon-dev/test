package androidx.media3.extractor.metadata.flac;

import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import p000.AbstractC3062yw;
import p000.ba0;
import p000.oq4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public final String key;
    public final String value;

    public VorbisComment(String str, String str2) {
        this.key = AbstractC3062yw.m11795z(str);
        this.value = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VorbisComment vorbisComment = (VorbisComment) obj;
            if (this.key.equals(vorbisComment.key) && this.value.equals(vorbisComment.value)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.value.hashCode() + ba0.m1367f(527, 31, this.key);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void populateMediaMetadata(MediaMetadata.Builder builder) {
        String str = this.key;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numM8578R = oq4.m8578R(this.value);
                if (numM8578R != null) {
                    builder.setTotalTrackCount(numM8578R);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numM8578R2 = oq4.m8578R(this.value);
                if (numM8578R2 != null) {
                    builder.setTotalDiscCount(numM8578R2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numM8578R3 = oq4.m8578R(this.value);
                if (numM8578R3 != null) {
                    builder.setTrackNumber(numM8578R3);
                    break;
                }
                break;
            case "ALBUM":
                builder.setAlbumTitle(this.value);
                break;
            case "GENRE":
                builder.setGenre(this.value);
                break;
            case "TITLE":
                builder.setTitle(this.value);
                break;
            case "DESCRIPTION":
                builder.setDescription(this.value);
                break;
            case "DISCNUMBER":
                Integer numM8578R4 = oq4.m8578R(this.value);
                if (numM8578R4 != null) {
                    builder.setDiscNumber(numM8578R4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                builder.setAlbumArtist(this.value);
                break;
            case "ARTIST":
                builder.setArtist(this.value);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.key + "=" + this.value;
    }
}
