package com.example.lab4mobiki.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "ships")
data class Ship(
    @PrimaryKey
    @ColumnInfo(name = "ship_id")
    val ship_id: String,
    @ColumnInfo(name = "ship_name")
    val ship_name: String?,
    @ColumnInfo(name = "ship_model")
    val ship_model: String?,
    @ColumnInfo(name = "ship_type")
    val ship_type: String?,
    @ColumnInfo(name = "roles")
    val roles: List<String>?,
    @ColumnInfo(name = "active")
    val active: Boolean?,
    @ColumnInfo(name = "imo")
    val imo: Int?,
    @ColumnInfo(name = "mmsi")
    val mmsi: Int?,
    @ColumnInfo(name = "abs")
    val abs: Int?,
    @SerializedName("class")
    @ColumnInfo(name = "class")
    val shipClass: Int?,
    @ColumnInfo(name = "weight_lbs")
    val weight_lbs: Double?,
    @ColumnInfo(name = "weight_kg")
    val weight_kg: Double?,
    @ColumnInfo(name = "year_built")
    val year_built: Int?,
    @ColumnInfo(name = "home_port")
    val home_port: String?,
    @ColumnInfo(name = "status")
    val status: String?,
    @ColumnInfo(name = "speed_kn")
    val speed_kn: Double?,
    @ColumnInfo(name = "course_deg")
    val course_deg: Double?,
    @ColumnInfo(name = "position")
    val position: Position?,
    @ColumnInfo(name = "successful_landings")
    val successful_landings: Int?,
    @ColumnInfo(name = "attempted_landings")
    val attempted_landings: Int?,
    @ColumnInfo(name = "missions")
    val missions: List<Mission>?,
    @ColumnInfo(name = "url")
    val url: String?,
    @ColumnInfo(name = "image")
    val image: String?,
    @ColumnInfo(name = "last_ais_update")
    val last_ais_update: String?
)

data class Position(
    val latitude: Double?,
    val longitude: Double?
)

data class Mission(
    val name: String?,
    val flight: Int?
)

