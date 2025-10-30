package eu.mcomputing.rv

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MarsDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMarsItems(items: List<MarsItem>)

    @Query("select * from mars where id=:id")
    fun getMarsItem(id: String): LiveData<MarsItem?>

    @Query("select * from mars")
    fun getMarsItems(): LiveData<List<MarsItem>?>

    @Query("delete from mars")
    suspend fun deleteMarsItems()
}