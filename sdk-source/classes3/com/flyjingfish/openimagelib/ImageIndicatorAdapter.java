package com.flyjingfish.openimagelib;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.flyjingfish.openimagelib.databinding.OpenImageIndicatorImageBinding;
import com.flyjingfish.openimagelib.enums.OpenImageOrientation;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class ImageIndicatorAdapter extends RecyclerView.Adapter<IndicatorViewHolder> {
    public int i;
    public int j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public OpenImageOrientation f372m;

    public class IndicatorViewHolder extends RecyclerView.ViewHolder {
        public IndicatorViewHolder(View view) {
            super(view);
        }
    }

    public ImageIndicatorAdapter(int i, float f, int i2, OpenImageOrientation openImageOrientation) {
        this.i = i;
        this.k = f;
        this.f371l = i2;
        this.f372m = openImageOrientation;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull IndicatorViewHolder indicatorViewHolder, int i) {
        OpenImageIndicatorImageBinding openImageIndicatorImageBindingBind = OpenImageIndicatorImageBinding.bind(((RecyclerView.ViewHolder) indicatorViewHolder).itemView);
        RecyclerView.LayoutParams layoutParams = openImageIndicatorImageBindingBind.ivShowPos.getLayoutParams();
        if (this.f372m == OpenImageOrientation.HORIZONTAL) {
            float f = this.k;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = (int) (f / 2.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) (f / 2.0f);
        } else {
            float f2 = this.k;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (f2 / 2.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) (f2 / 2.0f);
        }
        openImageIndicatorImageBindingBind.ivShowPos.setLayoutParams(layoutParams);
        int i2 = this.f371l;
        if (i2 != 0) {
            openImageIndicatorImageBindingBind.ivShowPos.setImageResource(i2);
        }
        openImageIndicatorImageBindingBind.ivShowPos.setSelected(i == this.j);
    }

    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public IndicatorViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new IndicatorViewHolder(OpenImageIndicatorImageBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }

    public void c(int i) {
        this.j = i;
        notifyDataSetChanged();
    }

    public void d(int i) {
        this.i = i;
    }

    public int getItemCount() {
        return this.i;
    }
}
