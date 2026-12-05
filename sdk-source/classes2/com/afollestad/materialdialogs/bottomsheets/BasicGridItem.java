package com.afollestad.materialdialogs.bottomsheets;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GridItem.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/afollestad/materialdialogs/bottomsheets/BasicGridItem;", "Lcom/afollestad/materialdialogs/bottomsheets/GridItem;", "", "iconRes", "", "title", "<init>", "(ILjava/lang/String;)V", "Landroid/widget/ImageView;", "imageView", "", "populateIcon", "(Landroid/widget/ImageView;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lcom/afollestad/materialdialogs/bottomsheets/BasicGridItem;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "I", "getIconRes", "b", "Ljava/lang/String;", "getTitle", "bottomsheets"}, k = 1, mv = {1, 4, 0})
public final /* data */ class BasicGridItem implements GridItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int iconRes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String title;

    public BasicGridItem(@DrawableRes int i2, @NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "title");
        this.iconRes = i2;
        this.title = str;
    }

    public static /* synthetic */ BasicGridItem copy$default(BasicGridItem basicGridItem, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = basicGridItem.iconRes;
        }
        if ((i3 & 2) != 0) {
            str = basicGridItem.getTitle();
        }
        return basicGridItem.copy(i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    @NotNull
    public final String component2() {
        return getTitle();
    }

    @Override // com.afollestad.materialdialogs.bottomsheets.GridItem
    public void configureTitle(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "textView");
        GridItem.DefaultImpls.configureTitle(this, textView);
    }

    @NotNull
    public final BasicGridItem copy(@DrawableRes int iconRes, @NotNull String title) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        return new BasicGridItem(iconRes, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicGridItem)) {
            return false;
        }
        BasicGridItem basicGridItem = (BasicGridItem) other;
        return this.iconRes == basicGridItem.iconRes && Intrinsics.areEqual(getTitle(), basicGridItem.getTitle());
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    @Override // com.afollestad.materialdialogs.bottomsheets.GridItem
    @NotNull
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i2 = this.iconRes * 31;
        String title = getTitle();
        return i2 + (title != null ? title.hashCode() : 0);
    }

    @Override // com.afollestad.materialdialogs.bottomsheets.GridItem
    public void populateIcon(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "imageView");
        imageView.setImageResource(this.iconRes);
    }

    @NotNull
    public String toString() {
        return "BasicGridItem(iconRes=" + this.iconRes + ", title=" + getTitle() + ")";
    }
}
