package eu.mcomputing.rv

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mars")
data class MarsItem(
    @PrimaryKey val id: String,
    val img_url: String,
    val price: Double,
    val type: String
){
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as MarsItem

        if (price != other.price) return false
        if (id != other.id) return false
        if (img_url != other.img_url) return false
        if (type != other.type) return false

        return true
    }

    override fun hashCode(): Int {
        var result = price.hashCode()
        result = 31 * result + id.hashCode()
        result = 31 * result + img_url.hashCode()
        result = 31 * result + type.hashCode()
        return result
    }
}