package com.afollestad.materialdialogs.bottomsheets;

import android.widget.ImageView;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: GridItem.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\r"}, d2 = {"Lcom/afollestad/materialdialogs/bottomsheets/GridItem;", "", "title", "", "getTitle", "()Ljava/lang/String;", "configureTitle", "", "textView", "Landroid/widget/TextView;", "populateIcon", "imageView", "Landroid/widget/ImageView;", "bottomsheets"}, k = 1, mv = {1, 1, 16})
public interface GridItem {

    /* JADX INFO: compiled from: GridItem.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class DefaultImpls {
        public static void configureTitle(GridItem gridItem, @NotNull TextView textView) {
            Intrinsics.checkParameterIsNotNull(textView, "textView");
            textView.setText(gridItem.getTitle());
        }
    }

    void configureTitle(@NotNull TextView textView);

    @NotNull
    String getTitle();

    void populateIcon(@NotNull ImageView imageView);
}
