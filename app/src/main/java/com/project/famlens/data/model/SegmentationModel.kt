package com.project.famlens.data.model
import com.google.gson.annotations.SerializedName

data class SegmentationModel(
    @SerializedName("_id")
    val id: String = "",

    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val date: String = "",

    @SerializedName("cloud_cover")
    val cloudCover: Double = 0.0,

    @SerializedName("sentinel_url")
    val sentinelImageUrl: String = "",

    @SerializedName("segmentation_url")
    val segmentationUrl: String = "",

    @SerializedName("region_area_m2")
    val regionAreaM2: Double = 0.0
)
