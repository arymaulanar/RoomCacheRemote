package com.paopeye.cache.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.paopeye.data.entity.RemoteKeyEntity
import com.paopeye.data.mapper.FromEntityMapper
import com.paopeye.data.mapper.ToEntityMapper
import com.paopeye.kit.extensions.orEmptyIndex

@Entity(tableName = "remote_keys")
data class RemoteKeyTableEntity(
    @PrimaryKey val id: Int,
    val prevKey: Int? = null,
    val nextKey: Int? = null
) : ToEntityMapper<RemoteKeyEntity> {
    override fun toEntity() = RemoteKeyEntity(
        id = id,
        prevKey = prevKey,
        nextKey = nextKey
    )

    companion object : FromEntityMapper<RemoteKeyEntity, RemoteKeyTableEntity> {
        override fun fromEntity(entity: RemoteKeyEntity?) = RemoteKeyTableEntity(
            id = entity?.id.orEmptyIndex(),
            prevKey = entity?.prevKey,
            nextKey = entity?.nextKey
        )
    }
}
