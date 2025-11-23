package com.paopeye.cache.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.paopeye.cache.entity.RemoteKeyTableEntity

@Dao
interface RemoteKeysDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(remoteKey: List<RemoteKeyTableEntity>)

    @Query("SELECT * FROM remote_keys WHERE id = :id")
    suspend fun remoteKeysId(id: Int): RemoteKeyTableEntity?

    @Query("DELETE FROM remote_keys")
    suspend fun clearRemoteKeys()
}
