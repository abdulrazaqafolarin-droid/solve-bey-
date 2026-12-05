package com.flyjingfish.openimagelib;

import android.os.Parcel;
import android.os.Parcelable;
import com.flyjingfish.openimagelib.beans.RectangleConnerRadius;
import com.flyjingfish.openimagelib.enums.ImageShapeType;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class ImageShapeParams implements Parcelable {
    public static final Parcelable.Creator<ImageShapeParams> CREATOR = new Parcelable.Creator<ImageShapeParams>() { // from class: com.flyjingfish.openimagelib.ImageShapeParams.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageShapeParams createFromParcel(Parcel parcel) {
            return new ImageShapeParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImageShapeParams[] newArray(int i) {
            return new ImageShapeParams[i];
        }
    };
    public RectangleConnerRadius rectangleConnerRadius;
    public ImageShapeType shapeType;

    public ImageShapeParams(ImageShapeType imageShapeType, RectangleConnerRadius rectangleConnerRadius) {
        this.shapeType = imageShapeType;
        this.rectangleConnerRadius = rectangleConnerRadius;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImageShapeType imageShapeType = this.shapeType;
        parcel.writeInt(imageShapeType == null ? -1 : imageShapeType.ordinal());
        parcel.writeParcelable(this.rectangleConnerRadius, i);
    }

    public ImageShapeParams(Parcel parcel) {
        int i = parcel.readInt();
        this.shapeType = i == -1 ? null : ImageShapeType.values()[i];
        this.rectangleConnerRadius = (RectangleConnerRadius) parcel.readParcelable(RectangleConnerRadius.class.getClassLoader());
    }
}
